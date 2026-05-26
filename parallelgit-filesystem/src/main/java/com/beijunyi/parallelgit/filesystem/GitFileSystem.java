package com.beijunyi.parallelgit.filesystem;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.io.RootNode;
import com.beijunyi.parallelgit.filesystem.utils.GfsConfiguration;
import com.beijunyi.parallelgit.utils.RefUtils;
import org.eclipse.jgit.lib.ObjectId;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.Basic.BASIC_VIEW;
import static com.beijunyi.parallelgit.filesystem.io.GfsFileAttributeView.Posix.POSIX_VIEW;
import static java.util.Arrays.asList;
import static java.util.Collections.unmodifiableSet;
import static org.eclipse.jgit.lib.Constants.MASTER;

public class GitFileSystem extends FileSystem {

    public static final Set<String> SUPPORTED_VIEWS = unmodifiableSet(new HashSet<>(asList(BASIC_VIEW, POSIX_VIEW)));

    private final String sid;

    private final GfsObjectService objService;

    private final GfsFileStore fileStore;

    private final GfsStatusProvider statusProvider;

    private boolean closed = false;

    public GitFileSystem(GfsConfiguration cfg, String sid) throws IOException {
        this.sid = sid;
        objService = new GfsObjectService(cfg.repository());
        RevCommit commit = cfg.commit();
        String branch = cfg.branch();
        if (branch == null && commit == null)
            branch = RefUtils.fullBranchName(MASTER);
        fileStore = new GfsFileStore(commit, objService);
        statusProvider = new GfsStatusProvider(fileStore, branch, commit);
    }

    @Nonnull
    @Override
    public GitFileSystemProvider provider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public String getSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Iterable<Path> getRootDirectories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Iterable<FileStore> getFileStores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Set<String> supportedFileAttributeViews() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath getPath(String first, String... more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public PathMatcher getPathMatcher(String syntaxAndInput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public UserPrincipalLookupService getUserPrincipalLookupService() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public WatchService newWatchService() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Repository getRepository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String getSessionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GitPath getRootPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsObjectService getObjectService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsFileStore getFileStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsStatusProvider getStatusProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public ObjectId flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateOrigin(ObjectId rootTree) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(@Nullable Object that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
