package com.beijunyi.parallelgit.utils;

import java.io.IOException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.exceptions.NoSuchTagException;
import com.beijunyi.parallelgit.utils.exceptions.RefUpdateValidator;
import com.beijunyi.parallelgit.utils.exceptions.TagAlreadyExistsException;
import org.eclipse.jgit.lib.*;
import org.eclipse.jgit.revwalk.RevTag;
import org.eclipse.jgit.revwalk.RevWalk;
import static org.eclipse.jgit.lib.Constants.OBJ_COMMIT;

public final class TagUtils {

    public static boolean tagExists(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static ObjectId getTaggedCommit(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref tagCommit(String name, AnyObjectId commit, @Nullable String message, @Nullable PersonIdent tagger, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref tagCommit(String name, AnyObjectId commit, @Nullable String message, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref tagCommit(String name, AnyObjectId commit, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref tagCommit(String name, String revision, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static Ref tagHeadCommit(String name, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static RevTag getTag(AnyObjectId tagObjectId, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static RevTag getTag(Ref tagRef, ObjectReader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static RevTag getTag(Ref tagRef, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static RevTag getTag(String tagName, Repository repo) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static Ref linkTag(String name, AnyObjectId tag, Repository repo) throws IOException {
        String refName = RefUtils.fullTagRef(name);
        if (tagExists(name, repo))
            throw new TagAlreadyExistsException(refName);
        RefUpdate update = repo.updateRef(refName);
        update.setNewObjectId(tag);
        update.setRefLogMessage("tagged " + name, false);
        RefUpdateValidator.validate(update.update());
        return repo.exactRef(refName);
    }
}
