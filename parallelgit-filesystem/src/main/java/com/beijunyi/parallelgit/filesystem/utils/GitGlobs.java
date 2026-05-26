package com.beijunyi.parallelgit.filesystem.utils;

import java.util.regex.PatternSyntaxException;
import javax.annotation.Nonnull;

public final class GitGlobs {

    private static final String REGEX_META_CHARS = ".^$+{[]|()";

    private static final String GLOB_META_CHARS = "\\*?[{";

    private static final char EOL = 0;

    private static boolean isRegexMeta(char c) {
        return REGEX_META_CHARS.indexOf(c) != -1;
    }

    private static boolean isGlobMeta(char c) {
        return GLOB_META_CHARS.indexOf(c) != -1;
    }

    private static char charAt(String glob, int i) {
        return i < glob.length() ? glob.charAt(i) : EOL;
    }

    @Nonnull
    public static String toRegexPattern(String globPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
