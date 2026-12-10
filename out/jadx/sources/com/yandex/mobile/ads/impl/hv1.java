package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class hv1 implements kw1 {

    /* JADX INFO: renamed from: b */
    private final List<List<C22460ss>> f153331b;

    /* JADX INFO: renamed from: c */
    private final List<Long> f153332c;

    public hv1(ArrayList arrayList, ArrayList arrayList2) {
        this.f153331b = arrayList;
        this.f153332c = arrayList2;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        return this.f153332c.size();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        int i3;
        List<Long> list = this.f153332c;
        Long lValueOf = Long.valueOf(j3);
        int i4 = u12.f159069a;
        int iBinarySearch = Collections.binarySearch(list, lValueOf);
        if (iBinarySearch < 0) {
            i3 = ~iBinarySearch;
        } else {
            int size = list.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(lValueOf) == 0);
            i3 = iBinarySearch;
        }
        if (i3 < this.f153332c.size()) {
            return i3;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 < this.f153332c.size()) {
            return this.f153332c.get(i3).longValue();
        }
        throw new IllegalArgumentException();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        int iM141283a = u12.m141283a((List) this.f153332c, Long.valueOf(j3), false);
        return iM141283a == -1 ? Collections.emptyList() : this.f153331b.get(iM141283a);
    }
}
