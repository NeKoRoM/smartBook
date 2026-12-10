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
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.reward.p309b.C17049a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a */
    private String f124225a;

    /* JADX INFO: renamed from: b */
    private String f124226b;

    /* JADX INFO: renamed from: c */
    private String f124227c;

    /* JADX INFO: renamed from: d */
    private String f124228d;

    /* JADX INFO: renamed from: e */
    private String f124229e;

    /* JADX INFO: renamed from: f */
    private C17049a f124230f;

    /* JADX INFO: renamed from: g */
    private String f124231g;

    /* JADX INFO: renamed from: h */
    private C16679d f124232h;

    /* JADX INFO: renamed from: j */
    private NewInterstitialListener f124234j;

    /* JADX INFO: renamed from: p */
    private int f124240p;

    /* JADX INFO: renamed from: q */
    private int f124241q;

    /* JADX INFO: renamed from: r */
    private int f124242r;

    /* JADX INFO: renamed from: i */
    private boolean f124233i = false;

    /* JADX INFO: renamed from: k */
    private int f124235k = 2;

    /* JADX INFO: renamed from: l */
    private boolean f124236l = false;

    /* JADX INFO: renamed from: m */
    private boolean f124237m = false;

    /* JADX INFO: renamed from: n */
    private boolean f124238n = false;

    /* JADX INFO: renamed from: o */
    private boolean f124239o = false;

    public MBNewInterstitialHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.f124225a = str;
        this.f124231g = str2;
    }

    public MBNewInterstitialHandler(String str, String str2) {
        this.f124225a = str;
        this.f124231g = str2;
    }

    /* JADX INFO: renamed from: a */
    private void m113581a() {
        if (this.f124230f == null) {
            m113582a(this.f124225a, this.f124231g);
        }
        if (this.f124237m) {
            C17049a c17049a = this.f124230f;
            if (c17049a != null) {
                c17049a.m114443a(new C16640a(this.f124234j, this.f124231g, false));
            }
            this.f124237m = false;
        }
        if (this.f124238n) {
            C17049a c17049a2 = this.f124230f;
            if (c17049a2 != null) {
                c17049a2.m114445a(this.f124226b, this.f124227c, this.f124228d, this.f124229e);
            }
            this.f124238n = false;
        }
        C17049a c17049a3 = this.f124230f;
        if (c17049a3 != null) {
            c17049a3.m114442a(this.f124240p, this.f124242r, this.f124241q);
            this.f124230f.m114441a(this.f124235k);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113582a(String str, String str2) {
        try {
            if (this.f124230f == null) {
                C17049a c17049a = new C17049a();
                this.f124230f = c17049a;
                c17049a.m114447a(true);
                this.f124230f.m114451b(str, str2);
                C16181h.m111482a().m111496e(str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113583b() {
        if (this.f124232h == null) {
            m113584b(this.f124225a, this.f124231g);
        }
        if (this.f124236l) {
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                c16679d.mo113782a(new NewInterstitialListenerWrapper(this.f124234j));
            }
            this.f124236l = false;
        }
        if (this.f124239o) {
            MBridgeGlobalCommon.setAlertDialogText(this.f124231g, this.f124226b, this.f124227c, this.f124228d, this.f124229e);
            this.f124239o = false;
        }
        C16679d c16679d2 = this.f124232h;
        if (c16679d2 != null) {
            c16679d2.m113787a(this.f124240p, this.f124242r, this.f124241q);
            this.f124232h.m113786a(this.f124235k);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113584b(String str, String str2) {
        if (this.f124232h == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.f124232h = new C16679d(287, str, TextUtils.isEmpty(str2) ? "" : str2, false);
            C16181h.m111482a().m111496e(str2);
        }
    }

    public void clearVideoCache() {
        if (this.f124233i) {
            return;
        }
        try {
            if (this.f124230f != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.f124233i) {
            C16679d c16679d = this.f124232h;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.f124230f;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.f124233i) {
            C16679d c16679d = this.f124232h;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.f124230f;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isReady() {
        if (this.f124233i) {
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.f124230f;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void load() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124233i = zM112488a;
        if (zM112488a) {
            m113583b();
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                c16679d.mo113784a(true, "");
                return;
            }
            return;
        }
        m113581a();
        if (this.f124230f != null) {
            this.f124230f.m114448a(true, C16457d.m112733a().m112737a(0, 287, this.f124231g, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124233i = zM112488a;
        if (zM112488a) {
            m113583b();
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        m113581a();
        if (this.f124230f != null) {
            this.f124230f.m114448a(false, C16457d.m112733a().m112737a(0, 287, this.f124231g, true, 1));
        }
    }

    public void playVideoMute(int i3) {
        this.f124235k = i3;
        if (this.f124233i) {
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.f124230f;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f124226b = str;
        this.f124227c = str2;
        this.f124228d = str3;
        this.f124229e = str4;
        this.f124238n = true;
        this.f124239o = true;
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C16315c.m112030m().m111977a(this.f124231g, jSONObject);
    }

    public void setIVRewardEnable(int i3, double d3) {
        this.f124240p = i3;
        this.f124241q = (int) (d3 * 100.0d);
        this.f124242r = C16393a.f123062J;
    }

    public void setIVRewardEnable(int i3, int i4) {
        this.f124240p = i3;
        this.f124241q = i4;
        this.f124242r = C16393a.f123063K;
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124234j = newInterstitialListener;
        this.f124236l = true;
        this.f124237m = true;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124234j = newInterstitialListener;
        this.f124236l = true;
        this.f124237m = true;
    }

    public void show() {
        if (this.f124233i) {
            m113583b();
            C16679d c16679d = this.f124232h;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        m113581a();
        if (this.f124230f != null) {
            this.f124230f.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(0, 287, this.f124231g, false, -1));
        }
    }
}
