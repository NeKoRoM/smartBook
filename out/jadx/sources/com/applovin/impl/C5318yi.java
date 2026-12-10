package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: renamed from: com.applovin.impl.yi */
/* JADX INFO: loaded from: classes4.dex */
final class C5318yi extends AbstractC5205vg implements Serializable {

    /* JADX INFO: renamed from: a */
    final AbstractC5205vg f60682a;

    C5318yi(AbstractC5205vg abstractC5205vg) {
        this.f60682a = (AbstractC5205vg) Preconditions.checkNotNull(abstractC5205vg);
    }

    @Override // com.applovin.impl.AbstractC5205vg
    /* JADX INFO: renamed from: c */
    public AbstractC5205vg mo53171c() {
        return this.f60682a;
    }

    @Override // com.applovin.impl.AbstractC5205vg, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f60682a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5318yi) {
            return this.f60682a.equals(((C5318yi) obj).f60682a);
        }
        return false;
    }

    public int hashCode() {
        return -this.f60682a.hashCode();
    }

    public String toString() {
        return this.f60682a + ".reverse()";
    }
}
