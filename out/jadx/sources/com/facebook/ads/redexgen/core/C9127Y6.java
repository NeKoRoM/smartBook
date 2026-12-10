package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9127Y6 implements InterfaceC7857D3 {
    public static byte[] A0E;
    public long A00;
    public long A01;
    public InterfaceC7801C9 A02;
    public C7861D7 A03;
    public String A04;
    public boolean A05;
    public final C7866DC A09;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean[] A0D = new boolean[3];
    public final C7863D9 A08 = new C7863D9(7, 128);
    public final C7863D9 A06 = new C7863D9(8, 128);
    public final C7863D9 A07 = new C7863D9(6, 128);
    public final C8145I4 A0A = new C8145I4();

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0E = new byte[]{54, 41, 36, 37, 47, 111, 33, 54, 35};
    }

    public C9127Y6(C7866DC c7866dc, boolean z2, boolean z3) {
        this.A09 = c7866dc;
        this.A0B = z2;
        this.A0C = z3;
    }

    private void A02(long j3, int i3, int i4, long j4) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A04(i4);
            this.A06.A04(i4);
            if (!this.A05) {
                if (this.A08.A03() && this.A06.A03()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                    arrayList.add(Arrays.copyOf(this.A06.A01, this.A06.A00));
                    C8140Hz c8140HzA06 = AbstractC8141I0.A06(this.A08.A01, 3, this.A08.A00);
                    C8139Hy ppsData = AbstractC8141I0.A05(this.A06.A01, 3, this.A06.A00);
                    this.A02.A69(Format.A03(this.A04, A00(0, 9, 121), null, -1, -1, c8140HzA06.A06, c8140HzA06.A02, -1.0f, arrayList, -1, c8140HzA06.A00, null));
                    this.A05 = true;
                    this.A03.A05(c8140HzA06);
                    this.A03.A04(ppsData);
                    this.A08.A00();
                    this.A06.A00();
                }
            } else if (this.A08.A03()) {
                this.A03.A05(AbstractC8141I0.A06(this.A08.A01, 3, this.A08.A00));
                this.A08.A00();
            } else if (this.A06.A03()) {
                this.A03.A04(AbstractC8141I0.A05(this.A06.A01, 3, this.A06.A00));
                this.A06.A00();
            }
        }
        if (this.A07.A04(i4)) {
            int unescapedLength = AbstractC8141I0.A02(this.A07.A01, this.A07.A00);
            this.A0A.A0b(this.A07.A01, unescapedLength);
            this.A0A.A0Y(4);
            this.A09.A02(j4, this.A0A);
        }
        this.A03.A02(j3, i3);
    }

    private void A03(long j3, int i3, long j4) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A01(i3);
            this.A06.A01(i3);
        }
        this.A07.A01(i3);
        this.A03.A03(j3, i3, j4);
    }

    private void A04(byte[] bArr, int i3, int i4) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A02(bArr, i3, i4);
            this.A06.A02(bArr, i3, i4);
        }
        this.A07.A02(bArr, i3, i4);
        this.A03.A06(bArr, i3, i4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        int iA06 = c8145i4.A06();
        int iA07 = c8145i4.A07();
        byte[] bArr = c8145i4.A00;
        long j3 = this.A01;
        int offset = c8145i4.A04();
        this.A01 = j3 + ((long) offset);
        InterfaceC7801C9 interfaceC7801C9 = this.A02;
        int offset2 = c8145i4.A04();
        interfaceC7801C9.AFv(c8145i4, offset2);
        while (true) {
            int iA04 = AbstractC8141I0.A04(bArr, iA06, iA07, this.A0D);
            if (iA04 == iA07) {
                A04(bArr, iA06, iA07);
                return;
            }
            int lengthToNalUnit = AbstractC8141I0.A01(bArr, iA04);
            int i3 = iA04 - iA06;
            if (i3 > 0) {
                A04(bArr, iA06, iA04);
            }
            int i4 = iA07 - iA04;
            long j4 = this.A01 - ((long) i4);
            int offset3 = i3 < 0 ? -i3 : 0;
            A02(j4, i4, offset3, this.A00);
            A03(j4, lengthToNalUnit, this.A00);
            iA06 = iA04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A04 = c7871dh.A04();
        this.A02 = interfaceC7791Bz.AHA(c7871dh.A03(), 2);
        this.A03 = new C7861D7(this.A02, this.A0B, this.A0C);
        this.A09.A03(interfaceC7791Bz, c7871dh);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A00 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        AbstractC8141I0.A0B(this.A0D);
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
