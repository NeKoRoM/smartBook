package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.aj */
/* JADX INFO: loaded from: classes11.dex */
class C4179aj {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4742n0 f53120a;

    /* JADX INFO: renamed from: b */
    private final int f53121b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f53122c;

    /* JADX INFO: renamed from: d */
    private a f53123d;

    /* JADX INFO: renamed from: e */
    private a f53124e;

    /* JADX INFO: renamed from: f */
    private a f53125f;

    /* JADX INFO: renamed from: g */
    private long f53126g;

    /* JADX INFO: renamed from: com.applovin.impl.aj$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final long f53127a;

        /* JADX INFO: renamed from: b */
        public final long f53128b;

        /* JADX INFO: renamed from: c */
        public boolean f53129c;

        /* JADX INFO: renamed from: d */
        public C4604m0 f53130d;

        /* JADX INFO: renamed from: e */
        public a f53131e;

        public a(long j3, int i3) {
            this.f53127a = j3;
            this.f53128b = j3 + ((long) i3);
        }

        /* JADX INFO: renamed from: a */
        public int m46208a(long j3) {
            return ((int) (j3 - this.f53127a)) + this.f53130d.f56202b;
        }

        /* JADX INFO: renamed from: a */
        public a m46209a() {
            this.f53130d = null;
            a aVar = this.f53131e;
            this.f53131e = null;
            return aVar;
        }

        /* JADX INFO: renamed from: a */
        public void m46210a(C4604m0 c4604m0, a aVar) {
            this.f53130d = c4604m0;
            this.f53131e = aVar;
            this.f53129c = true;
        }
    }

    public C4179aj(InterfaceC4742n0 interfaceC4742n0) {
        this.f53120a = interfaceC4742n0;
        int iMo50194c = interfaceC4742n0.mo50194c();
        this.f53121b = iMo50194c;
        this.f53122c = new C4177ah(32);
        a aVar = new a(0L, iMo50194c);
        this.f53123d = aVar;
        this.f53124e = aVar;
        this.f53125f = aVar;
    }

    /* JADX INFO: renamed from: a */
    private static a m46192a(a aVar, long j3) {
        while (j3 >= aVar.f53128b) {
            aVar = aVar.f53131e;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private static a m46193a(a aVar, long j3, ByteBuffer byteBuffer, int i3) {
        a aVarM46192a = m46192a(aVar, j3);
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (aVarM46192a.f53128b - j3));
            byteBuffer.put(aVarM46192a.f53130d.f56201a, aVarM46192a.m46208a(j3), iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == aVarM46192a.f53128b) {
                aVarM46192a = aVarM46192a.f53131e;
            }
        }
        return aVarM46192a;
    }

    /* JADX INFO: renamed from: a */
    private static a m46194a(a aVar, long j3, byte[] bArr, int i3) {
        a aVarM46192a = m46192a(aVar, j3);
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (aVarM46192a.f53128b - j3));
            System.arraycopy(aVarM46192a.f53130d.f56201a, aVarM46192a.m46208a(j3), bArr, i3 - i4, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == aVarM46192a.f53128b) {
                aVarM46192a = aVarM46192a.f53131e;
            }
        }
        return aVarM46192a;
    }

    /* JADX INFO: renamed from: a */
    private static a m46195a(a aVar, C4784o5 c4784o5, C4216bj.b bVar, C4177ah c4177ah) {
        int iM46074C;
        long j3 = bVar.f53402b;
        c4177ah.m46089d(1);
        a aVarM46194a = m46194a(aVar, j3, c4177ah.m46087c(), 1);
        long j4 = j3 + 1;
        byte b3 = c4177ah.m46087c()[0];
        boolean z2 = (b3 & 128) != 0;
        int i3 = b3 & Ascii.DEL;
        C5341z4 c5341z4 = c4784o5.f57077b;
        byte[] bArr = c5341z4.f60819a;
        if (bArr == null) {
            c5341z4.f60819a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarM46194a2 = m46194a(aVarM46194a, j4, c5341z4.f60819a, i3);
        long j5 = j4 + ((long) i3);
        if (z2) {
            c4177ah.m46089d(2);
            aVarM46194a2 = m46194a(aVarM46194a2, j5, c4177ah.m46087c(), 2);
            j5 += 2;
            iM46074C = c4177ah.m46074C();
        } else {
            iM46074C = 1;
        }
        int[] iArr = c5341z4.f60822d;
        if (iArr == null || iArr.length < iM46074C) {
            iArr = new int[iM46074C];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c5341z4.f60823e;
        if (iArr3 == null || iArr3.length < iM46074C) {
            iArr3 = new int[iM46074C];
        }
        int[] iArr4 = iArr3;
        if (z2) {
            int i4 = iM46074C * 6;
            c4177ah.m46089d(i4);
            aVarM46194a2 = m46194a(aVarM46194a2, j5, c4177ah.m46087c(), i4);
            j5 += (long) i4;
            c4177ah.m46093f(0);
            for (int i5 = 0; i5 < iM46074C; i5++) {
                iArr2[i5] = c4177ah.m46074C();
                iArr4[i5] = c4177ah.m46072A();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f53401a - ((int) (j5 - bVar.f53402b));
        }
        InterfaceC4883qo.a aVar2 = (InterfaceC4883qo.a) AbstractC5288xp.m53932a(bVar.f53403c);
        c5341z4.m54372a(iM46074C, iArr2, iArr4, aVar2.f57593b, c5341z4.f60819a, aVar2.f57592a, aVar2.f57594c, aVar2.f57595d);
        long j6 = bVar.f53402b;
        int i6 = (int) (j5 - j6);
        bVar.f53402b = j6 + ((long) i6);
        bVar.f53401a -= i6;
        return aVarM46194a2;
    }

    /* JADX INFO: renamed from: a */
    private void m46196a(int i3) {
        long j3 = this.f53126g + ((long) i3);
        this.f53126g = j3;
        a aVar = this.f53125f;
        if (j3 == aVar.f53128b) {
            this.f53125f = aVar.f53131e;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46197a(a aVar) {
        if (aVar.f53129c) {
            a aVar2 = this.f53125f;
            boolean z2 = aVar2.f53129c;
            int i3 = (z2 ? 1 : 0) + (((int) (aVar2.f53127a - aVar.f53127a)) / this.f53121b);
            C4604m0[] c4604m0Arr = new C4604m0[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                c4604m0Arr[i4] = aVar.f53130d;
                aVar = aVar.m46209a();
            }
            this.f53120a.mo50192a(c4604m0Arr);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m46198b(int i3) {
        a aVar = this.f53125f;
        if (!aVar.f53129c) {
            aVar.m46210a(this.f53120a.mo50193b(), new a(this.f53125f.f53128b, this.f53121b));
        }
        return Math.min(i3, (int) (this.f53125f.f53128b - this.f53126g));
    }

    /* JADX INFO: renamed from: b */
    private static a m46199b(a aVar, C4784o5 c4784o5, C4216bj.b bVar, C4177ah c4177ah) {
        if (c4784o5.m50372h()) {
            aVar = m46195a(aVar, c4784o5, bVar, c4177ah);
        }
        if (!c4784o5.m49367c()) {
            c4784o5.m50370g(bVar.f53401a);
            return m46193a(aVar, bVar.f53402b, c4784o5.f57078c, bVar.f53401a);
        }
        c4177ah.m46089d(4);
        a aVarM46194a = m46194a(aVar, bVar.f53402b, c4177ah.m46087c(), 4);
        int iM46072A = c4177ah.m46072A();
        bVar.f53402b += 4;
        bVar.f53401a -= 4;
        c4784o5.m50370g(iM46072A);
        a aVarM46193a = m46193a(aVarM46194a, bVar.f53402b, c4784o5.f57078c, iM46072A);
        bVar.f53402b += (long) iM46072A;
        int i3 = bVar.f53401a - iM46072A;
        bVar.f53401a = i3;
        c4784o5.m50371h(i3);
        return m46193a(aVarM46193a, bVar.f53402b, c4784o5.f57081g, bVar.f53401a);
    }

    /* JADX INFO: renamed from: a */
    public int m46200a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2) throws EOFException {
        int iM46198b = m46198b(i3);
        a aVar = this.f53125f;
        int iMo45800a = interfaceC4351f5.mo45800a(aVar.f53130d.f56201a, aVar.m46208a(this.f53126g), iM46198b);
        if (iMo45800a != -1) {
            m46196a(iMo45800a);
            return iMo45800a;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: a */
    public long m46201a() {
        return this.f53126g;
    }

    /* JADX INFO: renamed from: a */
    public void m46202a(long j3) {
        a aVar;
        if (j3 == -1) {
            return;
        }
        while (true) {
            aVar = this.f53123d;
            if (j3 < aVar.f53128b) {
                break;
            }
            this.f53120a.mo50191a(aVar.f53130d);
            this.f53123d = this.f53123d.m46209a();
        }
        if (this.f53124e.f53127a < aVar.f53127a) {
            this.f53124e = aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46203a(C4177ah c4177ah, int i3) {
        while (i3 > 0) {
            int iM46198b = m46198b(i3);
            a aVar = this.f53125f;
            c4177ah.m46083a(aVar.f53130d.f56201a, aVar.m46208a(this.f53126g), iM46198b);
            i3 -= iM46198b;
            m46196a(iM46198b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46204a(C4784o5 c4784o5, C4216bj.b bVar) {
        m46199b(this.f53124e, c4784o5, bVar, this.f53122c);
    }

    /* JADX INFO: renamed from: b */
    public void m46205b() {
        m46197a(this.f53123d);
        a aVar = new a(0L, this.f53121b);
        this.f53123d = aVar;
        this.f53124e = aVar;
        this.f53125f = aVar;
        this.f53126g = 0L;
        this.f53120a.mo50190a();
    }

    /* JADX INFO: renamed from: b */
    public void m46206b(C4784o5 c4784o5, C4216bj.b bVar) {
        this.f53124e = m46199b(this.f53124e, c4784o5, bVar, this.f53122c);
    }

    /* JADX INFO: renamed from: c */
    public void m46207c() {
        this.f53124e = this.f53123d;
    }
}
