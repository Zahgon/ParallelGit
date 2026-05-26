package com.beijunyi.parallelgit.filesystem.utils;

import java.net.URI;
import java.nio.file.ProviderMismatchException;
import java.util.*;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GitFileSystemProvider;

public final class GfsUriUtils {

    public final static String SID_KEY = "sid";

    static void checkScheme(URI uri) throws ProviderMismatchException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static String getRepository(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static String getFile(URI uri) throws ProviderMismatchException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Map<String, String> parseQuery(@Nullable String query, @Nullable Set<String> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static String getSession(URI uri) throws ProviderMismatchException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
