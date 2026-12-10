package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ExplicitOrdering<T> extends Ordering<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    final ImmutableMap f86598b;

    /* JADX INFO: renamed from: n */
    private int m80035n(Object obj) {
        Integer num = (Integer) this.f86598b.get(obj);
        if (num != null) {
            return num.intValue();
        }
        throw new Ordering.IncomparableValueException(obj);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return m80035n(obj) - m80035n(obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.f86598b.equals(((ExplicitOrdering) obj).f86598b);
        }
        return false;
    }

    public int hashCode() {
        return this.f86598b.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86598b.keySet());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
        sb.append("Ordering.explicit(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
