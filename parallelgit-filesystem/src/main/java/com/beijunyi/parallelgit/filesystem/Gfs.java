package com.beijunyi.parallelgit.filesystem;

import java.io.File;
import java.io.IOException;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.commands.*;
import com.beijunyi.parallelgit.filesystem.utils.GfsConfiguration;
import org.eclipse.jgit.lib.AnyObjectId;
import org.eclipse.jgit.lib.Repository;
import static com.beijunyi.parallelgit.filesystem.utils.GfsConfiguration.*;

public final class Gfs {

    @Nonnull
    public static GitFileSystem newFileSystem(GfsConfiguration cfg) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(File repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(String repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(String branch, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(String branch, File repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(String branch, String repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GitFileSystem newFileSystem(AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsCheckout checkout(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsCommit commit(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsMerge merge(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsReset reset(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsCreateStash createStash(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsApplyStash applyStash(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
