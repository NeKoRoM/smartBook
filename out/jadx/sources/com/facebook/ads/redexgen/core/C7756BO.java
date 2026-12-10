package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7756BO extends FrameLayout implements InterfaceC8410MS, InterfaceC8886U9 {
    public static byte[] A0I;
    public static String[] A0J = {"UTx0mthy689a2sWy4JVu0tmbo5tf7DAX", "DpQrJfF4GGVCKG366ycalUQvQmaAeTpv", "eTaJ9UlZkoiVo78onrsfkh8qyWU6l07Y", "ASk", "tRl9yBUHWghtVC3MTlEkON1DGIMHt5L9", "IjjI8eijgHBxehc5IxL2bCSmbEZHlZYm", "ajbOHBl4KDnxYMWXO0J67", "uiq3lL8JcMvDgND3txStxUQziaPHduab"};
    public C74025Q A00;
    public InterfaceC74085W A01;
    public InterfaceC8615Pl A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final AbstractC9379cD A06;
    public final C9237Zs A07;
    public final InterfaceC8208J7 A08;
    public final C8216JF A09;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A0A;
    public final C8377Lv A0B;
    public final InterfaceC8409MR A0C;
    public final InterfaceC8453N9 A0D;
    public final C8597PT A0E;
    public final C8605Pb A0F;
    public final AbstractC8737Rj A0G;
    public final C8738Rk A0H;

    public static String A0B(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0I = new byte[]{Ascii.CAN, 47, 47, 50, 47, 125, 62, 47, 56, 60, 41, 52, 51, 58, 125, 62, 50, 51, 59, 52, 58, 125, Ascii.ETB, Ascii.f52490SO, Ascii.DC2, 19, 78, 69, 76, 68, 67, 72, 73, 114, 76, 73, 36, 47, 38, 46, 41, 34, 35, Ascii.CAN, 38, 35, Ascii.CAN, 46, 41, 35, 34, Utf8.REPLACEMENT_BYTE, 46, 37, 44, 36, 35, 40, 41, Ascii.DC2, 44, 41, Ascii.DC2, 57, 34, 57, 44, 33, 91, 80, 89, 81, 86, 93, 92, 103, 76, 81, 85, 93, 103, 75, 72, 93, 86, 76, 35, 44, 41, 35, 43, Ascii.f52492US, 51, 47, 53, 50, 35, 37, 74, 76, 90, 77, 92, 83, 86, 92, 84};
    }

    static {
        A0D();
    }

    public C7756BO(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, AbstractC9379cD abstractC9379cD, InterfaceC8453N9 interfaceC8453N9, int i3) {
        super(c9237Zs);
        this.A01 = new C8899UM(this);
        this.A0G = new C8898UL(this);
        this.A03 = true;
        this.A07 = c9237Zs;
        this.A08 = interfaceC8208J7;
        this.A0C = interfaceC8409MR;
        this.A06 = abstractC9379cD;
        this.A0D = interfaceC8453N9;
        C8605Pb c8605PbA02 = AbstractC8606Pc.A02(abstractC9379cD.A0l());
        if (c8605PbA02 == null) {
            this.A0F = new C8605Pb(this.A07, abstractC9379cD, interfaceC8208J7, i3);
            this.A04 = false;
        } else {
            this.A0F = c8605PbA02;
            this.A04 = true;
        }
        this.A09 = this.A0F.A0K();
        this.A0B = this.A0F.A0L();
        this.A0F.A0c(new C8897UK(this));
        AbstractC8385M3.A0G(1003, this.A0F.A0O());
        if (this.A06.A11()) {
            this.A0E = new C8597PT(this.A07, this.A08, this.A06, new C74786f(this.A07), this.A09, this.A0C, this.A0D, new C8896UJ(this));
            this.A0E.A0N();
            this.A0F.A0O().setOnTouchListener(new ViewOnTouchListenerC8593PP(this));
            addView(this.A0E, new FrameLayout.LayoutParams(-1, -1));
        } else {
            this.A0E = null;
        }
        ViewGroup mediaView = getMediaView();
        this.A0H = new C8738Rk(mediaView, 1, new WeakReference(this.A0G), this.A07);
        this.A0H.A0W(this.A06.A0O());
        this.A0H.A0X(this.A06.A0P());
        this.A0F.A0e(this.A0H);
        this.A0A = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A0A.A05(EnumC8371Lp.A02);
        setBackgroundColor(0);
        if (C8187Im.A1p(c9237Zs)) {
            c9237Zs.A0A().AHQ(mediaView, abstractC9379cD.A1U(), false, false, true);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            boolean zA1a = abstractC9379cD.A1a();
            String strA0B = A0B(68, 18, 20);
            String strA0B2 = A0B(36, 16, 107);
            String strA0B3 = A0B(52, 16, 97);
            String strA0B4 = A0B(26, 10, 1);
            if (zA1a) {
                jSONObject.put(strA0B4, true);
                jSONObject.put(strA0B3, 2);
                jSONObject.put(strA0B2, 0);
                jSONObject.put(strA0B, this.A06.A0V());
            } else if (C8326L6.A05(abstractC9379cD.A0b())) {
                jSONObject.put(strA0B4, true);
                jSONObject.put(strA0B3, 2);
                jSONObject.put(strA0B2, 1);
                jSONObject.put(strA0B, this.A06.A0V());
            }
            this.A0F.A0j(jSONObject);
        } catch (JSONException unused) {
            this.A0F.A0M().A04(AbstractC75628E.A15, A0B(0, 26, 113));
        }
    }

    private void A0C() {
        C8637Q7 c8637q7A0F = new C8635Q5(this.A07, this.A06.A1P().A0F(), this.A06.A1S()).A0A(this.A06.A1O().A01()).A0F();
        addView(c8637q7A0F, new FrameLayout.LayoutParams(-1, -1));
        c8637q7A0F.A04(new C8894UH(this));
    }

    private final void A0E() {
        this.A0F.A0d(this);
        if (!this.A04) {
            this.A07.A0E().A5d();
            this.A0F.A0X();
        } else {
            this.A07.A0E().A5e();
            if (this.A0F.A0k()) {
                AGz();
                if (C8187Im.A1p(this.A07)) {
                    this.A07.A0A().ABh();
                }
            }
        }
        ViewGroup viewGroup = (ViewGroup) this.A0F.A0O().getParent();
        if (viewGroup != null) {
            C8605Pb c8605Pb = this.A0F;
            String[] strArr = A0J;
            if (strArr[0].charAt(1) != strArr[2].charAt(1)) {
                throw new RuntimeException();
            }
            A0J[6] = "m5i7x933C7hHEFpC39NkE";
            ViewGroup parent = c8605Pb.A0O();
            viewGroup.removeView(parent);
        }
        addView(this.A0F.A0O(), new FrameLayout.LayoutParams(-1, -1));
        this.A0C.A3q(this, new RelativeLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 19 && this.A06.A12()) {
            this.A0A.A05(EnumC8371Lp.A03);
        }
    }

    private void A0F(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8523OH c8523oh = new C8523OH(this.A07, this.A0D.A6p(), this.A0H, this.A0B, this.A08, this.A06.A1Q(), this.A0C);
        HashMap map = new HashMap();
        map.put(A0B(86, 12, 108), A0B(98, 9, 19));
        c8523oh.A08(this.A06.A1U(), str, map);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8q() {
        A0F(this.A06.A1P().A0G().A05());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8r(String str) {
        A0F(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A8v() {
        this.A0C.A4P(this.A0D.A6F());
        C8668Qc serverSideRewardHandler = new C8668Qc(this.A07, this.A0D, this.A06.A0m(), this.A0C);
        serverSideRewardHandler.A05();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void A9j() {
        new Handler(Looper.getMainLooper()).post(new C8895UI(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        C8605Pb.A0B().incrementAndGet();
        c74025q.A0A(this.A01);
        this.A00 = c74025q;
        A0E();
        if (this.A06.A1P().A0R()) {
            A0C();
        } else {
            this.A0F.A0W();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AC2() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AC6() {
        if (this.A0E != null) {
            this.A0E.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void ACm(boolean z2) {
        if (this.A0E != null) {
            this.A0E.A0R(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        if (this.A0E != null) {
            this.A0E.A0S(z2);
        }
        if (z2) {
            this.A0F.A0Q();
        } else {
            this.A0F.A0T();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        if (this.A0E != null) {
            this.A0E.A0T(z2);
        }
        if (this.A03) {
            this.A03 = false;
        } else if (z2) {
            this.A0F.A0P();
        } else {
            this.A0F.A0Y();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void ADb() {
        if (this.A0E != null) {
            this.A0E.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AE5(boolean z2) {
        if (this.A0E != null) {
            this.A0E.A0U(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AE7(boolean z2) {
        if (this.A0E != null) {
            this.A0E.A0V(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AEK(String str) {
        String urlString = this.A06.A1V(str);
        if (urlString == null) {
            return;
        }
        C8322L2.A0M(new C8322L2(), this.A07, AbstractC8325L5.A00(urlString), this.A06.A1U());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void AGz() {
        if (!this.A05) {
            this.A0H.A0U();
            this.A05 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8886U9
    public final void close() {
        if (this.A00 == null) {
            return;
        }
        this.A00.finish(4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A06.A1U();
    }

    private ViewGroup getMediaView() {
        if (this.A0E != null) {
            return this.A0E;
        }
        return this.A0F.A0O();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        if (C8187Im.A1p(this.A07)) {
            this.A07.A0A().AHC(getMediaView());
        }
        C8597PT c8597pt = this.A0E;
        String[] strArr = A0J;
        if (strArr[4].charAt(27) != strArr[5].charAt(27)) {
            throw new RuntimeException();
        }
        A0J[6] = "GZe1biqFkGajjfTMFdC84";
        if (c8597pt != null) {
            this.A0E.A0O();
        }
        this.A0A.A03();
        this.A08.A9x(this.A06.A1U(), new C8514O8().A02(this.A0B).A03(this.A0H).A05());
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        AbstractC8606Pc.A04(this.A06.A0l());
        C8605Pb.A0B().decrementAndGet();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }

    public void setRtfActionsJavascriptListener(InterfaceC8615Pl interfaceC8615Pl) {
        this.A02 = interfaceC8615Pl;
    }
}
