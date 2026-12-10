package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
class FadeModeResult {

    /* JADX INFO: renamed from: a */
    final int f85347a;

    /* JADX INFO: renamed from: b */
    final int f85348b;

    /* JADX INFO: renamed from: c */
    final boolean f85349c;

    private FadeModeResult(int i3, int i4, boolean z2) {
        this.f85347a = i3;
        this.f85348b = i4;
        this.f85349c = z2;
    }

    /* JADX INFO: renamed from: a */
    static FadeModeResult m78802a(int i3, int i4) {
        return new FadeModeResult(i3, i4, true);
    }

    /* JADX INFO: renamed from: b */
    static FadeModeResult m78803b(int i3, int i4) {
        return new FadeModeResult(i3, i4, false);
    }
}
