package com.beijunyi.parallelgit.filesystem;

import java.io.File;
import java.lang.ref.SoftReference;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.*;
import java.nio.file.*;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.utils.GfsUriBuilder;
import static org.eclipse.jgit.lib.Constants.CHARSET;
import static org.eclipse.jgit.util.RawParseUtils.decode;

public class GitPath implements Path {

    private static ThreadLocal<SoftReference<CharsetEncoder>> encoder = new ThreadLocal<>();

    private final GitFileSystem gfs;

    private final byte[] path;

    private volatile int[] offsets;

    private volatile String stringValue;

    GitPath(GitFileSystem gfs, byte[] path) {
        this.gfs = gfs;
        this.path = path;
    }

    GitPath(GitFileSystem gfs, String input) {
        this(gfs, encode(normalizeAndCheck(input)));
    }

    @Nonnull
    private static String normalizeAndCheck(String input) {
        int n = input.length();
        char prevChar = 0;
        for (int i = 0; i < n; i++) {
            char c = input.charAt(i);
            if ((c == '/') && (prevChar == '/'))
                return normalize(input, n, i - 1);
            checkNotNul(input, c);
            prevChar = c;
        }
        if (prevChar == '/')
            return normalize(input, n, n - 1);
        return input;
    }

    private static void checkNotNul(String input, char c) {
        if (c == '\u0000')
            throw new InvalidPathException(input, "Nul character not allowed");
    }

    @Nonnull
    private static String normalize(String input, int len, int off) {
        if (len == 0)
            return input;
        int n = len;
        while ((n > 0) && (input.charAt(n - 1) == '/')) n--;
        if (n == 0)
            return "/";
        StringBuilder sb = new StringBuilder(input.length());
        if (off > 0)
            sb.append(input.substring(0, off));
        char prevChar = 0;
        for (int i = off; i < n; i++) {
            char c = input.charAt(i);
            if ((c == '/') && (prevChar == '/'))
                continue;
            checkNotNul(input, c);
            sb.append(c);
            prevChar = c;
        }
        return sb.toString();
    }

    @Nonnull
    private static byte[] encode(String input) {
        SoftReference<CharsetEncoder> ref = encoder.get();
        CharsetEncoder ce = (ref != null) ? ref.get() : null;
        if (ce == null) {
            ce = Charset.defaultCharset().newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
            encoder.set(new SoftReference<>(ce));
        }
        char[] ca = input.toCharArray();
        // size output buffer for worse-case size
        byte[] ba = new byte[(int) (ca.length * (double) ce.maxBytesPerChar())];
        // encode
        ByteBuffer bb = ByteBuffer.wrap(ba);
        CharBuffer cb = CharBuffer.wrap(ca);
        ce.reset();
        CoderResult cr = ce.encode(cb, bb, true);
        boolean error;
        if (!cr.isUnderflow())
            error = true;
        else {
            cr = ce.flush(bb);
            error = !cr.isUnderflow();
        }
        if (error)
            throw new InvalidPathException(input, "Malformed input or input contains unmappable chacraters");
        // trim result to actual length if required
        int len = bb.position();
        if (len != ba.length)
            ba = Arrays.copyOf(ba, len);
        return ba;
    }

    @Nonnull
    @Override
    public GitFileSystem getFileSystem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsFileStore getFileStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAbsolute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public GitPath getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public GitPath getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNameCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath getName(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath subpath(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean startsWith(Path other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean startsWith(String other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean endsWith(Path other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean endsWith(String other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath normalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private static byte[] resolve(byte[] base, byte[] child) {
        int baseLength = base.length;
        int childLength = child.length;
        if (childLength == 0)
            return base;
        if (baseLength == 0 || child[0] == '/')
            return child;
        byte[] result;
        if (baseLength == 1 && base[0] == '/') {
            result = new byte[childLength + 1];
            result[0] = '/';
            System.arraycopy(child, 0, result, 1, childLength);
        } else {
            result = new byte[baseLength + 1 + childLength];
            System.arraycopy(base, 0, result, 0, baseLength);
            result[base.length] = '/';
            System.arraycopy(child, 0, result, baseLength + 1, childLength);
        }
        return result;
    }

    @Nonnull
    @Override
    public GitPath resolve(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GitPath resolve(String pathStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GitPath resolveSibling(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GitPath resolveSibling(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath relativize(Path path) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public URI toUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath toAbsolutePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public GitPath toRealPath(@Nullable LinkOption... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public File toFile() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public WatchKey register(@Nullable WatchService watcher, @Nullable WatchEvent.Kind<?>[] events, WatchEvent.Modifier... modifiers) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public WatchKey register(@Nullable WatchService watcher, WatchEvent.Kind<?>... events) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Iterator<Path> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Path other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initOffsets() {
        if (offsets == null) {
            int count, index;
            // count names
            count = 0;
            index = 0;
            if (!isEmpty()) {
                while (index < path.length) {
                    byte c = path[index++];
                    if (c != '/') {
                        count++;
                        while (index < path.length && path[index] != '/') index++;
                    }
                }
            }
            // populate offsets
            int[] result = new int[count];
            count = 0;
            index = 0;
            while (index < path.length) {
                byte c = path[index];
                if (c == '/')
                    index++;
                else {
                    result[count++] = index++;
                    while (index < path.length && path[index] != '/') index++;
                }
            }
            synchronized (this) {
                if (offsets == null)
                    offsets = result;
            }
        }
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private GitPath emptyPath() {
        return new GitPath(gfs, new byte[0]);
    }
}
