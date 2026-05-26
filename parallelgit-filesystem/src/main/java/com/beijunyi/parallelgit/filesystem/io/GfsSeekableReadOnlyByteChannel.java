package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.OpenOption;
import java.util.Collection;
import static java.nio.file.StandardOpenOption.*;

/**
 * For read-only access to a git object, we don't need (or want) to read the entire thing into
 * memory.
 */
public class GfsSeekableReadOnlyByteChannel implements SeekableByteChannel {

    private final FileNode file;

    private InputStream stream = null;

    private long position = 0;

    boolean isOpen = true;

    // see skip() for details
    private long manualSkip;

    GfsSeekableReadOnlyByteChannel(FileNode file, Collection<? extends OpenOption> options) throws IOException {
        this.file = file;
        if (options.contains(APPEND)) {
            position = file.getSize();
        } else {
            stream = file.getInputStream();
        }
    }

    @Override
    public int read(ByteBuffer dst) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int write(ByteBuffer byteBuffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long position() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SeekableByteChannel position(long newPosition) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long size() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SeekableByteChannel truncate(long l) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
