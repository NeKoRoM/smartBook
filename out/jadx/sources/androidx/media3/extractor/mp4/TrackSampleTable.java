package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes3.dex */
final class TrackSampleTable {

    /* JADX INFO: renamed from: a */
    public final Track f44748a;

    /* JADX INFO: renamed from: b */
    public final int f44749b;

    /* JADX INFO: renamed from: c */
    public final long[] f44750c;

    /* JADX INFO: renamed from: d */
    public final int[] f44751d;

    /* JADX INFO: renamed from: e */
    public final int f44752e;

    /* JADX INFO: renamed from: f */
    public final long[] f44753f;

    /* JADX INFO: renamed from: g */
    public final int[] f44754g;

    /* JADX INFO: renamed from: h */
    public final long f44755h;

    public TrackSampleTable(Track track, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
        Assertions.m32640a(iArr.length == jArr2.length);
        Assertions.m32640a(jArr.length == jArr2.length);
        Assertions.m32640a(iArr2.length == jArr2.length);
        this.f44748a = track;
        this.f44750c = jArr;
        this.f44751d = iArr;
        this.f44752e = i3;
        this.f44753f = jArr2;
        this.f44754g = iArr2;
        this.f44755h = j3;
        this.f44749b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | DriveFile.MODE_WRITE_ONLY;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m37839a(long j3) {
        for (int iM32996h = Util.m32996h(this.f44753f, j3, true, false); iM32996h >= 0; iM32996h--) {
            if ((this.f44754g[iM32996h] & 1) != 0) {
                return iM32996h;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public int m37840b(long j3) {
        for (int iM32984d = Util.m32984d(this.f44753f, j3, true, false); iM32984d < this.f44753f.length; iM32984d++) {
            if ((this.f44754g[iM32984d] & 1) != 0) {
                return iM32984d;
            }
        }
        return -1;
    }
}
