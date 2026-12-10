package com.bytedance.sdk.component.NjR;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.YoT;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.tN */
/* JADX INFO: loaded from: classes.dex */
public class C5937tN extends WebView {
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final HashSet<String> f63936Sg;
    public long YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f63937tN;

    /* JADX INFO: renamed from: vc */
    private YFl f63938vc;

    /* JADX INFO: renamed from: wN */
    private boolean f63939wN;

    public C5937tN(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63936Sg = new HashSet<>();
        this.YFl = System.currentTimeMillis();
        YFl();
    }

    public C5937tN(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f63936Sg = new HashSet<>();
        this.YFl = System.currentTimeMillis();
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56793Sg() {
        if (this.f63937tN) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it = this.f63936Sg.iterator();
        while (it.hasNext()) {
            super.removeJavascriptInterface(it.next());
        }
    }

    private void YFl() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new AlY.YFl());
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
        } else {
            super.addJavascriptInterface(obj, str);
            this.f63936Sg.add(str);
        }
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z2) {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
        } else {
            super.clearCache(z2);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.f63937tN) {
            return;
        }
        this.f63937tN = true;
        m56793Sg();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.f63937tN && !this.f63939wN) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            YoT.YFl("TTAD.PangleWebView", "evaluateJavascript: has destroyed or recycler, ".concat(String.valueOf(str)));
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "goBack: has destroyed or recycler");
        } else {
            super.goBack();
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i3) {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
        } else {
            super.goBackOrForward(i3);
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "goForward: has destroyed or recycler");
        } else {
            super.goForward();
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e3) {
            YoT.YFl("TTAD.PangleWebView", "loadUrl: ", e3);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
            return;
        }
        try {
            super.loadUrl(str, map);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e3) {
            YoT.YFl("TTAD.PangleWebView", "loadUrl: ", e3);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.AlY) {
            destroy();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f63937tN || this.f63939wN) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.f63937tN || this.f63939wN) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i3, i4);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "onPause: has destroyed or recycler");
            return;
        }
        try {
            super.onPause();
        } catch (Exception e3) {
            YoT.YFl("TTAD.PangleWebView", "onPause: ", e3);
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "onResume: has destroyed or recycler");
            return;
        }
        try {
            super.onResume();
        } catch (Exception e3) {
            YoT.YFl("TTAD.PangleWebView", "onResume: ", e3);
        }
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.f63937tN || this.f63939wN) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "reload: has destroyed or recycler");
        } else {
            super.reload();
        }
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (this.f63937tN || this.f63939wN) {
            return;
        }
        super.removeJavascriptInterface(str);
        this.f63936Sg.remove(str);
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.f63937tN || this.f63939wN) {
            return;
        }
        super.resumeTimers();
    }

    public void setArbitrageTouchListener(YFl yFl) {
        this.f63938vc = yFl;
    }

    public void setDestroyOnDetached(boolean z2) {
        this.AlY = z2;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        YFl yFl = this.f63938vc;
        if (yFl == null) {
            super.setOnTouchListener(onTouchListener);
        } else {
            yFl.YFl(onTouchListener);
            super.setOnTouchListener(this.f63938vc);
        }
    }

    public void setRecycler(boolean z2) {
        this.f63939wN = z2;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.f63937tN || this.f63939wN) {
            YoT.YFl("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e3) {
            YoT.YFl("TTAD.PangleWebView", "stopLoading: ", e3);
        }
    }
}
