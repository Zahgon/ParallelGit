package com.beijunyi.parallelgit.utils.io;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.Nonnull;
import org.eclipse.jgit.dircache.DirCacheEntry;

public class CacheIterator implements Iterator<CacheNode> {

    private final DirCacheEntry[] entries;

    private final int directParentLength;

    private CacheIterator(DirCacheEntry[] entries, int directParentLength) {
        this.entries = entries;
        this.directParentLength = directParentLength;
    }

    public CacheIterator(DirCacheEntry[] entries, String directory) {
        // ("/" + path + "/").length()
        this(entries, directory.length() + 2);
    }

    public CacheIterator(DirCacheEntry[] entries) {
        this(entries, -1);
    }

    private int index = 0;

    private CacheNode prev;

    private CacheNode next;

    public boolean findNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public CacheNode next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
