package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes9.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractRangeSet<C extends Comparable> implements RangeSet<C> {
    AbstractRangeSet() {
    }

    /* JADX INFO: renamed from: b */
    public boolean mo79703b(Comparable comparable) {
        return mo79704c(comparable) != null;
    }

    /* JADX INFO: renamed from: c */
    public abstract Range mo79704c(Comparable comparable);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RangeSet) {
            return mo80283a().equals(((RangeSet) obj).mo80283a());
        }
        return false;
    }

    public final int hashCode() {
        return mo80283a().hashCode();
    }

    public final String toString() {
        return mo80283a().toString();
    }
}
