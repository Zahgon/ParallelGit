package com.beijunyi.parallelgit.filesystem.merge;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import org.eclipse.jgit.diff.Sequence;
import org.eclipse.jgit.merge.MergeFormatter;
import org.eclipse.jgit.merge.MergeResult;
import org.eclipse.jgit.merge.ResolveMerger;
import static com.beijunyi.parallelgit.filesystem.utils.GfsPathUtils.toAbsolutePath;
import static java.util.Collections.unmodifiableMap;
import static org.eclipse.jgit.lib.Constants.CHARSET;

public class MergeConflict {

    private final MergeResult<? extends Sequence> result;

    private final String[] names;

    private MergeConflict(MergeResult<? extends Sequence> result, String[] names) {
        this.result = result;
        this.names = names;
    }

    @Nonnull
    public static Map<String, MergeConflict> readConflicts(ResolveMerger merger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public byte[] format(MergeFormatter formatter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
