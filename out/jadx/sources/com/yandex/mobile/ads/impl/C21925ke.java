package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ke */
/* JADX INFO: loaded from: classes7.dex */
public final class C21925ke {

    /* JADX INFO: renamed from: a */
    private final float f154615a;

    public C21925ke(float f3) {
        this.f154615a = f3 == 0.0f ? 1.7777778f : f3;
    }

    /* JADX INFO: renamed from: a */
    public final int m138174a(int i3) {
        return Math.round(i3 / this.f154615a);
    }

    /* JADX INFO: renamed from: b */
    public final int m138175b(int i3) {
        return Math.round(i3 * this.f154615a);
    }
}
