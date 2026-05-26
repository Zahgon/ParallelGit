package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.nio.file.ClosedDirectoryStreamException;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GitPath;

public class GfsDirectoryStream implements DirectoryStream<Path> {

    private final GitPath parent;

    private final List<String> children;

    private final Filter<? super Path> filter;

    private volatile boolean closed = false;

    public GfsDirectoryStream(DirectoryNode dir, GitPath parent, @Nullable Filter<? super Path> filter) throws IOException {
        this.parent = parent;
        this.filter = filter;
        children = dir.listChildren();
    }

    @Nonnull
    @Override
    public Iterator<Path> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkNotClosed() throws ClosedDirectoryStreamException {
        if (closed)
            throw new ClosedDirectoryStreamException();
    }
}
