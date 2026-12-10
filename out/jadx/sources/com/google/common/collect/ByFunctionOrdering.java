package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {

    /* JADX INFO: renamed from: b */
    final Function f86469b;

    /* JADX INFO: renamed from: c */
    final Ordering f86470c;

    ByFunctionOrdering(Function function, Ordering ordering) {
        this.f86469b = (Function) Preconditions.m79303q(function);
        this.f86470c = (Ordering) Preconditions.m79303q(ordering);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f86470c.compare(this.f86469b.apply(obj), this.f86469b.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByFunctionOrdering)) {
            return false;
        }
        ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
        return this.f86469b.equals(byFunctionOrdering.f86469b) && this.f86470c.equals(byFunctionOrdering.f86470c);
    }

    public int hashCode() {
        return Objects.m79273b(this.f86469b, this.f86470c);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86470c);
        String strValueOf2 = String.valueOf(this.f86469b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append(".onResultOf(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
