package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7755BN extends FrameLayout implements InterfaceC8886U9 {
    public static byte[] A0A;
    public static String[] A0B = {"cNW8ZlUzhquZSz6XSi", "gKIjGDOIeaOzZR9qeyStr8duZ", "mQKfIuNnQZgt5ES8sx19fjwTYxycx0Lp", "WvoZHe7VElSdYX15O8PPMcOC5YskUK4l", "BfRVnLJiFu3hDnD", "WxgvJAZOXh", "crPtNK55mSnLeOXFeJGYeBq3ABMrpYK", "K6RBlZSEjGoukPcRXJY4znE0whNpCjIj"};
    public C8738Rk A00;
    public final int A01;
    public final AbstractC9379cD A02;
    public final C9237Zs A03;
    public final InterfaceC8208J7 A04;
    public final C8377Lv A05;
    public final InterfaceC8594PQ A06;
    public final C8605Pb A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 14);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{100, 70, 73, 0, 83, 7, 84, 83, 70, 85, 83, 7, 102, 82, 67, 78, 66, 73, 68, 66, 105, 66, 83, 80, 72, 85, 76, 102, 68, 83, 78, 81, 78, 83, 94, 9, 7, 106, 70, 76, 66, 7, 84, 82, 85, 66, 7, 83, 79, 70, 83, 7, 78, 83, 0, 84, 7, 78, 73, 7, 94, 72, 82, 85, 7, 102, 73, 67, 85, 72, 78, 67, 106, 70, 73, 78, 65, 66, 84, 83, 9, 95, 74, 75, 7, 65, 78, 75, 66, 9, Ascii.CAN, Ascii.f52483FS, Ascii.f52492US, 43, 58, 55, 59, 48, 61, 59, Ascii.DLE, 59, 42, 41, 49, 44, 53, 69, 74, 123, 69, 71, 80, 77, 82, 77, 80, 93, 4, Ascii.f52493VT, Ascii.f52490SO, 4, Ascii.f52482FF, 56, Ascii.DC4, 8, Ascii.DC2, Ascii.NAK, 4, 2, 90, 85, 64, 93, 66, 81, 117, 80, 112, 85, 64, 85, 118, 65, 90, 80, 88, 81, Ascii.ESC, Ascii.f52484GS, Ascii.f52493VT, Ascii.f52483FS, Ascii.f52480CR, 2, 7, Ascii.f52480CR, 5, Ascii.SYN, 9, 5, Ascii.ETB, 52, Ascii.f52481EM, Ascii.DLE, 5};
    }

    static {
        A02();
    }

    public C7755BN(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8594PQ interfaceC8594PQ, AbstractC9379cD abstractC9379cD, String str, int i3, C8377Lv c8377Lv) {
        super(c9237Zs);
        this.A03 = c9237Zs;
        this.A04 = interfaceC8208J7;
        this.A02 = abstractC9379cD;
        this.A08 = str;
        this.A06 = interfaceC8594PQ;
        this.A01 = i3;
        C8605Pb preloadedDynamicWebViewController = AbstractC8606Pc.A02(abstractC9379cD.A0l());
        if (preloadedDynamicWebViewController != null) {
            this.A07 = preloadedDynamicWebViewController;
            this.A09 = true;
        } else {
            this.A07 = new C8605Pb(this.A03, abstractC9379cD, interfaceC8208J7, i3);
            AbstractC8606Pc.A03(abstractC9379cD, this.A07);
            this.A09 = false;
        }
        if (c8377Lv != null) {
            this.A05 = c8377Lv;
            this.A07.A0Z(c8377Lv);
        } else {
            this.A05 = this.A07.A0L();
        }
        this.A07.A0c(new C8893UG(this));
        this.A07.A0a(interfaceC8594PQ);
        EnumC8350LU.A04(this, EnumC8350LU.A0B);
        if (C8187Im.A1p(c9237Zs)) {
            c9237Zs.A0A().AHQ(this.A07.A0O(), abstractC9379cD.A1U(), false, false, true);
        }
        A04();
    }

    private final void A03() {
        this.A07.A0d(this);
        if (!this.A09) {
            this.A03.A0E().A5d();
            this.A07.A0X();
        } else {
            this.A03.A0E().A5e();
            if (this.A07.A0k()) {
                if (this.A01 == 4) {
                    if (this.A06 != null) {
                        this.A06.ABp(this);
                    }
                    if (C8187Im.A1p(this.A03)) {
                        InterfaceC8220JJ interfaceC8220JJA0A = this.A03.A0A();
                        if (A0B[1].length() != 25) {
                            throw new RuntimeException();
                        }
                        A0B[5] = "";
                        interfaceC8220JJA0A.ABh();
                    }
                } else {
                    AGz();
                }
            }
        }
        A08();
    }

    private final void A04() {
        C8605Pb.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent intent, AbstractC9379cD abstractC9379cD) {
        intent.putExtra(A01(157, 8, InterfaceC13347c3.d.b.f99517h), EnumC8277KG.A07);
        intent.putExtra(A01(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 18, 58), abstractC9379cD);
        intent.addFlags(DriveFile.MODE_READ_ONLY);
    }

    private final void A06(AbstractC9379cD abstractC9379cD) {
        AdActivityIntent adActivityIntentA04 = C8312Kq.A04(this.A03);
        A05(adActivityIntentA04, abstractC9379cD);
        try {
            C8312Kq.A0A(this.A03, adActivityIntentA04);
        } catch (Exception e3) {
            this.A03.A07().AA0(A01(107, 11, 42), AbstractC75628E.A0D, new C75638F(e3));
            Log.e(A01(90, 17, 80), A01(0, 90, 41), e3);
        }
    }

    private void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8523OH c8523oh = new C8523OH(this.A03, this.A08, this.A00, this.A05, this.A04, this.A02.A1Q());
        HashMap map = new HashMap();
        map.put(A01(118, 12, 105), A01(148, 9, 96));
        c8523oh.A08(this.A02.A1U(), str, map);
    }

    public final void A08() {
        AbstractC8385M3.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8q() {
        A07(this.A02.A1P().A0G().A05());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8r(String str) {
        A07(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8v() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A9j() {
        new Handler(Looper.getMainLooper()).post(new C8892UF(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AC2() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AC6() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void ACm(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void ADb() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AE5(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AE7(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AEK(String str) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AGz() {
        if (this.A06 != null) {
            this.A06.ABp(this);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void close() {
    }

    public InterfaceC8208J7 getAdEventManager() {
        return this.A04;
    }

    public C8605Pb getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setAdViewabilityChecker(C8738Rk c8738Rk) {
        this.A00 = c8738Rk;
        this.A07.A0e(c8738Rk);
    }
}
