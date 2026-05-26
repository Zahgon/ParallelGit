package com.beijunyi.parallelgit.filesystem.io;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.beijunyi.parallelgit.filesystem.GfsObjectService;
import com.beijunyi.parallelgit.filesystem.exceptions.IncompatibleFileModeException;
import com.beijunyi.parallelgit.utils.io.GitFileEntry;
import com.beijunyi.parallelgit.utils.io.TreeSnapshot;
import org.eclipse.jgit.lib.FileMode;
import org.eclipse.jgit.lib.ObjectId;
import static com.beijunyi.parallelgit.utils.io.GitFileEntry.*;
import static java.util.Collections.*;
import static org.eclipse.jgit.lib.FileMode.TREE;

public class DirectoryNode extends Node<TreeSnapshot, Map<String, Node>> {

    protected DirectoryNode(ObjectId id, GfsObjectService objService) {
        super(id, TREE, objService);
    }

    protected DirectoryNode(GfsObjectService objService) {
        super(TREE, objService);
    }

    protected DirectoryNode(ObjectId id, DirectoryNode parent) {
        super(id, TREE, parent);
    }

    protected DirectoryNode(DirectoryNode parent) {
        super(TREE, parent);
    }

    @Nonnull
    public static DirectoryNode fromTree(ObjectId id, DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public static DirectoryNode newDirectory(DirectoryNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Class<? extends TreeSnapshot> getSnapshotType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSize() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateOrigin(GitFileEntry entry) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateOrigin(ObjectId id) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected Map<String, Node> loadData(TreeSnapshot snapshot) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean isTrivial(Map<String, Node> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    protected TreeSnapshot captureData(Map<String, Node> data, boolean persist) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Node clone(DirectoryNode parent) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public List<String> listChildren() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasChild(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Node getChild(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addChild(String name, Node child, boolean replace) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeChild(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void checkFileMode(FileMode proposed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    protected Map<String, Node> getDefaultData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    private Set<String> updateChildrenOrigins() throws IOException {
        Set<String> ret = new HashSet<>();
        for (Map.Entry<String, GitFileEntry> child : snapshot.getData().entrySet()) {
            String name = child.getKey();
            Node node = data.get(name);
            if (node != null && !node.getOrigin().equals(child.getValue()))
                node.updateOrigin(child.getValue());
            ret.add(name);
        }
        return unmodifiableSet(ret);
    }

    @Nonnull
    private Collection<Node> findNotUpdatedChildren(Set<String> updatedChildren) throws IOException {
        List<Node> ret = new ArrayList<>();
        for (Map.Entry<String, Node> child : data.entrySet()) {
            String name = child.getKey();
            if (!updatedChildren.contains(name))
                ret.add(child.getValue());
        }
        return unmodifiableList(ret);
    }

    private void updateOriginsToTrivial(Collection<Node> nodes) throws IOException {
        for (Node node : nodes) {
            node.updateOrigin(missingEntry());
        }
    }

    @Override
    protected void exile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
