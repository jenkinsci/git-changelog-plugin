package org.jenkinsci.plugins.gitchangelog.perform;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import hudson.model.Run;
import java.util.List;
import jenkins.model.details.Detail;
import jenkins.model.details.DetailFactory;
import org.kohsuke.accmod.Restricted;
import org.kohsuke.accmod.restrictions.NoExternalUse;

/**
 * The changelog of a build in the details of the new build page, opening it in a dialog. The classic
 * build page shows it in the {@code summary.jelly} of {@link GitChangelogSummaryDecorator}.
 */
@Restricted(NoExternalUse.class)
public class GitChangelogDetail extends Detail {

  private final GitChangelogSummaryDecorator action;

  GitChangelogDetail(Run<?, ?> run, GitChangelogSummaryDecorator action) {
    super(run);
    this.action = action;
  }

  @Override
  public String getIconClassName() {
    return "symbol-document-text";
  }

  @Override
  public String getDisplayName() {
    return Messages.GitChangelogDetail_DisplayName();
  }

  public String getText() {
    return action.getText();
  }

  @Extension
  public static final class Factory extends DetailFactory<Run> {
    @Override
    public Class<Run> type() {
      return Run.class;
    }

    @NonNull
    @Override
    public List<? extends Detail> createFor(@NonNull Run target) {
      Run<?, ?> run = target;
      return run.getActions(GitChangelogSummaryDecorator.class).stream()
          .filter(action -> !action.getText().isEmpty())
          .map(action -> new GitChangelogDetail(run, action))
          .toList();
    }
  }
}
