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
import com.mbridge.msdk.reward.p309b.C17049a;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MBBidInterstitialVideoHandler {

    /* JADX INFO: renamed from: a */
    private C17049a f123753a;

    /* JADX INFO: renamed from: b */
    private String f123754b;

    /* JADX INFO: renamed from: c */
    private String f123755c;

    /* JADX INFO: renamed from: d */
    private String f123756d;

    /* JADX INFO: renamed from: e */
    private String f123757e;

    /* JADX INFO: renamed from: f */
    private String f123758f;

    /* JADX INFO: renamed from: g */
    private String f123759g;

    /* JADX INFO: renamed from: h */
    private C16679d f123760h;

    /* JADX INFO: renamed from: j */
    private InterstitialVideoListener f123762j;

    /* JADX INFO: renamed from: p */
    private int f123768p;

    /* JADX INFO: renamed from: q */
    private int f123769q;

    /* JADX INFO: renamed from: r */
    private int f123770r;

    /* JADX INFO: renamed from: i */
    private boolean f123761i = false;

    /* JADX INFO: renamed from: k */
    private int f123763k = 2;

    /* JADX INFO: renamed from: l */
    private boolean f123764l = false;

    /* JADX INFO: renamed from: m */
    private boolean f123765m = false;

    /* JADX INFO: renamed from: n */
    private boolean f123766n = false;

    /* JADX INFO: renamed from: o */
    private boolean f123767o = false;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.f123754b = str2;
        this.f123755c = str;
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        this.f123754b = str2;
        this.f123755c = str;
    }

    /* JADX INFO: renamed from: a */
    private void m113214a() {
        if (this.f123753a == null) {
            m113215a(this.f123755c, this.f123754b);
        }
        if (this.f123765m) {
            C17049a c17049a = this.f123753a;
            if (c17049a != null) {
                c17049a.m114443a(new C16539a(this.f123762j, this.f123754b, true));
            }
            this.f123765m = false;
        }
        if (this.f123766n) {
            C17049a c17049a2 = this.f123753a;
            if (c17049a2 != null) {
                c17049a2.m114445a(this.f123756d, this.f123757e, this.f123758f, this.f123759g);
            }
            this.f123766n = false;
        }
        C17049a c17049a3 = this.f123753a;
        if (c17049a3 != null) {
            c17049a3.m114442a(this.f123768p, this.f123770r, this.f123769q);
            this.f123753a.m114441a(this.f123763k);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113215a(String str, String str2) {
        try {
            if (this.f123753a == null) {
                C17049a c17049a = new C17049a();
                this.f123753a = c17049a;
                c17049a.m114447a(true);
                this.f123753a.m114452b(true);
                this.f123753a.m114451b(str, str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MBBidRewardVideoHandler", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113216b() {
        if (this.f123760h == null) {
            m113217b(this.f123755c, this.f123754b);
        }
        if (this.f123764l) {
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                c16679d.mo113782a(new InterstitialVideoListenerWrapper(this.f123762j));
            }
            this.f123764l = false;
        }
        if (this.f123767o) {
            MBridgeGlobalCommon.setAlertDialogText(this.f123754b, this.f123756d, this.f123757e, this.f123758f, this.f123759g);
            this.f123767o = false;
        }
        C16679d c16679d2 = this.f123760h;
        if (c16679d2 != null) {
            c16679d2.m113787a(this.f123768p, this.f123770r, this.f123769q);
            this.f123760h.m113786a(this.f123763k);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113217b(String str, String str2) {
        if (this.f123760h == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.f123760h = new C16679d(287, str, str2, true);
        }
    }

    public void clearVideoCache() {
        if (this.f123761i) {
            return;
        }
        try {
            if (this.f123753a != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.f123761i) {
            C16679d c16679d = this.f123760h;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.f123753a;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.f123761i) {
            C16679d c16679d = this.f123760h;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.f123753a;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isBidReady() {
        if (this.f123761i) {
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.f123753a;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f123761i = zM112488a;
        if (zM112488a) {
            m113216b();
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        m113214a();
        if (this.f123753a != null) {
            this.f123753a.m114448a(false, C16457d.m112733a().m112737a(1, 287, this.f123754b, true, 1));
        }
    }

    public void loadFromBid(String str) {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f123761i = zM112488a;
        if (zM112488a) {
            m113216b();
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                c16679d.mo113784a(true, str);
                return;
            }
            return;
        }
        m113214a();
        if (this.f123753a != null) {
            this.f123753a.m114449a(true, str, C16457d.m112733a().m112737a(1, 287, this.f123754b, true, 2));
        }
    }

    public void playVideoMute(int i3) {
        this.f123763k = i3;
        if (this.f123761i) {
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.f123753a;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f123756d = str;
        this.f123757e = str2;
        this.f123758f = str3;
        this.f123759g = str4;
        this.f123766n = true;
        this.f123767o = true;
    }

    public void setIVRewardEnable(int i3, double d3) {
        this.f123768p = i3;
        this.f123769q = (int) (d3 * 100.0d);
        this.f123770r = C16393a.f123062J;
    }

    public void setIVRewardEnable(int i3, int i4) {
        this.f123768p = i3;
        this.f123769q = i4;
        this.f123770r = C16393a.f123063K;
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f123762j = interstitialVideoListener;
        this.f123765m = true;
        this.f123764l = true;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f123762j = interstitialVideoListener;
        this.f123765m = true;
        this.f123764l = true;
    }

    public void showFromBid() {
        if (this.f123761i) {
            m113216b();
            C16679d c16679d = this.f123760h;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        m113214a();
        if (this.f123753a != null) {
            this.f123753a.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(1, 287, this.f123754b, false, -1));
        }
    }
}
