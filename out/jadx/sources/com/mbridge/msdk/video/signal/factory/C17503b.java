package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.signal.InterfaceC17386a;
import com.mbridge.msdk.video.signal.InterfaceC17405b;
import com.mbridge.msdk.video.signal.InterfaceC17406c;
import com.mbridge.msdk.video.signal.InterfaceC17499d;
import com.mbridge.msdk.video.signal.InterfaceC17501f;
import com.mbridge.msdk.video.signal.InterfaceC17504g;
import com.mbridge.msdk.video.signal.InterfaceC17506i;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.p338a.C17395i;
import com.mbridge.msdk.video.signal.p338a.C17396j;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.video.signal.p338a.C17399m;
import com.mbridge.msdk.video.signal.p338a.C17400n;
import com.mbridge.msdk.video.signal.p338a.C17401o;
import com.mbridge.msdk.video.signal.p338a.C17403q;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.factory.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C17503b extends C17502a {

    /* JADX INFO: renamed from: h */
    private Activity f127037h;

    /* JADX INFO: renamed from: i */
    private WebView f127038i;

    /* JADX INFO: renamed from: j */
    private MBridgeVideoView f127039j;

    /* JADX INFO: renamed from: k */
    private MBridgeContainerView f127040k;

    /* JADX INFO: renamed from: l */
    private CampaignEx f127041l;

    /* JADX INFO: renamed from: m */
    private MBridgeBTContainer f127042m;

    /* JADX INFO: renamed from: n */
    private InterfaceC17386a.a f127043n;

    /* JADX INFO: renamed from: o */
    private String f127044o;

    /* JADX INFO: renamed from: p */
    private List<CampaignEx> f127045p;

    public C17503b(Activity activity) {
        this.f127037h = activity;
    }

    public C17503b(Activity activity, WebView webView, MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, InterfaceC17386a.a aVar) {
        this.f127037h = activity;
        this.f127038i = webView;
        this.f127039j = mBridgeVideoView;
        this.f127040k = mBridgeContainerView;
        this.f127041l = campaignEx;
        this.f127043n = aVar;
        this.f127044o = mBridgeVideoView.getUnitId();
    }

    public C17503b(Activity activity, MBridgeBTContainer mBridgeBTContainer, WebView webView) {
        this.f127037h = activity;
        this.f127042m = mBridgeBTContainer;
        this.f127038i = webView;
    }

    /* JADX INFO: renamed from: a */
    public final void m115702a(C17397k c17397k) {
        this.f127031b = c17397k;
    }

    /* JADX INFO: renamed from: a */
    public final void m115703a(List<CampaignEx> list) {
        this.f127045p = list;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17405b getActivityProxy() {
        WebView webView = this.f127038i;
        if (webView == null) {
            return super.getActivityProxy();
        }
        if (this.f127030a == null) {
            this.f127030a = new C17395i(webView);
        }
        return this.f127030a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17506i getIJSRewardVideoV1() {
        Activity activity;
        MBridgeContainerView mBridgeContainerView = this.f127040k;
        if (mBridgeContainerView == null || (activity = this.f127037h) == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.f127035f == null) {
            this.f127035f = new C17401o(activity, mBridgeContainerView);
        }
        return this.f127035f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17406c getJSBTModule() {
        if (this.f127037h == null || this.f127042m == null) {
            return super.getJSBTModule();
        }
        if (this.f127036g == null) {
            this.f127036g = new C17396j(this.f127037h, this.f127042m);
        }
        return this.f127036g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17499d getJSCommon() {
        CampaignEx campaignEx;
        List<CampaignEx> list;
        Activity activity = this.f127037h;
        if (activity == null || (campaignEx = this.f127041l) == null) {
            return super.getJSCommon();
        }
        if (this.f127031b == null) {
            this.f127031b = new C17397k(activity, campaignEx);
        }
        if (this.f127041l.getDynamicTempCode() == 5 && (list = this.f127045p) != null) {
            InterfaceC17499d interfaceC17499d = this.f127031b;
            if (interfaceC17499d instanceof C17397k) {
                ((C17397k) interfaceC17499d).m115585a(list);
            }
        }
        this.f127031b.mo115517a(this.f127037h);
        this.f127031b.mo115523a(this.f127044o);
        this.f127031b.mo115521a(this.f127043n);
        return this.f127031b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17501f getJSContainerModule() {
        MBridgeContainerView mBridgeContainerView = this.f127040k;
        if (mBridgeContainerView == null) {
            return super.getJSContainerModule();
        }
        if (this.f127034e == null) {
            this.f127034e = new C17399m(mBridgeContainerView);
        }
        return this.f127034e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17504g getJSNotifyProxy() {
        WebView webView = this.f127038i;
        if (webView == null) {
            return super.getJSNotifyProxy();
        }
        if (this.f127033d == null) {
            this.f127033d = new C17400n(webView);
        }
        return this.f127033d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.C17502a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public final InterfaceC17507j getJSVideoModule() {
        MBridgeVideoView mBridgeVideoView = this.f127039j;
        if (mBridgeVideoView == null) {
            return super.getJSVideoModule();
        }
        if (this.f127032c == null) {
            this.f127032c = new C17403q(mBridgeVideoView);
        }
        return this.f127032c;
    }
}
