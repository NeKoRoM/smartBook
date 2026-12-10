package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class jw1 implements kw1 {

    /* JADX INFO: renamed from: b */
    private final C22460ss[] f154335b;

    /* JADX INFO: renamed from: c */
    private final long[] f154336c;

    public jw1(C22460ss[] c22460ssArr, long[] jArr) {
        this.f154335b = c22460ssArr;
        this.f154336c = jArr;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        return this.f154336c.length;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        int iM141285a = u12.m141285a(this.f154336c, j3, false);
        if (iM141285a < this.f154336c.length) {
            return iM141285a;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        long[] jArr = this.f154336c;
        if (i3 < jArr.length) {
            return jArr[i3];
        }
        throw new IllegalArgumentException();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        C22460ss c22460ss;
        int iM141308b = u12.m141308b(this.f154336c, j3, false);
        return (iM141308b == -1 || (c22460ss = this.f154335b[iM141308b]) == C22460ss.f158448s) ? Collections.emptyList() : Collections.singletonList(c22460ss);
    }
}
