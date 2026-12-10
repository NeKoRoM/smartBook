package com.facebook.ads.redexgen.core;

import android.util.Log;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9132YB implements InterfaceC7857D3 {
    public static byte[] A0H;
    public static final byte[] A0I;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public InterfaceC7801C9 A07;
    public InterfaceC7801C9 A08;
    public InterfaceC7801C9 A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final C8144I3 A0D;
    public final C8145I4 A0E;
    public final String A0F;
    public final boolean A0G;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0H = new byte[]{-69, -81, -15, 4, 3, -81, -16, 2, 2, 4, -4, -8, -3, -10, -81, -48, -48, -46, -81, -37, -46, -67, 95, -126, -110, -111, 112, -125, Ascii.DEL, -126, -125, -112, 104, -119, -104, -119, -121, -104, -119, -120, 68, -123, -103, -120, -115, -109, 68, -109, -122, -114, -119, -121, -104, 68, -104, -99, -108, -119, 94, 68, -23, -8, -8, -12, -15, -21, -23, -4, -15, -9, -10, -73, -15, -20, -69, -25, -5, -22, -17, -11, -75, -13, -10, -70, -25, -77, -14, -25, -6, -13};
    }

    static {
        A06();
        A0I = new byte[]{73, 68, 51};
    }

    public C9132YB(boolean z2) {
        this(z2, null);
    }

    public C9132YB(boolean z2, String str) {
        this.A0D = new C8144I3(new byte[7]);
        this.A0E = new C8145I4(Arrays.copyOf(A0I, 10));
        A03();
        this.A0G = z2;
        this.A0F = str;
    }

    private void A01() throws C7670A0 {
        this.A0D.A07(0);
        if (!this.A0C) {
            int iA04 = this.A0D.A04(2) + 1;
            if (iA04 != 2) {
                Log.w(A00(22, 10, 4), A00(32, 28, 10) + iA04 + A00(0, 22, 117));
                iA04 = 2;
            }
            int iA05 = this.A0D.A04(4);
            this.A0D.A08(1);
            int audioObjectType = this.A0D.A04(3);
            byte[] bArrA07 = AbstractC8124Hj.A07(iA04, iA05, audioObjectType);
            Pair<Integer, Integer> pairA03 = AbstractC8124Hj.A03(bArrA07);
            Format format = Format.A07(this.A0A, A00(75, 15, 108), null, -1, -1, ((Integer) pairA03.second).intValue(), ((Integer) pairA03.first).intValue(), Collections.singletonList(bArrA07), null, 0, this.A0F);
            int audioObjectType2 = format.A0C;
            this.A05 = 1024000000 / ((long) audioObjectType2);
            this.A09.A69(format);
            this.A0C = true;
        } else {
            this.A0D.A08(10);
        }
        this.A0D.A08(4);
        int iA06 = (this.A0D.A04(13) - 2) - 5;
        if (this.A0B) {
            iA06 -= 2;
        }
        A07(this.A09, this.A05, 0, iA06);
    }

    private void A02() {
        this.A08.AFv(this.A0E, 10);
        this.A0E.A0Y(6);
        A07(this.A08, 0L, 10, this.A0E.A0D() + 10);
    }

    private void A03() {
        this.A03 = 0;
        this.A00 = 0;
        this.A01 = 256;
    }

    private void A04() {
        this.A03 = 2;
        this.A00 = 0;
    }

    private void A05() {
        this.A03 = 1;
        this.A00 = A0I.length;
        this.A02 = 0;
        this.A0E.A0Y(0);
    }

    private void A07(InterfaceC7801C9 interfaceC7801C9, long j3, int i3, int i4) {
        this.A03 = 3;
        this.A00 = i3;
        this.A07 = interfaceC7801C9;
        this.A04 = j3;
        this.A02 = i4;
    }

    private void A08(C8145I4 c8145i4) {
        byte[] bArr = c8145i4.A00;
        int iA06 = c8145i4.A06();
        int iA07 = c8145i4.A07();
        while (iA06 < iA07) {
            int i3 = iA06 + 1;
            int position = bArr[iA06] & 255;
            if (this.A01 == 512 && position >= 240 && position != 255) {
                this.A0B = (position & 1) == 0;
                A04();
                c8145i4.A0Y(i3);
                return;
            }
            switch (this.A01 | position) {
                case 329:
                    this.A01 = 768;
                    iA06 = i3;
                    break;
                case 511:
                    this.A01 = 512;
                    iA06 = i3;
                    break;
                case 836:
                    this.A01 = 1024;
                    iA06 = i3;
                    break;
                case 1075:
                    A05();
                    c8145i4.A0Y(i3);
                    break;
                default:
                    int data = this.A01;
                    if (data != 256) {
                        this.A01 = 256;
                        iA06 = i3 - 1;
                    } else {
                        iA06 = i3;
                    }
                    break;
            }
            return;
        }
        c8145i4.A0Y(iA06);
    }

    private void A09(C8145I4 c8145i4) {
        int iMin = Math.min(c8145i4.A04(), this.A02 - this.A00);
        this.A07.AFv(c8145i4, iMin);
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + iMin;
        int i3 = this.A00;
        int bytesToRead2 = this.A02;
        if (i3 == bytesToRead2) {
            this.A07.AFw(this.A06, 1, this.A02, 0, null);
            this.A06 += this.A04;
            A03();
        }
    }

    private boolean A0A(C8145I4 c8145i4, byte[] bArr, int i3) {
        int iMin = Math.min(c8145i4.A04(), i3 - this.A00);
        int bytesToRead = this.A00;
        c8145i4.A0c(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) throws C7670A0 {
        while (c8145i4.A04() > 0) {
            switch (this.A03) {
                case 0:
                    A08(c8145i4);
                    break;
                case 1:
                    if (A0A(c8145i4, this.A0E.A00, 10)) {
                        A02();
                    }
                    break;
                case 2:
                    if (A0A(c8145i4, this.A0D.A00, this.A0B ? 7 : 5)) {
                        A01();
                    }
                    break;
                case 3:
                    A09(c8145i4);
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A0A = c7871dh.A04();
        this.A09 = interfaceC7791Bz.AHA(c7871dh.A03(), 1);
        if (this.A0G) {
            c7871dh.A05();
            this.A08 = interfaceC7791Bz.AHA(c7871dh.A03(), 4);
            this.A08.A69(Format.A0B(c7871dh.A04(), A00(60, 15, InterfaceC13347c3.d.b.f99517h), null, -1, null));
            return;
        }
        this.A08 = new C9173Yq();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A06 = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        A03();
    }
}
