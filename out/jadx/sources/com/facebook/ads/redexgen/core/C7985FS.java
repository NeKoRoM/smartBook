package com.facebook.ads.redexgen.core;

import android.net.Uri;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7985FS {
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final Uri[] A03;

    public C7985FS() {
        this(-1, new int[0], new Uri[0], new long[0]);
    }

    public C7985FS(int i3, int[] iArr, Uri[] uriArr, long[] jArr) {
        AbstractC8120Hf.A03(iArr.length == uriArr.length);
        this.A00 = i3;
        this.A01 = iArr;
        this.A03 = uriArr;
        this.A02 = jArr;
    }

    public final int A00() {
        return A01(-1);
    }

    public final int A01(int i3) {
        int i4 = i3 + 1;
        while (i4 < nextAdIndexToPlay) {
            int nextAdIndexToPlay = this.A01[i4];
            if (nextAdIndexToPlay == 0 || this.A01[i4] == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean A02() {
        return this.A00 == -1 || A00() < this.A00;
    }
}
