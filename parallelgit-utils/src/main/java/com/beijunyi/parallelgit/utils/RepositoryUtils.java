package com.beijunyi.parallelgit.utils;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.utils.exceptions.RefUpdateValidator;
import org.eclipse.jgit.internal.storage.dfs.DfsGarbageCollector;
import org.eclipse.jgit.internal.storage.dfs.DfsRepository;
import org.eclipse.jgit.internal.storage.file.FileRepository;
import org.eclipse.jgit.internal.storage.file.GC;
import org.eclipse.jgit.lib.*;
import static com.beijunyi.parallelgit.utils.RefUtils.fullBranchName;
import static org.eclipse.jgit.lib.ConfigConstants.*;
import static org.eclipse.jgit.lib.Constants.*;

public final class RepositoryUtils {

    @Nonnull
    public static Repository createRepository(File dir, boolean bare) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Repository createRepository(File dir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Repository openRepository(File dir, boolean bare) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Repository openRepository(File dir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDefaultCommitter(String name, String email, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRefLogEnabled(Repository repo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setRefLogEnabled(boolean enabled, Repository repo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static RefUpdate prepareUpdateHead(Repository repo, String name, boolean detach) throws IOException {
        RefUpdate ret = repo.updateRef(Constants.HEAD, detach);
        ret.setForceUpdate(true);
        ret.setRefLogMessage("checkout: moving from HEAD to " + Repository.shortenRefName(name), false);
        return ret;
    }

    public static void attachRepositoryHead(Repository repo, String refName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void attachRepositoryHead(Repository repo, Ref ref) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void detachRepositoryHead(Repository repo, AnyObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setRepositoryHead(Repository repo, String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void garbageCollect(FileRepository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void garbageCollect(DfsRepository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void garbageCollect(Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
