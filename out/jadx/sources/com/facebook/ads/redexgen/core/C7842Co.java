package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Co */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7842Co {
    public int A01;
    public boolean A02;
    public final C7843Cp A03 = new C7843Cp();
    public final C8145I4 A04 = new C8145I4(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    public int A00 = -1;

    private int A00(int i3) {
        this.A01 = 0;
        int i4 = 0;
        while (i < size) {
            int[] iArr = this.A03.A09;
            int i5 = this.A01;
            int size = i5 + 1;
            this.A01 = size;
            int segmentLength = iArr[i5 + i3];
            i4 += segmentLength;
            if (segmentLength != 255) {
                break;
            }
        }
        return i4;
    }

    public final C7843Cp A01() {
        return this.A03;
    }

    public final C8145I4 A02() {
        return this.A04;
    }

    public final void A03() {
        this.A03.A02();
        this.A04.A0V();
        this.A00 = -1;
        this.A02 = false;
    }

    public final void A04() {
        if (this.A04.A00.length == 65025) {
            return;
        }
        this.A04.A00 = Arrays.copyOf(this.A04.A00, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.A04.A07()));
    }

    public final boolean A05(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        AbstractC8120Hf.A04(interfaceC7790By != null);
        if (this.A02) {
            this.A02 = false;
            this.A04.A0V();
        }
        while (!this.A02) {
            if (this.A00 < 0) {
                if (!this.A03.A03(interfaceC7790By, true)) {
                    return false;
                }
                int segmentIndex = 0;
                int iA00 = this.A03.A01;
                if ((this.A03.A04 & 1) == 1 && this.A04.A07() == 0) {
                    iA00 += A00(0);
                    segmentIndex = 0 + this.A01;
                }
                interfaceC7790By.AGq(iA00);
                this.A00 = segmentIndex;
            }
            int iA01 = A00(this.A00);
            int size = this.A00 + this.A01;
            if (iA01 > 0) {
                if (this.A04.A05() < this.A04.A07() + iA01) {
                    this.A04.A00 = Arrays.copyOf(this.A04.A00, this.A04.A07() + iA01);
                }
                interfaceC7790By.readFully(this.A04.A00, this.A04.A07(), iA01);
                this.A04.A0X(this.A04.A07() + iA01);
                this.A02 = this.A03.A09[size + (-1)] != 255;
            }
            if (size == this.A03.A02) {
                size = -1;
            }
            this.A00 = size;
        }
        return true;
    }
}
