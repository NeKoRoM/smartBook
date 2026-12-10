package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9185Z2 implements InterfaceC7712Ag {
    public static String[] A06 = {"sNaJDElCp9cCYWYxYRwKU5WVGnQK3THd", "6iN20dDIHc3laoZszST3X2V8JHbMwesE", "WJ2r6eqwNngLa5n94Jh8ZvF", "QMIaZXPM6pynUAzwsdBa2h7UbkKjwIrX", "0KCAAUDfv21yomJIoulyUBykFyq3BOhp", "wPQqgsrO3MAOXcdZXrdV1WawN6tKhXR", "hbMvKz96yGU44IBt9IAKrTB8rFgNUtiF", "o3fpCyt11"};
    public static final int A07 = Float.floatToIntBits(Float.NaN);
    public boolean A05;
    public int A01 = -1;
    public int A00 = -1;
    public int A02 = 0;
    public ByteBuffer A03 = InterfaceC7712Ag.A00;
    public ByteBuffer A04 = InterfaceC7712Ag.A00;

    public static void A00(int i3, ByteBuffer byteBuffer) {
        float pcm32BitFloat = (float) (((double) i3) * 4.656612875245797E-10d);
        int floatBits = Float.floatToIntBits(pcm32BitFloat);
        if (floatBits == A07) {
            floatBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatBits);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A4m(int i3, int i4, int i5) throws C7711Af {
        if (AbstractC8161IK.A0b(i5)) {
            if (this.A01 == i3) {
                int i6 = this.A00;
                if (A06[6].charAt(12) != '4') {
                    throw new RuntimeException();
                }
                A06[0] = "qGQ22GZNFdEfH23m47dfyhgZCsriR0f5";
                if (i6 == i4 && this.A02 == i5) {
                    return false;
                }
            }
            this.A01 = i3;
            this.A00 = i4;
            this.A02 = i5;
            return true;
        }
        throw new C7711Af(i3, i4, i5);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final ByteBuffer A7u() {
        ByteBuffer byteBuffer = this.A04;
        ByteBuffer outputBuffer = InterfaceC7712Ag.A00;
        this.A04 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7v() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7w() {
        return 4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final int A7x() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A9L() {
        return AbstractC8161IK.A0b(this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final boolean A9Q() {
        return this.A05 && this.A04 == InterfaceC7712Ag.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void AEh() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void AEi(ByteBuffer byteBuffer) {
        boolean z2 = this.A02 == 1073741824;
        int resampledSize = byteBuffer.position();
        int size = byteBuffer.limit();
        int position = size - resampledSize;
        if (!z2) {
            int i3 = position / 3;
            String[] strArr = A06;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A06[6] = "SEhS82f1utJV4VSuTRIDotCQPw8rIShK";
            position = i3 * 4;
        }
        if (this.A03.capacity() < position) {
            this.A03 = ByteBuffer.allocateDirect(position).order(ByteOrder.nativeOrder());
        } else {
            this.A03.clear();
        }
        if (z2) {
            while (resampledSize < size) {
                A00((byteBuffer.get(resampledSize) & 255) | ((byteBuffer.get(resampledSize + 1) & 255) << 8) | ((byteBuffer.get(resampledSize + 2) & 255) << 16) | ((byteBuffer.get(resampledSize + 3) & 255) << 24), this.A03);
                resampledSize += 4;
            }
        } else {
            while (resampledSize < size) {
                A00(((byteBuffer.get(resampledSize) & 255) << 8) | ((byteBuffer.get(resampledSize + 1) & 255) << 16) | ((byteBuffer.get(resampledSize + 2) & 255) << 24), this.A03);
                resampledSize += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.A03.flip();
        this.A04 = this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void flush() {
        this.A04 = InterfaceC7712Ag.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7712Ag
    public final void reset() {
        flush();
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = 0;
        this.A03 = InterfaceC7712Ag.A00;
    }
}
