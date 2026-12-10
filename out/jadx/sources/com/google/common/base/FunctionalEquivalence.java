package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Function f85999b;

    /* JADX INFO: renamed from: c */
    private final Equivalence f86000c;

    @Override // com.google.common.base.Equivalence
    /* JADX INFO: renamed from: a */
    protected boolean mo79226a(Object obj, Object obj2) {
        return this.f86000c.m79228d(this.f85999b.apply(obj), this.f85999b.apply(obj2));
    }

    @Override // com.google.common.base.Equivalence
    /* JADX INFO: renamed from: b */
    protected int mo79227b(Object obj) {
        return this.f86000c.m79229e(this.f85999b.apply(obj));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FunctionalEquivalence)) {
            return false;
        }
        FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
        return this.f85999b.equals(functionalEquivalence.f85999b) && this.f86000c.equals(functionalEquivalence.f86000c);
    }

    public int hashCode() {
        return Objects.m79273b(this.f85999b, this.f86000c);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f86000c);
        String strValueOf2 = String.valueOf(this.f85999b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 13 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append(".onResultOf(");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
