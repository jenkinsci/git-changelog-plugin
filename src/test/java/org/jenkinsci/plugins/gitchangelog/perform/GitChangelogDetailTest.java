package org.jenkinsci.plugins.gitchangelog.perform;

import static org.assertj.core.api.Assertions.assertThat;

import hudson.model.FreeStyleBuild;
import hudson.model.User;
import java.util.Map;
import jenkins.model.experimentalflags.UserExperimentalFlagsProperty;
import org.htmlunit.html.DomElement;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

/** The changelog of a build is a detail of the new build page, and a summary of the classic one. */
@WithJenkins
class GitChangelogDetailTest {

  private JenkinsRule j;

  @BeforeEach
  void setUp(JenkinsRule rule) {
    j = rule;
    j.jenkins.setSecurityRealm(j.createDummySecurityRealm());
    User.getById("classic", true);
    User.getById("alice", true);
  }

  @Test
  void newBuildPageShowsChangelogAsDetail() throws Exception {
    User.getById("alice", false)
        .addProperty(new UserExperimentalFlagsProperty(Map.of("new-build-page.flag", "true")));
    FreeStyleBuild b = buildWithChangelog();

    try (JenkinsRule.WebClient wc =
        j.createWebClient().withJavaScriptEnabled(false).login("alice")) {
      HtmlPage page = wc.goTo(b.getUrl());
      // older cores show the Legacy card even when nothing is in it
      assertThat(
              page
                  .<DomElement>getByXPath(
                      "//div[@class='jenkins-card__title' and normalize-space(.)='Legacy']"
                          + "/following-sibling::div[@class='jenkins-card__content']")
                  .stream()
                  .map(DomElement::asNormalizedText)
                  .map(String::strip))
          .allMatch(String::isEmpty);
      assertThat(page.getWebResponse().getContentAsString())
          .doesNotContain("Fixed the frobnicator");
      DomElement detail =
          page.querySelector("button.jenkins-details__item[data-type='dialog-opener']");
      assertThat(detail).isNotNull();
      assertThat(detail.getTextContent().strip()).isEqualTo("Changelog");
    }
  }

  @Test
  void classicBuildPageShowsChangelogAsSummary() throws Exception {
    FreeStyleBuild b = buildWithChangelog();

    try (JenkinsRule.WebClient wc =
        j.createWebClient().withJavaScriptEnabled(false).login("classic")) {
      HtmlPage page = wc.goTo(b.getUrl());
      assertThat(page.getWebResponse().getContentAsString()).contains("Fixed the frobnicator");
    }
  }

  private FreeStyleBuild buildWithChangelog() throws Exception {
    FreeStyleBuild b = j.buildAndAssertSuccess(j.createFreeStyleProject("p"));
    b.addAction(new GitChangelogSummaryDecorator("Fixed the frobnicator"));
    b.save();
    return b;
  }
}
