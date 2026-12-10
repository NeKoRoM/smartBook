package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class HevcConfig {

    /* JADX INFO: renamed from: a */
    public final List f80723a;

    /* JADX INFO: renamed from: b */
    public final int f80724b;

    /* JADX INFO: renamed from: c */
    public final int f80725c;

    /* JADX INFO: renamed from: d */
    public final int f80726d;

    /* JADX INFO: renamed from: e */
    public final int f80727e;

    /* JADX INFO: renamed from: f */
    public final int f80728f;

    /* JADX INFO: renamed from: g */
    public final int f80729g;

    /* JADX INFO: renamed from: h */
    public final float f80730h;

    /* JADX INFO: renamed from: i */
    public final String f80731i;

    private HevcConfig(List list, int i3, int i4, int i5, int i6, int i7, int i8, float f3, String str) {
        this.f80723a = list;
        this.f80724b = i3;
        this.f80725c = i4;
        this.f80726d = i5;
        this.f80727e = i6;
        this.f80728f = i7;
        this.f80729g = i8;
        this.f80730h = f3;
        this.f80731i = str;
    }

    /* JADX INFO: renamed from: a */
    public static HevcConfig m74160a(ParsableByteArray parsableByteArray) throws ParserException {
        try {
            parsableByteArray.m73854V(21);
            int iM73840H = parsableByteArray.m73840H() & 3;
            int iM73840H2 = parsableByteArray.m73840H();
            int iM73859f = parsableByteArray.m73859f();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iM73840H2; i5++) {
                parsableByteArray.m73854V(1);
                int iM73846N = parsableByteArray.m73846N();
                for (int i6 = 0; i6 < iM73846N; i6++) {
                    int iM73846N2 = parsableByteArray.m73846N();
                    i4 += iM73846N2 + 4;
                    parsableByteArray.m73854V(iM73846N2);
                }
            }
            parsableByteArray.m73853U(iM73859f);
            byte[] bArr = new byte[i4];
            String strM73615c = null;
            int i7 = 0;
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            float f3 = 1.0f;
            while (i7 < iM73840H2) {
                int iM73840H3 = parsableByteArray.m73840H() & 63;
                int iM73846N3 = parsableByteArray.m73846N();
                int i14 = 0;
                while (i14 < iM73846N3) {
                    int iM73846N4 = parsableByteArray.m73846N();
                    byte[] bArr2 = NalUnitUtil.f80517a;
                    int i15 = iM73840H2;
                    System.arraycopy(bArr2, i3, bArr, i8, bArr2.length);
                    int length = i8 + bArr2.length;
                    System.arraycopy(parsableByteArray.m73858e(), parsableByteArray.m73859f(), bArr, length, iM73846N4);
                    if (iM73840H3 == 33 && i14 == 0) {
                        NalUnitUtil.H265SpsData h265SpsDataM73792h = NalUnitUtil.m73792h(bArr, length, length + iM73846N4);
                        int i16 = h265SpsDataM73792h.f80531k;
                        i10 = h265SpsDataM73792h.f80532l;
                        i11 = h265SpsDataM73792h.f80534n;
                        int i17 = h265SpsDataM73792h.f80535o;
                        int i18 = h265SpsDataM73792h.f80536p;
                        float f4 = h265SpsDataM73792h.f80533m;
                        i9 = i16;
                        strM73615c = CodecSpecificDataUtil.m73615c(h265SpsDataM73792h.f80521a, h265SpsDataM73792h.f80522b, h265SpsDataM73792h.f80523c, h265SpsDataM73792h.f80524d, h265SpsDataM73792h.f80528h, h265SpsDataM73792h.f80529i);
                        i13 = i18;
                        i12 = i17;
                        f3 = f4;
                    }
                    i8 = length + iM73846N4;
                    parsableByteArray.m73854V(iM73846N4);
                    i14++;
                    iM73840H2 = i15;
                    iM73840H3 = iM73840H3;
                    iM73846N3 = iM73846N3;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new HevcConfig(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iM73840H + 1, i9, i10, i11, i12, i13, f3, strM73615c);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ParserException.m67974a("Error parsing HEVC config", e3);
        }
    }
}
