package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7987FU {
    public static String[] A05 = {"ulivTU6ocRt44Fi8kUKccBfI3hgmY7Iu", "IWWAGEYNIxKzg9eOqITKJuHYobxhq8aF", "X0zTjQehaQj8StZrguOVf12daJe7gn3l", "BVuPoTZp9gA5d2vDS0fzf54bf8rPPFO1", "NuJhiRT", "MOipm8XgicKDGsSG3YNTxkuPY6Ba7MyG", "vtzL6kzywxy5KxiMeu5V", "1cqRJ2Z3bK7OTLD9R2J7"};
    public static final C7987FU A06 = new C7987FU(new long[0]);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long[] A03;
    public final C7985FS[] A04;

    public C7987FU(long... jArr) {
        int length = jArr.length;
        this.A00 = length;
        this.A03 = Arrays.copyOf(jArr, length);
        this.A04 = new C7985FS[length];
        for (int i3 = 0; i3 < length; i3++) {
            this.A04[i3] = new C7985FS();
        }
        this.A01 = 0L;
        this.A02 = C16907C.TIME_UNSET;
    }

    public final int A00(long j3) {
        int i3 = 0;
        while (i3 < index && this.A03[i3] != Long.MIN_VALUE && (j3 >= this.A03[i3] || !this.A04[i3].A02())) {
            i3++;
        }
        long[] jArr = this.A03;
        if (A05[2].charAt(16) == 'm') {
            throw new RuntimeException();
        }
        A05[4] = "yfkVKL0";
        int index = jArr.length;
        if (i3 < index) {
            return i3;
        }
        return -1;
    }

    public final int A01(long j3) {
        int length = this.A03.length - 1;
        while (length >= 0 && (this.A03[length] == Long.MIN_VALUE || this.A03[length] > j3)) {
            length--;
        }
        if (length < 0 || !this.A04[length].A02()) {
            return -1;
        }
        return length;
    }
}
