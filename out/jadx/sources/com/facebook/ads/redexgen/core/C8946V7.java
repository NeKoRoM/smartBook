package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8946V7 implements InterfaceC8410MS {
    public static byte[] A0D;
    public int A00;
    public C8827TC A01;
    public C76379S A02;
    public String A03;
    public final C9237Zs A04;
    public final InterfaceC8208J7 A05;
    public final InterfaceC8409MR A06;
    public final InterfaceC8448N4 A07;
    public final C8822T7 A08;
    public final AbstractC8741Rn A0C = new C7781Bp(this);
    public final AbstractC8793Sd A0B = new C7780Bo(this);
    public final AbstractC8799Sj A09 = new C7779Bn(this);
    public final AbstractC8797Sh A0A = new C7778Bm(this);

    static {
        A03();
    }

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{44, 56, 57, 34, 61, 33, 44, 52, 122, 117, 112, 124, 119, 109, 77, 118, 114, 124, 119, Ascii.DC4, Ascii.DC2, 4, 47, 0, Ascii.NAK, 8, Ascii.ETB, 4, 34, Ascii.NAK, 0, 35, Ascii.DC4, Ascii.NAK, Ascii.NAK, Ascii.f52490SO, Ascii.f52489SI, 55, 40, 37, 36, 46, 8, 47, 53, 36, 51, 50, 53, 40, 53, 32, 45, 4, 55, 36, 47, 53, 81, 78, 67, 66, 72, 107, 72, 64, 64, 66, 85, 116, 107, 102, 103, 109, 79, 82, 70, 103, 120, 117, 116, 126, 66, 116, 116, 122, 69, 120, 124, 116, Utf8.REPLACEMENT_BYTE, 32, 45, 44, 38, Ascii.f52483FS, Ascii.ESC, 5};
    }

    public C8946V7(C9237Zs c9237Zs, InterfaceC8448N4 interfaceC8448N4, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR) {
        this.A04 = c9237Zs;
        this.A05 = interfaceC8208J7;
        this.A07 = interfaceC8448N4;
        this.A08 = new C8822T7(c9237Zs);
        this.A08.A0c(new C75768S(c9237Zs));
        this.A08.getEventBus().A03(this.A0C, this.A0B, this.A09, this.A0A);
        this.A06 = interfaceC8409MR;
        this.A08.setIsFullScreen(true);
        this.A08.setVolume(1.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        interfaceC8409MR.A3q(this.A08, layoutParams);
        C8417MZ closeButton = new C8417MZ(c9237Zs);
        closeButton.setOnClickListener(new ViewOnClickListenerC8446N2(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        interfaceC8409MR.A3q(closeButton, params);
    }

    public final void A04(int i3) {
        this.A08.setVideoProgressReportIntervalMs(i3);
    }

    public final void A05(View view) {
        this.A08.setControlsAnchorView(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        String ctaText = A02(8, 11, 127);
        if (bundle == null) {
            this.A03 = intent.getStringExtra(ctaText);
        } else {
            this.A03 = bundle.getString(ctaText);
        }
        String stringExtra = intent.getStringExtra(A02(19, 18, 7));
        if (stringExtra != null && !stringExtra.isEmpty()) {
            C8648QI c8648qi = new C8648QI(this.A04, stringExtra);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            int i3 = (int) (16.0f * AbstractC8345LP.A02);
            layoutParams.setMargins(i3, i3, i3, i3);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            c8648qi.setOnClickListener(new ViewOnClickListenerC8447N3(this));
            this.A06.A3q(c8648qi, layoutParams);
        }
        this.A00 = intent.getIntExtra(A02(77, 13, 119), 0);
        this.A02 = new C76379S(this.A04, this.A05, this.A08, this.A03, intent.getBundleExtra(A02(58, 11, 65)), null);
        if (C8187Im.A1q(this.A04)) {
            this.A01 = new C8827TC(this.A04, this.A05, this.A08, this.A03, this.A02, null);
        } else {
            this.A01 = null;
        }
        this.A08.setVideoMPD(intent.getStringExtra(A02(69, 8, 100)));
        this.A08.setVideoURI(intent.getStringExtra(A02(90, 8, 47)));
        if (this.A00 > 0) {
            this.A08.A0Y(this.A00);
        }
        if (intent.getBooleanExtra(A02(0, 8, 43), false)) {
            this.A08.A0b(EnumC8684Qs.A04, 17);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        this.A06.A4Q(A02(37, 21, 39), new C8795Sf());
        this.A08.A0W();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        this.A06.A4Q(A02(37, 21, 39), new C8794Se());
        if (!this.A08.A0k()) {
            this.A08.A0b(EnumC8684Qs.A04, 18);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        this.A06.A4Q(A02(37, 21, 39), new C8698R6(this.A00, this.A08.getCurrentPositionInMillis()));
        this.A02.A0i(this.A08.getCurrentPositionInMillis());
        if (this.A01 != null) {
            this.A01.A06();
        }
        this.A08.A0Z(1);
        this.A08.A0V();
    }
}
