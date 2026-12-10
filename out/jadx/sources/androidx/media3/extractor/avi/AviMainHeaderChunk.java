package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes7.dex */
final class AviMainHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final int f44173a;

    /* JADX INFO: renamed from: b */
    public final int f44174b;

    /* JADX INFO: renamed from: c */
    public final int f44175c;

    /* JADX INFO: renamed from: d */
    public final int f44176d;

    private AviMainHeaderChunk(int i3, int i4, int i5, int i6) {
        this.f44173a = i3;
        this.f44174b = i4;
        this.f44175c = i5;
        this.f44176d = i6;
    }

    /* JADX INFO: renamed from: b */
    public static AviMainHeaderChunk m37377b(ParsableByteArray parsableByteArray) {
        int iM32871u = parsableByteArray.m32871u();
        parsableByteArray.m32853V(8);
        int iM32871u2 = parsableByteArray.m32871u();
        int iM32871u3 = parsableByteArray.m32871u();
        parsableByteArray.m32853V(4);
        int iM32871u4 = parsableByteArray.m32871u();
        parsableByteArray.m32853V(12);
        return new AviMainHeaderChunk(iM32871u, iM32871u2, iM32871u3, iM32871u4);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37378a() {
        return (this.f44174b & 16) == 16;
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1751742049;
    }
}
