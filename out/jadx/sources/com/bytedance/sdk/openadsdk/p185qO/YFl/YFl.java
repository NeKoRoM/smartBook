package com.bytedance.sdk.openadsdk.p185qO.YFl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.NjR.AlY;
import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6245lG;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.C6838eT;
import com.bytedance.sdk.openadsdk.core.widget.C6840nc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.p185qO.C6922wN;
import com.bytedance.sdk.openadsdk.p185qO.DSW;
import com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN;
import com.bytedance.sdk.openadsdk.p185qO.qsH;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.rkt;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class YFl {
    private final FrameLayout AlY;
    private C6706hQ DSW;

    /* JADX INFO: renamed from: GA */
    private volatile boolean f67273GA;
    private final String NjR;

    /* JADX INFO: renamed from: Sg */
    private final Wwa f67274Sg;
    private final Context YFl;

    /* JADX INFO: renamed from: eT */
    @Nullable
    private InterfaceC6321wN f67275eT;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.sdk.openadsdk.core.p165Sg.YFl f67276lG;

    /* JADX INFO: renamed from: nc */
    private qsH f67277nc;
    private volatile boolean pDU;
    private final String qsH;
    private C6840nc rkt;

    /* JADX INFO: renamed from: tN */
    private final int f67278tN;

    /* JADX INFO: renamed from: vc */
    private AlY f67279vc;

    /* JADX INFO: renamed from: wN */
    @Nullable
    private C6838eT f67280wN;
    private boolean YoT = true;

    /* JADX INFO: renamed from: EH */
    private AtomicBoolean f67272EH = new AtomicBoolean(false);

    public YFl(Context context, Wwa wwa, int i3, boolean z2, FrameLayout frameLayout) {
        this.YFl = context;
        this.f67274Sg = wwa;
        this.f67278tN = i3;
        this.qsH = Sco.m60123tN(wwa.mo59342pq().getDurationSlotType());
        this.NjR = C6711Ne.m59210GA(wwa);
        this.AlY = frameLayout;
        YFl(frameLayout);
        DSW();
        m59911Sg(z2);
        qsH();
    }

    private void DSW() {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.DSW = new C6706hQ(this.YFl);
        this.DSW.m59171Sg(this.f67279vc).YFl(this.f67274Sg).m59178tN(this.f67274Sg.mo59374zz()).AlY(this.f67274Sg.uGS()).m59170Sg(Sco.YFl(this.qsH)).m59186wN(this.f67274Sg.mo59299cC()).YFl(this.f67279vc).m59172Sg(this.qsH).YFl(map).YFl(new C6245lG(3, this.qsH, this.f67274Sg));
    }

    /* JADX INFO: renamed from: Sg */
    private void m59911Sg(boolean z2) {
        C5968lG c5968lGYFl;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.f67274Sg.mo59374zz());
            jSONObject.put("log_extra", this.f67274Sg.uGS());
        } catch (Throwable unused) {
        }
        if (NjR.m58904Sg().m58916lG()) {
            DSW.YFl(new DSW.YFl() { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.1
                @Override // com.bytedance.sdk.openadsdk.qO.DSW.YFl
                public void YFl(String str, String str2, Throwable th) {
                    YoT.YFl(str, str2, th);
                }
            });
        }
        qsH qshYFl = qsH.YFl(C6707lG.YFl(), this.f67279vc.getWebView(), new InterfaceC6920tN() { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.2
            @Override // com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN
            public void YFl(String str, JSONObject jSONObject2) {
                if (YFl.this.DSW != null) {
                    YFl.this.DSW.YFl(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.p185qO.YFl() { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.3
            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58400Sg() {
                YFl.this.DSW.m59182tN(true);
                if (YFl.this.f67275eT != null) {
                    YFl.this.f67275eT.YFl();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public com.bytedance.sdk.openadsdk.p185qO.AlY YFl() {
                String strM58253vc = com.bytedance.sdk.openadsdk.common.YFl.m58253vc();
                strM58253vc.hashCode();
                switch (strM58253vc) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public void YFl(int i3, String str) {
                YFl.this.YoT = false;
                if (i3 == 2 || i3 == 3 || i3 == 4) {
                    YFl.this.YFl(2, i3);
                } else if (i3 == 5) {
                    YFl.this.YFl(3, i3);
                } else {
                    YFl.this.YFl(1, 0);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public void YFl(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e3) {
                    YoT.YFl("PlayableManager", e3.getMessage());
                }
                C6247tN.m57909Sg(YFl.this.f67274Sg, YFl.this.qsH, "playable_track", jSONObject2);
            }
        });
        this.f67277nc = qshYFl;
        qshYFl.DSW(this.NjR).m59974wN(com.bytedance.sdk.openadsdk.common.YFl.YFl(C6707lG.YFl())).m59945Sg(com.bytedance.sdk.openadsdk.common.YFl.m58254wN()).YFl(com.bytedance.sdk.openadsdk.common.YFl.YFl()).AlY(com.bytedance.sdk.openadsdk.common.YFl.AlY()).m59966tN(jSONObject).m59965tN(C6711Ne.m59215eT(this.f67274Sg)).AlY(true).YFl(z2).m59967tN(false).YFl(C6711Ne.aIu(this.f67274Sg)).m59944Sg(C6711Ne.aIu(this.f67274Sg)).YFl("sdkEdition", com.bytedance.sdk.openadsdk.common.YFl.m58252tN()).m59975wN(C6711Ne.m59220vc(this.f67274Sg)).m59970vc(this.qsH);
        this.f67277nc.YFl(C6922wN.m59985Sg(this.YFl));
        qsH qsh = this.f67277nc;
        if (qsh != null) {
            Set<String> setM59954eT = qsh.m59954eT();
            final WeakReference weakReference = new WeakReference(this.f67277nc);
            for (String str : setM59954eT) {
                if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (c5968lGYFl = this.DSW.YFl()) != null) {
                    c5968lGYFl.YFl(str, new AbstractC5974wN<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.4
                        @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
                        public JSONObject YFl(@NonNull JSONObject jSONObject2, @NonNull C5973vc c5973vc) {
                            try {
                                qsH qsh2 = (qsH) weakReference.get();
                                if (qsh2 == null) {
                                    return null;
                                }
                                return qsh2.AlY(YFl(), jSONObject2);
                            } catch (Throwable unused2) {
                                return null;
                            }
                        }
                    });
                }
            }
        }
    }

    private void YFl(FrameLayout frameLayout) {
        AlY alY = new AlY(this.YFl);
        this.f67279vc = alY;
        alY.m56775f_();
        this.f67279vc.setLayerType(2, null);
        this.f67279vc.setVisibility(4);
        this.f67279vc.setBackgroundColor(-16777216);
        this.f67279vc.setEnabled(true);
        this.f67279vc.setTag(this.qsH);
        this.f67279vc.setMaterialMeta(this.f67274Sg.mo59256JT());
        this.f67279vc.setLandingPage(true);
        frameLayout.addView(this.f67279vc, new FrameLayout.LayoutParams(-1, -1));
        C6840nc c6840nc = new C6840nc(this.YFl);
        this.rkt = c6840nc;
        c6840nc.YFl(this.f67274Sg, this.qsH, this.f67276lG);
        frameLayout.addView(this.rkt, new FrameLayout.LayoutParams(-1, -1));
        if (this.f67274Sg.mo59366ww()) {
            C6838eT c6838eT = new C6838eT(this.YFl);
            this.f67280wN = c6838eT;
            c6838eT.m59786Sg();
            frameLayout.addView(this.f67280wN, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static void YFl(Wwa wwa, JSONObject jSONObject) {
        if (jSONObject == null || wwa == null || !C6711Ne.m59213Sg(wwa) || !wwa.jqV()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_new_playable", 1);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    private void qsH() {
        this.f67279vc.setWebViewClient(new C6835wN(C6707lG.YFl(), this.DSW, this.f67274Sg.mo59374zz(), null, true) { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (YFl.this.f67277nc != null) {
                    YFl.this.f67277nc.NjR(str);
                }
                if (YFl.this.YoT) {
                    YFl.this.YFl(0, 0);
                    C6247tN.YFl(System.currentTimeMillis(), YFl.this.f67274Sg, YFl.this.qsH, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i3, String str, String str2) {
                super.onReceivedError(webView, i3, str, str2);
                YFl.this.YoT = false;
                if (YFl.this.f67277nc != null) {
                    YFl.this.f67277nc.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl.this.f67274Sg));
                    YFl.this.f67277nc.YFl(i3, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            @RequiresApi
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (Build.VERSION.SDK_INT >= 23 && webResourceRequest.isForMainFrame()) {
                    YFl.this.YoT = false;
                    if (YFl.this.f67277nc == null || webResourceError == null) {
                        return;
                    }
                    YFl.this.f67277nc.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl.this.f67274Sg));
                    YFl.this.f67277nc.YFl(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    YFl.this.YoT = false;
                    if (YFl.this.f67277nc != null) {
                        YFl.this.f67277nc.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl.this.f67274Sg));
                        YFl.this.f67277nc.YFl(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (YFl.this.f67274Sg.BPI() != null && !TextUtils.isEmpty(YFl.this.f67274Sg.BPI().m55726g())) {
                        if (YFl.this.f67277nc != null) {
                            YFl.this.f67277nc.m59962nc(str);
                        }
                        String strM59210GA = C6711Ne.m59210GA(YFl.this.f67274Sg);
                        WebResourceResponse webResourceResponseYFl = com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(YFl.this.f67274Sg.BPI().m55726g(), strM59210GA, str);
                        if (webResourceResponseYFl == null) {
                            Log.d("PreloadWebViewModel", "GeckoLog: hit no ".concat(String.valueOf(str)));
                            return super.shouldInterceptRequest(webView, str);
                        }
                        Log.d("PreloadWebViewModel", "GeckoLog: hit++ ".concat(String.valueOf(str)));
                        if (YFl.this.f67277nc != null) {
                            YFl.this.f67277nc.m59955eT(str);
                        }
                        return webResourceResponseYFl;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        });
        this.f67279vc.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.DSW) { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                super.onProgressChanged(webView, i3);
                if (YFl.this.f67280wN == null || YFl.this.f67280wN.getVisibility() != 0) {
                    return;
                }
                YFl.this.f67280wN.setProgress(i3);
            }
        });
        C6833tN.YFl(this.YFl).YFl(false).m59761Sg(false).YFl(this.f67279vc.getWebView());
        AlY alY = this.f67279vc;
        alY.setUserAgentString(rkt.YFl(alY.getWebView(), BuildConfig.VERSION_CODE));
        this.f67279vc.setMixedContentMode(0);
    }

    public void AlY() {
        qsH qsh = this.f67277nc;
        if (qsh != null) {
            qsh.Sco();
        }
        AlY alY = this.f67279vc;
        if (alY != null) {
            alY.YoT();
        }
        C6706hQ c6706hQ = this.DSW;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        this.f67279vc = null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59917Sg() {
        qsH qsh;
        if (!this.f67272EH.get() || (qsh = this.f67277nc) == null) {
            return;
        }
        qsh.m59967tN(true);
    }

    public void YFl() {
        boolean z2;
        C6838eT c6838eT;
        if (this.f67272EH.getAndSet(true)) {
            return;
        }
        this.AlY.setVisibility(0);
        if (this.pDU || (c6838eT = this.f67280wN) == null) {
            this.f67277nc.m59967tN(true);
            z2 = false;
        } else {
            c6838eT.m59779Sg(this.f67274Sg, this.f67278tN);
            qsH qsh = this.f67277nc;
            if (qsh != null) {
                qsh.Cfr();
            }
            z2 = true;
        }
        if (this.f67277nc != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.f67277nc.m59959mB());
                jSONObject2.put("has_loading", z2);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            C6247tN.m57909Sg(this.f67274Sg, this.qsH, "playable_track", jSONObject);
        }
        qsH qsh2 = this.f67277nc;
        if (qsh2 != null) {
            qsh2.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f67274Sg));
        }
        this.f67279vc.setVisibility(0);
    }

    public void YFl(final int i3, final int i4) {
        if (this.pDU) {
            return;
        }
        this.pDU = true;
        if (i3 == 2) {
            this.f67273GA = true;
            this.f67277nc.YFl(3);
        } else if (i3 == 1) {
            this.f67273GA = true;
            this.f67277nc.YFl(2);
        } else if (i3 == 3) {
            this.f67273GA = true;
            this.f67277nc.YFl(4);
        } else if (i3 == 0) {
            this.f67277nc.YFl(1);
        }
        if (this.f67272EH.get()) {
            this.f67277nc.m59967tN(true);
        }
        C6838eT c6838eT = this.f67280wN;
        if (c6838eT != null) {
            c6838eT.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.YFl.YFl.7
                @Override // java.lang.Runnable
                public void run() {
                    if (YFl.this.f67273GA) {
                        YFl.this.rkt.setVisibility(0);
                        YFl.this.YFl(true);
                    }
                    YFl.this.f67280wN.m59780tN();
                    if (YFl.this.f67272EH.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i3);
                            jSONObject2.put("remove_loading_page_reason", i4);
                            jSONObject2.put("playable_url", YFl.this.NjR);
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, YFl.this.f67280wN.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        C6247tN.m57909Sg(YFl.this.f67274Sg, YFl.this.qsH, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        this.f67276lG = yFl;
        C6838eT c6838eT = this.f67280wN;
        if (c6838eT != null && c6838eT.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.p176wN.qsH downloadButton = this.f67280wN.getDownloadButton();
            downloadButton.setOnClickListener(yFl);
            downloadButton.setOnTouchListener(yFl);
        }
        C6840nc c6840nc = this.rkt;
        if (c6840nc != null) {
            c6840nc.setClickListener(yFl);
        }
    }

    public void YFl(boolean z2) {
        qsH qsh = this.f67277nc;
        if (qsh != null) {
            qsh.YFl(z2);
        }
    }

    public void YFl(boolean z2, InterfaceC6321wN interfaceC6321wN) {
        this.f67275eT = interfaceC6321wN;
        this.f67277nc.m59946Sg(z2);
        com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().m58893Sg(this.f67274Sg);
        this.f67279vc.m56772a_(this.NjR);
        qsH qsh = this.f67277nc;
        if (qsh != null) {
            qsh.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f67274Sg));
            this.f67277nc.qsH(this.NjR);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m59918tN() {
        qsH qsh;
        if (!this.f67272EH.get() || (qsh = this.f67277nc) == null) {
            return;
        }
        qsh.m59967tN(false);
    }

    /* JADX INFO: renamed from: vc */
    public boolean m59919vc() {
        C6706hQ c6706hQ = this.DSW;
        if (c6706hQ != null) {
            return c6706hQ.m59189wN();
        }
        return false;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m59920wN() {
        return this.f67273GA;
    }
}
