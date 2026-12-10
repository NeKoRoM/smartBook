package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8597PT extends FrameLayout {
    public static byte[] A0L;
    public static String[] A0M = {"nL4f6tElOIWkWIMY", "pafc", "mmt", "r2KL", "cPD1EcNrMsc9Il", "HjHry0SxIHtlyHB0wW8GJ6CkWWRugdPq", "pjLQgfnHLp272wJByK44k5CENQyu64qM", "USuv5isgmNE5xLLzg"};
    public EnumC8684Qs A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC9379cD A05;
    public final C74786f A06;
    public final C9237Zs A07;
    public final C8216JF A08;
    public final InterfaceC8409MR A09;
    public final InterfaceC8453N9 A0A;
    public final InterfaceC8596PS A0B;
    public final C8827TC A0C;
    public final C8822T7 A0D;
    public final C76379S A0E;
    public final AbstractC8799Sj A0F;
    public final AbstractC8797Sh A0G;
    public final AbstractC8793Sd A0H;
    public final AbstractC8741Rn A0I;
    public final AbstractC8701R9 A0J;
    public final AbstractC8700R8 A0K;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0M[0].length() != 16) {
                throw new RuntimeException();
            }
            A0M[0] = "7kRjpWt7kPSYf5Zn";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 13);
            i6++;
        }
    }

    public static void A0C() {
        A0L = new byte[]{-112, -94, -97, -97, -110, -101, -95, -127, -106, -102, -110, -81, -64, -67, -84, -65, -76, -70, -71, -20, -12, -13, -28, -29, -14, -29, -9, -11, -25, -26, -60, -5, -41, -11, -25, -12, -19, -17, -20, -28, -17, -30, -16, -16};
    }

    static {
        A0C();
    }

    public C8597PT(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, C74786f c74786f, C8216JF c8216jf, InterfaceC8409MR interfaceC8409MR, InterfaceC8453N9 interfaceC8453N9, InterfaceC8596PS interfaceC8596PS) {
        super(c9237Zs);
        this.A0J = new C7754BM(this);
        this.A0I = new C7753BL(this);
        this.A0H = new C7752BK(this);
        this.A0K = new C7750BI(this);
        this.A0F = new C7742BA(this);
        this.A0G = new C7741B9(this);
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A01 = false;
        this.A07 = c9237Zs;
        this.A05 = abstractC9379cD;
        this.A06 = c74786f;
        this.A08 = c8216jf;
        this.A09 = interfaceC8409MR;
        this.A0A = interfaceC8453N9;
        this.A0D = new C8822T7(c9237Zs);
        this.A0B = interfaceC8596PS;
        this.A0D.setFunnelLoggingHandler(c8216jf);
        this.A0D.getEventBus().A03(this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G);
        this.A0E = new C76379S(c9237Zs, interfaceC8208J7, this.A0D, abstractC9379cD.A1U());
        if (C8187Im.A1q(this.A07)) {
            this.A0C = new C8827TC(c9237Zs, interfaceC8208J7, this.A0D, abstractC9379cD.A1U(), this.A0E, null);
        } else {
            this.A0C = null;
        }
        A0B();
        this.A0D.setVideoURI(this.A06.A0S(this.A05.A1P().A0E().A08()));
        A09();
        AbstractC8385M3.A0M(this, this.A05.A1O().A01().A07(true));
        String videoUrl = abstractC9379cD.A1P().A0E().A07();
        if (!TextUtils.isEmpty(videoUrl)) {
            AbstractC8543Ob.A00(c9237Zs, this, videoUrl);
        }
        addView(this.A0D, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A03() {
        return A04(this.A0D.getCurrentPositionInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A04(int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A02(0, 11, 32), i3);
            jSONObject.put(A02(11, 8, 62), this.A0D.getDuration());
            jSONObject.put(A02(19, 5, IronSourceConstants.FIRST_INSTANCE_RESULT), this.A0D.A0i());
            jSONObject.put(A02(24, 12, 117), this.A0D.A0k());
            return jSONObject;
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A02) {
            return;
        }
        this.A02 = true;
    }

    private void A08() {
        this.A0D.postDelayed(new C8890UD(this), C8187Im.A0M(this.A07));
    }

    private void A09() {
        this.A0D.postDelayed(new C8889UC(this), C8187Im.A0N(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        this.A0B.AE1(A02(36, 8, InterfaceC13347c3.d.b.INSTANCE_DESTROYED), A03());
    }

    private void A0B() {
        if (!TextUtils.isEmpty(this.A05.A1P().A0E().A07())) {
            C75197V c75197v = new C75197V(this.A07);
            this.A0D.A0c(c75197v);
            c75197v.setImage(this.A05.A1P().A0E().A07());
        }
        C75087G c75087g = new C75087G(this.A07, true, this.A08);
        this.A0D.A0c(c75087g);
        this.A0D.A0c(new C8540OY(c75087g, EnumC8697R5.A02, true));
        this.A0D.A0c(new C75127L(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C76339O c76339o) {
        if (this.A0D.getState() == EnumC8735Rh.A02 && C8187Im.A1U(this.A07)) {
            this.A0D.postDelayed(new C8888UB(this, c76339o), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(String str) {
        this.A07.A0E().A3L(str);
        if (C8187Im.A1V(this.A07)) {
            A07();
        } else {
            this.A09.A4P(this.A0A.A7M());
            this.A09.A4P(this.A0A.A7I());
        }
    }

    public final void A0N() {
        this.A0D.setVolume(this.A05.A1P().A0E().A09() ? 0.0f : 1.0f);
        this.A0D.A0b(EnumC8684Qs.A02, 26);
        A08();
    }

    public final void A0O() {
        if (this.A0D != null) {
            if (!this.A02) {
                this.A0D.A0a(EnumC8679Qn.A03);
            }
            this.A0D.getEventBus().A04(this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G);
            this.A0D.A0V();
        }
        if (this.A0C != null) {
            this.A0C.A05();
        }
        this.A0E.A0o();
    }

    public final void A0P() {
        this.A0D.A0Z(9);
        AbstractC8385M3.A0T(this);
        AbstractC8385M3.A0H(this.A0D);
        AbstractC8385M3.A0b(this.A0D);
    }

    public final void A0Q() {
        this.A0D.A0a(EnumC8679Qn.A04);
    }

    public final void A0R(boolean z2) {
        if (z2) {
            this.A0D.setVolume(0.0f);
        } else {
            this.A0D.setVolume(1.0f);
        }
        A0A();
    }

    public final void A0S(boolean z2) {
        if (this.A0D.A0j()) {
            return;
        }
        this.A00 = this.A0D.getVideoStartReason();
        this.A01 = z2;
        this.A0D.A0e(false, 19);
    }

    public final void A0T(boolean z2) {
        if (this.A0D.A0k() || this.A02 || this.A0D.getState() == EnumC8735Rh.A06 || this.A00 == null) {
            return;
        }
        if (!this.A01 || z2) {
            this.A0D.A0b(this.A00, 27);
        }
    }

    public final void A0U(boolean z2) {
        this.A0D.A0e(z2, 18);
    }

    public final void A0V(boolean z2) {
        this.A0D.A0b(EnumC8684Qs.A04, 25);
    }
}
