package com.google.android.material.transition;

/* JADX INFO: loaded from: classes4.dex */
class FadeModeResult {

    /* JADX INFO: renamed from: a */
    final int f85194a;

    /* JADX INFO: renamed from: b */
    final int f85195b;

    /* JADX INFO: renamed from: c */
    final boolean f85196c;

    private FadeModeResult(int i3, int i4, boolean z2) {
        this.f85194a = i3;
        this.f85195b = i4;
        this.f85196c = z2;
    }

    /* JADX INFO: renamed from: a */
    static FadeModeResult m78712a(int i3, int i4) {
        return new FadeModeResult(i3, i4, true);
    }

    /* JADX INFO: renamed from: b */
    static FadeModeResult m78713b(int i3, int i4) {
        return new FadeModeResult(i3, i4, false);
    }
}
