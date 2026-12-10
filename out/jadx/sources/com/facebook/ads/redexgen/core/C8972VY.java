package com.facebook.ads.redexgen.core;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8972VY extends RelativeLayout implements InterfaceC8410MS {
    public static byte[] A0F;
    public static final String A0G;
    public long A00;
    public long A01;
    public String A02;
    public boolean A03;
    public String A04;
    public boolean A05;
    public final InterfaceC74085W A06;
    public final C74025Q A07;
    public final C9237Zs A08;
    public final InterfaceC8208J7 A09;
    public final InterfaceC8409MR A0A;
    public final C8489Nj A0B;
    public final C8490Nk A0C;
    public final InterfaceC8498Ns A0D;
    public final C8937Uy A0E;

    public static String A0C(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0F = new byte[]{90, 112, 112, 125, 112, Ascii.DC4, Utf8.REPLACEMENT_BYTE, 61, 112, 19, Utf8.REPLACEMENT_BYTE, 62, 36, 53, 62, 36, 112, Ascii.f52483FS, Utf8.REPLACEMENT_BYTE, 49, 52, 53, 52, 112, 4, 57, 61, 53, 106, 112, 48, Ascii.SUB, Ascii.SUB, Ascii.ETB, Ascii.SUB, 118, 85, 91, 94, Ascii.SUB, 124, 83, 84, 83, 73, 82, Ascii.SUB, 110, 83, 87, 95, 0, Ascii.SUB, 95, 117, 117, 120, 117, Ascii.f52481EM, 58, 52, 49, 117, 6, 33, 52, 39, 33, 117, 1, 60, 56, 48, 111, 117, 117, 95, 95, 82, 95, 45, Ascii.SUB, Ascii.f52482FF, Ascii.f52489SI, Ascii.DLE, 17, Ascii.f52482FF, Ascii.SUB, 95, 58, 17, Ascii.ESC, 95, 43, Ascii.SYN, Ascii.DC2, Ascii.SUB, 69, 95, 109, 71, 71, 74, 71, 52, 4, Ascii.NAK, 8, Ascii.f52493VT, Ascii.f52493VT, 71, 53, 2, 6, 3, Ascii.f52488RS, 71, 51, Ascii.f52490SO, 10, 2, 93, 71, 87, 125, 125, 112, 125, Ascii.f52490SO, 56, 46, 46, 52, 50, 51, 125, Ascii.ESC, 52, 51, 52, 46, 53, 125, 9, 52, 48, 56, 103, 125, 42, Ascii.SUB, 48, 48, 61, 48, 88, 113, 126, 116, 124, 117, 98, 48, 68, 121, 125, 117, 42, 48, 97, 81, 76, 84, 80, 70, 81, 3, 80, 70, 80, 80, 74, 76, 77, 3, 71, 66, 87, 66, 3, 79, 76, 68, 68, 70, 71, 3, 99, 3, 126, 125, 112, 106, 107, 37, 125, 115, 126, 113, 116, 67, 83, 78, 86, 82, 68, 83, 116, 115, 109, 85, 90, 95, 83, 88, 66, 98, 89, 93, 83, 88, 37, 44, 35, 41, 33, 40, Utf8.REPLACEMENT_BYTE, Ascii.f52481EM, 36, 32, 40};
    }

    static {
        A0D();
        A0G = C8972VY.class.getSimpleName();
    }

    public C8972VY(C74025Q c74025q, C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR) {
        C8937Uy c8937Uy;
        super(c9237Zs);
        this.A06 = new C8975Vb(this);
        this.A05 = true;
        this.A01 = -1L;
        this.A03 = true;
        this.A07 = c74025q;
        this.A09 = interfaceC8208J7;
        this.A0A = interfaceC8409MR;
        this.A08 = c9237Zs;
        if (c9237Zs.A0D() == null) {
            c9237Zs.A0E().A93();
        }
        this.A0D = A0E();
        if (AbstractC8188In.A02(c9237Zs) || c9237Zs.A0D() == null) {
            c8937Uy = new C8937Uy(c9237Zs, this.A0D);
        } else {
            c8937Uy = new C8937Uy(c9237Zs, c9237Zs.A0D(), this.A0D);
        }
        this.A0E = c8937Uy;
        this.A0B = new C8489Nj(c9237Zs, this.A0E);
        this.A0B.setId(View.generateViewId());
        this.A0B.setListener(new C8974Va(this));
        this.A0E.setBrowserNavigationListener(this.A0B.getBrowserNavigationListener());
        this.A0C = new C8490Nk(c9237Zs, null, R.attr.progressBarStyleHorizontal);
        A0F();
        c74025q.A0A(this.A06);
    }

    public InterfaceC8498Ns A0E() {
        return new C8973VZ(this);
    }

    public void A0F() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        this.A0A.A3q(this.A0B, layoutParams);
        RelativeLayout.LayoutParams webViewParams = new RelativeLayout.LayoutParams(-1, -2);
        webViewParams.addRule(3, this.A0B.getId());
        webViewParams.addRule(12);
        this.A0A.A3q(this.A0E, webViewParams);
        RelativeLayout.LayoutParams webViewParams2 = new RelativeLayout.LayoutParams(-1, (int) (AbstractC8345LP.A02 * 2.0f));
        webViewParams2.addRule(3, this.A0B.getId());
        this.A0C.setProgress(0);
        this.A0A.A3q(this.A0C, webViewParams2);
    }

    public void A0G() {
        this.A07.finish(1);
    }

    public void A0H(String str) {
    }

    public void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        if (this.A01 < 0) {
            this.A01 = System.currentTimeMillis();
        }
        String strA0C = A0C(231, 11, 97);
        String strA0C2 = A0C(220, 11, 26);
        String url = A0C(210, 10, 13);
        if (bundle == null) {
            this.A02 = intent.getStringExtra(url);
            this.A04 = intent.getStringExtra(strA0C2);
            this.A00 = intent.getLongExtra(strA0C, -1L);
        } else {
            this.A02 = bundle.getString(url);
            this.A04 = bundle.getString(strA0C2);
            this.A00 = bundle.getLong(strA0C, -1L);
        }
        String strA0C3 = this.A02 != null ? this.A02 : A0C(199, 11, 51);
        this.A0B.setUrl(strA0C3);
        this.A0E.loadUrl(strA0C3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        this.A0E.onPause();
        if (this.A03) {
            this.A03 = false;
            C8493Nn c8493NnA07 = new C8492Nm(this.A0E.getFirstUrl()).A01(this.A00).A03(this.A01).A04(this.A0E.getResponseEndMs()).A00(this.A0E.getDomContentLoadedMs()).A05(this.A0E.getScrollReadyMs()).A02(this.A0E.getLoadFinishMs()).A06(System.currentTimeMillis()).A07();
            this.A09.A9v(this.A04, c8493NnA07.A02());
            if (BuildConfigApi.isDebug()) {
                String str = A0C(169, 30, 15) + System.currentTimeMillis() + A0C(149, 20, 60) + c8493NnA07.A01 + A0C(53, 22, 121) + c8493NnA07.A03 + A0C(75, 24, 83) + c8493NnA07.A04 + A0C(0, 30, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES) + c8493NnA07.A00 + A0C(99, 24, 75) + c8493NnA07.A05 + A0C(30, 23, 22) + c8493NnA07.A02 + A0C(123, 26, 113) + c8493NnA07.A06;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        this.A0E.onResume();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
        bundle.putString(A0C(210, 10, 13), this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    public void onDestroy() {
        this.A07.A0B(this.A06);
        AbstractC8510O4.A03(this.A0E);
        this.A0E.destroy();
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }
}
