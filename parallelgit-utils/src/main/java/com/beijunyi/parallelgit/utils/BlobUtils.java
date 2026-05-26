package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.utils.io.BlobSnapshot;
import org.eclipse.jgit.lib.*;
import static org.eclipse.jgit.lib.Constants.OBJ_BLOB;

public final class BlobUtils {

    @Nonnull
    public static ObjectId insertBlob(byte[] data, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getBlobSize(AnyObjectId id, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getBlobSize(AnyObjectId id, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openBlob(AnyObjectId id, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openBlob(AnyObjectId id, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readBlob(ObjectId id, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readBlob(ObjectId id, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
