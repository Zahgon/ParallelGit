package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.NoSuchFileException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.io.BlobSnapshot;
import org.eclipse.jgit.lib.*;
import org.eclipse.jgit.treewalk.TreeWalk;
import static org.eclipse.jgit.lib.FileMode.*;

public final class TreeUtils {

    @Nonnull
    public static String normalizeNodePath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static TreeWalk newTreeWalk(AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static TreeWalk newTreeWalk(AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static TreeWalk forPath(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static TreeWalk forPath(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean exists(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean exists(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ObjectId getObjectId(TreeWalk tw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ObjectId getObjectId(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ObjectId getObjectId(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static FileMode getFileMode(TreeWalk tw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static FileMode getFileMode(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static FileMode getFileMode(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openFile(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static InputStream openFile(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readFile(String path, ObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static BlobSnapshot readFile(String path, ObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(TreeWalk tw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDirectory(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(TreeWalk tw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(TreeWalk tw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String path, AnyObjectId tree, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String path, AnyObjectId tree, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static ObjectId insertTree(TreeFormatter tf, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
