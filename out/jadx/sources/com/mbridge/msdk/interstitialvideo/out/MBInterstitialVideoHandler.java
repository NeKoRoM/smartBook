package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.interstitialvideo.p273a.C16539a;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.p292b.C16679d;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.reward.p309b.C17049a;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class MBInterstitialVideoHandler {

    /* JADX INFO: renamed from: a */
    private String f123771a;

    /* JADX INFO: renamed from: b */
    private C17049a f123772b;

    /* JADX INFO: renamed from: c */
    private String f123773c;

    /* JADX INFO: renamed from: d */
    private String f123774d;

    /* JADX INFO: renamed from: e */
    private String f123775e;

    /* JADX INFO: renamed from: f */
    private String f123776f;

    /* JADX INFO: renamed from: g */
    private String f123777g;

    /* JADX INFO: renamed from: h */
    private C16679d f123778h;

    /* JADX INFO: renamed from: j */
    private InterstitialVideoListener f123780j;

    /* JADX INFO: renamed from: p */
    private int f123786p;

    /* JADX INFO: renamed from: q */
    private int f123787q;

    /* JADX INFO: renamed from: r */
    private int f123788r;

    /* JADX INFO: renamed from: i */
    private boolean f123779i = false;

    /* JADX INFO: renamed from: k */
    private int f123781k = 2;

    /* JADX INFO: renamed from: l */
    private boolean f123782l = false;

    /* JADX INFO: renamed from: m */
    private boolean f123783m = false;

    /* JADX INFO: renamed from: n */
    private boolean f123784n = false;

    /* JADX INFO: renamed from: o */
    private boolean f123785o = false;

    public MBInterstitialVideoHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.f123771a = str;
        this.f123773c = str2;
    }

    public MBInterstitialVideoHandler(String str, String str2) {
        this.f123773c = str2;
        this.f123771a = str;
    }

    /* JADX INFO: renamed from: a */
    private void m113218a() {
        if (this.f123772b == null) {
            m113219a(this.f123771a, this.f123773c);
        }
        if (this.f123783m) {
            this.f123772b.m114443a(new C16539a(this.f123780j, this.f123773c, false));
            this.f123783m = false;
        }
        if (this.f123784n) {
            this.f123772b.m114445a(this.f123774d, this.f123775e, this.f123776f, this.f123777g);
            this.f123784n = false;
        }
        C17049a c17049a = this.f123772b;
        if (c17049a != null) {
            c17049a.m114442a(this.f123786p, this.f123788r, this.f123787q);
            this.f123772b.m114441a(this.f123781k);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113219a(String str, String str2) {
        try {
            if (this.f123772b == null) {
                C17049a c17049a = new C17049a();
                this.f123772b = c17049a;
                c17049a.m114447a(true);
                this.f123772b.m114451b(str, str2);
                C16181h.m111482a().m111496e(str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113220b() {
        if (this.f123778h == null) {
            m113221b(this.f123771a, this.f123773c);
        }
        if (this.f123782l) {
            this.f123778h.mo113782a(new InterstitialVideoListenerWrapper(this.f123780j));
            this.f123782l = false;
        }
        if (this.f123785o) {
            MBridgeGlobalCommon.setAlertDialogText(this.f123773c, this.f123774d, this.f123775e, this.f123776f, this.f123777g);
            this.f123785o = false;
        }
        C16679d c16679d = this.f123778h;
        if (c16679d != null) {
            c16679d.m113787a(this.f123786p, this.f123788r, this.f123787q);
            this.f123778h.m113786a(this.f123781k);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113221b(String str, String str2) {
        if (this.f123778h == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.f123778h = new C16679d(287, str, TextUtils.isEmpty(str2) ? "" : str2, false);
            C16181h.m111482a().m111496e(str2);
        }
    }

    public void clearVideoCache() {
        if (this.f123779i) {
            return;
        }
        try {
            if (this.f123772b != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.f123779i) {
            C16679d c16679d = this.f123778h;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.f123772b;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.f123779i) {
            C16679d c16679d = this.f123778h;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.f123772b;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isReady() {
        if (this.f123779i) {
            C16679d c16679d = this.f123778h;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.f123772b;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void load() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f123779i = zM112488a;
        if (zM112488a) {
            m113220b();
            C16679d c16679d = this.f123778h;
            if (c16679d != null) {
                c16679d.mo113784a(true, "");
                return;
            }
            return;
        }
        m113218a();
        if (this.f123772b != null) {
            this.f123772b.m114448a(true, C16457d.m112733a().m112737a(0, 287, this.f123773c, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f123779i = zM112488a;
        if (zM112488a) {
            m113220b();
            C16679d c16679d = this.f123778h;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        m113218a();
        if (this.f123772b != null) {
            this.f123772b.m114448a(false, C16457d.m112733a().m112737a(0, 287, this.f123773c, true, 1));
        }
    }

    public void playVideoMute(int i3) {
        this.f123781k = i3;
        if (this.f123779i) {
            C16679d c16679d = this.f123778h;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.f123772b;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f123774d = str;
        this.f123775e = str2;
        this.f123776f = str3;
        this.f123777g = str4;
        this.f123784n = true;
        this.f123785o = true;
    }

    public void setIVRewardEnable(int i3, double d3) {
        this.f123786p = i3;
        this.f123787q = (int) (d3 * 100.0d);
        this.f123788r = C16393a.f123062J;
    }

    public void setIVRewardEnable(int i3, int i4) {
        this.f123786p = i3;
        this.f123787q = i4;
        this.f123788r = C16393a.f123063K;
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f123780j = interstitialVideoListener;
        this.f123783m = true;
        this.f123782l = true;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f123780j = interstitialVideoListener;
        this.f123783m = true;
        this.f123782l = true;
    }

    public void show() {
        if (this.f123779i) {
            m113220b();
            C16679d c16679d = this.f123778h;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        m113218a();
        if (this.f123772b != null) {
            this.f123772b.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(0, 287, this.f123773c, false, -1));
        }
    }
}
