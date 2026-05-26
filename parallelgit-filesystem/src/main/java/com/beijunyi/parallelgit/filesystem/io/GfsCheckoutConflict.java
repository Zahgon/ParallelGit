package com.beijunyi.parallelgit.filesystem.io;

import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.utils.io.GitFileEntry;

public class GfsCheckoutConflict {

    private final String path;

    private final GitFileEntry head;

    private final GitFileEntry target;

    private final GitFileEntry worktree;

    private GfsCheckoutConflict(String path, GitFileEntry head, GitFileEntry target, GitFileEntry worktree) {
        this.path = path;
        this.head = head;
        this.target = target;
        this.worktree = worktree;
    }

    @Nonnull
    public static GfsCheckoutConflict threeWayConflict(String path, GitFileEntry head, GitFileEntry target, GitFileEntry worktree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileEntry getHead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileEntry getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileEntry getWorktree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
