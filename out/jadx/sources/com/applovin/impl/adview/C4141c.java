package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC4731mq;
import com.applovin.impl.AbstractC5140tp;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C4298dq;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4577la;
import com.applovin.impl.C4834pi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.google.android.gms.measurement.AppMeasurement;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.adview.c */
/* JADX INFO: loaded from: classes10.dex */
public class C4141c extends C4834pi {

    /* JADX INFO: renamed from: a */
    private final C5018j f52994a;

    /* JADX INFO: renamed from: b */
    private final C5030n f52995b;

    /* JADX INFO: renamed from: c */
    private final C4133a f52996c;

    public C4141c(C4133a c4133a, C5018j c5018j) {
        this.f52994a = c5018j;
        this.f52995b = c5018j.m52003I();
        this.f52996c = c4133a;
    }

    /* JADX INFO: renamed from: a */
    private static Map m45979a(AbstractC4963b abstractC4963b, Uri uri) {
        Map mapM49483a = C4577la.m49483a(abstractC4963b);
        CollectionUtils.putStringIfValid("url", uri.toString(), mapM49483a);
        return mapM49483a;
    }

    /* JADX INFO: renamed from: a */
    private void m45980a() {
        this.f52996c.m45953z();
    }

    /* JADX INFO: renamed from: a */
    private void m45981a(Uri uri) {
        String str;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            str = "Tracked event: " + queryParameter;
        } else {
            str = "Failed to track event: " + queryParameter;
        }
        AbstractC5325yp.m54225a(str, C5018j.m51984m());
    }

    /* JADX INFO: renamed from: a */
    private void m45982a(MotionEvent motionEvent) {
        this.f52996c.m45924a(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private void m45983a(C4139b c4139b, Uri uri) {
        m45984a(c4139b, uri, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    private void m45984a(C4139b c4139b, Uri uri, Bundle bundle) {
        AbstractC4963b currentAd = c4139b.getCurrentAd();
        AppLovinAdView appLovinAdViewM45947k = this.f52996c.m45947k();
        if (appLovinAdViewM45947k != null && currentAd != null) {
            if (currentAd instanceof C4186aq) {
                ((C4186aq) currentAd).getAdEventTracker().m51258v();
            }
            this.f52996c.m45930a(currentAd, appLovinAdViewM45947k, uri, c4139b.getAndClearLastClickEvent(), bundle);
        } else if (C5030n.m52216a()) {
            this.f52995b.m52230b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45985a(C4186aq c4186aq, C4139b c4139b) {
        m45986a(c4186aq, c4139b, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    private void m45986a(C4186aq c4186aq, C4139b c4139b, Bundle bundle) {
        C4298dq c4298dqM46264l1 = c4186aq.m46264l1();
        if (c4298dqM46264l1 != null) {
            AbstractC4731mq.m50176a(c4298dqM46264l1.m47388b(), this.f52996c.m45948l());
            m45984a(c4139b, c4298dqM46264l1.m47389c(), bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m45987a(boolean z2, AbstractC4963b abstractC4963b, Uri uri) {
        if (z2) {
            return false;
        }
        if (abstractC4963b.m51746b1()) {
            return true;
        }
        if (abstractC4963b.m51766h1()) {
            this.f52994a.m51997D().m49512a(C4540ka.f55747O, m45979a(abstractC4963b, uri));
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m45988b() {
        this.f52996c.m45922a();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x0304  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX INFO: renamed from: a */
    protected boolean mo45989a(WebView webView, String str) {
        boolean z2;
        if (this.f52996c == null) {
            return true;
        }
        if (C5030n.m52216a()) {
            this.f52995b.m52231d("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof C4139b)) {
            Uri uri = Uri.parse(str);
            C4139b c4139b = (C4139b) webView;
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            AbstractC4963b abstractC4963bM45945i = this.f52996c.m45945i();
            if (abstractC4963bM45945i == null) {
                if (C5030n.m52216a()) {
                    this.f52995b.m52230b("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            Iterator it = abstractC4963bM45945i.m51756e0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                String str2 = (String) it.next();
                if (StringUtils.isValidString(path) && path.contains(str2)) {
                    z2 = false;
                    break;
                }
            }
            boolean zM48924a = c4139b.m48924a();
            boolean z3 = (!abstractC4963bM45945i.m51741a1() || zM48924a) ? z2 : false;
            if ("applovin".equals(scheme) && "com.applovin.sdk".equals(host)) {
                if ("/adservice/close_ad".equals(path)) {
                    String str3 = this.f52994a.m52058f0().getExtraParameters().get("enable_close_URL_ad_value");
                    if (StringUtils.isValidString(str3) && Boolean.parseBoolean(str3)) {
                        abstractC4963bM45945i.setMaxAdValue("close_url", str);
                    }
                    m45980a();
                } else if ("/adservice/expand_ad".equals(path)) {
                    if (abstractC4963bM45945i.m51746b1() && !zM48924a) {
                        if (C5030n.m52216a()) {
                            this.f52995b.m52230b("AdWebView", "Skipping expand command without user interaction");
                        }
                        return true;
                    }
                    m45982a(c4139b.getLastClickEvent());
                } else if ("/adservice/contract_ad".equals(path)) {
                    m45988b();
                } else {
                    if ("/adservice/no_op".equals(path)) {
                        return true;
                    }
                    if ("/adservice/load_url".equals(path)) {
                        if (m45987a(zM48924a, abstractC4963bM45945i, uri)) {
                            if (C5030n.m52216a()) {
                                this.f52995b.m52230b("AdWebView", "Skipping URL load command without user interaction");
                            }
                            return true;
                        }
                        AbstractC5140tp.m52720a(uri, this.f52996c, this.f52994a);
                    } else if ("/adservice/track_click_now".equals(path)) {
                        if (m45987a(zM48924a, abstractC4963bM45945i, uri)) {
                            if (C5030n.m52216a()) {
                                this.f52995b.m52230b("AdWebView", "Skipping click tracking command without user interaction");
                            }
                            return true;
                        }
                        if (abstractC4963bM45945i instanceof C4186aq) {
                            m45985a((C4186aq) abstractC4963bM45945i, c4139b);
                        } else {
                            m45983a(c4139b, Uri.parse("/adservice/track_click_now"));
                        }
                    } else if ("/adservice/deeplink".equals(path)) {
                        if (m45987a(zM48924a, abstractC4963bM45945i, uri)) {
                            if (C5030n.m52216a()) {
                                this.f52995b.m52230b("AdWebView", "Skipping deep link plus command without user interaction");
                            }
                            return true;
                        }
                        if (abstractC4963bM45945i instanceof C4186aq) {
                            C4186aq c4186aq = (C4186aq) abstractC4963bM45945i;
                            if (c4186aq.m46248C1()) {
                                m45985a(c4186aq, c4139b);
                            } else {
                                m45983a(c4139b, uri);
                            }
                        } else {
                            m45983a(c4139b, uri);
                        }
                    } else if ("/adservice/postback".equals(path)) {
                        AbstractC5140tp.m52721a(uri, abstractC4963bM45945i, this.f52994a);
                    } else if ("/ga_init".equals(path)) {
                        this.f52996c.m45938b(uri);
                    } else if ("/ga_event".equals(path)) {
                        this.f52996c.m45923a(uri);
                    } else if ("/playable_event".equals(path)) {
                        m45981a(uri);
                    } else if ("/adservice/direct_download".equals(path)) {
                        Bundle bundleM52718a = AbstractC5140tp.m52718a(uri);
                        if (abstractC4963bM45945i instanceof C4186aq) {
                            C4186aq c4186aq2 = (C4186aq) abstractC4963bM45945i;
                            if (c4186aq2.m46248C1()) {
                                m45986a(c4186aq2, c4139b, bundleM52718a);
                            } else {
                                m45984a(c4139b, abstractC4963bM45945i.mo46261j(), bundleM52718a);
                            }
                        } else {
                            m45984a(c4139b, abstractC4963bM45945i.mo46261j(), bundleM52718a);
                        }
                    } else if ("/template_error".equals(path)) {
                        AbstractC5140tp.m52724b(uri, abstractC4963bM45945i, this.f52994a);
                    } else if (this.f52996c.m45944h() != null) {
                        if ("/video_began".equals(path)) {
                            this.f52996c.m45944h().mo48152b(AbstractC5325yp.m54192a(uri.getQueryParameter(IronSourceConstants.EVENTS_DURATION), 0.0d));
                        } else if ("/video_completed".equals(path)) {
                            this.f52996c.m45944h().mo48154e();
                        } else if ("/video_progress".equals(path)) {
                            this.f52996c.m45944h().mo48151a(AbstractC5325yp.m54192a(uri.getQueryParameter("percent_viewed"), 0.0d));
                        } else if ("/video_waiting".equals(path)) {
                            this.f52996c.m45944h().mo48150a();
                        } else if ("/video_resumed".equals(path)) {
                            this.f52996c.m45944h().mo48153d();
                        }
                    } else if ("/adservice/fully_watched".equals(path)) {
                        this.f52996c.m45915A();
                    } else {
                        if (C5030n.m52216a()) {
                            this.f52995b.m52234k("AdWebView", "Unknown URL: " + str);
                        }
                        if (C5030n.m52216a()) {
                            this.f52995b.m52234k("AdWebView", "Path: " + path);
                        }
                    }
                }
            } else if (z3) {
                List listM51798y0 = abstractC4963bM45945i.m51798y0();
                List listM51796x0 = abstractC4963bM45945i.m51796x0();
                if ((listM51798y0.isEmpty() || listM51798y0.contains(scheme)) && (listM51796x0.isEmpty() || listM51796x0.contains(host))) {
                    if (abstractC4963bM45945i instanceof C4186aq) {
                        C4186aq c4186aq3 = (C4186aq) abstractC4963bM45945i;
                        if (c4186aq3.m46248C1()) {
                            m45985a(c4186aq3, c4139b);
                        } else {
                            m45983a(c4139b, uri);
                        }
                    } else {
                        m45983a(c4139b, uri);
                    }
                    if (!zM48924a && abstractC4963bM45945i.m51766h1()) {
                        this.f52994a.m51997D().m49512a(C4540ka.f55747O, m45979a(abstractC4963bM45945i, uri));
                    }
                } else if (C5030n.m52216a()) {
                    this.f52995b.m52230b("AdWebView", "URL is not whitelisted - bypassing click");
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected C4133a m45990c() {
        return this.f52996c;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        if (C5030n.m52216a()) {
            this.f52995b.m52231d("AdWebView", "Loaded resource: " + str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (C5030n.m52216a()) {
            this.f52995b.m52231d("AdWebView", "Loaded URL: " + str);
        }
        C4133a c4133a = this.f52996c;
        if (c4133a != null) {
            c4133a.m45925a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        super.onReceivedError(webView, i3, str, str2);
        C4133a c4133a = this.f52996c;
        if (c4133a != null) {
            AbstractC4963b abstractC4963bM45945i = c4133a.m45945i();
            String str3 = "Received error with error code: " + i3 + " with description \\'" + str + "\\' for URL: " + str2;
            if (C5030n.m52216a()) {
                this.f52995b.m52230b("AdWebView", str3 + " for ad: " + abstractC4963bM45945i);
            }
        }
        if (AbstractC5325yp.m54239a(str2, this.f52994a)) {
            this.f52994a.m51997D().m49514a("adWebViewReceivedError", str2, i3);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C4133a c4133a = this.f52996c;
        if (c4133a != null) {
            AbstractC4963b abstractC4963bM45945i = c4133a.m45945i();
            if (C5030n.m52216a()) {
                this.f52995b.m52230b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + abstractC4963bM45945i);
            }
        }
        if (AbstractC5325yp.m54239a(webResourceRequest.getUrl().toString(), this.f52994a)) {
            this.f52994a.m51997D().m49514a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C4133a c4133a = this.f52996c;
        if (c4133a != null) {
            AbstractC4963b abstractC4963bM45945i = c4133a.m45945i();
            String str = "Received SSL error: " + sslError;
            if (C5030n.m52216a()) {
                this.f52995b.m52230b("AdWebView", str + " for ad: " + abstractC4963bM45945i);
            }
        }
    }

    @Override // com.applovin.impl.C4834pi, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        if (this.f52996c == null) {
            return true;
        }
        C5030n.m52223h("AdWebView", "Render process gone for ad: " + this.f52996c.m45945i() + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        AbstractC4963b abstractC4963bM45945i = this.f52996c.m45945i();
        if (abstractC4963bM45945i != null) {
            Map mapM49483a = C4577la.m49483a(abstractC4963bM45945i);
            CollectionUtils.putStringIfValid("top_main_method", "onRenderProcessGone", mapM49483a);
            if (AbstractC5340z3.m54355i()) {
                mapM49483a.put("source", renderProcessGoneDetail.didCrash() ? AppMeasurement.CRASH_ORIGIN : "non_crash");
            }
            this.f52994a.m51997D().m49512a(C4540ka.f55764d0, mapM49483a);
        }
        if (((Boolean) this.f52994a.m52027a(C5097sj.f58757E5)).booleanValue()) {
            if (renderProcessGoneDetail.didCrash() && ((Boolean) this.f52994a.m52027a(C5097sj.f58792J5)).booleanValue()) {
                throw new RuntimeException("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: " + (abstractC4963bM45945i != null ? String.valueOf(abstractC4963bM45945i.getAdIdNumber()) : "null"));
            }
            if (webView != null && webView.equals(this.f52996c.m45943g())) {
                this.f52996c.m45937b();
                AppLovinAdSize appLovinAdSizeM45949m = this.f52996c.m45949m();
                if (AbstractC5325yp.m54237a(appLovinAdSizeM45949m)) {
                    this.f52996c.m45935a(appLovinAdSizeM45949m);
                    this.f52996c.m45921H();
                }
            }
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return mo45989a(webView, url.toString());
        }
        if (!C5030n.m52216a()) {
            return false;
        }
        this.f52995b.m52230b("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return mo45989a(webView, str);
    }
}
