package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.json.C14170v8;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.mbsignalcommon.base.C16593c;
import com.mbridge.msdk.mbsignalcommon.p285b.C16587a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MBridgeBTWebView extends MBridgeBTWebViewDiff {

    /* JADX INFO: renamed from: p */
    private String f125998p;

    /* JADX INFO: renamed from: q */
    private String f125999q;

    /* JADX INFO: renamed from: r */
    private String f126000r;

    /* JADX INFO: renamed from: s */
    private boolean f126001s;

    /* JADX INFO: renamed from: t */
    private ImageView f126002t;

    /* JADX INFO: renamed from: u */
    private boolean f126003u;

    /* JADX INFO: renamed from: v */
    private C17519c f126004v;

    /* JADX INFO: renamed from: w */
    private List<CampaignEx> f126005w;

    /* JADX INFO: renamed from: x */
    private WebView f126006x;

    public MBridgeBTWebView(Context context) {
        super(context);
        this.f126001s = false;
        this.f126003u = false;
    }

    public MBridgeBTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126001s = false;
        this.f126003u = false;
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.webView != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", BTBaseView.f125801n);
                jSONObject2.put("id", this.f125806d);
                jSONObject2.put(C14170v8.h.f104181j0, str);
                jSONObject2.put("data", jSONObject);
                C16633g.m113557a().m113559a((WebView) this.webView, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C17200d.m114947c().m114901a((WebView) this.webView, "broadcast", this.f125806d);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void close() {
        WebView webView = this.f126006x;
        if (webView != null) {
            BTBaseView.m114949a(webView, "onPlayerCloseBtnClicked", this.f125806d);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void expand(String str, boolean z2) {
    }

    public List<CampaignEx> getCampaigns() {
        return this.f126005w;
    }

    public String getFilePath() {
        return this.f125999q;
    }

    public String getFileURL() {
        return this.f125998p;
    }

    public String getHtml() {
        return this.f126000r;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public CampaignEx getMraidCampaign() {
        return this.f125804b;
    }

    public C17519c getRewardUnitSetting() {
        return this.f126004v;
    }

    public WindVaneWebView getWebView() {
        return this.webView;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void init(Context context) {
        WindVaneWebView windVaneWebView = new WindVaneWebView(context);
        this.webView = windVaneWebView;
        windVaneWebView.setBackgroundColor(0);
        this.webView.setVisibility(0);
        C17397k c17397k = new C17397k(null, this.f125804b, this.f126005w);
        this.jsCommon = c17397k;
        c17397k.mo115523a(this.f125805c);
        if (C16299b.m111872a()) {
            setChinaAlertInstallState(this.jsCommon);
        }
        this.webView.setObject(this.jsCommon);
        this.webView.setMraidObject(this);
        this.webView.setWebViewListener(new C16587a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.1
            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113442a(WebView webView, int i3) {
                super.mo113442a(webView, i3);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113375a(WebView webView, int i3, String str, String str2) {
                super.mo113375a(webView, i3, str, str2);
                if (MBridgeBTWebView.this.f126006x != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject.put("code", BTBaseView.f125801n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject2.put("result", 2);
                        jSONObject2.put("error", str);
                        jSONObject.put("data", jSONObject2);
                        C16633g.m113557a().m113559a(MBridgeBTWebView.this.f126006x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        C17200d.m114947c().m114900a(MBridgeBTWebView.this.f126006x, e3.getMessage());
                        C16489af.m112964a("RVWindVaneWebView", e3.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113443a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.mo113443a(webView, sslErrorHandler, sslError);
                if (MBridgeBTWebView.this.f126006x != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject.put("code", BTBaseView.f125801n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject2.put("result", 2);
                        jSONObject2.put("error", sslError.toString());
                        jSONObject.put("data", jSONObject2);
                        C16633g.m113557a().m113559a(MBridgeBTWebView.this.f126006x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        C17200d.m114947c().m114900a(MBridgeBTWebView.this.f126006x, e3.getMessage());
                        C16489af.m112964a("RVWindVaneWebView", e3.getMessage());
                    }
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113376a(WebView webView, String str) {
                super.mo113376a(webView, str);
                if (MBridgeBTWebView.this.f126006x != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject.put("code", BTBaseView.f125801n);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", MBridgeBTWebView.this.f125806d);
                        jSONObject2.put("result", 1);
                        jSONObject.put("data", jSONObject2);
                        C16633g.m113557a().m113559a(MBridgeBTWebView.this.f126006x, "onWebviewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e3) {
                        C17200d.m114947c().m114900a(MBridgeBTWebView.this.f126006x, e3.getMessage());
                        C16489af.m112964a("RVWindVaneWebView", e3.getMessage());
                    }
                }
                C16633g.m113557a().m113558a(MBridgeBTWebView.this.webView);
            }

            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16587a
            /* JADX INFO: renamed from: a */
            public final void mo113446a(Object obj) {
                super.mo113446a(obj);
                try {
                    C17397k c17397k2 = MBridgeBTWebView.this.jsCommon;
                    String strEncodeToString = "";
                    String strMo115529c = c17397k2 != null ? c17397k2.mo115529c() : "";
                    if (TextUtils.isEmpty(strMo115529c)) {
                        C16489af.m112964a("RVWindVaneWebView", "getEndScreenInfo failed");
                    } else {
                        strEncodeToString = Base64.encodeToString(strMo115529c.getBytes(), 2);
                        C16489af.m112964a("RVWindVaneWebView", "getEndScreenInfo success");
                    }
                    C16633g.m113557a().m113560a(obj, strEncodeToString);
                } catch (Throwable th) {
                    C16489af.m112964a("RVWindVaneWebView", th.getMessage());
                }
            }
        });
        addView(this.webView, new FrameLayout.LayoutParams(-1, -1));
        setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MBridgeBTWebView.this.f126006x != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.f125801n);
                        jSONObject.put("id", MBridgeBTWebView.this.f125806d);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", String.valueOf(view.getX()));
                        jSONObject2.put("y", String.valueOf(view.getY()));
                        jSONObject.put("data", jSONObject2);
                        C16633g.m113557a().m113559a(MBridgeBTWebView.this.f126006x, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception unused) {
                        C17200d.m114947c().m114901a(MBridgeBTWebView.this.f126006x, "onClicked", MBridgeBTWebView.this.f125806d);
                    }
                }
            }
        });
        try {
            ImageView imageView = new ImageView(getContext());
            this.f126002t = imageView;
            imageView.setImageResource(findDrawable("mbridge_reward_close"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
            layoutParams.gravity = 8388661;
            layoutParams.setMargins(30, 30, 30, 30);
            this.f126002t.setLayoutParams(layoutParams);
            this.f126002t.setVisibility(this.f126001s ? 4 : 8);
            CampaignEx campaignEx = this.f125804b;
            if (campaignEx != null && campaignEx.isMraid()) {
                this.f126002t.setVisibility(4);
            }
            this.f126002t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeBTWebView.this.close();
                }
            });
            addView(this.f126002t);
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void onBackPressed() {
        if (this.webView != null) {
            C17200d.m114947c().m114901a((WebView) this.webView, "onSystemBackPressed", this.f125806d);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (configuration.orientation == 2) {
                    jSONObject.put("orientation", C14170v8.h.f104129C);
                } else {
                    jSONObject.put("orientation", C14170v8.h.f104131D);
                }
                jSONObject.put("instanceId", this.f125806d);
                C16633g.m113557a().m113559a((WebView) this.webView, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onDestory() {
        if (this.f126003u) {
            return;
        }
        this.f126003u = true;
        try {
            if (this.webView != null) {
                C17200d.m114947c().m114901a((WebView) this.webView, "onSystemDestory", this.f125806d);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTWebView.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        WindVaneWebView windVaneWebView = MBridgeBTWebView.this.webView;
                        if (windVaneWebView != null) {
                            windVaneWebView.clearWebView();
                            MBridgeBTWebView.this.webView.release();
                        }
                        MBridgeBTWebView.this.f125998p = null;
                        MBridgeBTWebView.this.f125999q = null;
                        MBridgeBTWebView.this.f126000r = null;
                        if (MBridgeBTWebView.this.f126006x != null) {
                            MBridgeBTWebView.this.f126006x = null;
                        }
                    } catch (Throwable th) {
                        C16489af.m112964a(BTBaseView.TAG, th.getMessage());
                    }
                }
            }, 500L);
            setOnClickListener(null);
            removeAllViews();
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onFinishRedirection(Campaign campaign, String str) {
        C16493aj.m113007a(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onRedirectionFailed(Campaign campaign, String str) {
        C16493aj.m113007a(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onStartRedirection(Campaign campaign, String str) {
        C16493aj.m113009b(campaign, this);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.MBridgeBTWebViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void open(String str) {
        try {
            String clickURL = this.f125804b.getClickURL();
            if (!TextUtils.isEmpty(str)) {
                this.f125804b.setClickURL(str);
                reportOpen(str);
            }
            C16185a c16185a = new C16185a(getContext(), this.f125805c);
            c16185a.m111554a(this);
            c16185a.m111555a(this.f125804b);
            this.f125804b.setClickURL(clickURL);
        } catch (Throwable th) {
            C16489af.m112967b(BTBaseView.TAG, th.getMessage());
        }
    }

    public void preload() {
        if (!TextUtils.isEmpty(this.f125998p)) {
            this.webView.loadUrl(this.f125998p);
        } else if (!TextUtils.isEmpty(this.f125999q)) {
            this.webView.loadUrl(this.f125999q);
        } else {
            if (TextUtils.isEmpty(this.f126000r)) {
                return;
            }
            this.webView.loadDataWithBaseURL("", this.f126000r, "text/html", C16907C.UTF8_NAME, null);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.MBridgeBTWebViewDiff
    public void reportOpen(String str) {
        try {
            CampaignEx mraidCampaign = getMraidCampaign();
            if (mraidCampaign != null) {
                new C16465h(getContext()).m112810a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.f125805c, str, this.f125804b.isBidCampaign());
            }
        } catch (Throwable th) {
            C16489af.m112964a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void setCampaigns(List<CampaignEx> list) {
        this.f126005w = list;
    }

    public void setCreateWebView(WebView webView) {
        this.f126006x = webView;
    }

    public void setFilePath(String str) {
        this.f125999q = str;
    }

    public void setFileURL(String str) {
        this.f125998p = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zContains = str.contains("play.google.com");
        setWebviewClickable(!zContains);
        if (zContains) {
            C16593c c16593c = new C16593c();
            WindVaneWebView windVaneWebView = this.webView;
            if (windVaneWebView != null) {
                windVaneWebView.setFilter(c16593c);
            }
        }
    }

    public void setHtml(String str) {
        this.f126000r = str;
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void setRewardUnitSetting(C17519c c17519c) {
        this.f126004v = c17519c;
    }

    public void setTempTypeForMetrics(int i3) {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView != null) {
            windVaneWebView.setTempTypeForMetrics(i3);
        }
    }

    public void setWebViewLocalRequestId(String str) {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView != null) {
            windVaneWebView.setLocalRequestId(str);
        }
    }

    public void setWebViewRid(String str) {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView != null) {
            windVaneWebView.setRid(str);
        }
    }

    public void setWebviewClickable(boolean z2) {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView != null) {
            windVaneWebView.setClickable(z2);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public void useCustomClose(boolean z2) {
        try {
            this.f126002t.setVisibility(z2 ? 4 : 0);
        } catch (Throwable th) {
            C16489af.m112967b(BTBaseView.TAG, th.getMessage());
        }
    }

    public boolean webviewGoBack() {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView == null || !windVaneWebView.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    public boolean webviewGoForward() {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView == null || !windVaneWebView.canGoForward()) {
            return false;
        }
        this.webView.goForward();
        return true;
    }

    public void webviewLoad(int i3) {
        if (this.jsCommon == null) {
            this.jsCommon = new C17397k(null, this.f125804b, this.f126005w);
        }
        CampaignEx campaignEx = this.f125804b;
        if (campaignEx != null) {
            this.jsCommon.m115584a(campaignEx);
        } else {
            List<CampaignEx> list = this.f126005w;
            if (list != null && list.size() > 0) {
                this.jsCommon.m115585a(this.f126005w);
                if (this.f126005w.size() == 1) {
                    this.jsCommon.m115584a(this.f126005w.get(0));
                }
            }
        }
        C17519c c17519c = this.f126004v;
        if (c17519c != null) {
            this.jsCommon.mo115522a(c17519c);
        }
        this.jsCommon.mo115523a(this.f125805c);
        this.jsCommon.m115586c(this.f125806d);
        if (C16299b.m111872a()) {
            setChinaAlertInstallState(this.jsCommon);
        }
        if (i3 == 1) {
            this.jsCommon.m115591q();
        }
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView != null) {
            windVaneWebView.setObject(this.jsCommon);
        }
        CampaignEx campaignEx2 = this.f125804b;
        if (campaignEx2 != null && campaignEx2.isMraid()) {
            this.f126002t.setVisibility(4);
        }
        preload();
    }

    public boolean webviewReload() {
        WindVaneWebView windVaneWebView = this.webView;
        if (windVaneWebView == null) {
            return false;
        }
        windVaneWebView.reload();
        return true;
    }
}
