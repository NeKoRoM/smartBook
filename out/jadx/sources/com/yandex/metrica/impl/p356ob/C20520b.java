package com.yandex.metrica.impl.p356ob;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C20520b {

    /* JADX INFO: renamed from: a */
    private final byte[] f147033a;

    /* JADX INFO: renamed from: b */
    private final int f147034b;

    /* JADX INFO: renamed from: c */
    private int f147035c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a extends IOException {
        a(int i3, int i4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + i3 + " limit " + i4 + ").");
        }
    }

    private C20520b(byte[] bArr, int i3, int i4) {
        this.f147033a = bArr;
        this.f147035c = i3;
        this.f147034b = i3 + i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m131802a(int i3) {
        if (i3 >= 0) {
            return m131814b(i3);
        }
        return 10;
    }

    /* JADX INFO: renamed from: a */
    public static int m131803a(int i3, double d3) {
        return m131817c(i3) + 8;
    }

    /* JADX INFO: renamed from: a */
    public static int m131804a(int i3, int i4) {
        return m131817c(i3) + m131802a(i4);
    }

    /* JADX INFO: renamed from: a */
    public static int m131805a(int i3, long j3) {
        return m131817c(i3) + m131810a(j3);
    }

    /* JADX INFO: renamed from: a */
    public static int m131806a(int i3, AbstractC20603e abstractC20603e) {
        int iM131817c = m131817c(i3);
        int iMo130516a = abstractC20603e.mo130516a();
        abstractC20603e.f147241a = iMo130516a;
        return iM131817c + m131814b(iMo130516a) + iMo130516a;
    }

    /* JADX INFO: renamed from: a */
    public static int m131807a(int i3, String str) {
        return m131817c(i3) + m131812a(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m131808a(int i3, boolean z2) {
        return m131817c(i3) + 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m131809a(int i3, byte[] bArr) {
        return m131817c(i3) + m131814b(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public static int m131810a(long j3) {
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (((-16384) & j3) == 0) {
            return 2;
        }
        if (((-2097152) & j3) == 0) {
            return 3;
        }
        if (((-268435456) & j3) == 0) {
            return 4;
        }
        if (((-34359738368L) & j3) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j3) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j3) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j3) == 0) {
            return 8;
        }
        return (j3 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: a */
    public static int m131811a(AbstractC20603e abstractC20603e) {
        int iMo130516a = abstractC20603e.mo130516a();
        abstractC20603e.f147241a = iMo130516a;
        return m131814b(iMo130516a) + iMo130516a;
    }

    /* JADX INFO: renamed from: a */
    public static int m131812a(String str) {
        try {
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            return m131814b(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C20520b m131813a(byte[] bArr, int i3, int i4) {
        return new C20520b(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static int m131814b(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: b */
    public static int m131815b(int i3, int i4) {
        return m131817c(i3) + m131814b((i4 >> 31) ^ (i4 << 1));
    }

    /* JADX INFO: renamed from: b */
    public static int m131816b(int i3, long j3) {
        return m131817c(i3) + m131810a(j3);
    }

    /* JADX INFO: renamed from: c */
    public static int m131817c(int i3) {
        return m131814b(C20657g.m132134a(i3, 0));
    }

    /* JADX INFO: renamed from: c */
    public static int m131818c(int i3, int i4) {
        return m131817c(i3) + m131814b(i4);
    }

    /* JADX INFO: renamed from: a */
    public void m131819a() {
        if (this.f147034b - this.f147035c != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131820a(int i3, float f3) throws IOException {
        m131832e(C20657g.m132134a(i3, 5));
        int iFloatToIntBits = Float.floatToIntBits(f3);
        m131829d(iFloatToIntBits & 255);
        m131829d((iFloatToIntBits >> 8) & 255);
        m131829d((iFloatToIntBits >> 16) & 255);
        m131829d((iFloatToIntBits >> 24) & 255);
    }

    /* JADX INFO: renamed from: a */
    public void m131821a(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i3 = this.f147034b;
        int i4 = this.f147035c;
        if (i3 - i4 < length) {
            throw new a(this.f147035c, this.f147034b);
        }
        System.arraycopy(bArr, 0, this.f147033a, i4, length);
        this.f147035c += length;
    }

    /* JADX INFO: renamed from: b */
    public void m131822b(int i3, double d3) throws IOException {
        m131832e(C20657g.m132134a(i3, 1));
        long jDoubleToLongBits = Double.doubleToLongBits(d3);
        m131829d(((int) jDoubleToLongBits) & 255);
        m131829d(((int) (jDoubleToLongBits >> 8)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 16)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 24)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 32)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 40)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 48)) & 255);
        m131829d(((int) (jDoubleToLongBits >> 56)) & 255);
    }

    /* JADX INFO: renamed from: b */
    public void m131823b(int i3, AbstractC20603e abstractC20603e) throws IOException {
        m131832e(C20657g.m132134a(i3, 2));
        if (abstractC20603e.f147241a < 0) {
            abstractC20603e.f147241a = abstractC20603e.mo130516a();
        }
        m131832e(abstractC20603e.f147241a);
        abstractC20603e.mo130518a(this);
    }

    /* JADX INFO: renamed from: b */
    public void m131824b(int i3, String str) throws IOException {
        m131832e(C20657g.m132134a(i3, 2));
        byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
        m131832e(bytes.length);
        m131821a(bytes);
    }

    /* JADX INFO: renamed from: b */
    public void m131825b(int i3, boolean z2) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131829d(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public void m131826b(int i3, byte[] bArr) throws IOException {
        m131832e(C20657g.m132134a(i3, 2));
        m131832e(bArr.length);
        m131821a(bArr);
    }

    /* JADX INFO: renamed from: b */
    public void m131827b(long j3) throws IOException {
        while (((-128) & j3) != 0) {
            m131829d((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        m131829d((int) j3);
    }

    /* JADX INFO: renamed from: c */
    public void m131828c(int i3, long j3) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131827b(j3);
    }

    /* JADX INFO: renamed from: d */
    public void m131829d(int i3) throws IOException {
        byte b3 = (byte) i3;
        int i4 = this.f147035c;
        if (i4 == this.f147034b) {
            throw new a(this.f147035c, this.f147034b);
        }
        byte[] bArr = this.f147033a;
        this.f147035c = i4 + 1;
        bArr[i4] = b3;
    }

    /* JADX INFO: renamed from: d */
    public void m131830d(int i3, int i4) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        if (i4 >= 0) {
            m131832e(i4);
        } else {
            m131827b(i4);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m131831d(int i3, long j3) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131827b((j3 >> 63) ^ (j3 << 1));
    }

    /* JADX INFO: renamed from: e */
    public void m131832e(int i3) throws IOException {
        while ((i3 & (-128)) != 0) {
            m131829d((i3 & 127) | 128);
            i3 >>>= 7;
        }
        m131829d(i3);
    }

    /* JADX INFO: renamed from: e */
    public void m131833e(int i3, int i4) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131832e((i4 << 1) ^ (i4 >> 31));
    }

    /* JADX INFO: renamed from: e */
    public void m131834e(int i3, long j3) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131827b(j3);
    }

    /* JADX INFO: renamed from: f */
    public void m131835f(int i3, int i4) throws IOException {
        m131832e(C20657g.m132134a(i3, 0));
        m131832e(i4);
    }
}
