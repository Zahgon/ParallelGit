package com.beijunyi.parallelgit.filesystem;

import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.utils.GitGlobs;

public class GfsPathMatcher implements PathMatcher {

    private static final String GLOB_SYNTAX = "glob";

    private static final String REGEX_SYNTAX = "regex";

    private final Pattern pattern;

    private GfsPathMatcher(Pattern pattern) {
        this.pattern = pattern;
    }

    @Nonnull
    public static GfsPathMatcher newMatcher(Pattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsPathMatcher newMatcher(String syntax, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsPathMatcher newMatcher(String syntaxPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean matches(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
