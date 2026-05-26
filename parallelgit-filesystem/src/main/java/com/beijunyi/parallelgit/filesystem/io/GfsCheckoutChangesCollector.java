package com.beijunyi.parallelgit.filesystem.io;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import com.beijunyi.parallelgit.filesystem.exceptions.GfsCheckoutConflictException;
import static java.util.Collections.unmodifiableMap;

public class GfsCheckoutChangesCollector extends GfsChangesCollector {

    private final Map<String, GfsCheckoutConflict> conflicts = new HashMap<>();

    private final boolean failsOnConflict;

    public GfsCheckoutChangesCollector(boolean failsOnConflict) {
        this.failsOnConflict = failsOnConflict;
    }

    public void addConflict(GfsCheckoutConflict conflict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasConflicts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    public Map<String, GfsCheckoutConflict> getConflicts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
