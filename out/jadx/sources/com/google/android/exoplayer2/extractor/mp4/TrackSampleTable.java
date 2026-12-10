package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class TrackSampleTable {

    /* JADX INFO: renamed from: a */
    public final Track f75840a;

    /* JADX INFO: renamed from: b */
    public final int f75841b;

    /* JADX INFO: renamed from: c */
    public final long[] f75842c;

    /* JADX INFO: renamed from: d */
    public final int[] f75843d;

    /* JADX INFO: renamed from: e */
    public final int f75844e;

    /* JADX INFO: renamed from: f */
    public final long[] f75845f;

    /* JADX INFO: renamed from: g */
    public final int[] f75846g;

    /* JADX INFO: renamed from: h */
    public final long f75847h;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
        Assertions.m73582a(iArr.length == jArr2.length);
        Assertions.m73582a(jArr.length == jArr2.length);
        Assertions.m73582a(iArr2.length == jArr2.length);
        this.f75840a = track;
        this.f75842c = jArr;
        this.f75843d = iArr;
        this.f75844e = i3;
        this.f75845f = jArr2;
        this.f75846g = iArr2;
        this.f75847h = j3;
        this.f75841b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | DriveFile.MODE_WRITE_ONLY;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m69774a(long j3) {
        for (int iM74033i = Util.m74033i(this.f75845f, j3, true, false); iM74033i >= 0; iM74033i--) {
            if ((this.f75846g[iM74033i] & 1) != 0) {
                return iM74033i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m69775b(long j3) {
        for (int iM74021e = Util.m74021e(this.f75845f, j3, true, false); iM74021e < this.f75845f.length; iM74021e++) {
            if ((this.f75846g[iM74021e] & 1) != 0) {
                return iM74021e;
            }
        }
        return -1;
    }
}
