package com.beijunyi.parallelgit.filesystem.utils;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Path;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.exceptions.HeadAlreadyDefinedException;
import com.beijunyi.parallelgit.utils.RefUtils;
import org.eclipse.jgit.internal.storage.dfs.DfsRepositoryDescription;
import org.eclipse.jgit.internal.storage.dfs.InMemoryRepository;
import org.eclipse.jgit.lib.AnyObjectId;
import org.eclipse.jgit.lib.Ref;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import static com.beijunyi.parallelgit.filesystem.GitFileSystemProvider.*;
import static com.beijunyi.parallelgit.utils.BranchUtils.branchExists;
import static com.beijunyi.parallelgit.utils.CommitUtils.*;
import static com.beijunyi.parallelgit.utils.RepositoryUtils.*;

public class GfsConfiguration {

    private final Repository repo;

    private String branch;

    private RevCommit commit;

    public GfsConfiguration(Repository repo) {
        this.repo = repo;
    }

    @Nonnull
    public static GfsConfiguration repo(Repository repo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration inMemoryRepo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration fileRepo(File repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration fileRepo(String repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration fileRepo(Path repoDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration fromPath(Path repoDir, Map<String, ?> props) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsConfiguration fromUri(URI uri, Map<String, ?> props) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Repository repository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsConfiguration branch(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsConfiguration branch(Ref ref) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String branch() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsConfiguration commit(RevCommit commit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsConfiguration commit(AnyObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsConfiguration commit(String id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public RevCommit commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private GfsConfiguration readProperties(Map<String, ?> props) throws IOException {
        String branch = (String) props.get(BRANCH);
        if (branch != null)
            branch(branch);
        else {
            String commit = (String) props.get(COMMIT);
            if (commit != null)
                commit(commit);
        }
        return this;
    }
}
