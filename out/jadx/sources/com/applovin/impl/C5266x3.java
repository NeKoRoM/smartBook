package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: com.applovin.impl.x3 */
/* JADX INFO: loaded from: classes12.dex */
final class C5266x3 extends AbstractC5205vg implements Serializable {

    /* JADX INFO: renamed from: a */
    final Comparator f60213a;

    C5266x3(Comparator comparator) {
        this.f60213a = (Comparator) Preconditions.checkNotNull(comparator);
    }

    @Override // com.applovin.impl.AbstractC5205vg, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f60213a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5266x3) {
            return this.f60213a.equals(((C5266x3) obj).f60213a);
        }
        return false;
    }

    public int hashCode() {
        return this.f60213a.hashCode();
    }

    public String toString() {
        return this.f60213a.toString();
    }
}
