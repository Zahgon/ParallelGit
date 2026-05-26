package com.beijunyi.parallelgit.filesystem.merge;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.eclipse.jgit.revwalk.RevCommit;

public class MergeNote {

    private final RevCommit source;

    private final String message;

    private MergeNote(@Nullable RevCommit source, String message) {
        this.source = source;
        this.message = message;
    }

    @Nonnull
    public static MergeNote mergeSquash(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static MergeNote mergeNoCommit(RevCommit source, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static MergeNote mergeSquashConflicting(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static MergeNote mergeConflicting(RevCommit source, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public RevCommit getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
