package com.beijunyi.parallelgit.filesystem.commands;

import java.io.IOException;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.GfsStatusProvider;
import com.beijunyi.parallelgit.filesystem.GitFileSystem;
import com.beijunyi.parallelgit.filesystem.exceptions.NoBranchException;
import com.beijunyi.parallelgit.filesystem.exceptions.NoHeadCommitException;
import com.beijunyi.parallelgit.utils.BranchUtils;
import org.eclipse.jgit.revwalk.RevCommit;
import static com.beijunyi.parallelgit.filesystem.commands.GfsReset.Status.SUCCESS;
import static com.beijunyi.parallelgit.utils.CommitUtils.getCommit;

public class GfsReset extends GfsCommand<GfsReset.Result> {

    private boolean soft = false;

    private boolean hard = false;

    private String branch;

    private String revision;

    public GfsReset(GitFileSystem gfs) {
        super(gfs);
    }

    @Nonnull
    public GfsReset soft(boolean soft) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsReset hard(boolean hard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsReset revision(String revision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected Result doExecute(GfsStatusProvider.Update update) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void prepareBranch() {
        if (!status.isAttached())
            throw new NoBranchException();
        branch = status.branch();
    }

    private void prepareCommit() throws IOException {
        if (revision == null) {
            if (!status.isInitialized())
                throw new NoHeadCommitException();
            revision = status.commit().getName();
        }
    }

    public enum Status {

        SUCCESS
    }

    public static class Result implements GfsCommandResult {

        private final Status status;

        private Result(Status status) {
            this.status = status;
        }

        @Nonnull
        public static Result success() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSuccessful() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
