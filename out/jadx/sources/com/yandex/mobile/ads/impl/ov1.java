package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes14.dex */
final class ov1 extends m80 {

    /* JADX INFO: renamed from: b */
    private final long f156484b;

    public ov1(C21435cx c21435cx, long j3) {
        super(c21435cx);
        C21988le.m138531a(c21435cx.mo135097a() >= j3);
        this.f156484b = j3;
    }

    @Override // com.yandex.mobile.ads.impl.m80, com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: a */
    public final long mo135097a() {
        return super.mo135097a() - this.f156484b;
    }

    @Override // com.yandex.mobile.ads.impl.m80, com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: b */
    public final long mo135102b() {
        return super.mo135102b() - this.f156484b;
    }

    @Override // com.yandex.mobile.ads.impl.m80, com.yandex.mobile.ads.impl.h40
    /* JADX INFO: renamed from: d */
    public final long mo135109d() {
        return super.mo135109d() - this.f156484b;
    }
}
