package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9014WE implements InterfaceC74706X {
    public static byte[] A03;
    public static String[] A04 = {"mqH0C", "P", "Prv4rgxv4XvjDltPpSeqnrL7fWipLvZ8", "wRAQVkTW0Fdys8", "msKGEa7u", "", "70lhKNnmmmhMBIKZ0qoNvOWwjw91iHAS", "ylnG6cBHFe0YAiTdKU1DLGP7G6QidCUo"};
    public final /* synthetic */ C9396cU A00;
    public final /* synthetic */ C9007W7 A01;
    public final /* synthetic */ boolean A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ascii.f52483FS, 55, Utf8.REPLACEMENT_BYTE, 66, 59, 58, -10, 74, 69, -10, 58, 69, 77, 68, 66, 69, 55, 58, -10, 55, -10, 67, 59, 58, Utf8.REPLACEMENT_BYTE, 55, 4};
    }

    static {
        A01();
    }

    public C9014WE(C9007W7 c9007w7, C9396cU c9396cU, boolean z2) {
        this.A01 = c9007w7;
        this.A00 = c9396cU;
        this.A02 = z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0J();
            this.A01.A0a = null;
        }
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL);
        this.A01.A0c.A0E().A38(C8376Lu.A01(this.A01.A00), adErrorType.getErrorCode(), strA00);
        if (this.A01.A0G != null) {
            this.A01.A0G.ABs(C8242Jg.A01(adErrorType, strA00));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        this.A01.A0a = this.A00;
        if (this.A02 && this.A01.A0A != null) {
            this.A01.A0A.A0K();
        }
        if (this.A01.A0G != null) {
            if (this.A01.A0E.equals(EnumC8227JQ.A04) && !this.A01.A0q()) {
                this.A01.A0G.ACg();
            }
            if (this.A02) {
                C9007W7 c9007w7 = this.A01;
                String[] strArr = A04;
                if (strArr[4].length() != strArr[0].length()) {
                    String[] strArr2 = A04;
                    strArr2[4] = "lirdd0Qr";
                    strArr2[0] = "muvxx";
                    if (C8187Im.A1i(c9007w7.A0c) && this.A01.A0z() != null && this.A01.A0z().A19()) {
                        this.A01.A0M = AbstractC8606Pc.A01(this.A01.A0c, this.A01.A0z(), 4, new C9015WF(this));
                        return;
                    } else {
                        C9007W7 c9007w8 = this.A01;
                        if (A04[3].length() != 28) {
                            A04[6] = "Y1qaffLCA6OgZ6gO9VGOLjOrervRHVYN";
                            c9007w8.A0G.AB6();
                            return;
                        }
                    }
                }
                throw new RuntimeException();
            }
        }
    }
}
