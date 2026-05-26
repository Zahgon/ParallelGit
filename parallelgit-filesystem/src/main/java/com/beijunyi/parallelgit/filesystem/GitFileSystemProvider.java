package com.beijunyi.parallelgit.filesystem;

import java.io.IOException;
import java.net.URI;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.nio.file.spi.FileSystemProvider;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.io.*;
import com.beijunyi.parallelgit.filesystem.utils.GfsConfiguration;
import com.beijunyi.parallelgit.filesystem.utils.GfsUriUtils;
import static java.nio.file.StandardOpenOption.*;
import static java.util.Arrays.asList;
import static java.util.Collections.unmodifiableList;
import static java.util.UUID.randomUUID;

public class GitFileSystemProvider extends FileSystemProvider {

    public static final String GFS = "gfs";

    public static final String BRANCH = "branch";

    public static final String COMMIT = "commit";

    public static final Collection<OpenOption> SUPPORTED_OPEN_OPTIONS = supportedOpenOption();

    private static final GitFileSystemProvider INSTANCE = getInstalledProvider();

    private static final Map<String, GitFileSystem> FILE_SYSTEMS = new ConcurrentHashMap<>();

    @Nonnull
    public static GitFileSystemProvider getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public String getScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitFileSystem newFileSystem(Path path, Map<String, ?> properties) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitFileSystem newFileSystem(URI uri, Map<String, ?> properties) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileSystem newFileSystem(GfsConfiguration cfg) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unregister(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitFileSystem getFileSystem(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitFileSystem getFileSystem(String sid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath getPath(URI uri) throws FileSystemNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> options, FileAttribute<?>... attrs) throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GfsDirectoryStream newDirectoryStream(Path path, @Nullable DirectoryStream.Filter<? super Path> filter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDirectory(Path dir, FileAttribute<?>... attrs) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void delete(Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void copy(Path source, Path target, CopyOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void move(Path source, Path target, CopyOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSameFile(Path path, Path path2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHidden(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GfsFileStore getFileStore(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void checkAccess(Path path, AccessMode... modes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public <V extends FileAttributeView> V getFileAttributeView(Path path, Class<V> type, LinkOption... options) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> type, LinkOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Map<String, Object> readAttributes(Path path, String attributes, LinkOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAttribute(@Nullable Path path, @Nullable String attribute, @Nullable Object value, @Nullable LinkOption... options) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static GitFileSystemProvider getInstalledProvider() {
        GitFileSystemProvider ret = null;
        for (FileSystemProvider provider : FileSystemProvider.installedProviders()) {
            if (provider instanceof GitFileSystemProvider) {
                ret = (GitFileSystemProvider) provider;
                break;
            }
        }
        if (ret == null)
            ret = new GitFileSystemProvider();
        return ret;
    }

    @Nonnull
    private static Collection<OpenOption> supportedOpenOption() {
        List<OpenOption> options = Arrays.<OpenOption>asList(READ, SPARSE, CREATE, CREATE_NEW, WRITE, APPEND, TRUNCATE_EXISTING);
        return unmodifiableList(options);
    }
}
