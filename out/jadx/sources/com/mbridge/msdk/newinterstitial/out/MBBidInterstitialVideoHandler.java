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

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MBBidInterstitialVideoHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a */
    private String f124190a;

    /* JADX INFO: renamed from: b */
    private String f124191b;

    /* JADX INFO: renamed from: c */
    private String f124192c;

    /* JADX INFO: renamed from: d */
    private String f124193d;

    /* JADX INFO: renamed from: e */
    private String f124194e;

    /* JADX INFO: renamed from: f */
    private C17049a f124195f;

    /* JADX INFO: renamed from: g */
    private C16679d f124196g;

    /* JADX INFO: renamed from: i */
    private NewInterstitialListener f124198i;
    public String mUnitId;

    /* JADX INFO: renamed from: o */
    private int f124204o;

    /* JADX INFO: renamed from: p */
    private int f124205p;

    /* JADX INFO: renamed from: q */
    private int f124206q;

    /* JADX INFO: renamed from: h */
    private boolean f124197h = false;

    /* JADX INFO: renamed from: j */
    private int f124199j = 2;

    /* JADX INFO: renamed from: k */
    private boolean f124200k = false;

    /* JADX INFO: renamed from: l */
    private boolean f124201l = false;

    /* JADX INFO: renamed from: m */
    private boolean f124202m = false;

    /* JADX INFO: renamed from: n */
    private boolean f124203n = false;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.mUnitId = str2;
        this.f124190a = str;
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        this.mUnitId = str2;
        this.f124190a = str;
    }

    /* JADX INFO: renamed from: a */
    private void m113571a() {
        if (this.f124195f == null) {
            m113572a(this.f124190a, this.mUnitId);
        }
        m113573b();
    }

    /* JADX INFO: renamed from: a */
    private void m113572a(String str, String str2) {
        try {
            if (this.f124195f == null) {
                C17049a c17049a = new C17049a();
                this.f124195f = c17049a;
                c17049a.m114447a(true);
                this.f124195f.m114452b(true);
                this.f124195f.m114451b(str, str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MBBidInterstitialVideoHandler", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113573b() {
        if (this.f124201l) {
            C17049a c17049a = this.f124195f;
            if (c17049a != null) {
                c17049a.m114443a(new C16640a(this.f124198i));
            }
            this.f124201l = false;
        }
        if (this.f124202m) {
            C17049a c17049a2 = this.f124195f;
            if (c17049a2 != null) {
                c17049a2.m114445a(this.f124192c, this.f124191b, this.f124193d, this.f124194e);
            }
            this.f124202m = false;
        }
        C17049a c17049a3 = this.f124195f;
        if (c17049a3 != null) {
            c17049a3.m114442a(this.f124204o, this.f124206q, this.f124205p);
            this.f124195f.m114441a(this.f124199j);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113574b(String str, String str2) {
        if (this.f124196g == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.f124196g = new C16679d(287, str, str2, true);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m113575c() {
        if (this.f124196g == null) {
            m113574b(this.f124190a, this.mUnitId);
        }
        m113576d();
    }

    /* JADX INFO: renamed from: d */
    private void m113576d() {
        if (this.f124200k) {
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                c16679d.mo113782a(new NewInterstitialListenerWrapper(this.f124198i));
            }
            this.f124200k = false;
        }
        if (this.f124203n) {
            MBridgeGlobalCommon.setAlertDialogText(this.mUnitId, this.f124192c, this.f124191b, this.f124193d, this.f124194e);
            this.f124203n = false;
        }
        C16679d c16679d2 = this.f124196g;
        if (c16679d2 != null) {
            c16679d2.m113787a(this.f124204o, this.f124206q, this.f124205p);
            this.f124196g.m113786a(this.f124199j);
        }
    }

    public void clearVideoCache() {
        if (this.f124197h) {
            return;
        }
        try {
            if (this.f124195f != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.f124197h) {
            C16679d c16679d = this.f124196g;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.f124195f;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.f124197h) {
            C16679d c16679d = this.f124196g;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.f124195f;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isBidReady() {
        if (this.f124197h) {
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.f124195f;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124197h = zM112488a;
        if (zM112488a) {
            m113575c();
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        m113571a();
        if (this.f124195f != null) {
            this.f124195f.m114448a(false, C16457d.m112733a().m112737a(1, 287, this.mUnitId, true, 1));
        }
    }

    public void loadFromBid(String str) {
        boolean zM112488a = C16396b.m112487a().m112488a("new_bridge_reward_video");
        this.f124197h = zM112488a;
        if (zM112488a) {
            m113575c();
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                c16679d.mo113784a(true, str);
                return;
            }
            return;
        }
        m113571a();
        if (this.f124195f != null) {
            this.f124195f.m114449a(true, str, C16457d.m112733a().m112737a(1, 287, this.mUnitId, true, 2));
        }
    }

    public void playVideoMute(int i3) {
        this.f124199j = i3;
        if (this.f124197h) {
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.f124195f;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f124192c = str;
        this.f124191b = str2;
        this.f124193d = str3;
        this.f124194e = str4;
        this.f124203n = true;
        this.f124202m = true;
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C16315c.m112030m().m111977a(this.mUnitId, jSONObject);
    }

    public void setIVRewardEnable(int i3, double d3) {
        this.f124204o = i3;
        this.f124205p = (int) (d3 * 100.0d);
        this.f124206q = C16393a.f123062J;
    }

    public void setIVRewardEnable(int i3, int i4) {
        this.f124204o = i3;
        this.f124205p = i4;
        this.f124206q = C16393a.f123063K;
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124198i = newInterstitialListener;
        this.f124200k = true;
        this.f124201l = true;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f124198i = newInterstitialListener;
        this.f124200k = true;
        this.f124201l = true;
    }

    public void showFromBid() {
        if (this.f124197h) {
            m113575c();
            C16679d c16679d = this.f124196g;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        m113571a();
        if (this.f124195f != null) {
            this.f124195f.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(1, 287, this.mUnitId, false, -1));
        }
    }
}
