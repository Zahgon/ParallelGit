package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import javax.annotation.Nullable;

public abstract class GfsChange {

    public void applyTo(DirectoryNode dir, String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected abstract Node convertNode(@Nullable Node node, DirectoryNode parent);
}
