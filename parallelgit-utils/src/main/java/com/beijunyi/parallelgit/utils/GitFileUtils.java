package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.NoSuchFileException;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.utils.io.BlobSnapshot;
import org.eclipse.jgit.lib.*;
import org.eclipse.jgit.revwalk.RevTree;

public final class GitFileUtils {

    public static boolean exists(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean exists(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean exists(String file, String commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(String file, String commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String file, String commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String file, String commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openFile(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openFile(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openFile(String file, String commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readFile(String file, AnyObjectId commit, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readFile(String file, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readFile(String file, String revision, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static RevTree getRootTree(AnyObjectId commit, ObjectReader reader) throws IOException {
        return CommitUtils.getCommit(commit, reader).getTree();
    }
}
