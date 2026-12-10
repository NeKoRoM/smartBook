package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9179Yw extends AbstractC7744BC {
    public static byte[] A04;
    public static String[] A05 = {"hKoa2yITZJ5k97cBUGvRmaJeewJ", "hPJiLAFD5JxPyt7IiL", "IjDuRYReq7EwKVoJGoAu0", "v", "6es3mjvaA3VWyPv3uj", "UGQAdGPABwkSCUhUUsZu2mkY3iozmckQ", "N9t7LqoVZtJBHPDtx6gFeqCCQFc4aoCh", "9LzPEDzojfUQvvnuUbV49lrk9sF9njiE"};
    public long A00;
    public ByteBuffer A01;
    public final C7747BF A02 = new C7747BF();
    public final int A03;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A04 = new byte[]{-24, 4, -24, 10, -38, Ascii.f52480CR, -2, -2, -3, 10, -72, Ascii.f52482FF, 7, 7, -72, Ascii.f52493VT, 5, -7, 4, 4, -72, -64};
    }

    static {
        A05();
    }

    public C9179Yw(int i3) {
        this.A03 = i3;
    }

    public static C9179Yw A02() {
        return new C9179Yw(0);
    }

    private ByteBuffer A04(int i3) {
        if (this.A03 == 1) {
            return ByteBuffer.allocate(i3);
        }
        if (this.A03 == 2) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
            String[] strArr = A05;
            if (strArr[7].charAt(4) == strArr[5].charAt(4)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "EnQTDBbcwdEGVgGYQy";
            strArr2[1] = "cOX79vVexcECC7XhRL";
            return byteBufferAllocateDirect;
        }
        throw new IllegalStateException(A03(4, 18, 28) + (this.A01 == null ? 0 : this.A01.capacity()) + A03(0, 3, 76) + i3 + A03(3, 1, 101));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7744BC
    public final void A07() {
        super.A07();
        if (this.A01 != null) {
            this.A01.clear();
        }
    }

    public final void A08() {
        this.A01.flip();
    }

    public final void A09(int i3) throws IllegalStateException {
        if (this.A01 == null) {
            this.A01 = A04(i3);
            return;
        }
        int position = this.A01.capacity();
        int iPosition = this.A01.position();
        int capacity = iPosition + i3;
        if (position >= capacity) {
            return;
        }
        ByteBuffer byteBufferA04 = A04(capacity);
        if (iPosition > 0) {
            this.A01.position(0);
            this.A01.limit(iPosition);
            byteBufferA04.put(this.A01);
        }
        this.A01 = byteBufferA04;
    }

    public final boolean A0A() {
        return A06(1073741824);
    }

    public final boolean A0B() {
        return this.A01 == null && this.A03 == 0;
    }
}
