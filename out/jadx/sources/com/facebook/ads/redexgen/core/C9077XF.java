package com.facebook.ads.redexgen.core;

import android.text.Layout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9077XF extends C8011Fs {
    public final long A00;
    public final long A01;

    public C9077XF(long j3, long j4, CharSequence charSequence) {
        this(j3, j4, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public C9077XF(long j3, long j4, CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5) {
        super(charSequence, alignment, f3, i3, i4, f4, i5, f5);
        this.A01 = j3;
        this.A00 = j4;
    }

    public C9077XF(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public final boolean A00() {
        return super.A01 == Float.MIN_VALUE && this.A02 == Float.MIN_VALUE;
    }
}
