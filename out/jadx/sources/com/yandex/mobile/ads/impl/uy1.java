package com.yandex.mobile.ads.impl;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes10.dex */
final class uy1 {

    /* JADX INFO: renamed from: a */
    public final oy1 f159636a;

    /* JADX INFO: renamed from: b */
    public final int f159637b;

    /* JADX INFO: renamed from: c */
    public final long[] f159638c;

    /* JADX INFO: renamed from: d */
    public final int[] f159639d;

    /* JADX INFO: renamed from: e */
    public final int f159640e;

    /* JADX INFO: renamed from: f */
    public final long[] f159641f;

    /* JADX INFO: renamed from: g */
    public final int[] f159642g;

    /* JADX INFO: renamed from: h */
    public final long f159643h;

    public uy1(oy1 oy1Var, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
        C21988le.m138531a(iArr.length == jArr2.length);
        C21988le.m138531a(jArr.length == jArr2.length);
        C21988le.m138531a(iArr2.length == jArr2.length);
        this.f159636a = oy1Var;
        this.f159638c = jArr;
        this.f159639d = iArr;
        this.f159640e = i3;
        this.f159641f = jArr2;
        this.f159642g = iArr2;
        this.f159643h = j3;
        this.f159637b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | DriveFile.MODE_WRITE_ONLY;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m141802a(long j3) {
        for (int iM141285a = u12.m141285a(this.f159641f, j3, true); iM141285a < this.f159641f.length; iM141285a++) {
            if ((this.f159642g[iM141285a] & 1) != 0) {
                return iM141285a;
            }
        }
        return -1;
    }
}
