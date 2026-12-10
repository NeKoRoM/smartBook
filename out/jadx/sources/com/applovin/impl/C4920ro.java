package com.applovin.impl;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.applovin.impl.ro */
/* JADX INFO: loaded from: classes4.dex */
final class C4920ro {

    /* JADX INFO: renamed from: a */
    public final C4591lo f57863a;

    /* JADX INFO: renamed from: b */
    public final int f57864b;

    /* JADX INFO: renamed from: c */
    public final long[] f57865c;

    /* JADX INFO: renamed from: d */
    public final int[] f57866d;

    /* JADX INFO: renamed from: e */
    public final int f57867e;

    /* JADX INFO: renamed from: f */
    public final long[] f57868f;

    /* JADX INFO: renamed from: g */
    public final int[] f57869g;

    /* JADX INFO: renamed from: h */
    public final long f57870h;

    public C4920ro(C4591lo c4591lo, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
        AbstractC4198b1.m46366a(iArr.length == jArr2.length);
        AbstractC4198b1.m46366a(jArr.length == jArr2.length);
        AbstractC4198b1.m46366a(iArr2.length == jArr2.length);
        this.f57863a = c4591lo;
        this.f57865c = jArr;
        this.f57866d = iArr;
        this.f57867e = i3;
        this.f57868f = jArr2;
        this.f57869g = iArr2;
        this.f57870h = j3;
        this.f57864b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | DriveFile.MODE_WRITE_ONLY;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m51312a(long j3) {
        for (int iM53961b = AbstractC5288xp.m53961b(this.f57868f, j3, true, false); iM53961b >= 0; iM53961b--) {
            if ((this.f57869g[iM53961b] & 1) != 0) {
                return iM53961b;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m51313b(long j3) {
        for (int iM53923a = AbstractC5288xp.m53923a(this.f57868f, j3, true, false); iM53923a < this.f57868f.length; iM53923a++) {
            if ((this.f57869g[iM53923a] & 1) != 0) {
                return iM53923a;
            }
        }
        return -1;
    }
}
