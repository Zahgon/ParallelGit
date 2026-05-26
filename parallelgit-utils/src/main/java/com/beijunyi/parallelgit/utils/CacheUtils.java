package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.util.Iterator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchCacheDirectoryException;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchCacheEntryException;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchCommitException;
import com.beijunyi.parallelgit.utils.io.CacheEntryUpdate;
import com.beijunyi.parallelgit.utils.io.CacheIterator;
import com.beijunyi.parallelgit.utils.io.CacheNode;
import org.eclipse.jgit.dircache.*;
import org.eclipse.jgit.lib.*;
import static com.beijunyi.parallelgit.utils.TreeUtils.normalizeNodePath;
import static org.eclipse.jgit.dircache.DirCacheEntry.STAGE_0;
import static org.eclipse.jgit.lib.Constants.encode;
import static org.eclipse.jgit.lib.FileMode.*;

public final class CacheUtils {

    @Nonnull
    public static DirCacheEntry newDirCacheEntry(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCacheEditor.DeletePath deleteEntry(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCacheEditor.DeleteTree deleteChildren(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void loadTree(AnyObjectId treeId, DirCache cache, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void loadRevision(AnyObjectId revision, DirCache cache, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forTree(AnyObjectId treeId, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forTree(AnyObjectId treeId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forRevision(AnyObjectId revision, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forRevision(AnyObjectId revision, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forRevision(Ref revision, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCache forRevision(String revision, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirCacheBuilder keepEverything(DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addTree(String path, AnyObjectId treeId, DirCacheBuilder builder, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addTree(String path, AnyObjectId treeId, DirCache cache, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addFile(String path, FileMode mode, AnyObjectId blobId, DirCacheBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addFile(String path, FileMode mode, AnyObjectId blobId, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addFile(String path, AnyObjectId blobId, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteFile(String path, DirCacheEditor editor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteFile(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectory(String path, DirCacheEditor editor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectory(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static DirCacheEntry getEntry(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateFile(CacheEntryUpdate update, DirCacheEditor editor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateFile(CacheEntryUpdate update, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateFileBlob(String path, ObjectId blob, FileMode mode, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateFileBlob(String path, ObjectId blob, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateFileMode(String path, FileMode mode, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int findEntry(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean entryExists(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static ObjectId getBlob(String path, DirCache cache) throws NoSuchCacheEntryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static FileMode getFileMode(String path, DirCache cache) throws NoSuchCacheEntryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFile(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSymbolicLink(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRegularFile(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isExecutableFile(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRegularOrExecutableFile(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNonEmptyDirectory(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Iterator<CacheNode> iterateDirectory(String path, boolean recursive, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Iterator<CacheNode> iterateDirectory(String path, DirCache cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static ObjectId writeTree(DirCache cache, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static DirCacheEntry ensureEntry(String path, DirCache cache) {
        DirCacheEntry entry = getEntry(path, cache);
        if (entry == null)
            throw new NoSuchCacheEntryException("/" + normalizeNodePath(path));
        return entry;
    }
}
