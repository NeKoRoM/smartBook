package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: renamed from: com.applovin.impl.zf */
/* JADX INFO: loaded from: classes13.dex */
final class C5352zf extends AbstractC5205vg implements Serializable {

    /* JADX INFO: renamed from: a */
    static final C5352zf f60902a = new C5352zf();

    private C5352zf() {
    }

    @Override // com.applovin.impl.AbstractC5205vg, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // com.applovin.impl.AbstractC5205vg
    /* JADX INFO: renamed from: c */
    public AbstractC5205vg mo53171c() {
        return C5281xi.f60444a;
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
