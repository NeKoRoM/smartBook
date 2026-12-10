package com.bytedance.sdk.openadsdk.core.qsH;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p125wN.C6105wN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.core.C6594EH;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6982pq;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class VOe extends com.bytedance.sdk.component.adexpress.p125wN.YFl {
    private Context DSW;

    /* JADX INFO: renamed from: EH */
    private C6706hQ f66841EH;

    /* JADX INFO: renamed from: GA */
    private C6244eT f66842GA;
    private com.bytedance.sdk.openadsdk.core.model.Wwa NjR;
    private volatile int Wwa;
    private String YoT;
    private final com.bytedance.sdk.component.qsH.qsH aIu;

    /* JADX INFO: renamed from: eT */
    private InterfaceC6225wN f66843eT;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.sdk.openadsdk.core.model.Wwa.YFl f66844lG;

    /* JADX INFO: renamed from: nc */
    private JSONObject f66845nc;
    private final Map<String, InterfaceC6291vc> pDU;

    /* JADX INFO: renamed from: qO */
    private C6765nc f66846qO;
    private String qsH;
    private com.bytedance.sdk.component.adexpress.p116Sg.DSW rkt;

    /* JADX INFO: renamed from: vc */
    com.bytedance.sdk.openadsdk.utils.YFl f66847vc;
    private final Runnable wXo;

    public VOe(Context context, C5982GA c5982ga, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, InterfaceC6225wN interfaceC6225wN, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        super(context, c5982ga, themeStatusBroadcastReceiver);
        this.pDU = Collections.synchronizedMap(new HashMap());
        this.Wwa = 0;
        this.aIu = new com.bytedance.sdk.component.qsH.qsH("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.qsH.VOe.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.p125wN.YFl) VOe.this).f64554wN.get()) {
                    return;
                }
                if ((VOe.this.NjR instanceof C6719qO) && ((C6719qO) VOe.this.NjR).m59469Wm()) {
                    VOe.this.m57401Sg(true);
                }
                VOe vOe = VOe.this;
                vOe.f66845nc = vOe.m57402eT().m56950tN();
                VOe vOe2 = VOe.this;
                vOe2.YFl(vOe2.f66845nc);
                if (VOe.this.Wwa == 0) {
                    VOe.this.m59550lG();
                }
                com.bytedance.sdk.openadsdk.core.pDU.m59523tN().post(VOe.this.wXo);
            }
        };
        this.wXo = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.VOe.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.p125wN.YFl) VOe.this).f64554wN.get() || VOe.this.rkt == null) {
                    return;
                }
                VOe.this.YoT();
                VOe vOe = VOe.this;
                VOe.super.YFl(vOe.rkt);
            }
        };
        if (this.f64552tN == null) {
            return;
        }
        this.DSW = context;
        this.qsH = c5982ga.AlY();
        this.NjR = wwa;
        this.f66843eT = interfaceC6225wN;
        themeStatusBroadcastReceiver.YFl(this);
        m59550lG();
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59549Sg(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwa() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f64552tN;
        if (alY == null || alY.getWebView() == null || this.Wwa == 2) {
            return;
        }
        this.YoT = YFl(this.NjR);
        this.f64552tN.setDisplayZoomControls(false);
        YFl(C6982pq.YFl(this.YoT));
        m59557GA();
        C6706hQ c6706hQ = new C6706hQ(this.DSW);
        this.f66841EH = c6706hQ;
        c6706hQ.AlY(true);
        pDU();
        this.Wwa = 2;
    }

    public static String YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return C5991Sg.AlY((wwa == null || !wwa.mo59330mB()) ? null : "v3");
    }

    private void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        if (alY == null) {
            return;
        }
        try {
            C6833tN.YFl(this.DSW).YFl(false).YFl(alY.getWebView());
            alY.setVerticalScrollBarEnabled(false);
            alY.setHorizontalScrollBarEnabled(false);
            alY.YFl(com.bytedance.sdk.openadsdk.aIu.YFl.YFl("clear_web_cache", true));
            alY.m56776nc();
            alY.setUserAgentString(com.bytedance.sdk.openadsdk.utils.rkt.YFl(alY.getWebView(), BuildConfig.VERSION_CODE));
            alY.setMixedContentMode(0);
            alY.setJavaScriptEnabled(true);
            alY.setJavaScriptCanOpenWindowsAutomatically(true);
            alY.setDomStorageEnabled(true);
            alY.setDatabaseEnabled(true);
            alY.setAppCacheEnabled(true);
            alY.setAllowFileAccess(false);
            alY.setSupportZoom(true);
            alY.setBuiltInZoomControls(true);
            alY.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            alY.setUseWideViewPort(true);
            alY.setCacheMode(-1);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.WebViewRender", e3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public void m59550lG() {
        if (this.f64552tN.getWebView() != null && C6979mn.m60185wN()) {
            Wwa();
        } else {
            this.Wwa = 1;
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.VOe.3
                @Override // java.lang.Runnable
                public void run() {
                    VOe.this.Wwa();
                }
            });
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59553tN(boolean z2) {
        if (this.f66841EH == null || this.f64552tN == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z2);
            this.f66841EH.YFl("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    public void AlY() {
        if (this.f64554wN.get()) {
            return;
        }
        super.AlY();
        C6706hQ c6706hQ = this.f66841EH;
        if (c6706hQ != null) {
            c6706hQ.m59174Sg();
            this.f66841EH.m59176eT();
            this.f66841EH = null;
        }
        C6244eT c6244eT = this.f66842GA;
        if (c6244eT != null) {
            c6244eT.m57889tN(false);
        }
        com.bytedance.sdk.openadsdk.core.pDU.m59523tN().removeCallbacks(this.wXo);
        this.pDU.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    public void DSW() {
        C6706hQ c6706hQ = this.f66841EH;
        if (c6706hQ == null) {
            return;
        }
        c6706hQ.YFl("expressWebviewRecycle", (JSONObject) null);
    }

    /* JADX INFO: renamed from: EH */
    public C6765nc m59556EH() {
        return this.f66846qO;
    }

    /* JADX INFO: renamed from: GA */
    public void m59557GA() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.NjR;
        if (wwa == null || wwa.mo59327lu() == null) {
            return;
        }
        this.f66844lG = this.NjR.mo59327lu();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    protected void NjR() {
        super.NjR();
        com.bytedance.sdk.openadsdk.utils.YFl yFlM58670wN = C6594EH.YFl().m58670wN();
        this.f66847vc = yFlM58670wN;
        yFlM58670wN.YFl(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    public com.bytedance.sdk.component.NjR.AlY YFl() {
        return this.f64552tN;
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    public void YFl(int i3) {
        if (i3 == this.AlY) {
            return;
        }
        this.AlY = i3;
        m59553tN(i3 == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl, com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.DSW dsw) {
        this.rkt = dsw;
        C6979mn.m60174Sg(this.aIu);
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl, com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5984eT
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        super.YFl(pdu);
        if (this.f64549Sg) {
            com.bytedance.sdk.component.utils.DSW.m57468Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.VOe.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.p125wN.YFl) VOe.this).f64552tN.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void YoT() {
        C6706hQ c6706hQ;
        com.bytedance.sdk.component.NjR.AlY alY = this.f64552tN;
        if (alY == null || alY.getWebView() == null || (c6706hQ = this.f66841EH) == null) {
            return;
        }
        c6706hQ.m59171Sg(this.f64552tN).YFl(this.NjR).m59178tN(this.NjR.mo59374zz()).AlY(this.NjR.uGS()).m59170Sg(Sco.YFl(this.qsH)).m59186wN(this.NjR.mo59299cC()).YFl(this).YFl(this.f66845nc).YFl(this.f64552tN).YFl(this.f66843eT);
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    /* JADX INFO: renamed from: nc */
    protected void mo57403nc() {
        super.mo57403nc();
        com.bytedance.sdk.openadsdk.utils.YFl yFl = this.f66847vc;
        if (yFl != null) {
            yFl.m60140Sg(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.YFl
    public void onThemeChanged(int i3) {
        if (this.f66841EH == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i3);
        } catch (JSONException unused) {
        }
        this.f66841EH.YFl("themeChange", jSONObject);
    }

    public void pDU() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f64552tN;
        if (alY == null || alY.getWebView() == null) {
            return;
        }
        this.f64552tN.setBackgroundColor(0);
        this.f64552tN.setBackgroundResource(R.color.transparent);
        YFl(this.f64552tN);
        if (YFl() != null) {
            this.f66842GA = new C6244eT(this.NjR, YFl().getWebView()).YFl(false);
        }
        this.f66842GA.YFl(this.f66843eT);
        C6765nc c6765nc = new C6765nc(this.DSW, this.f66841EH, this.NjR, this.f66842GA, m57402eT());
        this.f66846qO = c6765nc;
        this.f64552tN.setWebViewClient(c6765nc);
        this.f64552tN.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f66841EH, this.f66842GA));
        C6105wN.YFl().YFl(this.f64552tN, this.f66841EH);
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    public void qsH() {
        super.qsH();
        if (this.f66841EH == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.f66841EH.YFl("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public C6706hQ rkt() {
        return this.f66841EH;
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl, com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: tN */
    public int mo56938tN() {
        return this.NjR.UZM();
    }

    @Override // com.bytedance.sdk.component.adexpress.p125wN.YFl
    /* JADX INFO: renamed from: vc */
    public void mo57404vc() {
        if (YFl() == null) {
            return;
        }
        try {
            YFl().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }
}
