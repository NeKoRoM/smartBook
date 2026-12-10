package com.bytedance.sdk.openadsdk.core.qsH;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.YoT.C6662wN;
import com.bytedance.sdk.openadsdk.core.model.C6715eT;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C6769wN extends com.bytedance.sdk.component.NjR.AlY implements C6767tN.tN {
    AtomicBoolean AlY;
    private com.bytedance.sdk.openadsdk.core.model.Wwa DSW;

    /* JADX INFO: renamed from: GA */
    private long f66927GA;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    protected boolean f66928Sg;
    protected boolean YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private Sg f66929eT;

    /* JADX INFO: renamed from: nc */
    private List<String> f66930nc;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    AtomicBoolean f66931tN;

    /* JADX INFO: renamed from: vc */
    private tN f66932vc;

    /* JADX INFO: renamed from: wN */
    private C6746Ne f66933wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.wN$Sg */
    /* JADX INFO: loaded from: classes.dex */
    public interface Sg {
        /* JADX INFO: renamed from: Sg */
        View mo58307Sg();

        View YFl();

        void YFl(int i3, int i4);

        void YFl(View view, int i3);

        /* JADX INFO: renamed from: e_ */
        void mo58308e_();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.wN$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    static class YFl extends com.bytedance.sdk.component.NjR.AlY.YFl {
        public static final Set<String> YFl = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.qsH.wN.YFl.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };

        /* JADX INFO: renamed from: Sg */
        C6767tN.tN f66934Sg;

        public YFl(C6767tN.tN tNVar) {
            this.f66934Sg = tNVar;
        }

        private void YFl(String str) {
            int iLastIndexOf;
            C6767tN.tN tNVar;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!YFl.contains(str.substring(iLastIndexOf).toLowerCase()) || (tNVar = this.f66934Sg) == null) {
                    return;
                }
                tNVar.mo59594Sg(str);
            }
        }

        private void YFl(String str, int i3, String str2) {
            C6767tN.tN tNVar = this.f66934Sg;
            if (tNVar != null) {
                tNVar.YFl(106, i3);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C6767tN.tN tNVar = this.f66934Sg;
            if (tNVar != null) {
                tNVar.YFl();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            super.onReceivedError(webView, i3, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            YFl(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest == null || webResourceResponse == null || webResourceRequest.getUrl() == null) {
                return;
            }
            if (webResourceRequest.isForMainFrame()) {
                YFl(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
            }
            YFl(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.f66934Sg.YFl(str);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.wN$tN */
    /* JADX INFO: loaded from: classes5.dex */
    public static class tN {
        protected int YFl = 0;

        /* JADX INFO: renamed from: Sg */
        private C6661vc f66935Sg = C6661vc.YFl();

        tN() {
        }

        /* JADX INFO: renamed from: Sg */
        public void m59601Sg() {
            YFl();
        }

        public void YFl() {
            C6661vc c6661vc;
            int i3 = this.YFl;
            if (i3 != 0 && i3 != 4 && (c6661vc = this.f66935Sg) != null) {
                c6661vc.AlY();
            }
            this.YFl = 4;
            this.f66935Sg = null;
        }

        public void YFl(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            C6661vc c6661vc = this.f66935Sg;
            if (c6661vc != null) {
                c6661vc.YFl(view, friendlyObstructionPurpose);
            }
        }

        public void YFl(WebView webView) {
            if (webView != null && this.YFl == 0) {
                if (this.f66935Sg == null) {
                    this.f66935Sg = C6661vc.YFl();
                }
                this.f66935Sg.YFl(webView);
                this.f66935Sg.m59049Sg();
                this.YFl = 1;
            }
        }

        public void YFl(boolean z2) {
            C6661vc c6661vc;
            if (this.YFl == 1 && z2 && (c6661vc = this.f66935Sg) != null) {
                c6661vc.m59051tN();
                this.YFl = 3;
            }
        }
    }

    public C6769wN(Context context) {
        super(context);
        this.YFl = false;
        this.f66928Sg = false;
        this.f66931tN = new AtomicBoolean(false);
        this.AlY = new AtomicBoolean(false);
        this.NjR = 0;
    }

    /* JADX INFO: renamed from: lG */
    private void m59598lG() {
        if (this.f66930nc == null) {
            C6247tN.m57909Sg(this.DSW, this.qsH, "dsp_html_success_url", (JSONObject) null);
        } else {
            C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.qsH.wN.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C6769wN.this.f66930nc != null && C6769wN.this.AlY.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = C6769wN.this.f66930nc.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            C6247tN.m57909Sg(C6769wN.this.DSW, C6769wN.this.qsH, "dsp_html_error_url", jSONObject);
                            C6769wN.this.f66930nc = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: EH */
    public void m59600EH() {
        Sg sg = this.f66929eT;
        if (sg != null) {
            sg.mo58308e_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.f66927GA);
        } catch (Throwable unused) {
        }
        C6247tN.m57909Sg(this.DSW, this.qsH, "render_html_success", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6767tN.tN
    /* JADX INFO: renamed from: Sg */
    public void mo59594Sg(String str) {
        if (this.f66930nc == null) {
            this.f66930nc = new ArrayList();
        }
        this.f66930nc.add(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6767tN.tN
    public void YFl() {
        if (this.f66931tN.compareAndSet(false, true)) {
            this.YFl = true;
            this.f66932vc.YFl(getWebView());
            this.f66932vc.YFl(this.f66928Sg);
            m59600EH();
            m59598lG();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6767tN.tN
    public void YFl(int i3, int i4) {
        Sg sg = this.f66929eT;
        if (sg != null) {
            sg.YFl(i3, i4);
        }
        this.NjR = i4;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i4);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.f66927GA);
        } catch (Throwable unused) {
        }
        C6247tN.m57909Sg(this.DSW, this.qsH, "render_html_fail", jSONObject);
    }

    public void YFl(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.f66932vc.YFl(view, friendlyObstructionPurpose);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, Sg sg, String str) {
        this.f66929eT = sg;
        this.DSW = wwa;
        this.qsH = str;
        this.f66932vc = new tN();
        this.f66933wN = new C6746Ne(getContext());
        setWebViewClient(new YFl(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.qsH.wN.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                C6769wN.this.YoT = i3;
                super.onProgressChanged(webView, i3);
                if (i3 >= 100) {
                    C6769wN.this.YFl();
                }
            }
        });
        com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.wN.2
            @Override // java.lang.Runnable
            @SuppressLint({"ClickableViewAccessibility"})
            public void run() {
                WebView webView = C6769wN.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.qsH.wN.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            C6769wN.this.f66933wN.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6767tN.tN
    public void YFl(String str) {
        String str2;
        boolean zYFl;
        String str3;
        C6746Ne c6746Ne;
        Sg sg;
        View view;
        int i3;
        if (TextUtils.isEmpty(str) || this.DSW == null || !this.f66933wN.m59546Sg()) {
            return;
        }
        int iYFl = Sco.YFl(this.qsH);
        View view2 = null;
        if (C6122EH.YFl(str) || !(this.DSW.mo59237Bn() == null || TextUtils.isEmpty(this.DSW.mo59237Bn().YFl()))) {
            str2 = str;
        } else {
            C6715eT c6715eT = new C6715eT();
            c6715eT.YFl(str);
            this.DSW.YFl(c6715eT);
            str2 = null;
        }
        this.DSW.YFl(true);
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.DSW;
        if (wwa != null && wwa.mo59237Bn() != null && !TextUtils.isEmpty(this.DSW.mo59237Bn().YFl())) {
            zYFl = C6708mn.YFl(getContext(), this.DSW, iYFl, this.qsH, true, (Map<String, Object>) null);
            if (!zYFl && !TextUtils.isEmpty(this.DSW.mo59237Bn().m59420Sg())) {
                String strM59420Sg = this.DSW.mo59237Bn().m59420Sg();
                C6247tN.YFl(this.DSW, this.qsH, "open_fallback_url", (Map<String, Object>) null);
                str3 = strM59420Sg;
            }
            if (!zYFl) {
                if (!TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    C6708mn.YFl(getContext(), this.DSW, iYFl, (PAGNativeAd) null, (PangleAd) null, this.qsH, true, str3);
                }
            }
            if (this.f66933wN != null) {
                sg = this.f66929eT;
                if (sg != null) {
                    View viewYFl = sg.YFl();
                    View viewMo58307Sg = this.f66929eT.mo58307Sg();
                    this.f66929eT.YFl(this, 2);
                    view2 = viewMo58307Sg;
                    view = viewYFl;
                } else {
                    view = null;
                }
                C6717nc c6717ncYFl = this.f66933wN.YFl(getContext(), view2, view);
                HashMap map = new HashMap();
                map.put("click_scence", 1);
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.DSW;
                String str4 = this.qsH;
                if (this.f66933wN.m59546Sg()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                C6247tN.YFl("click", wwa2, c6717ncYFl, str4, true, (Map<String, Object>) map, i3);
            }
            c6746Ne = this.f66933wN;
            if (c6746Ne != null) {
                c6746Ne.YFl();
            }
        }
        zYFl = false;
        str3 = str2;
        if (!zYFl) {
            if (!TextUtils.isEmpty(str3)) {
                return;
            } else {
                C6708mn.YFl(getContext(), this.DSW, iYFl, (PAGNativeAd) null, (PangleAd) null, this.qsH, true, str3);
            }
        }
        if (this.f66933wN != null) {
            sg = this.f66929eT;
            if (sg != null) {
                View viewYFl2 = sg.YFl();
                View viewMo58307Sg2 = this.f66929eT.mo58307Sg();
                this.f66929eT.YFl(this, 2);
                view2 = viewMo58307Sg2;
                view = viewYFl2;
            } else {
                view = null;
            }
            C6717nc c6717ncYFl2 = this.f66933wN.YFl(getContext(), view2, view);
            HashMap map2 = new HashMap();
            map2.put("click_scence", 1);
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa3 = this.DSW;
            String str5 = this.qsH;
            if (this.f66933wN.m59546Sg()) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            C6247tN.YFl("click", wwa3, c6717ncYFl2, str5, true, (Map<String, Object>) map2, i3);
        }
        c6746Ne = this.f66933wN;
        if (c6746Ne != null) {
            c6746Ne.YFl();
        }
    }

    @Override // com.bytedance.sdk.component.NjR.AlY
    public void YoT() {
        super.YoT();
        this.f66932vc.m59601Sg();
    }

    @Override // com.bytedance.sdk.component.NjR.AlY, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.YFl) {
            this.f66932vc.YFl(getWebView());
        }
    }

    @Override // com.bytedance.sdk.component.NjR.AlY, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.YoT / 100.0f);
        } catch (Throwable unused) {
        }
        C6247tN.m57909Sg(this.DSW, this.qsH, "load_rate", jSONObject);
        this.f66932vc.YFl();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i3) {
        super.onVisibilityChanged(view, i3);
        boolean z2 = i3 == 0;
        this.f66928Sg = z2;
        this.f66932vc.YFl(z2);
    }

    public void rkt() {
        this.f66931tN.set(false);
        String strMo59269PT = this.DSW.mo59269PT();
        if (TextUtils.isEmpty(strMo59269PT)) {
            return;
        }
        String strYFl = C6662wN.YFl(strMo59269PT);
        String str = TextUtils.isEmpty(strYFl) ? strMo59269PT : strYFl;
        this.NjR = 0;
        YFl(null, str, "text/html", C16907C.UTF8_NAME, null);
        this.f66927GA = SystemClock.elapsedRealtime();
    }
}
