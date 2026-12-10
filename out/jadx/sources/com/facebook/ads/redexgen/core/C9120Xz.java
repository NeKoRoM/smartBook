package com.facebook.ads.redexgen.core;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9120Xz implements InterfaceC7789Bx {
    public static String[] A08 = {"TOwSaeopWt9RIXmRrRQZwDuesIPAjimN", "m0YfCnzLjOMwBkPVrsGxjCiWTjg4eRpW", "OSs4RcvEx1fqe6WQBFkQnVWQQo5eEQ5g", "d1b9lbTXuFgKm0nY", "40KeqNYkGIg2lKcWJqrJfIqB2UKZ02Df", "7BwS2S40JWuyc5xmMzDJ", "w0DKA7VvSD5aMvU9byhgHeDf3SsHODBV", "AZ8mKiYMDCexUwniF0cO0Lykq6xa72Qc"};
    public static final InterfaceC7792C0 A09 = new C9121Y0();
    public long A00;
    public InterfaceC7791Bz A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C7864DA> A05;
    public final C8145I4 A06;
    public final C8157IG A07;

    public C9120Xz() {
        this(new C8157IG(0L));
    }

    public C9120Xz(C8157IG c8157ig) {
        this.A07 = c8157ig;
        this.A06 = new C8145I4(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A01 = interfaceC7791Bz;
        interfaceC7791Bz.AG8(new C9171Yo(C16907C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        long j3;
        if (!interfaceC7790By.AEP(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int iA08 = this.A06.A08();
        if (iA08 == 441) {
            return -1;
        }
        if (iA08 == 442) {
            interfaceC7790By.AEO(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            int nextStartCode = this.A06.A0E();
            interfaceC7790By.AGq((nextStartCode & 7) + 14);
            return 0;
        }
        if (iA08 == 443) {
            interfaceC7790By.AEO(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode2 = this.A06.A0I();
            interfaceC7790By.AGq(nextStartCode2 + 6);
            return 0;
        }
        int nextStartCode3 = iA08 & (-256);
        if ((nextStartCode3 >> 8) != 1) {
            interfaceC7790By.AGq(1);
            return 0;
        }
        int i3 = iA08 & 255;
        C7864DA c7864da = this.A05.get(i3);
        if (!this.A02) {
            if (c7864da == null) {
                InterfaceC7857D3 elementaryStreamReader = null;
                if (i3 == 189) {
                    elementaryStreamReader = new C9135YE();
                    this.A03 = true;
                    this.A00 = interfaceC7790By.A86();
                } else if ((i3 & 224) == 192) {
                    elementaryStreamReader = new C9123Y2();
                    this.A03 = true;
                    this.A00 = interfaceC7790By.A86();
                } else if ((i3 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    elementaryStreamReader = new C9128Y7();
                    this.A04 = true;
                    this.A00 = interfaceC7790By.A86();
                }
                if (elementaryStreamReader != null) {
                    elementaryStreamReader.A5B(this.A01, new C7871DH(i3, 256));
                    c7864da = new C7864DA(elementaryStreamReader, this.A07);
                    this.A05.put(i3, c7864da);
                }
            }
            if (this.A03 && this.A04) {
                j3 = this.A00 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            } else {
                j3 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if (interfaceC7790By.A86() > j3) {
                this.A02 = true;
                this.A01.A5u();
            }
        }
        interfaceC7790By.AEO(this.A06.A00, 0, 2);
        this.A06.A0Y(0);
        int nextStartCode4 = this.A06.A0I();
        int i4 = nextStartCode4 + 6;
        if (c7864da == null) {
            interfaceC7790By.AGq(i4);
        } else {
            C8145I4 c8145i4 = this.A06;
            if (A08[3].length() != 16) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "j5TposUyMNBjvJQv7fBjXCxPICHPLvzQ";
            strArr[4] = "7epKzrJqV329mASYJ56vhWx8nQlYd13J";
            c8145i4.A0W(i4);
            interfaceC7790By.readFully(this.A06.A00, 0, i4);
            this.A06.A0Y(6);
            c7864da.A03(this.A06);
            C8145I4 c8145i5 = this.A06;
            int nextStartCode5 = this.A06.A05();
            c8145i5.A0X(nextStartCode5);
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A07.A08();
        for (int i3 = 0; i3 < i; i3++) {
            C7864DA c7864daValueAt = this.A05.valueAt(i3);
            String[] strArr = A08;
            String str = strArr[6];
            String str2 = strArr[2];
            int length = str.length();
            int i4 = str2.length();
            if (length != i4) {
                throw new RuntimeException();
            }
            A08[0] = "i2l135vnIgvDI5cE6wxXd3NswI9xNsO1";
            c7864daValueAt.A02();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        interfaceC7790By.AEO(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        int packStuffingLength = bArr[13] & 7;
        interfaceC7790By.A3s(packStuffingLength);
        interfaceC7790By.AEO(bArr, 0, 3);
        int packStuffingLength2 = bArr[0];
        int i3 = (packStuffingLength2 & 255) << 16;
        int packStuffingLength3 = bArr[1];
        int i4 = i3 | ((packStuffingLength3 & 255) << 8);
        int packStuffingLength4 = bArr[2];
        return 1 == ((packStuffingLength4 & 255) | i4);
    }
}
