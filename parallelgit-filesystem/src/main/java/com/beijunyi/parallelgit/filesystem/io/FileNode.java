package com.beijunyi.parallelgit.filesystem.io;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.exceptions.IncompatibleFileModeException;
import com.beijunyi.parallelgit.utils.io.BlobSnapshot;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;
import static org.eclipse.jgit.lib.FileMode.*;

public class FileNode extends Node<BlobSnapshot, byte[]> {

    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    private long size = -1;

    private FileNode(ObjectId id, FileMode mode, DirectoryNode parent) {
        super(id, mode, parent);
    }

    private FileNode(FileMode mode, DirectoryNode parent) {
        super(mode, parent);
    }

    private FileNode(byte[] bytes, FileMode mode, DirectoryNode parent) {
        super(bytes, mode, parent);
    }

    @Nonnull
    protected static FileNode fromBlob(ObjectId id, FileMode mode, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static FileNode fromBytes(byte[] bytes, FileMode mode, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static FileNode newFile(FileMode mode, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static FileNode newFile(boolean executable, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Class<? extends BlobSnapshot> getSnapshotType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSize() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected byte[] getDefaultData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public InputStream getInputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected byte[] loadData(BlobSnapshot snapshot) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean isTrivial(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected BlobSnapshot captureData(byte[] data, boolean persist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Node clone(DirectoryNode parent) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBytes(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkFileMode(FileMode proposed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
