package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.base.C16592b;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* JADX INFO: loaded from: classes11.dex */
public class WindVaneWebView extends BaseWebView {

    /* JADX INFO: renamed from: b */
    protected C16637k f124127b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC16629c f124128c;

    /* JADX INFO: renamed from: d */
    protected C16632f f124129d;

    /* JADX INFO: renamed from: e */
    private Object f124130e;

    /* JADX INFO: renamed from: f */
    private Object f124131f;

    /* JADX INFO: renamed from: g */
    private String f124132g;

    /* JADX INFO: renamed from: h */
    private InterfaceC16630d f124133h;

    /* JADX INFO: renamed from: i */
    private String f124134i;

    /* JADX INFO: renamed from: j */
    private String f124135j;

    /* JADX INFO: renamed from: k */
    private CampaignEx f124136k;

    /* JADX INFO: renamed from: l */
    private int f124137l;

    /* JADX INFO: renamed from: m */
    private boolean f124138m;

    /* JADX INFO: renamed from: n */
    private float f124139n;

    /* JADX INFO: renamed from: o */
    private float f124140o;

    public WindVaneWebView(Context context) {
        super(context);
        this.f124138m = false;
        this.f124139n = 0.0f;
        this.f124140o = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124138m = false;
        this.f124139n = 0.0f;
        this.f124140o = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f124138m = false;
        this.f124139n = 0.0f;
        this.f124140o = 0.0f;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.BaseWebView
    /* JADX INFO: renamed from: a */
    protected final void mo113454a() {
        super.mo113454a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.f124127b == null) {
            this.f124127b = new C16637k(this);
        }
        setWebViewChromeClient(this.f124127b);
        C16638l c16638l = new C16638l();
        this.mWebViewClient = c16638l;
        setWebViewClient(c16638l);
        if (this.f124128c == null) {
            InterfaceC16629c c16635i = new C16635i(this.f124025a);
            this.f124128c = c16635i;
            setSignalCommunication(c16635i);
        }
        this.f124129d = new C16632f(this.f124025a, this);
    }

    public void clearWebView() {
        if (this.f124138m) {
            return;
        }
        loadUrl(AndroidWebViewClient.BLANK_PAGE);
    }

    public CampaignEx getCampaignEx() {
        return this.f124136k;
    }

    public String getCampaignId() {
        return this.f124132g;
    }

    public Object getJsObject(String str) {
        C16632f c16632f = this.f124129d;
        if (c16632f == null) {
            return null;
        }
        return c16632f.m113553a(str);
    }

    public String getLocalRequestId() {
        return this.f124135j;
    }

    public Object getMraidObject() {
        return this.f124131f;
    }

    public Object getObject() {
        return this.f124130e;
    }

    public String getRid() {
        return this.f124134i;
    }

    public InterfaceC16629c getSignalCommunication() {
        return this.f124128c;
    }

    public InterfaceC16630d getWebViewListener() {
        return this.f124133h;
    }

    public boolean isDestoryed() {
        return this.f124138m;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C16592b c16592b = this.mWebViewClient;
        if (c16592b != null && (c16592b.m113459b() instanceof IntentFilter)) {
            String url = getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("https://play.google.com")) {
                if (motionEvent.getAction() == 0) {
                    this.f124139n = motionEvent.getRawX();
                    this.f124140o = motionEvent.getRawY();
                } else {
                    float rawX = motionEvent.getRawX() - this.f124139n;
                    float y2 = motionEvent.getY() - this.f124140o;
                    if ((rawX >= 0.0f || rawX * (-1.0f) <= 48) && ((rawX <= 0.0f || rawX <= 48) && ((y2 >= 0.0f || (-1.0f) * y2 <= 48) && (y2 <= 0.0f || y2 <= 48)))) {
                        setClickable(false);
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void registerWindVanePlugin(Class cls) {
        C16632f c16632f = this.f124129d;
        if (c16632f == null) {
            return;
        }
        c16632f.m113556a(cls.getSimpleName(), cls);
    }

    public void release() {
        try {
            if (!this.f124138m) {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("type", Integer.valueOf(this.f124137l));
                C16457d.m112733a().m112742a("2000135", this.f124136k, c16458e);
            }
        } catch (Exception unused) {
        }
        try {
            setVisibility(8);
            removeAllViews();
            setDownloadListener(null);
            this.f124130e = null;
            int iM113042b = C16494ak.m113042b(getContext());
            if (iM113042b == 0) {
                this.f124138m = true;
                destroy();
            } else {
                new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WindVaneWebView.this.f124138m = true;
                        WindVaneWebView.this.destroy();
                    }
                }, iM113042b * 1000);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setApiManagerContext(Context context) {
        C16632f c16632f = this.f124129d;
        if (c16632f != null) {
            c16632f.m113554a(context);
        }
    }

    public void setApiManagerJSFactory(Object obj) {
        C16632f c16632f = this.f124129d;
        if (c16632f != null) {
            c16632f.m113555a(obj);
        }
    }

    public void setCampaignEx(CampaignEx campaignEx) {
        this.f124136k = campaignEx;
    }

    public void setCampaignId(String str) {
        this.f124132g = str;
    }

    public void setLocalRequestId(String str) {
        this.f124135j = str;
    }

    public void setMraidObject(Object obj) {
        this.f124131f = obj;
    }

    public void setObject(Object obj) {
        this.f124130e = obj;
    }

    public void setRid(String str) {
        this.f124134i = str;
    }

    public void setSignalCommunication(InterfaceC16629c interfaceC16629c) {
        this.f124128c = interfaceC16629c;
        interfaceC16629c.mo113547a(this);
    }

    public void setTempTypeForMetrics(int i3) {
        this.f124137l = i3;
    }

    public void setWebViewChromeClient(C16637k c16637k) {
        this.f124127b = c16637k;
        setWebChromeClient(c16637k);
    }

    public void setWebViewListener(InterfaceC16630d interfaceC16630d) {
        this.f124133h = interfaceC16630d;
        C16637k c16637k = this.f124127b;
        if (c16637k != null) {
            c16637k.m113569a(interfaceC16630d);
        }
        C16592b c16592b = this.mWebViewClient;
        if (c16592b != null) {
            c16592b.m113457a(interfaceC16630d);
        }
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }
}
