package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class p02 implements kw1 {

    /* JADX INFO: renamed from: c */
    public static final p02 f156550c = new p02();

    /* JADX INFO: renamed from: b */
    private final List<C22460ss> f156551b;

    private p02() {
        this.f156551b = Collections.emptyList();
    }

    public p02(C22460ss c22460ss) {
        this.f156551b = Collections.singletonList(c22460ss);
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
        return j3 >= 0 ? this.f156551b : Collections.emptyList();
    }
}
