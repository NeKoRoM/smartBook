package com.mbridge.msdk.video.signal.container;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.InterfaceC17405b;
import com.mbridge.msdk.video.signal.InterfaceC17406c;
import com.mbridge.msdk.video.signal.InterfaceC17499d;
import com.mbridge.msdk.video.signal.InterfaceC17501f;
import com.mbridge.msdk.video.signal.InterfaceC17504g;
import com.mbridge.msdk.video.signal.InterfaceC17506i;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.factory.C17502a;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {

    /* JADX INFO: renamed from: a */
    private int f127013a;

    /* JADX INFO: renamed from: b */
    private int f127014b;

    /* JADX INFO: renamed from: i */
    protected Activity f127015i;

    /* JADX INFO: renamed from: j */
    protected String f127016j;

    /* JADX INFO: renamed from: k */
    protected String f127017k;

    /* JADX INFO: renamed from: l */
    protected C17519c f127018l;

    /* JADX INFO: renamed from: m */
    protected String f127019m;

    /* JADX INFO: renamed from: n */
    protected C17513c f127020n;

    /* JADX INFO: renamed from: o */
    protected String f127021o;

    /* JADX INFO: renamed from: p */
    protected int f127022p;

    /* JADX INFO: renamed from: q */
    protected boolean f127023q;

    /* JADX INFO: renamed from: r */
    protected boolean f127024r;

    /* JADX INFO: renamed from: s */
    protected int f127025s;

    /* JADX INFO: renamed from: t */
    protected int f127026t;

    /* JADX INFO: renamed from: u */
    protected int f127027u;

    /* JADX INFO: renamed from: v */
    protected boolean f127028v;

    /* JADX INFO: renamed from: w */
    protected IJSFactory f127029w;

    public AbstractJSContainer(Context context) {
        super(context);
        this.f127013a = 0;
        this.f127014b = 1;
        this.f127022p = 2;
        this.f127023q = false;
        this.f127024r = false;
        this.f127028v = false;
        this.f127029w = new C17502a();
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f127013a = 0;
        this.f127014b = 1;
        this.f127022p = 2;
        this.f127023q = false;
        this.f127024r = false;
        this.f127028v = false;
        this.f127029w = new C17502a();
    }

    /* JADX INFO: renamed from: a */
    private String m115694a(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C16489af.m112967b("AbstractJSContainer", "code to string is error");
            return "";
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: b */
    private boolean m115695b(int i3) {
        boolean z2 = true;
        try {
            if (i3 != 1) {
                if (i3 != 2) {
                    z2 = false;
                } else {
                    this.f127015i.setRequestedOrientation(11);
                }
                return z2;
            }
            this.f127015i.setRequestedOrientation(12);
            return z2;
        } catch (Throwable th) {
            C16489af.m112968b("AbstractJSContainer", th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m115696a(C17519c c17519c, CampaignEx campaignEx) {
        CampaignEx.C16376c rewardTemplateMode;
        if (m115701c(campaignEx) == 1) {
            return;
        }
        if (((campaignEx == null || (rewardTemplateMode = campaignEx.getRewardTemplateMode()) == null) ? false : m115695b(rewardTemplateMode.m112251b())) || c17519c == null) {
            return;
        }
        m115695b(this.f127018l.m115826c());
    }

    /* JADX INFO: renamed from: a */
    protected final void m115697a(Object obj) {
        C16633g.m113557a().m113560a(obj, m115694a(this.f127013a));
    }

    /* JADX INFO: renamed from: a */
    protected final void m115698a(Object obj, String str) {
        C16633g.m113557a().m113562b(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    /* JADX INFO: renamed from: a */
    protected void mo115019a(String str) {
        C16489af.m112967b("AbstractJSContainer", str);
        Activity activity = this.f127015i;
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: b */
    protected final C17397k m115699b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        C17509a.a aVarM115704a = C17509a.m115704a(this.f127023q ? 287 : 94, campaignEx);
        if (aVarM115704a != null && aVarM115704a.m115720c()) {
            WindVaneWebView windVaneWebViewM115715a = aVarM115704a.m115715a();
            if (windVaneWebViewM115715a.getObject() instanceof C17397k) {
                return (C17397k) windVaneWebViewM115715a.getObject();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    protected final String m115700b() {
        C17519c c17519c;
        return (!TextUtils.isEmpty(this.f127017k) || (c17519c = this.f127018l) == null || TextUtils.isEmpty(c17519c.m115871z())) ? this.f127017k : this.f127018l.m115871z();
    }

    /* JADX INFO: renamed from: c */
    protected final int m115701c(CampaignEx campaignEx) {
        C17397k c17397kM115699b = m115699b(campaignEx);
        if (c17397kM115699b != null) {
            return c17397kM115699b.m115547o();
        }
        return 0;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17405b getActivityProxy() {
        return this.f127029w.getActivityProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17506i getIJSRewardVideoV1() {
        return this.f127029w.getIJSRewardVideoV1();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17406c getJSBTModule() {
        return this.f127029w.getJSBTModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17499d getJSCommon() {
        return this.f127029w.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17501f getJSContainerModule() {
        return this.f127029w.getJSContainerModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17504g getJSNotifyProxy() {
        return this.f127029w.getJSNotifyProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17507j getJSVideoModule() {
        return this.f127029w.getJSVideoModule();
    }

    public String getPlacementId() {
        return this.f127017k;
    }

    public String getUnitId() {
        return this.f127016j;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115551a(configuration);
        }
    }

    public void onDestroy() {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115553c();
        }
    }

    public void onPause() {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115549a();
        }
        getActivityProxy().mo115550a(1);
    }

    public void onRestart() {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115556f();
        }
        getActivityProxy().mo115550a(4);
    }

    public void onResume() {
        if (C16320b.f122820c) {
            return;
        }
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115552b();
        }
        getActivityProxy().mo115550a(0);
    }

    public void onStart() {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115555e();
        }
        getActivityProxy().mo115550a(2);
    }

    public void onStop() {
        if (getJSCommon().mo115528b()) {
            getActivityProxy().mo115554d();
        }
        getActivityProxy().mo115550a(3);
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.f127029w = iJSFactory;
    }

    public void setActivity(Activity activity) {
        this.f127015i = activity;
    }

    public void setBidCampaign(boolean z2) {
        this.f127024r = z2;
    }

    public void setBigOffer(boolean z2) {
        this.f127028v = z2;
    }

    public void setIV(boolean z2) {
        this.f127023q = z2;
    }

    public void setIVRewardEnable(int i3, int i4, int i5) {
        this.f127025s = i3;
        this.f127026t = i4;
        this.f127027u = i5;
    }

    public void setMute(int i3) {
        this.f127022p = i3;
    }

    public void setPlacementId(String str) {
        this.f127017k = str;
    }

    public void setReward(C17513c c17513c) {
        this.f127020n = c17513c;
    }

    public void setRewardId(String str) {
        this.f127021o = str;
    }

    public void setRewardUnitSetting(C17519c c17519c) {
        this.f127018l = c17519c;
    }

    public void setUnitId(String str) {
        this.f127016j = str;
    }

    public void setUserId(String str) {
        this.f127019m = str;
    }
}
