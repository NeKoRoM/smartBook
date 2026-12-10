package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: renamed from: com.applovin.impl.xi */
/* JADX INFO: loaded from: classes4.dex */
final class C5281xi extends AbstractC5205vg implements Serializable {

    /* JADX INFO: renamed from: a */
    static final C5281xi f60444a = new C5281xi();

    private C5281xi() {
    }

    @Override // com.applovin.impl.AbstractC5205vg, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.applovin.impl.AbstractC5205vg
    /* JADX INFO: renamed from: c */
    public AbstractC5205vg mo53171c() {
        return AbstractC5205vg.m53166a();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
