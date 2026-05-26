package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.*;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.util.Collection;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GitPath;
import com.beijunyi.parallelgit.filesystem.utils.FileAttributeReader;
import static com.beijunyi.parallelgit.filesystem.io.FileNode.newFile;
import static java.nio.file.AccessMode.EXECUTE;
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
import static java.nio.file.StandardOpenOption.*;

public final class GfsIO {

    @Nonnull
    private static GitPath getParent(GitPath child) {
        if (child.isRoot())
            throw new IllegalArgumentException(child.toString());
        GitPath parent = child.getParent();
        if (parent == null)
            throw new IllegalStateException(child.toString());
        return parent;
    }

    @Nullable
    private static Node findNode(GitPath path) throws IOException {
        if (!path.isAbsolute())
            throw new IllegalArgumentException(path.toString());
        Node current = path.getFileStore().getRoot();
        for (int i = 0; i < path.getNameCount(); i++) {
            GitPath name = path.getName(i);
            if (current instanceof DirectoryNode)
                current = ((DirectoryNode) current).getChild(name.toString());
            else
                return null;
        }
        return current;
    }

    @Nonnull
    private static Node getNode(GitPath path) throws IOException {
        Node node = findNode(path);
        if (node == null)
            throw new NoSuchFileException(path.toString());
        return node;
    }

    @Nonnull
    private static FileNode asFile(@Nullable Node node, GitPath path) throws NoSuchFileException, AccessDeniedException {
        if (node == null)
            throw new NoSuchFileException(path.toString());
        if (node instanceof FileNode)
            return (FileNode) node;
        throw new AccessDeniedException(path.toString());
    }

    @Nonnull
    static FileNode findFile(GitPath file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static DirectoryNode asDirectory(@Nullable Node node, GitPath path) throws NotDirectoryException {
        if (node instanceof DirectoryNode)
            return (DirectoryNode) node;
        throw new NotDirectoryException(path.toString());
    }

    @Nonnull
    private static DirectoryNode findDirectory(GitPath dir) throws IOException {
        return asDirectory(findNode(dir), dir);
    }

    @Nonnull
    private static String getFileName(GitPath path) throws IOException {
        GitPath name = path.getFileName();
        assert name != null;
        return name.toString();
    }

    @Nonnull
    public static SeekableByteChannel newByteChannel(GitPath file, Set<? extends OpenOption> options, Collection<? extends FileAttribute> attrs) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsDirectoryStream newDirectoryStream(GitPath dir, @Nullable DirectoryStream.Filter<? super Path> filter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createDirectory(GitPath dir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean copy(GitPath source, GitPath target, Set<CopyOption> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean move(GitPath source, GitPath target, Set<CopyOption> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void delete(GitPath file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkAccess(GitPath path, Set<AccessMode> modes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <V extends FileAttributeView> V getFileAttributeView(GitPath path, Class<V> type) throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
