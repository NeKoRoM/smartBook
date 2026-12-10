package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9x */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76679x {
    public static byte[] A0F;
    public static String[] A0G = {"RyLzjdLQFjwZTdMvpkfsGkyXtigedAZm", "a8YW2dbTuaP7uxeT", "o5bkY8KFpJEQCNeM0dZmTeV4kkPAZKmk", "Q9RCD7qWGcJuxCqJvF4GpBBcr652bG1U", "tH7JEQklX9QCJW", "WW", "I6Pdghhth7MCm7mFqOOdQdykNBKXXKMd", "Itt3Lc9JEUc7FKwrTTHvB6h8wU"};
    public long A00;
    public C76679x A01;
    public C76689y A02;
    public TrackGroupArray A03;
    public C8068Gp A04;
    public boolean A05;
    public boolean A06;
    public C8068Gp A07;
    public final InterfaceC9092XU A08;
    public final Object A09;
    public final InterfaceC7975FG[] A0A;
    public final boolean[] A0B;
    public final InterfaceC7954Ev A0C;
    public final AbstractC8067Go A0D;
    public final InterfaceC7685AF[] A0E;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{6, 46, 47, 34, 42, Ascii.ESC, 46, 57, 34, 36, 47, 3, 36, 39, 47, 46, 57, 58, Ascii.f52489SI, Ascii.CAN, 3, 5, Ascii.f52490SO, 74, Ascii.CAN, Ascii.f52489SI, 6, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52481EM, Ascii.f52489SI, 74, Ascii.f52482FF, Ascii.f52493VT, 3, 6, Ascii.f52489SI, Ascii.f52490SO, 68};
        if (A0G[2].charAt(0) != 'o') {
            throw new RuntimeException();
        }
        A0G[0] = "kxSsjrUkGIE6MbLKOa3REuzZfRos40mi";
    }

    static {
        A01();
    }

    public C76679x(InterfaceC7685AF[] interfaceC7685AFArr, long j3, AbstractC8067Go abstractC8067Go, InterfaceC8070Gr interfaceC8070Gr, InterfaceC7954Ev interfaceC7954Ev, Object obj, C76689y c76689y) {
        this.A0E = interfaceC7685AFArr;
        this.A00 = j3 - c76689y.A03;
        this.A0D = abstractC8067Go;
        this.A0C = interfaceC7954Ev;
        this.A09 = AbstractC8120Hf.A01(obj);
        this.A02 = c76689y;
        this.A0A = new InterfaceC7975FG[interfaceC7685AFArr.length];
        this.A0B = new boolean[interfaceC7685AFArr.length];
        InterfaceC9092XU interfaceC9092XUA56 = interfaceC7954Ev.A56(c76689y.A04, interfaceC8070Gr);
        this.A08 = c76689y.A02 != Long.MIN_VALUE ? new C7917E5(interfaceC9092XUA56, true, 0L, c76689y.A02) : interfaceC9092XUA56;
    }

    private void A02(C8068Gp c8068Gp) {
        for (int i3 = 0; i3 < i; i3++) {
            boolean rendererEnabled = c8068Gp.A00(i3);
            InterfaceC8064Gl interfaceC8064GlA00 = c8068Gp.A01.A00(i3);
            if (rendererEnabled && interfaceC8064GlA00 != null) {
                interfaceC8064GlA00.A5q();
            }
        }
    }

    private void A03(C8068Gp c8068Gp) {
        C8068Gp c8068Gp2 = this.A07;
        this.A07 = c8068Gp;
        if (this.A07 != null) {
            A02(this.A07);
        }
    }

    private void A04(InterfaceC7975FG[] interfaceC7975FGArr) {
        for (int i3 = 0; i3 < i; i3++) {
            if (this.A0E[i3].A8a() == 5 && this.A04.A00(i3)) {
                interfaceC7975FGArr[i3] = new C9097XZ();
            }
        }
    }

    private void A05(InterfaceC7975FG[] interfaceC7975FGArr) {
        for (int i3 = 0; i3 < i; i3++) {
            if (this.A0E[i3].A8a() == 5) {
                interfaceC7975FGArr[i3] = null;
            }
        }
    }

    public final long A06() {
        if (this.A06) {
            return this.A08.A7s();
        }
        return 0L;
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long j3) {
        return j3 - A07();
    }

    public final long A09(long j3) {
        return A07() + j3;
    }

    public final long A0A(long j3, boolean z2) {
        return A0B(j3, z2, new boolean[this.A0E.length]);
    }

    public final long A0B(long j3, boolean z2, boolean[] zArr) {
        int i3 = 0;
        while (true) {
            int i4 = this.A04.A00;
            boolean z3 = false;
            if (i3 >= i4) {
                break;
            }
            boolean[] zArr2 = this.A0B;
            if (!z2 && this.A04.A02(this.A07, i3)) {
                z3 = true;
            }
            zArr2[i3] = z3;
            i3++;
        }
        A05(this.A0A);
        A03(this.A04);
        C8065Gm c8065Gm = this.A04.A01;
        long jAGC = this.A08.AGC(c8065Gm.A01(), this.A0B, this.A0A, zArr, j3);
        A04(this.A0A);
        this.A05 = false;
        for (int i5 = 0; i5 < this.A0A.length; i5++) {
            if (this.A0A[i5] != null) {
                AbstractC8120Hf.A04(this.A04.A00(i5));
                int i6 = this.A0E[i5].A8a();
                if (i6 != 5) {
                    this.A05 = true;
                }
            } else {
                AbstractC8120Hf.A04(c8065Gm.A00(i5) == null);
            }
        }
        return jAGC;
    }

    public final long A0C(boolean z2) {
        if (!this.A06) {
            return this.A02.A03;
        }
        long jA6b = this.A08.A6b();
        if (A0G[4].length() != 14) {
            throw new RuntimeException();
        }
        A0G[1] = "fHwS3MIsR68PKOkuOsC9LjREFNCLxqD";
        if (jA6b == Long.MIN_VALUE && z2) {
            return this.A02.A01;
        }
        return jA6b;
    }

    public final void A0D() {
        A03(null);
        try {
            if (this.A02.A02 != Long.MIN_VALUE) {
                this.A0C.AF3(((C7917E5) this.A08).A05);
            } else {
                this.A0C.AF3(this.A08);
            }
        } catch (RuntimeException e3) {
            Log.e(A00(0, 17, 59), A00(17, 22, 26), e3);
        }
    }

    public final void A0E(float f3) throws C76529h {
        this.A06 = true;
        this.A03 = this.A08.A8Z();
        A0I(f3);
        long jA0A = A0A(this.A02.A03, false);
        long j3 = this.A00;
        long newStartPositionUs = this.A02.A03;
        this.A00 = j3 + (newStartPositionUs - jA0A);
        this.A02 = this.A02.A01(jA0A);
    }

    public final void A0F(long j3) {
        this.A08.A4p(A08(j3));
    }

    public final void A0G(long j3) {
        if (this.A06) {
            this.A08.AEu(A08(j3));
        }
    }

    public final boolean A0H() {
        return this.A06 && (!this.A05 || this.A08.A6b() == Long.MIN_VALUE);
    }

    public final boolean A0I(float f3) throws C76529h {
        C8068Gp c8068GpA0T = this.A0D.A0T(this.A0E, this.A03);
        C8068Gp selectorResult = this.A07;
        if (c8068GpA0T.A01(selectorResult)) {
            return false;
        }
        this.A04 = c8068GpA0T;
        C8068Gp selectorResult2 = this.A04;
        for (InterfaceC8064Gl interfaceC8064Gl : selectorResult2.A01.A01()) {
            if (interfaceC8064Gl != null) {
                interfaceC8064Gl.AD5(f3);
            }
        }
        return true;
    }
}
