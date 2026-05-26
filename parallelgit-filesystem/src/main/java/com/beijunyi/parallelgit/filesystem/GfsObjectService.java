package com.beijunyi.parallelgit.filesystem;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.ClosedFileSystemException;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.utils.BlobUtils;
import com.beijunyi.parallelgit.utils.io.*;
import org.eclipse.jgit.lib.*;
import static org.eclipse.jgit.lib.Constants.*;

public class GfsObjectService implements Closeable {

    private final Repository repo;

    private final ObjectReader reader;

    private final ObjectInserter inserter;

    private volatile boolean closed = false;

    GfsObjectService(final Repository repo) {
        this.repo = repo;
        this.reader = repo.newObjectReader();
        this.inserter = repo.newObjectInserter();
    }

    @Nonnull
    public Repository getRepository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public ObjectLoader open(AnyObjectId objectId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasObject(AnyObjectId objectId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public <S extends ObjectSnapshot> S read(ObjectId id, Class<S> type) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public BlobSnapshot readBlob(ObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBlobSize(ObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public TreeSnapshot readTree(ObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public ObjectId write(ObjectSnapshot snapshot) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pullObject(ObjectId id, boolean flush, GfsObjectService sourceObjService) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pullObject(ObjectId id, GfsObjectService sourceObjService) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void pullTree(ObjectId id, GfsObjectService sourceObjService) throws IOException {
        TreeSnapshot tree = sourceObjService.readTree(id);
        for (GitFileEntry entry : tree.getData().values()) pullObject(entry.getId(), false, sourceObjService);
        write(tree);
    }

    private void pullBlob(ObjectId id, GfsObjectService sourceObjService) throws IOException {
        write(sourceObjService.readBlob(id));
    }

    private void checkClosed() {
        if (closed)
            throw new ClosedFileSystemException();
    }
}
