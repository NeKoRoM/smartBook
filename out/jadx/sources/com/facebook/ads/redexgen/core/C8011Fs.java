package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.text.Layout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8011Fs {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final Bitmap A0A;
    public final Layout.Alignment A0B;
    public final CharSequence A0C;
    public final boolean A0D;

    public C8011Fs(Bitmap bitmap, float f3, int i3, float f4, int i4, float f5, float f6) {
        this(null, null, bitmap, f4, 0, i4, f3, i3, Integer.MIN_VALUE, Float.MIN_VALUE, f5, f6, false, -16777216);
    }

    public C8011Fs(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public C8011Fs(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5) {
        this(charSequence, alignment, f3, i3, i4, f4, i5, f5, false, -16777216);
    }

    public C8011Fs(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, int i6, float f6) {
        this(charSequence, alignment, null, f3, i3, i4, f4, i5, i6, f6, f5, Float.MIN_VALUE, false, -16777216);
    }

    public C8011Fs(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, boolean z2, int i6) {
        this(charSequence, alignment, null, f3, i3, i4, f4, i5, Integer.MIN_VALUE, Float.MIN_VALUE, f5, Float.MIN_VALUE, z2, i6);
    }

    public C8011Fs(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f3, int i3, int i4, float f4, int i5, int i6, float f5, float f6, float f7, boolean z2, int i7) {
        this.A0C = charSequence;
        this.A0B = alignment;
        this.A0A = bitmap;
        this.A01 = f3;
        this.A06 = i3;
        this.A05 = i4;
        this.A02 = f4;
        this.A07 = i5;
        this.A03 = f6;
        this.A00 = f7;
        this.A0D = z2;
        this.A09 = i7;
        this.A08 = i6;
        this.A04 = f5;
    }
}
