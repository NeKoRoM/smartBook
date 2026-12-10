package androidx.media3.extractor.avi;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class AviStreamHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final int f44177a;

    /* JADX INFO: renamed from: b */
    public final int f44178b;

    /* JADX INFO: renamed from: c */
    public final int f44179c;

    /* JADX INFO: renamed from: d */
    public final int f44180d;

    /* JADX INFO: renamed from: e */
    public final int f44181e;

    /* JADX INFO: renamed from: f */
    public final int f44182f;

    private AviStreamHeaderChunk(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f44177a = i3;
        this.f44178b = i4;
        this.f44179c = i5;
        this.f44180d = i6;
        this.f44181e = i7;
        this.f44182f = i8;
    }

    /* JADX INFO: renamed from: c */
    public static AviStreamHeaderChunk m37379c(ParsableByteArray parsableByteArray) {
        int iM32871u = parsableByteArray.m32871u();
        parsableByteArray.m32853V(12);
        int iM32871u2 = parsableByteArray.m32871u();
        int iM32871u3 = parsableByteArray.m32871u();
        int iM32871u4 = parsableByteArray.m32871u();
        parsableByteArray.m32853V(4);
        int iM32871u5 = parsableByteArray.m32871u();
        int iM32871u6 = parsableByteArray.m32871u();
        parsableByteArray.m32853V(8);
        return new AviStreamHeaderChunk(iM32871u, iM32871u2, iM32871u3, iM32871u4, iM32871u5, iM32871u6);
    }

    /* JADX INFO: renamed from: a */
    public long m37380a() {
        return Util.m32960S0(this.f44181e, ((long) this.f44179c) * 1000000, this.f44180d);
    }

    /* JADX INFO: renamed from: b */
    public int m37381b() {
        int i3 = this.f44177a;
        if (i3 == 1935960438) {
            return 2;
        }
        if (i3 == 1935963489) {
            return 1;
        }
        if (i3 == 1937012852) {
            return 3;
        }
        Log.m32767i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f44177a));
        return -1;
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1752331379;
    }
}
