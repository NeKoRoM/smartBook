package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9189Z6 implements InterfaceC7712Ag {
    public static String[] A08 = {"DqzHGffDcmflJqigjgSPz5Ih3LuvN1vm", "GNv6Ae", "LelNVzb768HYU8MfXJtnH9MoMCR0fTwa", "KnBzaomJ4wFvZeITctRDF8tBR6fO5AM8", "2u9otpZXCk16Szcxzo3RgVsB8eWIqp2Q", "EbIk1BCgQ5uw3o5TzCMO1ZXZATNxIl6G", "RIc4tTFixsMvKq90zInLLBFrOnvIp26L", "v8gNFDmzDFQ65UlksIc5Du22tyA8sdnr"};
    public boolean A04;
    public boolean A05;
    public int[] A06;
    public int[] A07;
    public ByteBuffer A02 = InterfaceC7712Ag.A00;
    public ByteBuffer A03 = InterfaceC7712Ag.A00;
    public int A00 = -1;
    public int A01 = -1;

    public final void A00(int[] iArr) {
        this.A07 = iArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A4m(int i3, int i4, int i5) throws C7711Af {
        boolean z2 = !Arrays.equals(this.A07, this.A06);
        this.A06 = this.A07;
        if (this.A06 == null) {
            this.A04 = false;
            return z2;
        }
        if (i5 == 2) {
            if (!z2 && this.A01 == i3 && this.A00 == i4) {
                return false;
            }
            this.A01 = i3;
            this.A00 = i4;
            boolean outputChannelsChanged = i4 != this.A06.length;
            this.A04 = outputChannelsChanged;
            int i6 = 0;
            while (true) {
                int length = this.A06.length;
                String[] strArr = A08;
                if (strArr[0].charAt(13) != strArr[6].charAt(13)) {
                    throw new RuntimeException();
                }
                A08[1] = "576vmg";
                if (i6 >= length) {
                    return true;
                }
                int i7 = this.A06[i6];
                if (i7 < i4) {
                    boolean z3 = this.A04;
                    boolean outputChannelsChanged2 = i7 != i6;
                    this.A04 = z3 | outputChannelsChanged2;
                    i6++;
                } else {
                    throw new C7711Af(i3, i4, i5);
                }
            }
        } else {
            throw new C7711Af(i3, i4, i5);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final ByteBuffer A7u() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = InterfaceC7712Ag.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7v() {
        if (this.A06 == null) {
            return this.A00;
        }
        int[] iArr = this.A06;
        if (A08[4].charAt(2) != '9') {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[7] = "4sakcIsy6w2uz0nPxriWxgex69qzPMi1";
        strArr[3] = "A1JfXRpmh7pGoJx4KgQXcs2DSpbOe785";
        return iArr.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7w() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7x() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A9L() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A9Q() {
        return this.A05 && this.A03 == InterfaceC7712Ag.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void AEh() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void AEi(ByteBuffer byteBuffer) {
        AbstractC8120Hf.A04(this.A06 != null);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int position = this.A00;
        int i3 = (iLimit - iPosition) / (position * 2);
        int position2 = this.A06.length;
        int i4 = position2 * i3 * 2;
        int position3 = this.A02.capacity();
        if (position3 < i4) {
            this.A02 = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        while (iPosition < iLimit) {
            for (int position4 : this.A06) {
                this.A02.putShort(byteBuffer.getShort((position4 * 2) + iPosition));
            }
            int position5 = this.A00;
            iPosition += position5 * 2;
        }
        byteBuffer.position(iLimit);
        this.A02.flip();
        this.A03 = this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void flush() {
        this.A03 = InterfaceC7712Ag.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void reset() {
        flush();
        this.A02 = InterfaceC7712Ag.A00;
        this.A00 = -1;
        this.A01 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A04 = false;
    }
}
