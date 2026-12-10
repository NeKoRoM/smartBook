package com.mbridge.msdk.mbsignalcommon.base;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: a */
    protected Context f124025a;

    /* JADX INFO: renamed from: b */
    private View.OnTouchListener f124026b;

    /* JADX INFO: renamed from: c */
    private View.OnTouchListener f124027c;
    public long lastTouchTime;
    public C16592b mWebViewClient;

    public BaseWebView(Context context) {
        super(context);
        this.lastTouchTime = 0L;
        this.f124027c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f124026b != null) {
                    return BaseWebView.this.f124026b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f124025a = context;
        mo113454a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastTouchTime = 0L;
        this.f124027c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f124026b != null) {
                    return BaseWebView.this.f124026b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f124025a = context;
        mo113454a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.lastTouchTime = 0L;
        this.f124027c = new View.OnTouchListener() { // from class: com.mbridge.msdk.mbsignalcommon.base.BaseWebView.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    BaseWebView.this.lastTouchTime = System.currentTimeMillis();
                }
                if (BaseWebView.this.f124026b != null) {
                    return BaseWebView.this.f124026b.onTouch(view, motionEvent);
                }
                return false;
            }
        };
        this.f124025a = context;
        mo113454a();
    }

    /* JADX INFO: renamed from: a */
    protected void mo113454a() {
        if (this.mWebViewClient == null) {
            C16592b c16592b = new C16592b();
            this.mWebViewClient = c16592b;
            setWebViewClient(c16592b);
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setAppCacheMaxSize(ServiceProvider.HTTP_CACHE_DISK_SIZE);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(false);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                settings.setSafeBrowsingEnabled(false);
            }
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebView", th.getMessage());
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        try {
            settings.setMixedContentMode(0);
        } catch (Exception e3) {
            C16489af.m112967b("BaseWebView", e3.getMessage());
        }
        settings.setDatabaseEnabled(true);
        String path = this.f124025a.getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, Boolean.FALSE);
        } catch (Exception e4) {
            C16489af.m112967b("BaseWebView", e4.getMessage());
        }
        super.setOnTouchListener(this.f124027c);
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    public void setFilter(InterfaceC16591a interfaceC16591a) {
        C16592b c16592b = this.mWebViewClient;
        if (c16592b == null || !(c16592b instanceof C16592b)) {
            return;
        }
        c16592b.m113456a(interfaceC16591a);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f124026b = onTouchListener;
    }

    public void setTransparent() {
        setLayerType(1, null);
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C16592b) {
            this.mWebViewClient = (C16592b) webViewClient;
        }
    }
}
