package com.beijunyi.parallelgit.filesystem;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.ClosedFileSystemException;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.exceptions.NoBranchException;
import com.beijunyi.parallelgit.filesystem.exceptions.NoHeadCommitException;
import com.beijunyi.parallelgit.filesystem.merge.MergeNote;
import com.beijunyi.parallelgit.utils.RefUtils;
import org.eclipse.jgit.revwalk.RevCommit;
import static org.eclipse.jgit.lib.Constants.R_HEADS;

public class GfsStatusProvider implements AutoCloseable {

    private final ReentrantLock lock = new ReentrantLock();

    private final GfsFileStore fileStore;

    private String branch;

    private RevCommit commit;

    private MergeNote mergeNote;

    private volatile boolean closed = false;

    public GfsStatusProvider(GfsFileStore fileStore, @Nullable String branch, @Nullable RevCommit commit) {
        this.fileStore = fileStore;
        this.commit = commit;
        this.branch = branch;
    }

    public boolean isDirty() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Update prepareUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public String branch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAttached() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public RevCommit commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public MergeNote mergeNote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkClosed() {
        if (closed)
            throw new ClosedFileSystemException();
    }

    public class Update implements Closeable {

        private Update() {
            lock.lock();
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Update branch(String newBranch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Update detach() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Update commit(RevCommit newCommit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Update mergeNote(MergeNote newMergeNote) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        public Update clearMergeNote() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
