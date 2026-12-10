package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class cx0 implements kw1 {

    /* JADX INFO: renamed from: b */
    private final List<C22460ss> f151179b;

    public cx0(ArrayList arrayList) {
        this.f151179b = Collections.unmodifiableList(arrayList);
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        return 1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        return j3 < 0 ? 0 : -1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        if (i3 == 0) {
            return 0L;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        return j3 >= 0 ? this.f151179b : Collections.emptyList();
    }
}
