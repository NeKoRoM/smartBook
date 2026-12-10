package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.NalUnitUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class AvcConfig {

    /* JADX INFO: renamed from: a */
    public final List f43946a;

    /* JADX INFO: renamed from: b */
    public final int f43947b;

    /* JADX INFO: renamed from: c */
    public final int f43948c;

    /* JADX INFO: renamed from: d */
    public final int f43949d;

    /* JADX INFO: renamed from: e */
    public final int f43950e;

    /* JADX INFO: renamed from: f */
    public final int f43951f;

    /* JADX INFO: renamed from: g */
    public final int f43952g;

    /* JADX INFO: renamed from: h */
    public final int f43953h;

    /* JADX INFO: renamed from: i */
    public final int f43954i;

    /* JADX INFO: renamed from: j */
    public final float f43955j;

    /* JADX INFO: renamed from: k */
    public final String f43956k;

    private AvcConfig(List list, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f3, String str) {
        this.f43946a = list;
        this.f43947b = i3;
        this.f43948c = i4;
        this.f43949d = i5;
        this.f43950e = i6;
        this.f43951f = i7;
        this.f43952g = i8;
        this.f43953h = i9;
        this.f43954i = i10;
        this.f43955j = f3;
        this.f43956k = str;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m37181a(ParsableByteArray parsableByteArray) {
        int iM32845N = parsableByteArray.m32845N();
        int iM32858f = parsableByteArray.m32858f();
        parsableByteArray.m32853V(iM32845N);
        return CodecSpecificDataUtil.m32674d(parsableByteArray.m32857e(), iM32858f, iM32845N);
    }

    /* JADX INFO: renamed from: b */
    public static AvcConfig m37182b(ParsableByteArray parsableByteArray) throws ParserException {
        String strM32671a;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f3;
        try {
            parsableByteArray.m32853V(4);
            int iM32839H = (parsableByteArray.m32839H() & 3) + 1;
            if (iM32839H == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM32839H2 = parsableByteArray.m32839H() & 31;
            for (int i10 = 0; i10 < iM32839H2; i10++) {
                arrayList.add(m37181a(parsableByteArray));
            }
            int iM32839H3 = parsableByteArray.m32839H();
            for (int i11 = 0; i11 < iM32839H3; i11++) {
                arrayList.add(m37181a(parsableByteArray));
            }
            if (iM32839H2 > 0) {
                NalUnitUtil.SpsData spsDataM33080l = NalUnitUtil.m33080l((byte[]) arrayList.get(0), iM32839H, ((byte[]) arrayList.get(0)).length);
                int i12 = spsDataM33080l.f40009f;
                int i13 = spsDataM33080l.f40010g;
                int i14 = spsDataM33080l.f40012i + 8;
                int i15 = spsDataM33080l.f40013j + 8;
                int i16 = spsDataM33080l.f40020q;
                int i17 = spsDataM33080l.f40021r;
                int i18 = spsDataM33080l.f40022s;
                float f4 = spsDataM33080l.f40011h;
                strM32671a = CodecSpecificDataUtil.m32671a(spsDataM33080l.f40004a, spsDataM33080l.f40005b, spsDataM33080l.f40006c);
                i8 = i17;
                i9 = i18;
                f3 = f4;
                i5 = i14;
                i6 = i15;
                i7 = i16;
                i3 = i12;
                i4 = i13;
            } else {
                strM32671a = null;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = -1;
                f3 = 1.0f;
            }
            return new AvcConfig(arrayList, iM32839H, i3, i4, i5, i6, i7, i8, i9, f3, strM32671a);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ParserException.m32133a("Error parsing AVC config", e3);
        }
    }
}
