package androidx.media3.container;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class NalUnitUtil {

    /* JADX INFO: renamed from: a */
    public static final byte[] f39981a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f39982b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    private static final Object f39983c = new Object();

    /* JADX INFO: renamed from: d */
    private static int[] f39984d = new int[10];

    public static final class H265SpsData {

        /* JADX INFO: renamed from: a */
        public final int f39985a;

        /* JADX INFO: renamed from: b */
        public final boolean f39986b;

        /* JADX INFO: renamed from: c */
        public final int f39987c;

        /* JADX INFO: renamed from: d */
        public final int f39988d;

        /* JADX INFO: renamed from: e */
        public final int f39989e;

        /* JADX INFO: renamed from: f */
        public final int f39990f;

        /* JADX INFO: renamed from: g */
        public final int f39991g;

        /* JADX INFO: renamed from: h */
        public final int[] f39992h;

        /* JADX INFO: renamed from: i */
        public final int f39993i;

        /* JADX INFO: renamed from: j */
        public final int f39994j;

        /* JADX INFO: renamed from: k */
        public final int f39995k;

        /* JADX INFO: renamed from: l */
        public final int f39996l;

        /* JADX INFO: renamed from: m */
        public final float f39997m;

        /* JADX INFO: renamed from: n */
        public final int f39998n;

        /* JADX INFO: renamed from: o */
        public final int f39999o;

        /* JADX INFO: renamed from: p */
        public final int f40000p;

        public H265SpsData(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int[] iArr, int i9, int i10, int i11, int i12, float f3, int i13, int i14, int i15) {
            this.f39985a = i3;
            this.f39986b = z2;
            this.f39987c = i4;
            this.f39988d = i5;
            this.f39989e = i6;
            this.f39990f = i7;
            this.f39991g = i8;
            this.f39992h = iArr;
            this.f39993i = i9;
            this.f39994j = i10;
            this.f39995k = i11;
            this.f39996l = i12;
            this.f39997m = f3;
            this.f39998n = i13;
            this.f39999o = i14;
            this.f40000p = i15;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class PpsData {

        /* JADX INFO: renamed from: a */
        public final int f40001a;

        /* JADX INFO: renamed from: b */
        public final int f40002b;

        /* JADX INFO: renamed from: c */
        public final boolean f40003c;

        public PpsData(int i3, int i4, boolean z2) {
            this.f40001a = i3;
            this.f40002b = i4;
            this.f40003c = z2;
        }
    }

    public static final class SpsData {

        /* JADX INFO: renamed from: a */
        public final int f40004a;

        /* JADX INFO: renamed from: b */
        public final int f40005b;

        /* JADX INFO: renamed from: c */
        public final int f40006c;

        /* JADX INFO: renamed from: d */
        public final int f40007d;

        /* JADX INFO: renamed from: e */
        public final int f40008e;

        /* JADX INFO: renamed from: f */
        public final int f40009f;

        /* JADX INFO: renamed from: g */
        public final int f40010g;

        /* JADX INFO: renamed from: h */
        public final float f40011h;

        /* JADX INFO: renamed from: i */
        public final int f40012i;

        /* JADX INFO: renamed from: j */
        public final int f40013j;

        /* JADX INFO: renamed from: k */
        public final boolean f40014k;

        /* JADX INFO: renamed from: l */
        public final boolean f40015l;

        /* JADX INFO: renamed from: m */
        public final int f40016m;

        /* JADX INFO: renamed from: n */
        public final int f40017n;

        /* JADX INFO: renamed from: o */
        public final int f40018o;

        /* JADX INFO: renamed from: p */
        public final boolean f40019p;

        /* JADX INFO: renamed from: q */
        public final int f40020q;

        /* JADX INFO: renamed from: r */
        public final int f40021r;

        /* JADX INFO: renamed from: s */
        public final int f40022s;

        public SpsData(int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f3, int i10, int i11, boolean z2, boolean z3, int i12, int i13, int i14, boolean z4, int i15, int i16, int i17) {
            this.f40004a = i3;
            this.f40005b = i4;
            this.f40006c = i5;
            this.f40007d = i6;
            this.f40008e = i7;
            this.f40009f = i8;
            this.f40010g = i9;
            this.f40011h = f3;
            this.f40012i = i10;
            this.f40013j = i11;
            this.f40014k = z2;
            this.f40015l = z3;
            this.f40016m = i12;
            this.f40017n = i13;
            this.f40018o = i14;
            this.f40019p = z4;
            this.f40020q = i15;
            this.f40021r = i16;
            this.f40022s = i17;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33069a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m33070b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = i3 + 1;
            if (i5 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i6 = byteBuffer.get(i3) & 255;
            if (i4 == 3) {
                if (i6 == 1 && (byteBuffer.get(i5) & Ascii.f52492US) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i3 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i6 == 0) {
                i4++;
            }
            if (i6 != 0) {
                i4 = 0;
            }
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m33071c(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5 = i4 - i3;
        Assertions.m32646g(i5 >= 0);
        if (i5 == 0) {
            return i4;
        }
        if (zArr[0]) {
            m33069a(zArr);
            return i3 - 3;
        }
        if (i5 > 1 && zArr[1] && bArr[i3] == 1) {
            m33069a(zArr);
            return i3 - 2;
        }
        if (i5 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            m33069a(zArr);
            return i3 - 1;
        }
        int i6 = i4 - 1;
        int i7 = i3 + 2;
        while (i7 < i6) {
            byte b3 = bArr[i7];
            if ((b3 & 254) == 0) {
                int i8 = i7 - 2;
                if (bArr[i8] == 0 && bArr[i7 - 1] == 0 && b3 == 1) {
                    m33069a(zArr);
                    return i8;
                }
                i7 -= 2;
            }
            i7 += 3;
        }
        zArr[0] = i5 <= 2 ? !(i5 != 2 ? !(zArr[1] && bArr[i6] == 1) : !(zArr[2] && bArr[i4 + (-2)] == 0 && bArr[i6] == 1)) : bArr[i4 + (-3)] == 0 && bArr[i4 + (-2)] == 0 && bArr[i6] == 1;
        zArr[1] = i5 <= 1 ? zArr[2] && bArr[i6] == 0 : bArr[i4 + (-2)] == 0 && bArr[i6] == 0;
        zArr[2] = bArr[i6] == 0;
        return i4;
    }

    /* JADX INFO: renamed from: d */
    private static int m33072d(byte[] bArr, int i3, int i4) {
        while (i3 < i4 - 2) {
            if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: e */
    public static int m33073e(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 126) >> 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m33074f(byte[] bArr, int i3) {
        return bArr[i3 + 3] & Ascii.f52492US;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m33075g(String str, byte b3) {
        if ("video/avc".equals(str) && (b3 & Ascii.f52492US) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b3 & 126) >> 1) == 39;
    }

    /* JADX INFO: renamed from: h */
    public static H265SpsData m33076h(byte[] bArr, int i3, int i4) {
        return m33077i(bArr, i3 + 2, i4);
    }

    /* JADX INFO: renamed from: i */
    public static H265SpsData m33077i(byte[] bArr, int i3, int i4) {
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        int iM31789l;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        parsableNalUnitBitArray.m33097l(4);
        int iM33092e = parsableNalUnitBitArray.m33092e(3);
        parsableNalUnitBitArray.m33096k();
        int iM33092e2 = parsableNalUnitBitArray.m33092e(2);
        boolean zM33091d = parsableNalUnitBitArray.m33091d();
        int iM33092e3 = parsableNalUnitBitArray.m33092e(5);
        int i9 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (parsableNalUnitBitArray.m33091d()) {
                i9 |= 1 << i10;
            }
        }
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = parsableNalUnitBitArray.m33092e(8);
        }
        int iM33092e4 = parsableNalUnitBitArray.m33092e(8);
        int i12 = 0;
        for (int i13 = 0; i13 < iM33092e; i13++) {
            if (parsableNalUnitBitArray.m33091d()) {
                i12 += 89;
            }
            if (parsableNalUnitBitArray.m33091d()) {
                i12 += 8;
            }
        }
        parsableNalUnitBitArray.m33097l(i12);
        if (iM33092e > 0) {
            parsableNalUnitBitArray.m33097l((8 - iM33092e) * 2);
        }
        int iM33094h = parsableNalUnitBitArray.m33094h();
        int iM33094h2 = parsableNalUnitBitArray.m33094h();
        if (iM33094h2 == 3) {
            parsableNalUnitBitArray.m33096k();
        }
        int iM33094h3 = parsableNalUnitBitArray.m33094h();
        int iM33094h4 = parsableNalUnitBitArray.m33094h();
        if (parsableNalUnitBitArray.m33091d()) {
            int iM33094h5 = parsableNalUnitBitArray.m33094h();
            int iM33094h6 = parsableNalUnitBitArray.m33094h();
            int iM33094h7 = parsableNalUnitBitArray.m33094h();
            int iM33094h8 = parsableNalUnitBitArray.m33094h();
            iM33094h3 -= ((iM33094h2 == 1 || iM33094h2 == 2) ? 2 : 1) * (iM33094h5 + iM33094h6);
            iM33094h4 -= (iM33094h2 == 1 ? 2 : 1) * (iM33094h7 + iM33094h8);
        }
        int i14 = iM33094h4;
        int i15 = iM33094h3;
        int i16 = i14;
        int iM33094h9 = parsableNalUnitBitArray.m33094h();
        int iM33094h10 = parsableNalUnitBitArray.m33094h();
        int iM33094h11 = parsableNalUnitBitArray.m33094h();
        for (int i17 = parsableNalUnitBitArray.m33091d() ? 0 : iM33092e; i17 <= iM33092e; i17++) {
            parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33094h();
        }
        parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33094h();
        if (parsableNalUnitBitArray.m33091d() && parsableNalUnitBitArray.m33091d()) {
            m33082n(parsableNalUnitBitArray);
        }
        parsableNalUnitBitArray.m33097l(2);
        if (parsableNalUnitBitArray.m33091d()) {
            parsableNalUnitBitArray.m33097l(8);
            parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33096k();
        }
        m33084p(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.m33091d()) {
            int iM33094h12 = parsableNalUnitBitArray.m33094h();
            for (int i18 = 0; i18 < iM33094h12; i18++) {
                parsableNalUnitBitArray.m33097l(iM33094h11 + 5);
            }
        }
        parsableNalUnitBitArray.m33097l(2);
        int iM31788k = -1;
        float f4 = 1.0f;
        if (parsableNalUnitBitArray.m33091d()) {
            if (parsableNalUnitBitArray.m33091d()) {
                int iM33092e5 = parsableNalUnitBitArray.m33092e(8);
                if (iM33092e5 == 255) {
                    int iM33092e6 = parsableNalUnitBitArray.m33092e(16);
                    int iM33092e7 = parsableNalUnitBitArray.m33092e(16);
                    if (iM33092e6 != 0 && iM33092e7 != 0) {
                        f4 = iM33092e6 / iM33092e7;
                    }
                } else {
                    float[] fArr = f39982b;
                    if (iM33092e5 < fArr.length) {
                        f4 = fArr[iM33092e5];
                    } else {
                        Log.m32767i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM33092e5);
                    }
                }
            }
            if (parsableNalUnitBitArray.m33091d()) {
                parsableNalUnitBitArray.m33096k();
            }
            if (parsableNalUnitBitArray.m33091d()) {
                parsableNalUnitBitArray.m33097l(3);
                i7 = parsableNalUnitBitArray.m33091d() ? 1 : 2;
                if (parsableNalUnitBitArray.m33091d()) {
                    int iM33092e8 = parsableNalUnitBitArray.m33092e(8);
                    int iM33092e9 = parsableNalUnitBitArray.m33092e(8);
                    parsableNalUnitBitArray.m33097l(8);
                    iM31788k = ColorInfo.m31788k(iM33092e8);
                    iM31789l = ColorInfo.m31789l(iM33092e9);
                } else {
                    iM31789l = -1;
                }
            } else {
                iM31789l = -1;
                i7 = -1;
            }
            if (parsableNalUnitBitArray.m33091d()) {
                parsableNalUnitBitArray.m33094h();
                parsableNalUnitBitArray.m33094h();
            }
            parsableNalUnitBitArray.m33096k();
            if (parsableNalUnitBitArray.m33091d()) {
                i16 *= 2;
            }
            i8 = iM31789l;
            i6 = iM31788k;
            f3 = f4;
            i5 = i16;
        } else {
            i5 = i16;
            f3 = 1.0f;
            i6 = -1;
            i7 = -1;
            i8 = -1;
        }
        return new H265SpsData(iM33092e2, zM33091d, iM33092e3, i9, iM33094h2, iM33094h9, iM33094h10, iArr, iM33092e4, iM33094h, i15, i5, f3, i6, i7, i8);
    }

    /* JADX INFO: renamed from: j */
    public static PpsData m33078j(byte[] bArr, int i3, int i4) {
        return m33079k(bArr, i3 + 1, i4);
    }

    /* JADX INFO: renamed from: k */
    public static PpsData m33079k(byte[] bArr, int i3, int i4) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        int iM33094h = parsableNalUnitBitArray.m33094h();
        int iM33094h2 = parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33096k();
        return new PpsData(iM33094h, iM33094h2, parsableNalUnitBitArray.m33091d());
    }

    /* JADX INFO: renamed from: l */
    public static SpsData m33080l(byte[] bArr, int i3, int i4) {
        return m33081m(bArr, i3 + 1, i4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x014d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x0165  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:89:0x0184  */
    /* JADX WARN: Code duplicated, block: B:92:0x018d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x019a  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bf  */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x0168, please report this as an issue */
    /* JADX INFO: renamed from: m */
    public static SpsData m33081m(byte[] bArr, int i3, int i4) {
        int iM33094h;
        boolean z2;
        int i5;
        int i6;
        int iM33094h2;
        boolean z3;
        boolean zM33091d;
        int i7;
        int i8;
        float f3;
        int iM31789l;
        float f4;
        int i9;
        int iM31788k;
        int i10;
        int iM33092e;
        float[] fArr;
        int iM33092e2;
        int iM33092e3;
        int i11;
        int i12;
        int i13;
        int i14;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        int iM33092e4 = parsableNalUnitBitArray.m33092e(8);
        int iM33092e5 = parsableNalUnitBitArray.m33092e(8);
        int iM33092e6 = parsableNalUnitBitArray.m33092e(8);
        int iM33094h3 = parsableNalUnitBitArray.m33094h();
        if (iM33092e4 == 100 || iM33092e4 == 110 || iM33092e4 == 122 || iM33092e4 == 244 || iM33092e4 == 44 || iM33092e4 == 83 || iM33092e4 == 86 || iM33092e4 == 118 || iM33092e4 == 128 || iM33092e4 == 138) {
            iM33094h = parsableNalUnitBitArray.m33094h();
            boolean zM33091d2 = iM33094h == 3 ? parsableNalUnitBitArray.m33091d() : false;
            int iM33094h4 = parsableNalUnitBitArray.m33094h();
            int iM33094h5 = parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33096k();
            if (parsableNalUnitBitArray.m33091d()) {
                int i15 = iM33094h != 3 ? 8 : 12;
                int i16 = 0;
                while (i16 < i15) {
                    if (parsableNalUnitBitArray.m33091d()) {
                        m33083o(parsableNalUnitBitArray, i16 < 6 ? 16 : 64);
                    }
                    i16++;
                }
            }
            z2 = zM33091d2;
            i5 = iM33094h4;
            i6 = iM33094h5;
        } else {
            iM33094h = 1;
            i5 = 0;
            i6 = 0;
            z2 = false;
        }
        int iM33094h6 = parsableNalUnitBitArray.m33094h() + 4;
        int iM33094h7 = parsableNalUnitBitArray.m33094h();
        if (iM33094h7 != 0) {
            if (iM33094h7 == 1) {
                boolean zM33091d3 = parsableNalUnitBitArray.m33091d();
                parsableNalUnitBitArray.m33093g();
                parsableNalUnitBitArray.m33093g();
                long jM33094h = parsableNalUnitBitArray.m33094h();
                z3 = zM33091d3;
                for (int i17 = 0; i17 < jM33094h; i17++) {
                    parsableNalUnitBitArray.m33094h();
                }
                iM33094h2 = 0;
            } else {
                iM33094h2 = 0;
            }
            int iM33094h8 = parsableNalUnitBitArray.m33094h();
            parsableNalUnitBitArray.m33096k();
            int iM33094h9 = parsableNalUnitBitArray.m33094h() + 1;
            int iM33094h10 = parsableNalUnitBitArray.m33094h() + 1;
            zM33091d = parsableNalUnitBitArray.m33091d();
            int i18 = (2 - (zM33091d ? 1 : 0)) * iM33094h10;
            if (!zM33091d) {
                parsableNalUnitBitArray.m33096k();
            }
            parsableNalUnitBitArray.m33096k();
            i7 = iM33094h9 * 16;
            i8 = i18 * 16;
            if (parsableNalUnitBitArray.m33091d()) {
                int iM33094h11 = parsableNalUnitBitArray.m33094h();
                int iM33094h12 = parsableNalUnitBitArray.m33094h();
                int iM33094h13 = parsableNalUnitBitArray.m33094h();
                int iM33094h14 = parsableNalUnitBitArray.m33094h();
                if (iM33094h == 0) {
                    i14 = 2 - (zM33091d ? 1 : 0);
                    i12 = 1;
                } else {
                    if (iM33094h == 3) {
                        i11 = 1;
                        i12 = 1;
                    } else {
                        i11 = 1;
                        i12 = 2;
                    }
                    if (iM33094h == i11) {
                        i13 = 2;
                    } else {
                        i13 = 1;
                    }
                    i14 = i13 * (2 - (zM33091d ? 1 : 0));
                }
                i7 -= (iM33094h11 + iM33094h12) * i12;
                i8 -= (iM33094h13 + iM33094h14) * i14;
            } else {
                iM33094h7 = iM33094h7;
            }
            f3 = 1.0f;
            if (parsableNalUnitBitArray.m33091d()) {
                if (parsableNalUnitBitArray.m33091d()) {
                    iM33092e = parsableNalUnitBitArray.m33092e(8);
                    if (iM33092e == 255) {
                        iM33092e2 = parsableNalUnitBitArray.m33092e(16);
                        iM33092e3 = parsableNalUnitBitArray.m33092e(16);
                        if (iM33092e2 != 0 && iM33092e3 != 0) {
                            f3 = iM33092e2 / iM33092e3;
                        }
                    } else {
                        fArr = f39982b;
                        if (iM33092e < fArr.length) {
                            f3 = fArr[iM33092e];
                        } else {
                            Log.m32767i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM33092e);
                        }
                    }
                }
                if (parsableNalUnitBitArray.m33091d()) {
                    parsableNalUnitBitArray.m33096k();
                }
                if (parsableNalUnitBitArray.m33091d()) {
                    parsableNalUnitBitArray.m33097l(3);
                    if (parsableNalUnitBitArray.m33091d()) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    if (parsableNalUnitBitArray.m33091d()) {
                        int iM33092e7 = parsableNalUnitBitArray.m33092e(8);
                        int iM33092e8 = parsableNalUnitBitArray.m33092e(8);
                        parsableNalUnitBitArray.m33097l(8);
                        iM31788k = ColorInfo.m31788k(iM33092e7);
                        iM31789l = ColorInfo.m31789l(iM33092e8);
                        i9 = i10;
                        f4 = f3;
                    } else {
                        i9 = i10;
                        f4 = f3;
                        iM31789l = -1;
                        iM31788k = -1;
                    }
                } else {
                    f4 = f3;
                    iM31789l = -1;
                }
                return new SpsData(iM33092e4, iM33092e5, iM33092e6, iM33094h3, iM33094h8, i7, i8, f4, i5, i6, z2, zM33091d, iM33094h6, iM33094h7, iM33094h2, z3, iM31788k, i9, iM31789l);
            }
            iM31789l = -1;
            f4 = 1.0f;
            i9 = -1;
            iM31788k = -1;
            return new SpsData(iM33092e4, iM33092e5, iM33092e6, iM33094h3, iM33094h8, i7, i8, f4, i5, i6, z2, zM33091d, iM33094h6, iM33094h7, iM33094h2, z3, iM31788k, i9, iM31789l);
        }
        iM33094h2 = parsableNalUnitBitArray.m33094h() + 4;
        z3 = false;
        int iM33094h15 = parsableNalUnitBitArray.m33094h();
        parsableNalUnitBitArray.m33096k();
        int iM33094h16 = parsableNalUnitBitArray.m33094h() + 1;
        int iM33094h17 = parsableNalUnitBitArray.m33094h() + 1;
        zM33091d = parsableNalUnitBitArray.m33091d();
        int i19 = (2 - (zM33091d ? 1 : 0)) * iM33094h17;
        if (!zM33091d) {
            parsableNalUnitBitArray.m33096k();
        }
        parsableNalUnitBitArray.m33096k();
        i7 = iM33094h16 * 16;
        i8 = i19 * 16;
        if (parsableNalUnitBitArray.m33091d()) {
            int iM33094h18 = parsableNalUnitBitArray.m33094h();
            int iM33094h19 = parsableNalUnitBitArray.m33094h();
            int iM33094h110 = parsableNalUnitBitArray.m33094h();
            int iM33094h111 = parsableNalUnitBitArray.m33094h();
            if (iM33094h == 0) {
                i14 = 2 - (zM33091d ? 1 : 0);
                i12 = 1;
            } else {
                if (iM33094h == 3) {
                    i11 = 1;
                    i12 = 1;
                } else {
                    i11 = 1;
                    i12 = 2;
                }
                if (iM33094h == i11) {
                    i13 = 2;
                } else {
                    i13 = 1;
                }
                i14 = i13 * (2 - (zM33091d ? 1 : 0));
            }
            i7 -= (iM33094h18 + iM33094h19) * i12;
            i8 -= (iM33094h110 + iM33094h111) * i14;
        } else {
            iM33094h7 = iM33094h7;
        }
        f3 = 1.0f;
        if (parsableNalUnitBitArray.m33091d()) {
            if (parsableNalUnitBitArray.m33091d()) {
                iM33092e = parsableNalUnitBitArray.m33092e(8);
                if (iM33092e == 255) {
                    iM33092e2 = parsableNalUnitBitArray.m33092e(16);
                    iM33092e3 = parsableNalUnitBitArray.m33092e(16);
                    if (iM33092e2 != 0) {
                        f3 = iM33092e2 / iM33092e3;
                    }
                } else {
                    fArr = f39982b;
                    if (iM33092e < fArr.length) {
                        f3 = fArr[iM33092e];
                    } else {
                        Log.m32767i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM33092e);
                    }
                }
            }
            if (parsableNalUnitBitArray.m33091d()) {
                parsableNalUnitBitArray.m33096k();
            }
            if (parsableNalUnitBitArray.m33091d()) {
                parsableNalUnitBitArray.m33097l(3);
                if (parsableNalUnitBitArray.m33091d()) {
                    i10 = 1;
                } else {
                    i10 = 2;
                }
                if (parsableNalUnitBitArray.m33091d()) {
                    int iM33092e9 = parsableNalUnitBitArray.m33092e(8);
                    int iM33092e10 = parsableNalUnitBitArray.m33092e(8);
                    parsableNalUnitBitArray.m33097l(8);
                    iM31788k = ColorInfo.m31788k(iM33092e9);
                    iM31789l = ColorInfo.m31789l(iM33092e10);
                    i9 = i10;
                    f4 = f3;
                } else {
                    i9 = i10;
                    f4 = f3;
                    iM31789l = -1;
                    iM31788k = -1;
                }
            } else {
                f4 = f3;
                iM31789l = -1;
            }
            return new SpsData(iM33092e4, iM33092e5, iM33092e6, iM33094h3, iM33094h15, i7, i8, f4, i5, i6, z2, zM33091d, iM33094h6, iM33094h7, iM33094h2, z3, iM31788k, i9, iM31789l);
        }
        iM31789l = -1;
        f4 = 1.0f;
        i9 = -1;
        iM31788k = -1;
        return new SpsData(iM33092e4, iM33092e5, iM33092e6, iM33094h3, iM33094h15, i7, i8, f4, i5, i6, z2, zM33091d, iM33094h6, iM33094h7, iM33094h2, z3, iM31788k, i9, iM31789l);
    }

    /* JADX INFO: renamed from: n */
    private static void m33082n(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = 0;
            while (i4 < 6) {
                int i5 = 1;
                if (parsableNalUnitBitArray.m33091d()) {
                    int iMin = Math.min(64, 1 << ((i3 << 1) + 4));
                    if (i3 > 1) {
                        parsableNalUnitBitArray.m33093g();
                    }
                    for (int i6 = 0; i6 < iMin; i6++) {
                        parsableNalUnitBitArray.m33093g();
                    }
                } else {
                    parsableNalUnitBitArray.m33094h();
                }
                if (i3 == 3) {
                    i5 = 3;
                }
                i4 += i5;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m33083o(ParsableNalUnitBitArray parsableNalUnitBitArray, int i3) {
        int iM33093g = 8;
        int i4 = 8;
        for (int i5 = 0; i5 < i3; i5++) {
            if (iM33093g != 0) {
                iM33093g = ((parsableNalUnitBitArray.m33093g() + i4) + 256) % 256;
            }
            if (iM33093g != 0) {
                i4 = iM33093g;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m33084p(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int iM33094h = parsableNalUnitBitArray.m33094h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < iM33094h; i5++) {
            if (i5 == 0 || !parsableNalUnitBitArray.m33091d()) {
                int iM33094h2 = parsableNalUnitBitArray.m33094h();
                int iM33094h3 = parsableNalUnitBitArray.m33094h();
                int[] iArr2 = new int[iM33094h2];
                int i6 = 0;
                while (i6 < iM33094h2) {
                    iArr2[i6] = (i6 > 0 ? iArr2[i6 - 1] : 0) - (parsableNalUnitBitArray.m33094h() + 1);
                    parsableNalUnitBitArray.m33096k();
                    i6++;
                }
                int[] iArr3 = new int[iM33094h3];
                int i7 = 0;
                while (i7 < iM33094h3) {
                    iArr3[i7] = (i7 > 0 ? iArr3[i7 - 1] : 0) + parsableNalUnitBitArray.m33094h() + 1;
                    parsableNalUnitBitArray.m33096k();
                    i7++;
                }
                i3 = iM33094h2;
                iArr = iArr2;
                i4 = iM33094h3;
                iArrCopyOf = iArr3;
            } else {
                int i8 = i3 + i4;
                int iM33094h4 = (1 - ((parsableNalUnitBitArray.m33091d() ? 1 : 0) * 2)) * (parsableNalUnitBitArray.m33094h() + 1);
                int i9 = i8 + 1;
                boolean[] zArr = new boolean[i9];
                for (int i10 = 0; i10 <= i8; i10++) {
                    if (parsableNalUnitBitArray.m33091d()) {
                        zArr[i10] = true;
                    } else {
                        zArr[i10] = parsableNalUnitBitArray.m33091d();
                    }
                }
                int[] iArr4 = new int[i9];
                int[] iArr5 = new int[i9];
                int i11 = 0;
                for (int i12 = i4 - 1; i12 >= 0; i12--) {
                    int i13 = iArrCopyOf[i12] + iM33094h4;
                    if (i13 < 0 && zArr[i3 + i12]) {
                        iArr4[i11] = i13;
                        i11++;
                    }
                }
                if (iM33094h4 < 0 && zArr[i8]) {
                    iArr4[i11] = iM33094h4;
                    i11++;
                }
                for (int i14 = 0; i14 < i3; i14++) {
                    int i15 = iArr[i14] + iM33094h4;
                    if (i15 < 0 && zArr[i14]) {
                        iArr4[i11] = i15;
                        i11++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i11);
                int i16 = 0;
                for (int i17 = i3 - 1; i17 >= 0; i17--) {
                    int i18 = iArr[i17] + iM33094h4;
                    if (i18 > 0 && zArr[i17]) {
                        iArr5[i16] = i18;
                        i16++;
                    }
                }
                if (iM33094h4 > 0 && zArr[i8]) {
                    iArr5[i16] = iM33094h4;
                    i16++;
                }
                for (int i19 = 0; i19 < i4; i19++) {
                    int i20 = iArrCopyOf[i19] + iM33094h4;
                    if (i20 > 0 && zArr[i3 + i19]) {
                        iArr5[i16] = i20;
                        i16++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i16);
                iArr = iArrCopyOf2;
                i3 = i11;
                i4 = i16;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m33085q(byte[] bArr, int i3) {
        int i4;
        synchronized (f39983c) {
            int iM33072d = 0;
            int i5 = 0;
            while (iM33072d < i3) {
                try {
                    iM33072d = m33072d(bArr, iM33072d, i3);
                    if (iM33072d < i3) {
                        int[] iArr = f39984d;
                        if (iArr.length <= i5) {
                            f39984d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f39984d[i5] = iM33072d;
                        iM33072d += 3;
                        i5++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i4 = i3 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = f39984d[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i4 - i6);
        }
        return i4;
    }
}
