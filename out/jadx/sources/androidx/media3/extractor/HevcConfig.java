package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class HevcConfig {

    /* JADX INFO: renamed from: a */
    public final List f44054a;

    /* JADX INFO: renamed from: b */
    public final int f44055b;

    /* JADX INFO: renamed from: c */
    public final int f44056c;

    /* JADX INFO: renamed from: d */
    public final int f44057d;

    /* JADX INFO: renamed from: e */
    public final int f44058e;

    /* JADX INFO: renamed from: f */
    public final int f44059f;

    /* JADX INFO: renamed from: g */
    public final int f44060g;

    /* JADX INFO: renamed from: h */
    public final int f44061h;

    /* JADX INFO: renamed from: i */
    public final int f44062i;

    /* JADX INFO: renamed from: j */
    public final float f44063j;

    /* JADX INFO: renamed from: k */
    public final String f44064k;

    private HevcConfig(List list, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f3, String str) {
        this.f44054a = list;
        this.f44055b = i3;
        this.f44056c = i4;
        this.f44057d = i5;
        this.f44058e = i6;
        this.f44059f = i7;
        this.f44060g = i8;
        this.f44061h = i9;
        this.f44062i = i10;
        this.f44063j = f3;
        this.f44064k = str;
    }

    /* JADX INFO: renamed from: a */
    public static HevcConfig m37295a(ParsableByteArray parsableByteArray) throws ParserException {
        try {
            parsableByteArray.m32853V(21);
            int iM32839H = parsableByteArray.m32839H() & 3;
            int iM32839H2 = parsableByteArray.m32839H();
            int iM32858f = parsableByteArray.m32858f();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iM32839H2; i5++) {
                parsableByteArray.m32853V(1);
                int iM32845N = parsableByteArray.m32845N();
                for (int i6 = 0; i6 < iM32845N; i6++) {
                    int iM32845N2 = parsableByteArray.m32845N();
                    i4 += iM32845N2 + 4;
                    parsableByteArray.m32853V(iM32845N2);
                }
            }
            parsableByteArray.m32852U(iM32858f);
            byte[] bArr = new byte[i4];
            String strM32673c = null;
            int i7 = 0;
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            float f3 = 1.0f;
            while (i7 < iM32839H2) {
                int iM32839H3 = parsableByteArray.m32839H() & 63;
                int iM32845N3 = parsableByteArray.m32845N();
                int i16 = 0;
                while (i16 < iM32845N3) {
                    int iM32845N4 = parsableByteArray.m32845N();
                    byte[] bArr2 = NalUnitUtil.f39981a;
                    int i17 = iM32839H2;
                    System.arraycopy(bArr2, i3, bArr, i8, bArr2.length);
                    int length = i8 + bArr2.length;
                    System.arraycopy(parsableByteArray.m32857e(), parsableByteArray.m32858f(), bArr, length, iM32845N4);
                    if (iM32839H3 == 33 && i16 == 0) {
                        NalUnitUtil.H265SpsData h265SpsDataM33076h = NalUnitUtil.m33076h(bArr, length, length + iM32845N4);
                        int i18 = h265SpsDataM33076h.f39995k;
                        i10 = h265SpsDataM33076h.f39996l;
                        i11 = h265SpsDataM33076h.f39990f + 8;
                        i12 = h265SpsDataM33076h.f39991g + 8;
                        int i19 = h265SpsDataM33076h.f39998n;
                        int i20 = h265SpsDataM33076h.f39999o;
                        int i21 = h265SpsDataM33076h.f40000p;
                        float f4 = h265SpsDataM33076h.f39997m;
                        i9 = i18;
                        strM32673c = CodecSpecificDataUtil.m32673c(h265SpsDataM33076h.f39985a, h265SpsDataM33076h.f39986b, h265SpsDataM33076h.f39987c, h265SpsDataM33076h.f39988d, h265SpsDataM33076h.f39992h, h265SpsDataM33076h.f39993i);
                        i14 = i20;
                        i13 = i19;
                        f3 = f4;
                        i15 = i21;
                    }
                    i8 = length + iM32845N4;
                    parsableByteArray.m32853V(iM32845N4);
                    i16++;
                    iM32839H2 = i17;
                    iM32839H3 = iM32839H3;
                    iM32845N3 = iM32845N3;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new HevcConfig(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iM32839H + 1, i9, i10, i11, i12, i13, i14, i15, f3, strM32673c);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ParserException.m32133a("Error parsing HEVC config", e3);
        }
    }
}
