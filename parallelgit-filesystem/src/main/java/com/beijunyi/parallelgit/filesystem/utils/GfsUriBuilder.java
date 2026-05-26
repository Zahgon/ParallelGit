package com.beijunyi.parallelgit.filesystem.utils;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GitFileSystem;
import com.beijunyi.parallelgit.filesystem.GitFileSystemProvider;
import com.beijunyi.parallelgit.filesystem.GitPath;
import org.eclipse.jgit.lib.Repository;

public class GfsUriBuilder {

    private String repository;

    private String file;

    private final Map<String, String> params = new LinkedHashMap<>();

    @Nonnull
    public static GfsUriBuilder prepare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static GfsUriBuilder fromFileSystem(GitFileSystem gfs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder sid(@Nullable String session) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder repository(@Nullable String repoDirPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder repository(@Nullable File repoDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder repository(@Nullable Repository repository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder file(@Nullable String filePathStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public GfsUriBuilder file(@Nullable GitPath filePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private String buildPath() {
        if (repository == null)
            throw new IllegalArgumentException("Missing repository");
        if (!repository.startsWith("/"))
            throw new IllegalArgumentException("Repository location must be an absolute path");
        return repository;
    }

    @Nullable
    private String buildQuery() {
        if (params.isEmpty())
            return null;
        StringBuilder query = new StringBuilder();
        for (Map.Entry<String, String> param : params.entrySet()) {
            if (query.length() > 0)
                query.append('&');
            query.append(param.getKey()).append('=').append(param.getValue());
        }
        return query.toString();
    }

    @Nullable
    private String buildFragment() {
        if (file == null || file.isEmpty() || file.equals("/"))
            return null;
        String fragment = "";
        if (!file.startsWith("/"))
            fragment += "/";
        fragment += file;
        return fragment;
    }

    @Nonnull
    public URI build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
