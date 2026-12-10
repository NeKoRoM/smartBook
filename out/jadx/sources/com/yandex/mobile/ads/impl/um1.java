package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
final class um1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22307qb f159300a;

    /* JADX INFO: renamed from: b */
    private final int f159301b;

    /* JADX INFO: renamed from: c */
    private final ca1 f159302c;

    /* JADX INFO: renamed from: d */
    private C22568a f159303d;

    /* JADX INFO: renamed from: e */
    private C22568a f159304e;

    /* JADX INFO: renamed from: f */
    private C22568a f159305f;

    /* JADX INFO: renamed from: g */
    private long f159306g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.um1$a */
    private static final class C22568a implements InterfaceC22307qb.a {

        /* JADX INFO: renamed from: a */
        public long f159307a;

        /* JADX INFO: renamed from: b */
        public long f159308b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public C22236pb f159309c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public C22568a f159310d;

        public C22568a(int i3, long j3) {
            m141493a(i3, j3);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22307qb.a
        /* JADX INFO: renamed from: a */
        public final C22236pb mo140017a() {
            C22236pb c22236pb = this.f159309c;
            c22236pb.getClass();
            return c22236pb;
        }

        /* JADX INFO: renamed from: a */
        public final void m141493a(int i3, long j3) {
            if (this.f159309c != null) {
                throw new IllegalStateException();
            }
            this.f159307a = j3;
            this.f159308b = j3 + ((long) i3);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22307qb.a
        @Nullable
        public final InterfaceC22307qb.a next() {
            C22568a c22568a = this.f159310d;
            if (c22568a == null || c22568a.f159309c == null) {
                return null;
            }
            return c22568a;
        }
    }

    public um1(InterfaceC22307qb interfaceC22307qb) {
        this.f159300a = interfaceC22307qb;
        int iM139249b = ((C22148nw) interfaceC22307qb).m139249b();
        this.f159301b = iM139249b;
        this.f159302c = new ca1(32);
        C22568a c22568a = new C22568a(iM139249b, 0L);
        this.f159303d = c22568a;
        this.f159304e = c22568a;
        this.f159305f = c22568a;
    }

    /* JADX INFO: renamed from: a */
    private static C22568a m141482a(C22568a c22568a, long j3, ByteBuffer byteBuffer, int i3) {
        while (j3 >= c22568a.f159308b) {
            c22568a = c22568a.f159310d;
        }
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (c22568a.f159308b - j3));
            C22236pb c22236pb = c22568a.f159309c;
            byteBuffer.put(c22236pb.f156658a, ((int) (j3 - c22568a.f159307a)) + c22236pb.f156659b, iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == c22568a.f159308b) {
                c22568a = c22568a.f159310d;
            }
        }
        return c22568a;
    }

    /* JADX INFO: renamed from: a */
    private static C22568a m141483a(C22568a c22568a, long j3, byte[] bArr, int i3) {
        while (j3 >= c22568a.f159308b) {
            c22568a = c22568a.f159310d;
        }
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (c22568a.f159308b - j3));
            C22236pb c22236pb = c22568a.f159309c;
            System.arraycopy(c22236pb.f156658a, ((int) (j3 - c22568a.f159307a)) + c22236pb.f156659b, bArr, i3 - i4, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == c22568a.f159308b) {
                c22568a = c22568a.f159310d;
            }
        }
        return c22568a;
    }

    /* JADX INFO: renamed from: a */
    private static C22568a m141484a(C22568a c22568a, C21434cw c21434cw, vm1.C22635a c22635a, ca1 ca1Var) {
        C22568a c22568aM141483a;
        int iM134788z;
        if (c21434cw.m135089i()) {
            long j3 = c22635a.f160000b;
            ca1Var.m134761c(1);
            C22568a c22568aM141483a2 = m141483a(c22568a, j3, ca1Var.m134762c(), 1);
            long j4 = j3 + 1;
            byte b3 = ca1Var.m134762c()[0];
            boolean z2 = (b3 & 128) != 0;
            int i3 = b3 & Ascii.DEL;
            C22405rs c22405rs = c21434cw.f151160c;
            byte[] bArr = c22405rs.f157965a;
            if (bArr == null) {
                c22405rs.f157965a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c22568aM141483a = m141483a(c22568aM141483a2, j4, c22405rs.f157965a, i3);
            long j5 = j4 + ((long) i3);
            if (z2) {
                ca1Var.m134761c(2);
                c22568aM141483a = m141483a(c22568aM141483a, j5, ca1Var.m134762c(), 2);
                j5 += 2;
                iM134788z = ca1Var.m134788z();
            } else {
                iM134788z = 1;
            }
            int[] iArr = c22405rs.f157968d;
            if (iArr == null || iArr.length < iM134788z) {
                iArr = new int[iM134788z];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = c22405rs.f157969e;
            if (iArr3 == null || iArr3.length < iM134788z) {
                iArr3 = new int[iM134788z];
            }
            int[] iArr4 = iArr3;
            if (z2) {
                int i4 = iM134788z * 6;
                ca1Var.m134761c(i4);
                c22568aM141483a = m141483a(c22568aM141483a, j5, ca1Var.m134762c(), i4);
                j5 += (long) i4;
                ca1Var.m134766e(0);
                for (int i5 = 0; i5 < iM134788z; i5++) {
                    iArr2[i5] = ca1Var.m134788z();
                    iArr4[i5] = ca1Var.m134786x();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = c22635a.f159999a - ((int) (j5 - c22635a.f160000b));
            }
            ty1.C22530a c22530a = c22635a.f160001c;
            int i6 = u12.f159069a;
            c22405rs.m140490a(iM134788z, iArr2, iArr4, c22530a.f159027b, c22405rs.f157965a, c22530a.f159026a, c22530a.f159028c, c22530a.f159029d);
            long j6 = c22635a.f160000b;
            int i7 = (int) (j5 - j6);
            c22635a.f160000b = j6 + ((long) i7);
            c22635a.f159999a -= i7;
        } else {
            c22568aM141483a = c22568a;
        }
        if (!c21434cw.m134517d()) {
            c21434cw.m135087e(c22635a.f159999a);
            return m141482a(c22568aM141483a, c22635a.f160000b, c21434cw.f151161d, c22635a.f159999a);
        }
        ca1Var.m134761c(4);
        C22568a c22568aM141483a3 = m141483a(c22568aM141483a, c22635a.f160000b, ca1Var.m134762c(), 4);
        int iM134786x = ca1Var.m134786x();
        c22635a.f160000b += 4;
        c22635a.f159999a -= 4;
        c21434cw.m135087e(iM134786x);
        C22568a c22568aM141482a = m141482a(c22568aM141483a3, c22635a.f160000b, c21434cw.f151161d, iM134786x);
        c22635a.f160000b += (long) iM134786x;
        int i8 = c22635a.f159999a - iM134786x;
        c22635a.f159999a = i8;
        ByteBuffer byteBuffer = c21434cw.f151164g;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            c21434cw.f151164g = ByteBuffer.allocate(i8);
        } else {
            c21434cw.f151164g.clear();
        }
        return m141482a(c22568aM141482a, c22635a.f160000b, c21434cw.f151164g, c22635a.f159999a);
    }

    /* JADX INFO: renamed from: a */
    public final int m141485a(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) throws IOException {
        C22568a c22568a = this.f159305f;
        if (c22568a.f159309c == null) {
            C22236pb c22236pbM139245a = ((C22148nw) this.f159300a).m139245a();
            C22568a c22568a2 = new C22568a(this.f159301b, this.f159305f.f159308b);
            c22568a.f159309c = c22236pbM139245a;
            c22568a.f159310d = c22568a2;
        }
        int iMin = Math.min(i3, (int) (this.f159305f.f159308b - this.f159306g));
        C22568a c22568a3 = this.f159305f;
        C22236pb c22236pb = c22568a3.f159309c;
        int i4 = interfaceC21369bt.read(c22236pb.f156658a, ((int) (this.f159306g - c22568a3.f159307a)) + c22236pb.f156659b, iMin);
        if (i4 == -1) {
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }
        long j3 = this.f159306g + ((long) i4);
        this.f159306g = j3;
        C22568a c22568a4 = this.f159305f;
        if (j3 == c22568a4.f159308b) {
            this.f159305f = c22568a4.f159310d;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public final long m141486a() {
        return this.f159306g;
    }

    /* JADX INFO: renamed from: a */
    public final void m141487a(int i3, ca1 ca1Var) {
        while (i3 > 0) {
            C22568a c22568a = this.f159305f;
            if (c22568a.f159309c == null) {
                C22236pb c22236pbM139245a = ((C22148nw) this.f159300a).m139245a();
                C22568a c22568a2 = new C22568a(this.f159301b, this.f159305f.f159308b);
                c22568a.f159309c = c22236pbM139245a;
                c22568a.f159310d = c22568a2;
            }
            int iMin = Math.min(i3, (int) (this.f159305f.f159308b - this.f159306g));
            C22568a c22568a3 = this.f159305f;
            C22236pb c22236pb = c22568a3.f159309c;
            ca1Var.m134758a(c22236pb.f156658a, ((int) (this.f159306g - c22568a3.f159307a)) + c22236pb.f156659b, iMin);
            i3 -= iMin;
            long j3 = this.f159306g + ((long) iMin);
            this.f159306g = j3;
            C22568a c22568a4 = this.f159305f;
            if (j3 == c22568a4.f159308b) {
                this.f159305f = c22568a4.f159310d;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141488a(long j3) {
        C22568a c22568a;
        if (j3 == -1) {
            return;
        }
        while (true) {
            c22568a = this.f159303d;
            if (j3 < c22568a.f159308b) {
                break;
            }
            ((C22148nw) this.f159300a).m139247a(c22568a.f159309c);
            C22568a c22568a2 = this.f159303d;
            c22568a2.f159309c = null;
            C22568a c22568a3 = c22568a2.f159310d;
            c22568a2.f159310d = null;
            this.f159303d = c22568a3;
        }
        if (this.f159304e.f159307a < c22568a.f159307a) {
            this.f159304e = c22568a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141489a(C21434cw c21434cw, vm1.C22635a c22635a) {
        m141484a(this.f159304e, c21434cw, c22635a, this.f159302c);
    }

    /* JADX INFO: renamed from: b */
    public final void m141490b() {
        C22568a c22568a = this.f159303d;
        if (c22568a.f159309c != null) {
            ((C22148nw) this.f159300a).m139248a(c22568a);
            c22568a.f159309c = null;
            c22568a.f159310d = null;
        }
        this.f159303d.m141493a(this.f159301b, 0L);
        C22568a c22568a2 = this.f159303d;
        this.f159304e = c22568a2;
        this.f159305f = c22568a2;
        this.f159306g = 0L;
        ((C22148nw) this.f159300a).m139252e();
    }

    /* JADX INFO: renamed from: b */
    public final void m141491b(C21434cw c21434cw, vm1.C22635a c22635a) {
        this.f159304e = m141484a(this.f159304e, c21434cw, c22635a, this.f159302c);
    }

    /* JADX INFO: renamed from: c */
    public final void m141492c() {
        this.f159304e = this.f159303d;
    }
}
