package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import org.eclipse.jgit.lib.*;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.revwalk.RevWalk;
import static java.util.Collections.unmodifiableList;
import static org.eclipse.jgit.lib.Constants.R_STASH;
import static org.eclipse.jgit.lib.ObjectId.zeroId;

public final class StashUtils {

    public static void addToStash(RevCommit commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static List<RevCommit> listStashes(Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
