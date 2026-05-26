package com.beijunyi.parallelgit.filesystem;

import java.io.IOException;
import java.nio.file.FileStore;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileStoreAttributeView;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView;
import com.beijunyi.parallelgit.filesystem.io.RootNode;
import org.eclipse.jgit.revwalk.RevCommit;
import static com.beijunyi.parallelgit.filesystem.GitFileSystemProvider.GFS;
import static com.beijunyi.parallelgit.filesystem.io.RootNode.*;

public class GfsFileStore extends FileStore {

    private final RootNode root;

    public GfsFileStore(@Nullable RevCommit commit, GfsObjectService objService) throws IOException {
        root = commit != null ? fromCommit(commit, objService) : newRoot(objService);
    }

    @Nonnull
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public String type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTotalSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getUsableSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getUnallocatedSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsFileAttributeView(Class<? extends FileAttributeView> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsFileAttributeView(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public <V extends FileStoreAttributeView> V getFileStoreAttributeView(Class<V> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(String attribute) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public RootNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
