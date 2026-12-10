package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bs */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9358bs implements InterfaceC713110 {
    public static byte[] A02;
    public final /* synthetic */ C8001Fi A00;
    public final /* synthetic */ Runnable A01;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{69, Ascii.DC4, 78, 64, 19, 79, 78, Ascii.DC2, 77, 104, 109, 124, 120, 105, 126, 44, 101, Ascii.DEL, 44, 98, 121, 96, 96, 44, 99, 98, 44, 96, 99, 109, 104, 69, 98, 120, 105, 126, Ascii.DEL, 120, 101, 120, 101, 109, 96, 77, 104, 59, Ascii.f52483FS, 6, Ascii.ETB, 0, 1, 6, Ascii.ESC, 6, Ascii.ESC, 19, Ascii.f52488RS, 82, Ascii.ESC, Ascii.f52492US, 2, 0, Ascii.ETB, 1, 1, Ascii.ESC, Ascii.f52484GS, Ascii.f52483FS, 82, Ascii.DC4, Ascii.ESC, 0, Ascii.ETB, Ascii.SYN, Utf8.REPLACEMENT_BYTE, 48, 1, Utf8.REPLACEMENT_BYTE, 61, 42, 55, 40, 55, 42, 39, 101, 106, 96, 118, 107, 109, 96, 42, 109, 106, 112, 97, 106, 112, 42, 101, 103, 112, 109, 107, 106, 42, 82, 77, 65, 83, 34, 51, 42, 109, 108, 75, 108, 118, 103, 112, 113, 118, 107, 118, 107, 99, 110, 78, 109, 101, 101, 107, 108, 101, 75, 111, 114, 112, 103, 113, 113, 107, 109, 108};
    }

    public C9358bs(C8001Fi c8001Fi, Runnable runnable) {
        this.A00 = c8001Fi;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACC(C9401cZ c9401cZ, String str, boolean z2) {
        this.A00.A07.A0C();
        boolean z3 = !TextUtils.isEmpty(str);
        if (z2 && z3) {
            try {
                Intent intent = new Intent(A00(85, 26, 62));
                intent.setData(AbstractC8325L5.A00(str));
                C8312Kq.A0C(this.A00.A0B, intent);
            } catch (C8310Ko e3) {
                Throwable cause = e3.getCause();
                C8310Ko cause2 = e3;
                if (cause != null) {
                    cause2 = e3.getCause();
                }
                this.A00.A0B.A07().AA0(A00(74, 11, 100), AbstractC75628E.A04, new C75638F(cause2));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACD(C9401cZ c9401cZ) {
        this.A00.A07.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACE(C9401cZ c9401cZ) {
        this.A00.A07.A05();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACF(C9401cZ c9401cZ) {
        if (c9401cZ != this.A00.A00) {
            return;
        }
        if (c9401cZ == null) {
            this.A00.A0B.A07().AA0(A00(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 3, 121), AbstractC75628E.A0X, new C75638F(A00(8, 37, 54)));
            ACG(c9401cZ, AdError.internalError(2004));
            return;
        }
        this.A00.A0G().removeCallbacks(this.A01);
        this.A00.A01 = c9401cZ;
        this.A00.A0K();
        this.A00.A07.A0F(c9401cZ);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACG(C9401cZ c9401cZ, AdError adError) {
        if (c9401cZ != this.A00.A00) {
            return;
        }
        this.A00.A0G().removeCallbacks(this.A01);
        this.A00.A0P(c9401cZ);
        this.A00.A0B.A0E().A5F(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A07.A0G(new C8242Jg(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACH(C9401cZ c9401cZ) {
        AbstractC8255Ju.A05(A00(IronSourceConstants.FIRST_INSTANCE_RESULT, 31, 56), A00(45, 29, 72), A00(0, 8, 77));
        this.A00.A07.A0D();
        this.A00.A0N();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACI() {
        this.A00.A07.A08();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACJ() {
        this.A00.A07.A06();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void ACK() {
        this.A00.A07.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713110
    public final void onInterstitialActivityDestroyed() {
        this.A00.A07.A02();
    }
}
