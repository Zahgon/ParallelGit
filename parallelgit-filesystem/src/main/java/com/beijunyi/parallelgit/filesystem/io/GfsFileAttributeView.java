package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.nio.file.attribute.*;
import java.util.*;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.eclipse.jgit.lib.FileMode;
import static java.nio.file.attribute.FileTime.fromMillis;
import static java.nio.file.attribute.PosixFilePermission.*;
import static java.util.Arrays.asList;
import static java.util.Collections.*;
import static org.eclipse.jgit.lib.FileMode.*;

public abstract class GfsFileAttributeView implements FileAttributeView {

    public static final String SIZE_NAME = "size";

    public static final String CREATION_TIME_NAME = "creationTime";

    public static final String LAST_ACCESS_TIME_NAME = "lastAccessTime";

    public static final String LAST_MODIFIED_TIME_NAME = "lastModifiedTime";

    public static final String FILE_KEY_NAME = "fileKey";

    public static final String IS_DIRECTORY_NAME = "isSubtree";

    public static final String IS_REGULAR_FILE_NAME = "isRegularFile";

    public static final String IS_SYMBOLIC_LINK_NAME = "isSymbolicLink";

    public static final String IS_OTHER_NAME = "isOther";

    public static final String PERMISSIONS_NAME = "permissions";

    public static final String OWNER_NAME = "owner";

    public static final String GROUP_NAME = "group";

    public static final String IS_NEW = "isNew";

    public static final String IS_MODIFIED = "isModified";

    public static final String OBJECT_ID = "objectId";

    public static final String FILE_MODE = "fileMode";

    protected final Node node;

    protected GfsFileAttributeView(Node node) {
        this.node = node;
    }

    @Nonnull
    static <V extends FileAttributeView> V forNode(Node node, Class<V> type) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public abstract Map<String, Object> readAttributes(Collection<String> attributes) throws IOException;

    public static class Basic extends GfsFileAttributeView implements BasicFileAttributeView {

        public static final String BASIC_VIEW = "basic";

        public static final Set<String> BASIC_KEYS = keys();

        private static final FileTime EPOCH = fromMillis(0);

        protected Basic(Node node) {
            super(node);
        }

        @Nonnull
        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public BasicFileAttributes readAttributes() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setTimes(FileTime lastModifiedTime, FileTime lastAccessTime, FileTime createTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public Map<String, Object> readAttributes(Collection<String> keys) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        private static Set<String> keys() {
            Set<String> ret = new HashSet<>(asList(SIZE_NAME, CREATION_TIME_NAME, LAST_ACCESS_TIME_NAME, LAST_MODIFIED_TIME_NAME, FILE_KEY_NAME, IS_DIRECTORY_NAME, IS_REGULAR_FILE_NAME, IS_SYMBOLIC_LINK_NAME, IS_OTHER_NAME));
            return unmodifiableSet(ret);
        }
    }

    public static class Posix extends Basic implements PosixFileAttributeView {

        public static final String POSIX_VIEW = "posix";

        public static final Set<String> POSIX_KEYS = keys();

        private static final Collection<PosixFilePermission> DEFAULT_PERMISSIONS = defaultPermissions();

        protected Posix(Node node) {
            super(node);
        }

        @Nonnull
        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public PosixFileAttributes readAttributes() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Set<PosixFilePermission> getPermissions() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setPermissions(Set<PosixFilePermission> perms) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setGroup(GroupPrincipal group) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        @Override
        public UserPrincipal getOwner() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setOwner(UserPrincipal owner) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public Map<String, Object> readAttributes(Collection<String> keys) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        private static Collection<PosixFilePermission> defaultPermissions() {
            return unmodifiableCollection(asList(OWNER_READ, OWNER_WRITE));
        }

        @Nonnull
        private static Set<String> keys() {
            Set<String> ret = new HashSet<>();
            ret.addAll(Basic.BASIC_KEYS);
            ret.addAll(asList(PERMISSIONS_NAME, OWNER_NAME, GROUP_NAME));
            return unmodifiableSet(ret);
        }
    }

    public static class Git extends Posix implements GitFileAttributeView {

        public static final String GIT_VIEW = "git";

        public static final Set<String> GIT_KEYS = Git.keys();

        protected Git(Node node) {
            super(node);
        }

        @Nonnull
        @Override
        public String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setFileMode(FileMode mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public GitFileAttributes readAttributes() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public Map<String, Object> readAttributes(Collection<String> keys) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        private static Set<String> keys() {
            Set<String> ret = new HashSet<>();
            ret.addAll(Posix.POSIX_KEYS);
            ret.addAll(asList(IS_NEW, IS_MODIFIED, OBJECT_ID, FILE_MODE));
            return unmodifiableSet(ret);
        }
    }
}
