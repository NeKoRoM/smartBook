package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newinterstitial.p287a.C16640a;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.p292b.C16679d;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.reward.p309b.C17049a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBBidNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a */
    private final String f124207a;

    /* JADX INFO: renamed from: b */
    private String f124208b;

    /* JADX INFO: renamed from: c */
    private String f124209c;

    /* JADX INFO: renamed from: d */
    private String f124210d;

    /* JADX INFO: renamed from: e */
    private String f124211e;

    /* JADX INFO: renamed from: f */
    private C17049a f124212f;

    /* JADX INFO: renamed from: g */
    private String f124213g;

    /* JADX INFO: renamed from: h */
    private C16679d f124214h;

    /* JADX INFO: renamed from: j */
    private NewInterstitialListener f124216j;

    /* JADX INFO: renamed from: p */
    private int f124222p;

    /* JADX INFO: renamed from: q */
    private int f124223q;

    /* JADX INFO: renamed from: r */
    private int f124224r;

    /* JADX INFO: renamed from: i */
    private boolean f124215i = false;

    /* JADX INFO: renamed from: k */
    private int f124217k = 2;

    /* JADX INFO: renamed from: l */
    private boolean f124218l = false;

    /* JADX INFO: renamed from: m */
    private boolean f124219m = false;

    /* JADX INFO: renamed from: n */
    private boolean f124220n = false;

    /* JADX INFO: renamed from: o */
    private boolean f124221o = false;

    public MBBidNewInterstitialHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.f124207a = str;
        this.f124213g = str2;
    }

    public MBBidNewInterstitialHandler(String str, String str2) {
        this.f124207a = str;
        this.f124213g = str2;
    }

    /* JADX INFO: renamed from: a */
    private void m113577a() {
        if (this.f124212f == null) {
            m113578a(this.f124207a, this.f124213g);
        }
        if (this.f124219m) {
            C17049a c17049a = this.f124212f;
            if (c17049a != null) {
                c17049a.m114443a(new C16640a(this.f124216j, this.f124213g, true));
            }
            this.f124219m = false;
        }
        if (this.f124220n) {
            C17049a c17049a2 = this.f124212f;
            if (c17049a2 != null) {
                c17049a2.m114445a(this.f124209c, this.f124208b, this.f124210d, this.f124211e);
            }
            this.f124220n = false;
        }
        C17049a c17049a3 = this.f124212f;
        if (c17049a3 != null) {
            c17049a3.m114441a(this.f124217k);
            this.f124212f.m114442a(this.f124222p, this.f124224r, this.f124223q);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113578a(String str, String str2) {
        try {
            if (this.f124212f == null) {
                C17049a c17049a = new C17049a();
                this.f124212f = c17049a;
                c17049a.m114447a(true);
                this.f124212f.m114452b(true);
                this.f124212f.m114451b(str, str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MBBidNewInterstitialHandler", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113579b() {
        if (this.f124214h == null) {
            m113580b(this.f124207a, this.f124213g);
        }
        if (this.f124218l) {
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                c16679d.mo113782a(new NewInterstitialListenerWrapper(this.f124216j));
            }
            this.f124218l = false;
        }
        if (this.f124221o) {
            MBridgeGlobalCommon.setAlertDialogText(this.f124213g, this.f124209c, this.f124208b, this.f124210d, this.f124211e);
            this.f124221o = false;
        }
        C16679d c16679d2 = this.f124214h;
        if (c16679d2 != null) {
            c16679d2.m113786a(this.f124217k);
            this.f124214h.m113787a(this.f124222p, this.f124224r, this.f124223q);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113580b(String str, String str2) {
        if (this.f124214h == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.f124214h = new C16679d(287, str, str2, true);
        }
    }

    public void clearVideoCache() {
        if (this.f124215i) {
            return;
        }
        try {
            if (this.f124212f != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.f124215i) {
            C16679d c16679d = this.f124214h;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.f124212f;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.f124215i) {
            C16679d c16679d = this.f124214h;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.f124212f;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isBidReady() {
        if (this.f124215i) {
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.f124212f;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124215i = zM112488a;
        if (zM112488a) {
            m113579b();
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        m113577a();
        if (this.f124212f != null) {
            this.f124212f.m114448a(false, C16457d.m112733a().m112737a(1, 287, this.f124213g, true, 1));
        }
    }

    public void loadFromBid(String str) {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124215i = zM112488a;
        if (zM112488a) {
            m113579b();
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                c16679d.mo113784a(true, str);
                return;
            }
            return;
        }
        m113577a();
        if (this.f124212f != null) {
            this.f124212f.m114449a(true, str, C16457d.m112733a().m112737a(1, 287, this.f124213g, true, 2));
        }
    }

    public void playVideoMute(int i3) {
        this.f124217k = i3;
        if (this.f124215i) {
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.f124212f;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f124209c = str;
        this.f124208b = str2;
        this.f124210d = str3;
        this.f124211e = str4;
        this.f124220n = true;
        this.f124221o = true;
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C16315c.m112030m().m111977a(this.f124213g, jSONObject);
    }

    public void setIVRewardEnable(int i3, double d3) {
        this.f124222p = i3;
        this.f124223q = (int) (d3 * 100.0d);
        this.f124224r = C16393a.f123062J;
    }

    public void setIVRewardEnable(int i3, int i4) {
        this.f124222p = i3;
        this.f124223q = i4;
        this.f124224r = C16393a.f123063K;
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124216j = newInterstitialListener;
        this.f124218l = true;
        this.f124219m = true;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124216j = newInterstitialListener;
        this.f124218l = true;
        this.f124219m = true;
    }

    public void showFromBid() {
        if (this.f124215i) {
            m113579b();
            C16679d c16679d = this.f124214h;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        m113577a();
        if (this.f124212f != null) {
            this.f124212f.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(1, 287, this.f124213g, false, -1));
        }
    }
}
