package com.facebook.ads.redexgen.core;

import android.text.Layout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9086XO extends C8011Fs implements Comparable<C9086XO> {
    public final int A00;

    public C9086XO(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, boolean z2, int i6, int i7) {
        super(charSequence, alignment, f3, i3, i4, f4, i5, f5, z2, i6);
        this.A00 = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9086XO c9086xo) {
        if (c9086xo.A00 < this.A00) {
            return -1;
        }
        if (c9086xo.A00 > this.A00) {
            return 1;
        }
        return 0;
    }
}
