package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.util.*;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.GitFileSystem;
import com.beijunyi.parallelgit.utils.io.GitFileEntry;
import org.eclipse.jgit.lib.FileMode;
import static com.beijunyi.parallelgit.filesystem.utils.GfsPathUtils.*;

public class GfsChangesCollector {

    private static final GfsChange DELETE_NODE = new DeleteNode();

    private static final GfsChange PREPARE_DIRECTORY = new MakeDirectory();

    private final Map<String, GfsChange> changes = new HashMap<>();

    private final Map<String, Set<String>> changedDirs = new HashMap<>();

    private final Queue<DirectoryNode> dirs = new LinkedList<>();

    private final Queue<String> paths = new LinkedList<>();

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChange(String path, GfsChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChange(String path, GitFileEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChange(String path, byte[] bytes, FileMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyTo(GitFileSystem gfs) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addChangedDirectory(String path) {
        if (isRoot(path))
            return;
        int parentLength = path.lastIndexOf('/');
        if (parentLength >= 0) {
            String parent = path.substring(0, parentLength == 0 ? 1 : parentLength);
            String filename = path.substring(parentLength + 1);
            Set<String> siblings = childrenOf(parent);
            if (siblings.add(filename))
                addChangedDirectory(parent);
        }
    }

    @Nonnull
    private Set<String> childrenOf(String parent) {
        Set<String> ret = changedDirs.get(parent);
        if (ret == null) {
            ret = new HashSet<>();
            changedDirs.put(parent, ret);
        }
        return ret;
    }

    private void applyChangesToDir(DirectoryNode dir, String path) throws IOException {
        String prefix = addTrailingSlash(path);
        for (String childName : childrenOf(path)) {
            String childPath = prefix + childName;
            GfsChange change = changes.get(childPath);
            if (change != null)
                change.applyTo(dir, childName);
            if (changedDirs.containsKey(childPath))
                addSubDirectoryToQueue(childPath, childName, dir);
        }
    }

    private void addSubDirectoryToQueue(String childPath, String childName, DirectoryNode dir) throws IOException {
        DirectoryNode child = (DirectoryNode) dir.getChild(childName);
        if (child == null) {
            child = DirectoryNode.newDirectory(dir);
            dir.addChild(childName, child, false);
        }
        dirs.add(child);
        paths.add(childPath);
    }
}
