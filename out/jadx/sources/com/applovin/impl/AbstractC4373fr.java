package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.fr */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4373fr {

    /* JADX INFO: renamed from: com.applovin.impl.fr$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f54551a;

        /* JADX INFO: renamed from: b */
        public final int f54552b;

        /* JADX INFO: renamed from: c */
        public final long[] f54553c;

        /* JADX INFO: renamed from: d */
        public final int f54554d;

        /* JADX INFO: renamed from: e */
        public final boolean f54555e;

        public a(int i3, int i4, long[] jArr, int i5, boolean z2) {
            this.f54551a = i3;
            this.f54552b = i4;
            this.f54553c = jArr;
            this.f54554d = i5;
            this.f54555e = z2;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fr$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f54556a;

        /* JADX INFO: renamed from: b */
        public final String[] f54557b;

        /* JADX INFO: renamed from: c */
        public final int f54558c;

        public b(String str, String[] strArr, int i3) {
            this.f54556a = str;
            this.f54557b = strArr;
            this.f54558c = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fr$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final boolean f54559a;

        /* JADX INFO: renamed from: b */
        public final int f54560b;

        /* JADX INFO: renamed from: c */
        public final int f54561c;

        /* JADX INFO: renamed from: d */
        public final int f54562d;

        public c(boolean z2, int i3, int i4, int i5) {
            this.f54559a = z2;
            this.f54560b = i3;
            this.f54561c = i4;
            this.f54562d = i5;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fr$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f54563a;

        /* JADX INFO: renamed from: b */
        public final int f54564b;

        /* JADX INFO: renamed from: c */
        public final int f54565c;

        /* JADX INFO: renamed from: d */
        public final int f54566d;

        /* JADX INFO: renamed from: e */
        public final int f54567e;

        /* JADX INFO: renamed from: f */
        public final int f54568f;

        /* JADX INFO: renamed from: g */
        public final int f54569g;

        /* JADX INFO: renamed from: h */
        public final int f54570h;

        /* JADX INFO: renamed from: i */
        public final boolean f54571i;

        /* JADX INFO: renamed from: j */
        public final byte[] f54572j;

        public d(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z2, byte[] bArr) {
            this.f54563a = i3;
            this.f54564b = i4;
            this.f54565c = i5;
            this.f54566d = i6;
            this.f54567e = i7;
            this.f54568f = i8;
            this.f54569g = i9;
            this.f54570h = i10;
            this.f54571i = z2;
            this.f54572j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m48123a(int i3) {
        int i4 = 0;
        while (i3 > 0) {
            i4++;
            i3 >>>= 1;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    private static long m48124a(long j3, long j4) {
        return (long) Math.floor(Math.pow(j3, 1.0d / j4));
    }

    /* JADX INFO: renamed from: a */
    private static a m48125a(C4262cr c4262cr) throws C4250ch {
        if (c4262cr.m47021a(24) != 5653314) {
            throw C4250ch.m46849a("expected code book to start with [0x56, 0x43, 0x42] at " + c4262cr.m47022b(), null);
        }
        int iM47021a = c4262cr.m47021a(16);
        int iM47021a2 = c4262cr.m47021a(24);
        long[] jArr = new long[iM47021a2];
        boolean zM47024c = c4262cr.m47024c();
        long jM48124a = 0;
        if (zM47024c) {
            int iM47021a3 = c4262cr.m47021a(5) + 1;
            int i3 = 0;
            while (i3 < iM47021a2) {
                int iM47021a4 = c4262cr.m47021a(m48123a(iM47021a2 - i3));
                for (int i4 = 0; i4 < iM47021a4 && i3 < iM47021a2; i4++) {
                    jArr[i3] = iM47021a3;
                    i3++;
                }
                iM47021a3++;
            }
        } else {
            boolean zM47024c2 = c4262cr.m47024c();
            for (int i5 = 0; i5 < iM47021a2; i5++) {
                if (!zM47024c2) {
                    jArr[i5] = c4262cr.m47021a(5) + 1;
                } else if (c4262cr.m47024c()) {
                    jArr[i5] = c4262cr.m47021a(5) + 1;
                } else {
                    jArr[i5] = 0;
                }
            }
        }
        int iM47021a5 = c4262cr.m47021a(4);
        if (iM47021a5 > 2) {
            throw C4250ch.m46849a("lookup type greater than 2 not decodable: " + iM47021a5, null);
        }
        if (iM47021a5 == 1 || iM47021a5 == 2) {
            c4262cr.m47023b(32);
            c4262cr.m47023b(32);
            int iM47021a6 = c4262cr.m47021a(4) + 1;
            c4262cr.m47023b(1);
            if (iM47021a5 != 1) {
                jM48124a = ((long) iM47021a2) * ((long) iM47021a);
            } else if (iM47021a != 0) {
                jM48124a = m48124a(iM47021a2, iM47021a);
            }
            c4262cr.m47023b((int) (jM48124a * ((long) iM47021a6)));
        }
        return new a(iM47021a, iM47021a2, jArr, iM47021a5, zM47024c);
    }

    /* JADX INFO: renamed from: a */
    public static b m48126a(C4177ah c4177ah) {
        return m48127a(c4177ah, true, true);
    }

    /* JADX INFO: renamed from: a */
    public static b m48127a(C4177ah c4177ah, boolean z2, boolean z3) throws C4250ch {
        if (z2) {
            m48129a(3, c4177ah, false);
        }
        String strM46086c = c4177ah.m46086c((int) c4177ah.m46104p());
        int length = strM46086c.length();
        long jM46104p = c4177ah.m46104p();
        String[] strArr = new String[(int) jM46104p];
        int length2 = length + 15;
        for (int i3 = 0; i3 < jM46104p; i3++) {
            String strM46086c2 = c4177ah.m46086c((int) c4177ah.m46104p());
            strArr[i3] = strM46086c2;
            length2 = length2 + 4 + strM46086c2.length();
        }
        if (z3 && (c4177ah.m46111w() & 1) == 0) {
            throw C4250ch.m46849a("framing bit expected to be set", null);
        }
        return new b(strM46086c, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: a */
    private static void m48128a(int i3, C4262cr c4262cr) throws C4250ch {
        int iM47021a = c4262cr.m47021a(6) + 1;
        for (int i4 = 0; i4 < iM47021a; i4++) {
            int iM47021a2 = c4262cr.m47021a(16);
            if (iM47021a2 != 0) {
                AbstractC4791oc.m50447b("VorbisUtil", "mapping type other than 0 not supported: " + iM47021a2);
            } else {
                int iM47021a3 = c4262cr.m47024c() ? c4262cr.m47021a(4) + 1 : 1;
                if (c4262cr.m47024c()) {
                    int iM47021a4 = c4262cr.m47021a(8) + 1;
                    for (int i5 = 0; i5 < iM47021a4; i5++) {
                        int i6 = i3 - 1;
                        c4262cr.m47023b(m48123a(i6));
                        c4262cr.m47023b(m48123a(i6));
                    }
                }
                if (c4262cr.m47021a(2) != 0) {
                    throw C4250ch.m46849a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM47021a3 > 1) {
                    for (int i7 = 0; i7 < i3; i7++) {
                        c4262cr.m47023b(4);
                    }
                }
                for (int i8 = 0; i8 < iM47021a3; i8++) {
                    c4262cr.m47023b(8);
                    c4262cr.m47023b(8);
                    c4262cr.m47023b(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m48129a(int i3, C4177ah c4177ah, boolean z2) throws C4250ch {
        if (c4177ah.m46076a() < 7) {
            if (z2) {
                return false;
            }
            throw C4250ch.m46849a("too short header: " + c4177ah.m46076a(), null);
        }
        if (c4177ah.m46111w() != i3) {
            if (z2) {
                return false;
            }
            throw C4250ch.m46849a("expected header type " + Integer.toHexString(i3), null);
        }
        if (c4177ah.m46111w() == 118 && c4177ah.m46111w() == 111 && c4177ah.m46111w() == 114 && c4177ah.m46111w() == 98 && c4177ah.m46111w() == 105 && c4177ah.m46111w() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw C4250ch.m46849a("expected characters 'vorbis'", null);
    }

    /* JADX INFO: renamed from: a */
    public static c[] m48130a(C4177ah c4177ah, int i3) throws C4250ch {
        m48129a(5, c4177ah, false);
        int iM46111w = c4177ah.m46111w() + 1;
        C4262cr c4262cr = new C4262cr(c4177ah.m46087c());
        c4262cr.m47023b(c4177ah.m46088d() * 8);
        for (int i4 = 0; i4 < iM46111w; i4++) {
            m48125a(c4262cr);
        }
        int iM47021a = c4262cr.m47021a(6) + 1;
        for (int i5 = 0; i5 < iM47021a; i5++) {
            if (c4262cr.m47021a(16) != 0) {
                throw C4250ch.m46849a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m48132b(c4262cr);
        m48134d(c4262cr);
        m48128a(i3, c4262cr);
        c[] cVarArrM48133c = m48133c(c4262cr);
        if (c4262cr.m47024c()) {
            return cVarArrM48133c;
        }
        throw C4250ch.m46849a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: b */
    public static d m48131b(C4177ah c4177ah) throws C4250ch {
        m48129a(1, c4177ah, false);
        int iM46105q = c4177ah.m46105q();
        int iM46111w = c4177ah.m46111w();
        int iM46105q2 = c4177ah.m46105q();
        int iM46101m = c4177ah.m46101m();
        if (iM46101m <= 0) {
            iM46101m = -1;
        }
        int iM46101m2 = c4177ah.m46101m();
        if (iM46101m2 <= 0) {
            iM46101m2 = -1;
        }
        int iM46101m3 = c4177ah.m46101m();
        if (iM46101m3 <= 0) {
            iM46101m3 = -1;
        }
        int iM46111w2 = c4177ah.m46111w();
        return new d(iM46105q, iM46111w, iM46105q2, iM46101m, iM46101m2, iM46101m3, (int) Math.pow(2.0d, iM46111w2 & 15), (int) Math.pow(2.0d, (iM46111w2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (c4177ah.m46111w() & 1) > 0, Arrays.copyOf(c4177ah.m46087c(), c4177ah.m46090e()));
    }

    /* JADX INFO: renamed from: b */
    private static void m48132b(C4262cr c4262cr) throws C4250ch {
        int iM47021a = c4262cr.m47021a(6) + 1;
        for (int i3 = 0; i3 < iM47021a; i3++) {
            int iM47021a2 = c4262cr.m47021a(16);
            if (iM47021a2 == 0) {
                c4262cr.m47023b(8);
                c4262cr.m47023b(16);
                c4262cr.m47023b(16);
                c4262cr.m47023b(6);
                c4262cr.m47023b(8);
                int iM47021a3 = c4262cr.m47021a(4) + 1;
                for (int i4 = 0; i4 < iM47021a3; i4++) {
                    c4262cr.m47023b(8);
                }
            } else {
                if (iM47021a2 != 1) {
                    throw C4250ch.m46849a("floor type greater than 1 not decodable: " + iM47021a2, null);
                }
                int iM47021a4 = c4262cr.m47021a(5);
                int[] iArr = new int[iM47021a4];
                int i5 = -1;
                for (int i6 = 0; i6 < iM47021a4; i6++) {
                    int iM47021a5 = c4262cr.m47021a(4);
                    iArr[i6] = iM47021a5;
                    if (iM47021a5 > i5) {
                        i5 = iM47021a5;
                    }
                }
                int i7 = i5 + 1;
                int[] iArr2 = new int[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    iArr2[i8] = c4262cr.m47021a(3) + 1;
                    int iM47021a6 = c4262cr.m47021a(2);
                    if (iM47021a6 > 0) {
                        c4262cr.m47023b(8);
                    }
                    for (int i9 = 0; i9 < (1 << iM47021a6); i9++) {
                        c4262cr.m47023b(8);
                    }
                }
                c4262cr.m47023b(2);
                int iM47021a7 = c4262cr.m47021a(4);
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < iM47021a4; i12++) {
                    i10 += iArr2[iArr[i12]];
                    while (i11 < i10) {
                        c4262cr.m47023b(iM47021a7);
                        i11++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static c[] m48133c(C4262cr c4262cr) {
        int iM47021a = c4262cr.m47021a(6) + 1;
        c[] cVarArr = new c[iM47021a];
        for (int i3 = 0; i3 < iM47021a; i3++) {
            cVarArr[i3] = new c(c4262cr.m47024c(), c4262cr.m47021a(16), c4262cr.m47021a(16), c4262cr.m47021a(8));
        }
        return cVarArr;
    }

    /* JADX INFO: renamed from: d */
    private static void m48134d(C4262cr c4262cr) throws C4250ch {
        int iM47021a = c4262cr.m47021a(6) + 1;
        for (int i3 = 0; i3 < iM47021a; i3++) {
            if (c4262cr.m47021a(16) > 2) {
                throw C4250ch.m46849a("residueType greater than 2 is not decodable", null);
            }
            c4262cr.m47023b(24);
            c4262cr.m47023b(24);
            c4262cr.m47023b(24);
            int iM47021a2 = c4262cr.m47021a(6) + 1;
            c4262cr.m47023b(8);
            int[] iArr = new int[iM47021a2];
            for (int i4 = 0; i4 < iM47021a2; i4++) {
                iArr[i4] = ((c4262cr.m47024c() ? c4262cr.m47021a(5) : 0) * 8) + c4262cr.m47021a(3);
            }
            for (int i5 = 0; i5 < iM47021a2; i5++) {
                for (int i6 = 0; i6 < 8; i6++) {
                    if ((iArr[i5] & (1 << i6)) != 0) {
                        c4262cr.m47023b(8);
                    }
                }
            }
        }
    }
}
