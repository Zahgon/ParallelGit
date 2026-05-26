package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GfsObjectService;
import com.beijunyi.parallelgit.utils.io.GitFileEntry;
import com.beijunyi.parallelgit.utils.io.ObjectSnapshot;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;
import static com.beijunyi.parallelgit.filesystem.io.DirectoryNode.fromTree;
import static com.beijunyi.parallelgit.filesystem.io.FileNode.fromBlob;
import static com.beijunyi.parallelgit.utils.io.GitFileEntry.missingEntry;
import static org.eclipse.jgit.lib.FileMode.*;
import static org.eclipse.jgit.lib.ObjectId.zeroId;

public abstract class Node<Snapshot extends ObjectSnapshot, Data> {

    protected final GfsObjectService objService;

    protected volatile GitFileEntry origin = missingEntry();

    protected volatile DirectoryNode parent;

    protected volatile Snapshot snapshot;

    protected volatile ObjectId id;

    protected volatile FileMode mode;

    protected volatile Data data;

    protected Node(FileMode mode, GfsObjectService objService) {
        this.objService = objService;
        this.mode = mode;
        initialize();
    }

    protected Node(ObjectId id, FileMode mode, GfsObjectService objService) {
        this.objService = objService;
        this.id = id;
        this.mode = mode;
    }

    protected Node(FileMode mode, DirectoryNode parent) {
        this(mode, parent.getObjectService());
        this.parent = parent;
    }

    protected Node(ObjectId id, FileMode mode, DirectoryNode parent) {
        this(id, mode, parent.getObjectService());
        this.parent = parent;
    }

    protected Node(Data data, FileMode mode, DirectoryNode parent) {
        this(mode, parent);
        this.data = data;
    }

    @Nonnull
    public static Node fromEntry(GitFileEntry entry, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected GfsObjectService getObjectService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExecutableFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRegularFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSymbolicLink() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public ObjectId getObjectId(boolean persist) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileEntry getOrigin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateOrigin(GitFileEntry entry) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public FileMode getMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMode(FileMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNew() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isModified() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected Data getData() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isTrivial() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected Snapshot loadSnapshot(ObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    protected Snapshot takeSnapshot(boolean persist) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void reset(GitFileEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void invalidateParentCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void exile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Class<? extends Snapshot> getSnapshotType();

    public abstract long getSize() throws IOException;

    protected abstract void checkFileMode(FileMode proposed);

    @Nonnull
    protected abstract Data getDefaultData();

    @Nonnull
    protected abstract Data loadData(Snapshot snapshot) throws IOException;

    protected abstract boolean isTrivial(Data data) throws IOException;

    @Nonnull
    protected abstract Snapshot captureData(Data data, boolean persist) throws IOException;

    @Nonnull
    protected abstract Node clone(DirectoryNode parent) throws IOException;

    protected static boolean isTrivial(ObjectId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
