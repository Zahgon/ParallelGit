package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.nio.file.attribute.*;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.Basic.BASIC_KEYS;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.*;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.Git.GIT_KEYS;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.Posix.POSIX_KEYS;

public abstract class GfsFileAttributes {

    public static class Basic implements BasicFileAttributes {

        private final FileTime lastModifiedTime;

        private final FileTime lastAccessTime;

        private final FileTime creationTime;

        private final boolean isRegularFile;

        private final boolean isDirectory;

        private final boolean isSymbolicLink;

        private final boolean isOther;

        private final long size;

        private final Object fileKey;

        private Basic(Map<String, Object> attributes) {
            lastModifiedTime = (FileTime) attributes.get(LAST_MODIFIED_TIME_NAME);
            lastAccessTime = (FileTime) attributes.get(LAST_ACCESS_TIME_NAME);
            creationTime = (FileTime) attributes.get(CREATION_TIME_NAME);
            isRegularFile = (boolean) attributes.get(IS_REGULAR_FILE_NAME);
            isDirectory = (boolean) attributes.get(IS_DIRECTORY_NAME);
            isSymbolicLink = (boolean) attributes.get(IS_SYMBOLIC_LINK_NAME);
            isOther = (boolean) attributes.get(IS_OTHER_NAME);
            size = (long) attributes.get(SIZE_NAME);
            fileKey = attributes.get(FILE_KEY_NAME);
        }

        Basic(GfsFileAttributeView view) throws IOException {
            this(view.readAttributes(BASIC_KEYS));
        }

        @Nonnull
        @Override
        public FileTime lastModifiedTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public FileTime lastAccessTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public FileTime creationTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isRegularFile() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isDirectory() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSymbolicLink() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isOther() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        @Override
        public Object fileKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Posix extends Basic implements PosixFileAttributes {

        private final UserPrincipal owner;

        private final GroupPrincipal group;

        private final Set<PosixFilePermission> permissions;

        @SuppressWarnings("unchecked")
        private Posix(Map<String, Object> attributes) {
            super(attributes);
            owner = (UserPrincipal) attributes.get(GfsFileAttributeView.Posix.OWNER_NAME);
            group = (GroupPrincipal) attributes.get(GfsFileAttributeView.Posix.GROUP_NAME);
            permissions = (Set<PosixFilePermission>) attributes.get(GfsFileAttributeView.Posix.PERMISSIONS_NAME);
        }

        Posix(GfsFileAttributeView view) throws IOException {
            this(view.readAttributes(POSIX_KEYS));
        }

        @Override
        public UserPrincipal owner() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public GroupPrincipal group() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<PosixFilePermission> permissions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Git extends Posix implements GitFileAttributes {

        private final boolean isNew;

        private final boolean isModified;

        private final ObjectId objectId;

        private final FileMode fileMode;

        public Git(Map<String, Object> attributes) throws IOException {
            super(attributes);
            isNew = (boolean) attributes.get(GfsFileAttributeView.IS_NEW);
            isModified = (boolean) attributes.get(GfsFileAttributeView.IS_MODIFIED);
            objectId = (ObjectId) attributes.get(GfsFileAttributeView.OBJECT_ID);
            fileMode = (FileMode) attributes.get(GfsFileAttributeView.FILE_MODE);
        }

        public Git(GfsFileAttributeView.Git view) throws IOException {
            this(view.readAttributes(GIT_KEYS));
        }

        @Override
        public boolean isNew() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isModified() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        @Override
        public ObjectId getObjectId() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public FileMode getFileMode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
