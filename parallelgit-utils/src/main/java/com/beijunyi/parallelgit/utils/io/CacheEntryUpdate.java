package com.beijunyi.parallelgit.utils.io;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.utils.TreeUtils;
import org.eclipse.jgit.dircache.DirCacheEditor;
import org.eclipse.jgit.dircache.DirCacheEntry;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;

public class CacheEntryUpdate extends DirCacheEditor.PathEdit {

    private ObjectId newBlob;

    private FileMode newFileMode;

    public CacheEntryUpdate(String entryPath) {
        super(TreeUtils.normalizeNodePath(entryPath));
    }

    @Nonnull
    public CacheEntryUpdate setNewBlob(@Nullable ObjectId blob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public CacheEntryUpdate setNewFileMode(@Nullable FileMode fileMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply(DirCacheEntry ent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
