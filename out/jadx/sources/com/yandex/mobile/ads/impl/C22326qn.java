package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn */
/* JADX INFO: loaded from: classes12.dex */
public final class C22326qn implements gy1 {

    /* JADX INFO: renamed from: a */
    private long f157354a;

    /* JADX INFO: renamed from: b */
    private long f157355b;

    /* JADX INFO: renamed from: a */
    public final long m140099a() {
        return this.f157354a;
    }

    @Override // com.yandex.mobile.ads.impl.gy1
    /* JADX INFO: renamed from: a */
    public final void mo136858a(long j3, long j4) {
        this.f157355b = j4;
    }

    /* JADX INFO: renamed from: b */
    public final void m140100b() {
        this.f157354a += this.f157355b;
        this.f157355b = 0L;
    }
}
