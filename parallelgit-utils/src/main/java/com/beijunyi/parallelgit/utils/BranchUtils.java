package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.exceptions.BranchAlreadyExistsException;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchBranchException;
import com.beijunyi.parallelgit.utils.exceptions.RefUpdateValidator;
import org.eclipse.jgit.lib.*;
import org.eclipse.jgit.revwalk.*;
import static com.beijunyi.parallelgit.utils.CommitUtils.getCommit;
import static com.beijunyi.parallelgit.utils.RefUtils.fullBranchName;
import static org.eclipse.jgit.lib.Constants.*;
import static org.eclipse.jgit.lib.ObjectId.zeroId;

public final class BranchUtils {

    @Nonnull
    public static List<RevCommit> getHistory(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Map<String, Ref> getBranches(Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean branchExists(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static RevCommit getHeadCommit(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createBranch(String name, RevTag startPoint, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createBranch(String name, RevCommit startPoint, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createBranch(String name, AnyObjectId startPoint, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createBranch(String name, Ref startPoint, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void createBranch(String name, String startPoint, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void resetBranchHead(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void newCommit(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void amendCommit(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void mergeCommit(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void initBranch(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void cherryPick(String name, AnyObjectId commitId, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void merge(String name, AnyObjectId commitId, Ref sourceRef, String details, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteBranch(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static List<ReflogEntry> getLogs(String name, int max, Repository repository) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static List<ReflogEntry> getLogs(String name, Repository repository) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ReflogEntry getLastLog(String name, Repository repository) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void setBranchHead(String name, AnyObjectId commitId, Repository repo, @Nullable String refLogMessage, boolean forceUpdate) throws IOException {
        String refName = fullBranchName(name);
        AnyObjectId currentHead = repo.resolve(refName);
        if (currentHead == null)
            currentHead = zeroId();
        RefUpdate update = repo.updateRef(refName);
        update.setRefLogMessage(refLogMessage, false);
        update.setForceUpdate(forceUpdate);
        update.setNewObjectId(commitId);
        update.setExpectedOldObjectId(currentHead);
        RefUpdateValidator.validate(update.update());
    }

    private static void createBranch(String name, AnyObjectId startPoint, Repository repo, String startPointName) throws IOException {
        String branchRef = fullBranchName(name);
        if (branchExists(branchRef, repo))
            throw new BranchAlreadyExistsException(branchRef);
        setBranchHead(name, startPoint, repo, makeRefLogMessage("branch", "Created from " + startPointName), false);
    }

    private static boolean prepareDeleteBranch(String refName, Repository repo) throws IOException {
        boolean branchExists = branchExists(refName, repo);
        if (refName.equals(repo.getFullBranch())) {
            if (branchExists)
                RepositoryUtils.detachRepositoryHead(repo, repo.resolve(refName));
            else
                return false;
        } else if (!branchExists)
            throw new NoSuchBranchException(refName);
        return true;
    }

    @Nonnull
    private static String makeRefLogMessage(String action, String details) {
        return action + ": " + details;
    }

    @Nonnull
    private static String makeRefLogMessage(String action, AnyObjectId commit, Repository repo) throws IOException {
        return makeRefLogMessage(action, getCommit(commit, repo).getShortMessage());
    }
}
