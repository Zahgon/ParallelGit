package com.beijunyi.parallelgit.utils.io;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchCacheEntryException;
import org.eclipse.jgit.dircache.DirCacheEntry;

public final class CacheNode {

    private final String path;

    private final DirCacheEntry entry;

    private String childrenPrefix;

    private CacheNode(String path, @Nullable DirCacheEntry entry) {
        this.path = path;
        this.entry = entry;
    }

    @Nonnull
    public static CacheNode file(String pathStr, DirCacheEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static CacheNode directory(String pathStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public DirCacheEntry getEntry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean hasChild(String childPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private String getChildrenPrefix() {
        if (childrenPrefix == null)
            childrenPrefix = path + "/";
        return childrenPrefix;
    }
}
