package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.impl.AbstractC4496j3;
import com.applovin.impl.AbstractC5142tr;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C4298dq;
import com.applovin.impl.C4346f0;
import com.applovin.impl.C4483iq;
import com.applovin.impl.C4834pi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.adview.b */
/* JADX INFO: loaded from: classes13.dex */
public class C4139b extends AbstractC4496j3 {

    /* JADX INFO: renamed from: c */
    private final C5030n f52986c;

    /* JADX INFO: renamed from: d */
    private final C5018j f52987d;

    /* JADX INFO: renamed from: f */
    private AbstractC4963b f52988f;

    /* JADX INFO: renamed from: g */
    private boolean f52989g;

    /* JADX INFO: renamed from: h */
    private boolean f52990h;

    /* JADX INFO: renamed from: i */
    private final List f52991i;

    /* JADX INFO: renamed from: j */
    private final Object f52992j;

    public C4139b(C5018j c5018j, Context context) {
        super(context);
        this.f52991i = new ArrayList();
        this.f52992j = new Object();
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f52987d = c5018j;
        this.f52986c = c5018j.m52003I();
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (AbstractC5340z3.m54357k() && ((Boolean) c5018j.m52027a(C5097sj.f58799K5)).booleanValue()) {
            setWebViewRenderProcessClient(new C4143d(c5018j).m45993a());
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.adview.e0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4139b.m45972a(view, motionEvent);
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.applovin.impl.adview.f0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f53018b.m45971a(view);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private String m45969a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m45970a(String str, String str2, String str3, C5018j c5018j, C4186aq c4186aq) {
        String strM45969a = m45969a(str3, str);
        if (StringUtils.isValidString(strM45969a)) {
            if (C5030n.m52216a()) {
                this.f52986c.m52227a("AdWebView", "Rendering webview for VAST ad with resourceContents : " + strM45969a);
            }
            loadDataWithBaseURL(str2, strM45969a, "text/html", null, "");
            return;
        }
        String strM45969a2 = m45969a((String) c5018j.m52027a(C5097sj.f58756E4), str);
        if (!StringUtils.isValidString(strM45969a2)) {
            if (C5030n.m52216a()) {
                this.f52986c.m52227a("AdWebView", "Rendering webview for VAST ad with resourceURL : " + str);
            }
            loadUrl(str);
            return;
        }
        if (c4186aq.m46249D1() && c4186aq.isOpenMeasurementEnabled()) {
            strM45969a2 = c5018j.m52022V().m50688a(strM45969a2);
        }
        String str4 = strM45969a2;
        if (C5030n.m52216a()) {
            this.f52986c.m52227a("AdWebView", "Rendering webview for VAST ad with resourceContents : " + str4);
        }
        loadDataWithBaseURL(str2, str4, "text/html", null, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m45971a(View view) {
        if (!C5030n.m52216a()) {
            return true;
        }
        this.f52986c.m52227a("AdWebView", "Received a LongClick event.");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m45972a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m45973b() {
        synchronized (this.f52992j) {
            try {
                Iterator it = this.f52991i.iterator();
                while (it.hasNext()) {
                    AbstractC5142tr.m52728a(this, (String) it.next(), "AdWebView", this.f52987d);
                }
                this.f52991i.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45976a(C4141c c4141c) {
        if (((Boolean) this.f52987d.m52027a(C5097sj.f59056t1)).booleanValue()) {
            loadUrl(AndroidWebViewClient.BLANK_PAGE);
            clearView();
        }
        setWebViewClient(c4141c != null ? c4141c : new C4834pi());
        setWebChromeClient(new C4346f0(c4141c != null ? c4141c.m45990c() : null, this.f52987d));
        synchronized (this.f52991i) {
            this.f52991i.clear();
        }
        onResume();
    }

    /* JADX INFO: renamed from: a */
    public void m45977a(AbstractC4963b abstractC4963b) {
        if (this.f52989g) {
            C5030n.m52223h("AdWebView", "Ad can not be loaded in a destroyed webview");
            return;
        }
        this.f52988f = abstractC4963b;
        try {
            applySettings(abstractC4963b);
            if (AbstractC5325yp.m54237a(abstractC4963b.getSize())) {
                setVisibility(0);
            }
            if (abstractC4963b instanceof C4961a) {
                loadDataWithBaseURL(abstractC4963b.m51764h(), ((C4961a) abstractC4963b).m51620l1(), "text/html", null, "");
                if (C5030n.m52216a()) {
                    this.f52986c.m52227a("AdWebView", "AppLovinAd rendered");
                    return;
                }
                return;
            }
            if (abstractC4963b instanceof C4186aq) {
                C4186aq c4186aq = (C4186aq) abstractC4963b;
                C4298dq c4298dqM46264l1 = c4186aq.m46264l1();
                if (c4298dqM46264l1 == null) {
                    if (C5030n.m52216a()) {
                        this.f52986c.m52227a("AdWebView", "No companion ad provided.");
                        return;
                    }
                    return;
                }
                C4483iq c4483iqM47391e = c4298dqM46264l1.m47391e();
                Uri uriM48872c = c4483iqM47391e.m48872c();
                String string = uriM48872c != null ? uriM48872c.toString() : "";
                String strM48871b = c4483iqM47391e.m48871b();
                String strM46265n1 = c4186aq.m46265n1();
                if (!StringUtils.isValidString(string) && !StringUtils.isValidString(strM48871b)) {
                    if (C5030n.m52216a()) {
                        this.f52986c.m52230b("AdWebView", "Unable to load companion ad. No resources provided.");
                        return;
                    }
                    return;
                }
                if (c4483iqM47391e.m48873d() == C4483iq.a.STATIC) {
                    if (C5030n.m52216a()) {
                        this.f52986c.m52227a("AdWebView", "Rendering WebView for static VAST ad");
                    }
                    String strM45969a = m45969a((String) this.f52987d.m52027a(C5097sj.f58749D4), string);
                    if (c4186aq.m46249D1() && c4186aq.isOpenMeasurementEnabled() && c4186aq.m46250E1()) {
                        strM45969a = this.f52987d.m52022V().m50688a(strM45969a);
                    }
                    loadDataWithBaseURL(abstractC4963b.m51764h(), strM45969a, "text/html", null, "");
                    return;
                }
                if (c4483iqM47391e.m48873d() == C4483iq.a.HTML) {
                    if (!StringUtils.isValidString(strM48871b)) {
                        if (StringUtils.isValidString(string)) {
                            if (C5030n.m52216a()) {
                                this.f52986c.m52227a("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                            }
                            m45970a(string, abstractC4963b.m51764h(), strM46265n1, this.f52987d, c4186aq);
                            return;
                        }
                        return;
                    }
                    String strM45969a2 = m45969a(strM46265n1, strM48871b);
                    String str = StringUtils.isValidString(strM45969a2) ? strM45969a2 : strM48871b;
                    if (C5030n.m52216a()) {
                        this.f52986c.m52227a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + str);
                    }
                    loadDataWithBaseURL(abstractC4963b.m51764h(), str, "text/html", null, "");
                    return;
                }
                if (c4483iqM47391e.m48873d() != C4483iq.a.IFRAME) {
                    if (C5030n.m52216a()) {
                        this.f52986c.m52230b("AdWebView", "Failed to render VAST companion ad of invalid type");
                        return;
                    }
                    return;
                }
                if (StringUtils.isValidString(string)) {
                    if (C5030n.m52216a()) {
                        this.f52986c.m52227a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                    }
                    m45970a(string, abstractC4963b.m51764h(), strM46265n1, this.f52987d, c4186aq);
                } else if (StringUtils.isValidString(strM48871b)) {
                    String strM45969a3 = m45969a(strM46265n1, strM48871b);
                    String str2 = StringUtils.isValidString(strM45969a3) ? strM45969a3 : strM48871b;
                    if (C5030n.m52216a()) {
                        this.f52986c.m52227a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + str2);
                    }
                    loadDataWithBaseURL(abstractC4963b.m51764h(), str2, "text/html", null, "");
                }
            }
        } catch (Throwable th) {
            throw new RuntimeException("Unable to render AppLovin ad (" + (abstractC4963b != null ? String.valueOf(abstractC4963b.getAdIdNumber()) : "null") + ") - " + th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45978a(String str) {
        if (!((Boolean) this.f52987d.m52027a(C5097sj.f58941e6)).booleanValue()) {
            AbstractC5142tr.m52728a(this, str, "AdWebView", this.f52987d);
        } else {
            if (this.f52990h) {
                AbstractC5142tr.m52728a(this, str, "AdWebView", this.f52987d);
                return;
            }
            synchronized (this.f52991i) {
                this.f52991i.add(str);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f52989g = true;
        this.f52990h = false;
        super.destroy();
    }

    AbstractC4963b getCurrentAd() {
        return this.f52988f;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i4) {
    }

    public void setAdHtmlLoaded(boolean z2) {
        this.f52990h = z2;
        if (z2 && ((Boolean) this.f52987d.m52027a(C5097sj.f58941e6)).booleanValue()) {
            m45973b();
        }
    }
}
