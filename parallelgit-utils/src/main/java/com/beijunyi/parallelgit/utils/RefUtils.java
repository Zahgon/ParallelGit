package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchBranchException;
import org.eclipse.jgit.lib.*;
import static org.eclipse.jgit.lib.Constants.*;

public final class RefUtils {

    private static boolean matchesPrefix(String name, String prefix) {
        return name.startsWith(prefix);
    }

    public static boolean matchesRefPrefix(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean matchesBranchRefPrefix(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean matchesTagRefPrefix(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isBranchRef(Ref name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTagRef(Ref name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static String appendPrefix(String name, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static String fullBranchName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static String fullTagRef(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref getBranchRef(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Ref getTagRef(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static List<ReflogEntry> getRefLogs(String ref, int max, Repository repository) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
