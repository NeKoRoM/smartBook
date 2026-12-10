package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class AvcConfig {

    /* JADX INFO: renamed from: a */
    public final List f80646a;

    /* JADX INFO: renamed from: b */
    public final int f80647b;

    /* JADX INFO: renamed from: c */
    public final int f80648c;

    /* JADX INFO: renamed from: d */
    public final int f80649d;

    /* JADX INFO: renamed from: e */
    public final int f80650e;

    /* JADX INFO: renamed from: f */
    public final int f80651f;

    /* JADX INFO: renamed from: g */
    public final int f80652g;

    /* JADX INFO: renamed from: h */
    public final float f80653h;

    /* JADX INFO: renamed from: i */
    public final String f80654i;

    private AvcConfig(List list, int i3, int i4, int i5, int i6, int i7, int i8, float f3, String str) {
        this.f80646a = list;
        this.f80647b = i3;
        this.f80648c = i4;
        this.f80649d = i5;
        this.f80650e = i6;
        this.f80651f = i7;
        this.f80652g = i8;
        this.f80653h = f3;
        this.f80654i = str;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m74089a(ParsableByteArray parsableByteArray) {
        int iM73846N = parsableByteArray.m73846N();
        int iM73859f = parsableByteArray.m73859f();
        parsableByteArray.m73854V(iM73846N);
        return CodecSpecificDataUtil.m73616d(parsableByteArray.m73858e(), iM73859f, iM73846N);
    }

    /* JADX INFO: renamed from: b */
    public static AvcConfig m74090b(ParsableByteArray parsableByteArray) throws ParserException {
        String strM73613a;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        try {
            parsableByteArray.m73854V(4);
            int iM73840H = (parsableByteArray.m73840H() & 3) + 1;
            if (iM73840H == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM73840H2 = parsableByteArray.m73840H() & 31;
            for (int i8 = 0; i8 < iM73840H2; i8++) {
                arrayList.add(m74089a(parsableByteArray));
            }
            int iM73840H3 = parsableByteArray.m73840H();
            for (int i9 = 0; i9 < iM73840H3; i9++) {
                arrayList.add(m74089a(parsableByteArray));
            }
            if (iM73840H2 > 0) {
                NalUnitUtil.SpsData spsDataM73796l = NalUnitUtil.m73796l((byte[]) arrayList.get(0), iM73840H, ((byte[]) arrayList.get(0)).length);
                int i10 = spsDataM73796l.f80545f;
                int i11 = spsDataM73796l.f80546g;
                int i12 = spsDataM73796l.f80554o;
                int i13 = spsDataM73796l.f80555p;
                int i14 = spsDataM73796l.f80556q;
                float f4 = spsDataM73796l.f80547h;
                strM73613a = CodecSpecificDataUtil.m73613a(spsDataM73796l.f80540a, spsDataM73796l.f80541b, spsDataM73796l.f80542c);
                i6 = i13;
                i7 = i14;
                f3 = f4;
                i3 = i10;
                i4 = i11;
                i5 = i12;
            } else {
                strM73613a = null;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                f3 = 1.0f;
            }
            return new AvcConfig(arrayList, iM73840H, i3, i4, i5, i6, i7, f3, strM73613a);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ParserException.m67974a("Error parsing AVC config", e3);
        }
    }
}
