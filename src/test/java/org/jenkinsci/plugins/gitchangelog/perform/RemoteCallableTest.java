package org.jenkinsci.plugins.gitchangelog.perform;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import org.eclipse.jgit.api.Git;
import org.jenkinsci.plugins.gitchangelog.config.GitChangelogConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import se.bjurr.gitchangelog.internal.integrations.rest.RestClient;

class RemoteCallableTest {

  @TempDir File repository;

  @Test
  void stringRenderingIncludesIssueTitleFromIntegration() throws Exception {
    try (Git git = Git.init().setDirectory(repository).call()) {
      final File file = new File(repository, "file.txt");
      Files.write(file.toPath(), "content".getBytes(UTF_8));
      git.add().addFilepattern("file.txt").call();
      git.commit()
          .setMessage("OPS-146 fix the thing")
          .setAuthor("Author", "author@example.com")
          .setCommitter("Author", "author@example.com")
          .call();
    }

    RestClient.mock(
        new RestClient() {
          @Override
          protected HttpURLConnection openConnection(final URL url) throws Exception {
            return new HttpURLConnection(url) {
              @Override
              public void disconnect() {}

              @Override
              public boolean usingProxy() {
                return false;
              }

              @Override
              public void connect() {}

              @Override
              public void setRequestProperty(final String key, final String value) {}
            };
          }

          @Override
          protected String getResponse(final HttpURLConnection connection) {
            return "{\"fields\":{\"summary\":\"Task title\",\"description\":\"description\","
                + "\"issuetype\":{\"name\":\"Bug\"},\"labels\":[],\"issuelinks\":[]}}";
          }
        });

    try {
      final GitChangelogConfig config = new GitChangelogConfig();
      config.setUseJira(true);
      config.setJiraServer("http://jira.example.com");
      config.setJiraIssuePattern("OPS-([0-9]+)\\b");
      config.setShowSummary(true);
      config.setShowSummaryUseTemplateContent(true);
      config.setShowSummaryTemplateContent("{{#issues}}{{issue}} {{title}}{{/issues}}");

      final RemoteResult result = new RemoteCallable(repository.getAbsolutePath(), config).call();

      assertThat(result.getSummary()).contains("OPS-146 Task title");
    } finally {
      RestClient.mock(null);
    }
  }
}
