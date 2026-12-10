package com.bytedance.sdk.component.NjR;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.component.utils.aIu;
import com.json.C14170v8;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class AlY extends FrameLayout {
    private static InterfaceC5930tN dXO;
    private boolean AlY;
    private long Cfr;
    private long DSW;

    /* JADX INFO: renamed from: EH */
    private List<String> f63906EH;

    /* JADX INFO: renamed from: GA */
    private com.bytedance.sdk.component.NjR.YFl.InterfaceC28273YFl f63907GA;

    /* JADX INFO: renamed from: Ga */
    private InterfaceC28272AlY f63908Ga;

    /* JADX INFO: renamed from: Ne */
    private AttributeSet f63909Ne;
    private long NjR;

    /* JADX INFO: renamed from: Sg */
    private String f63910Sg;
    private AtomicBoolean UZM;
    private Context VOe;
    private float Wwa;
    private com.bytedance.sdk.component.NjR.p113Sg.YFl YFl;

    /* JADX INFO: renamed from: YI */
    private AtomicBoolean f63911YI;
    private View YoT;
    private InterfaceC5928Sg aIu;

    /* JADX INFO: renamed from: bZ */
    private AtomicBoolean f63912bZ;

    /* JADX INFO: renamed from: eT */
    private volatile WebView f63913eT;

    /* JADX INFO: renamed from: hQ */
    private long f63914hQ;

    /* JADX INFO: renamed from: lG */
    private float f63915lG;

    /* JADX INFO: renamed from: nc */
    private boolean f63916nc;
    private com.bytedance.sdk.component.NjR.YFl pDU;

    /* JADX INFO: renamed from: qO */
    private int f63917qO;
    private long qsH;
    private float rkt;

    /* JADX INFO: renamed from: tN */
    private JSONObject f63918tN;

    /* JADX INFO: renamed from: vc */
    private float f63919vc;

    /* JADX INFO: renamed from: wN */
    private float f63920wN;
    private aIu wXo;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.AlY$AlY, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC28272AlY {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.AlY$Sg */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC5928Sg {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class YFl extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView == null) {
                return true;
            }
            webView.post(new Runnable() { // from class: com.bytedance.sdk.component.NjR.AlY.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                    } catch (Exception unused) {
                    }
                }
            });
            return true;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.AlY$tN */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC5930tN {
        WebView createWebView(Context context, AttributeSet attributeSet, int i3);
    }

    public AlY(Context context) {
        this(YFl(context), false);
    }

    public AlY(Context context, boolean z2) {
        super(YFl(context));
        this.f63920wN = 0.0f;
        this.f63919vc = 0.0f;
        this.DSW = 0L;
        this.qsH = 0L;
        this.NjR = 0L;
        this.f63916nc = false;
        this.rkt = 20.0f;
        this.Wwa = 50.0f;
        this.f63912bZ = new AtomicBoolean();
        this.UZM = new AtomicBoolean();
        this.f63911YI = new AtomicBoolean();
        this.VOe = context;
        if (z2) {
            return;
        }
        try {
            this.f63913eT = YFl((AttributeSet) null, 0);
            m56771Sg();
        } catch (Throwable unused) {
        }
        m56765Sg(YFl(context));
    }

    /* JADX INFO: renamed from: EH */
    private void m56764EH() {
        if (this.f63913eT == null) {
            return;
        }
        try {
            this.f63913eT.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f63913eT.removeJavascriptInterface("accessibility");
            this.f63913eT.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56765Sg(Context context) {
        m56768tN(context);
        rkt();
        m56764EH();
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m56766Sg(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (clsLoadClass != null && clsLoadClass.isInstance(view)) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            return clsLoadClass2 != null && clsLoadClass2.isInstance(view);
        } catch (Throwable unused2) {
            return false;
        }
    }

    private static Context YFl(Context context) {
        return Build.VERSION.SDK_INT < 23 ? context.createConfigurationContext(new Configuration()) : context;
    }

    private WebView YFl(AttributeSet attributeSet, int i3) {
        InterfaceC5930tN interfaceC5930tN = dXO;
        if (interfaceC5930tN != null) {
            return interfaceC5930tN.createWebView(getContext(), attributeSet, i3);
        }
        return attributeSet == null ? new WebView(YFl(this.VOe)) : new WebView(YFl(this.VOe), attributeSet);
    }

    private void YFl(MotionEvent motionEvent) {
        if (!this.AlY || this.YFl == null) {
            return;
        }
        if ((this.f63910Sg == null && this.f63918tN == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f63920wN = motionEvent.getRawX();
                this.f63919vc = motionEvent.getRawY();
                this.DSW = System.currentTimeMillis();
                this.f63918tN = new JSONObject();
                if (this.f63913eT != null) {
                    this.Cfr = this.DSW;
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.f63918tN.put("start_x", String.valueOf(this.f63920wN));
                this.f63918tN.put("start_y", String.valueOf(this.f63919vc));
                this.f63918tN.put("offset_x", String.valueOf(motionEvent.getRawX() - this.f63920wN));
                this.f63918tN.put("offset_y", String.valueOf(motionEvent.getRawY() - this.f63919vc));
                this.f63918tN.put("url", String.valueOf(getUrl()));
                this.f63918tN.put("tag", "");
                this.qsH = System.currentTimeMillis();
                if (this.f63913eT != null) {
                    this.f63914hQ = this.qsH;
                }
                this.f63918tN.put("down_time", this.DSW);
                this.f63918tN.put("up_time", this.qsH);
                if (com.bytedance.sdk.component.NjR.YFl.YFl.YFl().m56789Sg() != null) {
                    long j3 = this.NjR;
                    long j4 = this.DSW;
                    if (j3 != j4) {
                        this.NjR = j4;
                        com.bytedance.sdk.component.NjR.YFl.YFl.YFl().m56789Sg().YFl(this.YFl, this.f63910Sg, "in_web_click", this.f63918tN, this.qsH - this.DSW);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: lG */
    private void m56767lG() {
        if (this.wXo == null) {
            this.f63911YI.set(false);
            this.wXo = new aIu(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.NjR.AlY.1
        };
        this.f63911YI.set(true);
    }

    private void rkt() {
        try {
            WebSettings settings = this.f63913eT.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.f63913eT.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase(C14170v8.h.f104164b)) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    public static void setWebViewProvider(InterfaceC5930tN interfaceC5930tN) {
        dXO = interfaceC5930tN;
    }

    /* JADX INFO: renamed from: tN */
    private static void m56768tN(Context context) {
    }

    /* JADX INFO: renamed from: tN */
    private static boolean m56769tN(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (clsLoadClass != null && clsLoadClass.isInstance(view)) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            return clsLoadClass2 != null && clsLoadClass2.isInstance(view);
        } catch (Throwable unused2) {
            return false;
        }
    }

    public void AlY() {
        try {
            this.f63913eT.reload();
        } catch (Throwable unused) {
        }
    }

    public boolean DSW() {
        if (this.f63913eT == null) {
            return false;
        }
        try {
            return this.f63913eT.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: GA */
    public void m56770GA() {
        try {
            this.f63913eT.clearView();
        } catch (Throwable unused) {
        }
    }

    public void NjR() {
        if (this.f63913eT != null) {
            this.f63913eT.onResume();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m56771Sg() {
        if (this.f63913eT != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.f63913eT.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.f63913eT, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected ViewParent YFl(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (m56766Sg(view2) || m56769tN(view2)) ? parent : YFl(view2);
    }

    @SuppressLint({"JavascriptInterface"})
    public void YFl(Object obj, String str) {
        try {
            this.f63913eT.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    public void YFl(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.f63913eT.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    @TargetApi(19)
    public void YFl(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.f63913eT.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    public void YFl(boolean z2) {
        try {
            this.f63913eT.clearCache(z2);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void YFl(boolean z2, int i3, int i4, List<Integer> list, int i5, List<String> list2) {
        if (z2 && this.f63913eT != null && (this.f63913eT instanceof C5937tN)) {
            this.pDU = new com.bytedance.sdk.component.NjR.YFl(this.VOe, i3, i4, list, i5);
            this.f63906EH = list2;
            if (!TextUtils.isEmpty(this.f63910Sg)) {
                this.pDU.YFl(this.f63910Sg);
            }
            ((C5937tN) this.f63913eT).setArbitrageTouchListener(this.pDU);
            this.f63907GA = this.pDU.YFl();
        }
    }

    public void YFl(boolean z2, View view) {
        if (z2) {
            this.YoT = view;
            if (view == null || view.getParent() != null) {
                return;
            }
            addView(this.YoT, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void YoT() {
        if (this.f63913eT == null) {
            return;
        }
        try {
            this.f63913eT.destroy();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a_ */
    public void m56772a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.f63913eT.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b_ */
    public void m56773b_(String str) {
        try {
            this.f63913eT.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f63913eT == null) {
            return;
        }
        try {
            this.f63913eT.computeScroll();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: eT */
    public void m56774eT() {
        if (this.f63913eT == null) {
            return;
        }
        try {
            this.f63913eT.onPause();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f_ */
    public void m56775f_() {
        try {
            this.f63913eT = YFl(this.f63909Ne, 0);
            m56771Sg();
            m56765Sg(YFl(this.VOe));
        } catch (Throwable th) {
            YoT.YFl("SSWebView.TAG", "initWebview: " + th.getMessage());
        }
    }

    public View getArbitrageLoadingView() {
        return this.YoT;
    }

    public int getContentHeight() {
        if (this.f63913eT == null) {
            return 0;
        }
        try {
            return this.f63913eT.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.Cfr;
    }

    public long getLandingPageClickEnd() {
        return this.f63914hQ;
    }

    public com.bytedance.sdk.component.NjR.p113Sg.YFl getMaterialMeta() {
        return this.YFl;
    }

    public String getOriginalUrl() {
        String url;
        if (this.f63913eT == null) {
            return null;
        }
        try {
            String originalUrl = this.f63913eT.getOriginalUrl();
            return (originalUrl == null || !originalUrl.startsWith("data:text/html") || (url = this.f63913eT.getUrl()) == null || !url.startsWith("file://")) ? originalUrl : url;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.f63913eT == null) {
            return 0;
        }
        try {
            return this.f63913eT.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.f63910Sg;
    }

    public String getUrl() {
        if (this.f63913eT == null) {
            return null;
        }
        try {
            return this.f63913eT.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.f63913eT == null) {
            return "";
        }
        try {
            return this.f63913eT.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.f63913eT;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX INFO: renamed from: nc */
    public void m56776nc() {
        try {
            this.f63913eT.clearHistory();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f63912bZ.set(true);
        if (!this.UZM.get() || this.f63911YI.get()) {
            return;
        }
        m56767lG();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f63912bZ.set(false);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParentYFl;
        try {
            YFl(motionEvent);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.f63916nc && (viewParentYFl = YFl(this)) != null) {
                viewParentYFl.requestDisallowInterceptTouchEvent(true);
            }
            return zOnInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
    }

    public void pDU() {
        try {
            this.f63913eT.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public void qsH() {
        try {
            this.f63913eT.goForward();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.f63913eT.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z2) {
        try {
            this.f63913eT.getSettings().setAllowFileAccess(z2);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setAlpha(float f3) {
        try {
            super.setAlpha(f3);
            this.f63913eT.setAlpha(f3);
        } catch (Throwable unused) {
        }
    }

    public void setAppCacheEnabled(boolean z2) {
        try {
            this.f63913eT.getSettings().setAppCacheEnabled(z2);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        try {
            this.f63913eT.setBackgroundColor(i3);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z2) {
        try {
            this.f63913eT.getSettings().setBuiltInZoomControls(z2);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i3) {
        try {
            this.f63913eT.getSettings().setCacheMode(i3);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i3) {
        this.f63917qO = i3;
    }

    public void setDatabaseEnabled(boolean z2) {
        try {
            this.f63913eT.getSettings().setDatabaseEnabled(z2);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f3) {
        this.f63915lG = f3;
    }

    public void setDefaultFontSize(int i3) {
        try {
            this.f63913eT.getSettings().setDefaultFontSize(i3);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.f63913eT.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z2) {
        try {
            this.f63913eT.getSettings().setDisplayZoomControls(z2);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z2) {
        try {
            this.f63913eT.getSettings().setDomStorageEnabled(z2);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.f63913eT.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z2) {
        this.f63916nc = z2;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z2) {
        try {
            this.f63913eT.getSettings().setJavaScriptCanOpenWindowsAutomatically(z2);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z2) {
        try {
            this.f63913eT.getSettings().setJavaScriptEnabled(z2);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z2) {
        this.AlY = z2;
    }

    public void setLandingPageClickBegin(long j3) {
        this.Cfr = j3;
    }

    public void setLandingPageClickEnd(long j3) {
        this.f63914hQ = j3;
    }

    @Override // android.view.View
    public void setLayerType(int i3, Paint paint) {
        try {
            this.f63913eT.setLayerType(i3, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.f63913eT.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z2) {
        try {
            this.f63913eT.getSettings().setLoadWithOverviewMode(z2);
        } catch (Throwable unused) {
        }
    }

    public void setMaterialMeta(com.bytedance.sdk.component.NjR.p113Sg.YFl yFl) {
        this.YFl = yFl;
    }

    public void setMixedContentMode(int i3) {
        try {
            this.f63913eT.getSettings().setMixedContentMode(i3);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z2) {
        try {
            this.f63913eT.setNetworkAvailable(z2);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(InterfaceC5928Sg interfaceC5928Sg) {
        this.aIu = interfaceC5928Sg;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i3) {
        try {
            this.f63913eT.setOverScrollMode(i3);
            super.setOverScrollMode(i3);
        } catch (Throwable unused) {
        }
    }

    public void setRecycler(boolean z2) {
        if (this.f63913eT == null || !(this.f63913eT instanceof C5937tN)) {
            return;
        }
        ((C5937tN) this.f63913eT).setRecycler(z2);
    }

    public void setShakeValue(float f3) {
        this.rkt = f3;
    }

    public void setSupportZoom(boolean z2) {
        try {
            this.f63913eT.getSettings().setSupportZoom(z2);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.f63910Sg = str;
        com.bytedance.sdk.component.NjR.YFl yFl = this.pDU;
        if (yFl != null) {
            yFl.YFl(str);
        }
    }

    public void setTouchStateListener(InterfaceC28272AlY interfaceC28272AlY) {
        this.f63908Ga = interfaceC28272AlY;
    }

    public void setUseWideViewPort(boolean z2) {
        try {
            this.f63913eT.getSettings().setUseWideViewPort(z2);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.f63913eT.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        try {
            super.setVisibility(i3);
            this.f63913eT.setVisibility(i3);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.f63913eT.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof InterfaceC28272AlY) {
                setTouchStateListener((InterfaceC28272AlY) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == 0) {
                webViewClient = new YFl();
            }
            this.f63913eT.setWebViewClient(new C5938wN(this.f63907GA, webViewClient, this.f63906EH));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f3) {
        this.Wwa = f3;
    }

    /* JADX INFO: renamed from: tN */
    public void m56777tN() {
        try {
            this.f63913eT.stopLoading();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m56778vc() {
        try {
            this.f63913eT.goBack();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56779wN() {
        if (this.f63913eT == null) {
            return false;
        }
        try {
            return this.f63913eT.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }
}
