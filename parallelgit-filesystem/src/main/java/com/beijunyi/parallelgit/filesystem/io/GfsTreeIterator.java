package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.util.*;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GfsFileStore;
import com.beijunyi.parallelgit.filesystem.GitFileSystem;
import org.eclipse.jgit.dircache.DirCacheEntry;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;
import org.eclipse.jgit.lib.ObjectReader;
import org.eclipse.jgit.treewalk.AbstractTreeIterator;
import org.eclipse.jgit.treewalk.WorkingTreeIterator;
import org.eclipse.jgit.treewalk.WorkingTreeOptions;
import static java.lang.System.arraycopy;
import static java.util.Collections.*;
import static org.eclipse.jgit.lib.Constants.*;

public class GfsTreeIterator extends WorkingTreeIterator {

    private final List<GfsTreeEntry> files;

    private int index = -1;

    private ObjectId id;

    private GfsTreeIterator(List<GfsTreeEntry> files, GfsTreeIterator parent) {
        super(parent);
        this.files = files;
        next(1);
    }

    private GfsTreeIterator(List<GfsTreeEntry> files) {
        super((WorkingTreeOptions) null);
        this.files = files;
        next(1);
    }

    private GfsTreeIterator(DirectoryNode node) throws IOException {
        this(GfsTreeEntry.listChildren(node));
    }

    private GfsTreeIterator(GfsFileStore store) throws IOException {
        this(store.getRoot());
    }

    private GfsTreeIterator(GitFileSystem gfs) throws IOException {
        this(gfs.getFileStore());
    }

    @Nonnull
    public static GfsTreeIterator iterateRoot(GitFileSystem gfs) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isModified(@Nullable DirCacheEntry entry, boolean forceContentCheck, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] idBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int idOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public AbstractTreeIterator createSubtreeIterator(ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean eof() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void next(int delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void back(int delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private GfsTreeEntry currentEntry() {
        return files.get(index);
    }

    private void readEntry() {
        GfsTreeEntry entry = currentEntry();
        mode = entry.getMode().getBits();
        id = entry.getId();
        byte[] name = encode(entry.getName());
        ensurePathCapacity(pathOffset + name.length, pathOffset);
        arraycopy(name, 0, path, pathOffset, name.length);
        pathLen = pathOffset + name.length;
    }

    private static class GfsTreeEntry {

        private final String name;

        private final Node node;

        private GfsTreeEntry(String name, Node node) {
            this.name = name;
            this.node = node;
        }

        @Nonnull
        public static GfsTreeEntry forNode(String name, Node node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public ObjectId getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public FileMode getMode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public List<GfsTreeEntry> listChildren() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public static List<GfsTreeEntry> listChildren(DirectoryNode dir) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class TreeEntryComparator implements Comparator<GfsTreeEntry> {

        private static TreeEntryComparator ASCENDING = new TreeEntryComparator();

        @Override
        public int compare(GfsTreeEntry o1, GfsTreeEntry o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
