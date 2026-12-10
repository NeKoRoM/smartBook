package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6245lG;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wwa implements com.bytedance.sdk.openadsdk.YoT.DSW {
    protected String AlY;
    private boolean BPI;

    /* JADX INFO: renamed from: Bh */
    private int f65755Bh;
    private ILoader Cqy;

    /* JADX INFO: renamed from: EH */
    private int f65756EH;

    /* JADX INFO: renamed from: GA */
    private int f65757GA;

    /* JADX INFO: renamed from: GS */
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65758GS;

    /* JADX INFO: renamed from: Ga */
    private float f65759Ga;
    private C6461tN Hjb;

    /* JADX INFO: renamed from: Ld */
    private String f65761Ld;

    /* JADX INFO: renamed from: Ne */
    private boolean f65762Ne;
    private boolean Sco;

    /* JADX INFO: renamed from: Sg */
    C6706hQ f65764Sg;

    /* JADX INFO: renamed from: UI */
    private boolean f65765UI;
    private View UZM;
    private boolean VOe;
    private com.bytedance.sdk.component.NjR.AlY Wwa;
    C6706hQ YFl;

    /* JADX INFO: renamed from: YI */
    private float f65767YI;
    private final String YoT;

    /* JADX INFO: renamed from: ZU */
    private boolean f65768ZU;

    /* JADX INFO: renamed from: bZ */
    private View f65769bZ;
    private long dXO;

    /* JADX INFO: renamed from: dd */
    private boolean f65770dd;

    /* JADX INFO: renamed from: eT */
    @NonNull
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f65771eT;
    private long fIu;

    /* JADX INFO: renamed from: ib */
    private C6834vc.YFl f65774ib;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.sdk.component.NjR.AlY f65776lG;

    /* JADX INFO: renamed from: lL */
    private String f65777lL;

    /* JADX INFO: renamed from: mB */
    private C6835wN f65779mB;
    private final boolean pDU;
    protected InterfaceC6225wN qsH;
    private int rkt;

    /* JADX INFO: renamed from: tQ */
    private boolean f65785tQ;

    /* JADX INFO: renamed from: wN */
    C6244eT f65787wN;
    private boolean wXo;

    /* JADX INFO: renamed from: zB */
    private com.bytedance.sdk.openadsdk.common.YoT f65788zB;

    /* JADX INFO: renamed from: zG */
    private boolean f65789zG;

    /* JADX INFO: renamed from: zz */
    private boolean f65790zz;

    /* JADX INFO: renamed from: tN */
    protected boolean f65784tN = true;

    /* JADX INFO: renamed from: qO */
    private boolean f65783qO = false;
    private final AtomicBoolean aIu = new AtomicBoolean(true);

    /* JADX INFO: renamed from: vc */
    int f65786vc = 0;
    String DSW = "";
    boolean NjR = false;
    private SparseArray<AbstractViewOnClickListenerC6640tN.YFl> Cfr = new SparseArray<>();

    /* JADX INFO: renamed from: hQ */
    private boolean f65772hQ = true;

    /* JADX INFO: renamed from: pq */
    private float f65782pq = -1.0f;

    /* JADX INFO: renamed from: mn */
    private float f65780mn = -1.0f;

    /* JADX INFO: renamed from: lu */
    private boolean f65778lu = false;

    /* JADX INFO: renamed from: ko */
    private long f65775ko = -1;

    /* JADX INFO: renamed from: iY */
    private volatile int f65773iY = 0;
    private int dGX = -1;

    /* JADX INFO: renamed from: VB */
    private volatile int f65766VB = 0;

    /* JADX INFO: renamed from: Jc */
    private volatile int f65760Jc = 0;

    /* JADX INFO: renamed from: RX */
    private long f65763RX = 0;

    /* JADX INFO: renamed from: nc */
    public boolean f65781nc = false;
    private int Vmj = -1;

    /* JADX INFO: loaded from: classes.dex */
    public interface AlY {
        void YFl(WebView webView, int i3);

        void YFl(WebView webView, String str);

        void YFl(WebView webView, String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa$Sg */
    /* JADX INFO: loaded from: classes13.dex */
    private static class C6528Sg implements com.bytedance.sdk.openadsdk.YoT.YFl {
        private final View YFl;

        public C6528Sg(View view) {
            this.YFl = view;
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.YFl
        /* JADX INFO: renamed from: Sg */
        public int mo58043Sg() {
            View view = this.YFl;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? C6957GS.m60089tN(C6707lG.YFl()) : measuredWidth;
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.YFl
        public int YFl() {
            View view = this.YFl;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? C6957GS.AlY(C6707lG.YFl()) : measuredHeight;
        }
    }

    private static class YFl extends com.bytedance.sdk.openadsdk.core.p165Sg.YFl implements C6639Sg.YFl {

        /* JADX INFO: renamed from: Sg */
        private final View f65797Sg;
        private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl YFl;

        /* JADX INFO: renamed from: tN */
        private final View.OnClickListener f65798tN;

        public YFl(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl, View view, View.OnClickListener onClickListener) {
            super(yFl.f65810UI, yFl.f65809Sg, yFl.f65835wN, yFl.AlY ? 7 : 5);
            this.YFl = yFl;
            this.f65797Sg = view;
            this.f65798tN = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            YFl(map);
            YFl(yFl.f65816bZ.m58351tN());
            YFl(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
        public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
            if (!((C6639Sg) this).f66292vc.xSx()) {
                super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
                this.YFl.f65815ZU.mo58056c_();
            } else {
                this.f65798tN.onClick(view);
                this.f65797Sg.setOnTouchListener(null);
                this.f65797Sg.setOnClickListener(this.f65798tN);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
        public void YFl(View view, int i3) {
            this.f65797Sg.setOnTouchListener(null);
            this.f65797Sg.setOnClickListener(this.f65798tN);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa$tN */
    /* JADX INFO: loaded from: classes7.dex */
    private static class C6529tN implements com.bytedance.sdk.openadsdk.YoT.NjR {
        private final com.bytedance.sdk.component.NjR.AlY YFl;

        private C6529tN(com.bytedance.sdk.component.NjR.AlY alY) {
            this.YFl = alY;
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.NjR
        /* JADX INFO: renamed from: Sg */
        public void mo58042Sg() {
            com.bytedance.sdk.component.NjR.AlY alY = this.YFl;
            if (alY == null) {
                return;
            }
            alY.pDU();
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.NjR
        public void YFl() {
            com.bytedance.sdk.component.NjR.AlY alY = this.YFl;
            if (alY == null) {
                return;
            }
            alY.m56774eT();
        }
    }

    public Wwa(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.f65758GS = yFl;
        this.f65771eT = yFl.f65809Sg;
        this.YoT = yFl.f65835wN;
        this.pDU = yFl.AlY;
    }

    private static String YFl(String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, int i4, int i5) {
        String str2;
        String str3;
        float fQjy = wwa.qjy();
        if (!TextUtils.isEmpty(str)) {
            if (i3 == 1) {
                if (str.contains("?")) {
                    str3 = str + C14170v8.i.f104244c;
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + C14170v8.i.f104244c;
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i4 + "&width=" + i5 + "&aspect_ratio=" + fQjy;
        }
        return !C6711Ne.DSW(wwa) ? com.bytedance.sdk.openadsdk.utils.AlY.YFl(str) : str;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void YFl(String str, final AlY alY) {
        com.bytedance.sdk.component.NjR.AlY alY2;
        com.bytedance.sdk.component.NjR.AlY alY3 = this.f65776lG;
        if (alY3 != null && alY3.getWebView() != null) {
            C6244eT c6244eTYFl = new C6244eT(this.f65771eT, this.f65776lG.getWebView(), new InterfaceC6246nc() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.7
                @Override // com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc
                public void YFl(int i3) {
                    if (TextUtils.isEmpty(Wwa.this.f65761Ld)) {
                        return;
                    }
                    C6247tN.YFl.YFl(Wwa.this.f65755Bh, Wwa.this.f65773iY, Wwa.this.f65760Jc, Wwa.this.f65766VB - Wwa.this.f65760Jc, Wwa.this.f65771eT, "landingpage_endcard", i3);
                }
            }, this.dGX).YFl(true);
            this.f65787wN = c6244eTYFl;
            this.f65774ib = c6244eTYFl.YFl;
            c6244eTYFl.YFl(m58441lG() ? "landingpage_endcard" : str);
            this.f65787wN.m57887Sg(this.YoT);
            this.f65787wN.m57888Sg(true);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 23) {
                this.f65776lG.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.8
                    @Override // android.view.View.OnScrollChangeListener
                    public void onScrollChange(View view, int i4, int i5, int i6, int i7) {
                        C6244eT c6244eT = Wwa.this.f65787wN;
                        if (c6244eT != null) {
                            c6244eT.m57885Sg(i5);
                        }
                    }
                });
            }
            qsH qsh = this.f65758GS.UZM;
            if (qsh != null) {
                this.f65787wN.YFl(qsh.AlY());
            }
            C6461tN c6461tNYFl = Sco.YFl(this.f65771eT, this.f65776lG, this.f65758GS.f65810UI, this.YoT);
            this.Hjb = c6461tNYFl;
            if (c6461tNYFl != null) {
                if (m58441lG()) {
                    str = "landingpage_endcard";
                }
                c6461tNYFl.YFl(str);
            }
            if (m58441lG()) {
                Sco.YFl(this.f65771eT, this.f65776lG);
            }
            C6835wN c6835wN = new C6835wN(C6707lG.YFl(), this.YFl, this.f65771eT.mo59374zz(), this.Hjb, this.f65787wN, this.f65771eT.Sco() || C6711Ne.DSW(this.f65771eT)) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.9
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    Wwa.this.f65770dd = false;
                    Wwa.this.wXo = true;
                    if (Wwa.this.f65758GS.f65828mn.m58436YI()) {
                        View viewMo58585nc = Wwa.this.f65758GS.f65826lu.mo58585nc();
                        if (viewMo58585nc instanceof com.bytedance.sdk.openadsdk.core.p176wN.AlY) {
                            ((com.bytedance.sdk.openadsdk.core.p176wN.AlY) viewMo58585nc).setImageResource(C6133qO.AlY(Wwa.this.f65758GS.BPI, "tt_skip_btn"));
                        }
                    }
                    DeviceUtils.AudioInfoReceiver.YFl(Wwa.this);
                    Wwa.this.Vmj = DeviceUtils.DSW();
                    InterfaceC6225wN interfaceC6225wN = Wwa.this.qsH;
                    if (interfaceC6225wN != null) {
                        interfaceC6225wN.mo57834vc();
                    }
                    Wwa.this.f65758GS.UZM.m58511Sg(str2);
                    AlY alY4 = alY;
                    if (alY4 != null) {
                        alY4.YFl(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    InterfaceC6225wN interfaceC6225wN = Wwa.this.qsH;
                    if (interfaceC6225wN != null) {
                        interfaceC6225wN.mo57835wN();
                    }
                    AlY alY4 = alY;
                    if (alY4 != null) {
                        alY4.YFl(webView, str2, bitmap);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i4, String str2, String str3) {
                    super.onReceivedError(webView, i4, str2, str3);
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 < 23 && !Wwa.this.YFl(str3)) {
                        Wwa.this.aIu.set(false);
                        Wwa wwa = Wwa.this;
                        wwa.f65786vc = i4;
                        wwa.DSW = str2;
                        wwa.f65770dd = false;
                        Wwa.this.f65758GS.UZM.YFl(i4, str2, str3);
                        if (Wwa.this.qsH != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (i5 >= 23) {
                                    jSONObject.put("code", i4);
                                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                                }
                                Wwa.this.qsH.YFl(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                @TargetApi(23)
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 < 23) {
                        return;
                    }
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !Wwa.this.YFl(webResourceRequest.getUrl().toString())) {
                        if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                            Wwa.this.f65758GS.UZM.YFl(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                        }
                        if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                            Wwa.this.aIu.set(false);
                            Wwa.this.f65770dd = false;
                        }
                        if (Wwa.this.qsH != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (i4 >= 23 && webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                                }
                                Wwa.this.qsH.YFl(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                        if (webResourceError != null) {
                            Wwa.this.f65786vc = webResourceError.getErrorCode();
                            Wwa.this.DSW = String.valueOf(webResourceError.getDescription());
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                @TargetApi(21)
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    Wwa.this.f65758GS.UZM.YFl(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest.isForMainFrame()) {
                        Wwa.this.aIu.set(false);
                        Wwa.this.f65770dd = false;
                        Wwa.this.f65786vc = webResourceResponse.getStatusCode();
                        Wwa.this.DSW = "onReceivedHttpError";
                    }
                    if (Wwa.this.qsH != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                            Wwa.this.qsH.YFl(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                @TargetApi(21)
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (C6711Ne.DSW(Wwa.this.f65771eT)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        WebResourceResponse webResourceResponseYFl = com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(Wwa.this.f65771eT.BPI().m55726g(), C6711Ne.m59210GA(Wwa.this.f65771eT), str2);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (Wwa.this.qsH != null) {
                            C5976nc.YFl YFl2 = C5976nc.YFl(str2);
                            int i4 = webResourceResponseYFl != null ? 1 : 2;
                            if (YFl2 == C5976nc.YFl.HTML) {
                                Wwa.this.qsH.YFl(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i4);
                            } else if (YFl2 == C5976nc.YFl.JS) {
                                Wwa.this.qsH.mo57832Sg(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i4);
                            }
                        }
                        return webResourceResponseYFl;
                    }
                    try {
                        if (TextUtils.isEmpty(Wwa.this.f65761Ld)) {
                            return super.shouldInterceptRequest(webView, str2);
                        }
                        Wwa.pDU(Wwa.this);
                        WebResourceResponseModel webResourceResponseModelYFl = C6263Sg.YFl().YFl(Wwa.this.Cqy, Wwa.this.f65761Ld, str2);
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getWebResourceResponse() != null) {
                            Wwa.rkt(Wwa.this);
                            return webResourceResponseModelYFl.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getMsg() == 2) {
                            Wwa.m58414lG(Wwa.this);
                        }
                        return super.shouldInterceptRequest(webView, str2);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str2);
                    }
                }
            };
            this.f65779mB = c6835wN;
            this.f65776lG.setWebViewClient(c6835wN);
            this.f65779mB.YFl(this.f65771eT);
            this.f65779mB.YFl(this.pDU ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (this.f65771eT.Sco() && (alY2 = this.f65776lG) != null && alY2.getWebView() != null) {
                this.f65776lG.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.10

                    /* JADX INFO: renamed from: Sg */
                    private final int f65791Sg = C6707lG.m59190Sg();

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        int i4;
                        C6244eT c6244eT = Wwa.this.f65787wN;
                        if (c6244eT != null) {
                            c6244eT.YFl(motionEvent);
                        }
                        if (Wwa.this.Hjb != null) {
                            Wwa.this.Hjb.YFl(motionEvent);
                        }
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                Wwa.this.f65772hQ = true;
                                Wwa.this.Cfr = new SparseArray();
                                Wwa.this.f65767YI = motionEvent.getRawX();
                                Wwa.this.f65759Ga = motionEvent.getRawY();
                                Wwa.this.dXO = System.currentTimeMillis();
                                try {
                                    long landingPageClickBegin = Wwa.this.f65776lG.getLandingPageClickBegin();
                                    if (landingPageClickBegin > 0 && landingPageClickBegin < Wwa.this.dXO) {
                                        Wwa.this.dXO = landingPageClickBegin;
                                        Wwa.this.f65776lG.setLandingPageClickBegin(-1L);
                                    }
                                } catch (Exception unused) {
                                }
                                Wwa.this.f65782pq = -1.0f;
                                Wwa.this.f65780mn = -1.0f;
                                i4 = 0;
                            } else if (actionMasked == 1) {
                                i4 = 3;
                            } else if (actionMasked != 2) {
                                i4 = actionMasked != 3 ? -1 : 4;
                            } else {
                                float rawX = motionEvent.getRawX();
                                float rawY = motionEvent.getRawY();
                                if (Math.abs(rawX - Wwa.this.f65767YI) >= this.f65791Sg || Math.abs(rawY - Wwa.this.f65759Ga) >= this.f65791Sg) {
                                    Wwa.this.f65772hQ = false;
                                }
                                Wwa.this.f65782pq += Math.abs(motionEvent.getX() - Wwa.this.f65767YI);
                                Wwa.this.f65780mn += Math.abs(motionEvent.getY() - Wwa.this.f65759Ga);
                                int i5 = (System.currentTimeMillis() - Wwa.this.dXO <= 200 || (Wwa.this.f65782pq <= 8.0f && Wwa.this.f65780mn <= 8.0f)) ? 2 : 1;
                                if (Wwa.this.Sco) {
                                    if (rawY - Wwa.this.f65759Ga > 8.0f) {
                                        Wwa.this.f65788zB.YFl();
                                    }
                                    if (rawY - Wwa.this.f65759Ga < -8.0f) {
                                        Wwa.this.f65788zB.m58256Sg();
                                    }
                                }
                                i4 = i5;
                            }
                            Wwa.this.Cfr.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC6640tN.YFl(i4, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                            if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                                return false;
                            }
                            if ((Wwa.this.f65783qO && !com.bytedance.sdk.openadsdk.core.model.rkt.DSW(Wwa.this.f65771eT)) || !Wwa.this.f65772hQ) {
                                return false;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("down_x", Wwa.this.f65767YI);
                            jSONObject.put("down_y", Wwa.this.f65759Ga);
                            jSONObject.put("down_time", Wwa.this.dXO);
                            jSONObject.put("up_x", motionEvent.getRawX());
                            jSONObject.put("up_y", motionEvent.getRawY());
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                long landingPageClickEnd = Wwa.this.f65776lG.getLandingPageClickEnd();
                                if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                    try {
                                        Wwa.this.f65776lG.setLandingPageClickEnd(-1L);
                                    } catch (Exception unused2) {
                                    }
                                    jCurrentTimeMillis = landingPageClickEnd;
                                }
                            } catch (Exception unused3) {
                            }
                            jSONObject.put("up_time", jCurrentTimeMillis);
                            int[] iArr = new int[2];
                            if (Wwa.this.Sco) {
                                Wwa wwa = Wwa.this;
                                wwa.UZM = wwa.f65758GS.f65827mB.findViewById(C6956GA.f67438Bn);
                            } else {
                                Wwa wwa2 = Wwa.this;
                                wwa2.UZM = wwa2.f65758GS.f65827mB.findViewById(520093713);
                            }
                            if (Wwa.this.UZM != null) {
                                Wwa.this.UZM.getLocationOnScreen(iArr);
                                jSONObject.put("button_x", iArr[0]);
                                jSONObject.put("button_y", iArr[1]);
                                jSONObject.put("button_width", Wwa.this.UZM.getWidth());
                                jSONObject.put("button_height", Wwa.this.UZM.getHeight());
                            }
                            if (Wwa.this.f65769bZ != null) {
                                int[] iArr2 = new int[2];
                                Wwa.this.f65769bZ.getLocationOnScreen(iArr2);
                                jSONObject.put("ad_x", iArr2[0]);
                                jSONObject.put("ad_y", iArr2[1]);
                                jSONObject.put("width", Wwa.this.f65769bZ.getWidth());
                                jSONObject.put("height", Wwa.this.f65769bZ.getHeight());
                            }
                            jSONObject.put("toolType", motionEvent.getToolType(0));
                            jSONObject.put("deviceId", motionEvent.getDeviceId());
                            jSONObject.put("source", motionEvent.getSource());
                            jSONObject.put("ft", C6717nc.YFl(Wwa.this.Cfr, com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().YFl() ? 1 : 2));
                            jSONObject.put("user_behavior_type", Wwa.this.f65772hQ ? 1 : 2);
                            jSONObject.put("click_scence", 2);
                            if (Wwa.this.f65779mB != null) {
                                Wwa.this.f65779mB.YFl(jSONObject);
                            }
                            if (Wwa.this.f65783qO || com.bytedance.sdk.openadsdk.core.model.rkt.m59495vc(Wwa.this.f65771eT)) {
                                return false;
                            }
                            if (Wwa.this.pDU) {
                                C6247tN.YFl(Wwa.this.f65771eT, "rewarded_video", "click", jSONObject);
                            } else {
                                C6247tN.YFl(Wwa.this.f65771eT, "fullscreen_interstitial_ad", "click", jSONObject);
                            }
                            Wwa.this.f65783qO = true;
                            return false;
                        } catch (Throwable th) {
                            Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                            return false;
                        }
                    }
                });
            }
            com.bytedance.sdk.component.NjR.AlY alY4 = this.f65776lG;
            if (alY4 != null) {
                alY4.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.YFl, this.f65787wN, this.Hjb) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.11
                    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i4) {
                        super.onProgressChanged(webView, i4);
                        AlY alY5 = alY;
                        if (alY5 != null) {
                            alY5.YFl(webView, i4);
                        }
                    }
                });
            }
            YFl(this.f65776lG);
            if (i3 >= 24) {
                this.f65776lG.setLayerType(1, null);
            }
            this.f65776lG.setBackgroundColor(-1);
            this.f65776lG.setDisplayZoomControls(false);
        }
        m58452wN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.f65771eT.Sco() && str.endsWith(".mp4");
    }

    private void fIu() {
        this.f65764Sg.YFl("showPlayableEndCardOverlay", (JSONObject) null);
        this.f65758GS.f65837zG.sendEmptyMessageDelayed(600, 1000L);
        this.f65758GS.f65837zG.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.5
            @Override // java.lang.Runnable
            public void run() {
                Wwa.this.m58413ko();
            }
        }, 1000L);
        InterfaceC6975eT interfaceC6975eT = this.f65758GS.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl(0L);
        }
    }

    /* JADX INFO: renamed from: iY */
    private InterfaceC6225wN m58412iY() {
        return new C6245lG(C6711Ne.DSW(this.f65771eT) ? 3 : 2, this.pDU ? "rewarded_video" : "fullscreen_interstitial_ad", this.f65771eT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ko */
    public void m58413ko() {
        this.f65765UI = true;
        this.f65790zz = false;
        this.f65758GS.f65837zG.removeMessages(600);
        this.f65758GS.f65837zG.removeMessages(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED);
        this.f65758GS.f65837zG.removeMessages(900);
        this.f65758GS.Sco.AlY(false);
        this.f65758GS.f65831qO.set(true);
        this.f65758GS.Vmj.m58334EH();
        this.f65771eT.xSx();
        if (this.f65771eT.xSx() || !Sco.qsH(C6711Ne.YFl(this.f65771eT))) {
            return;
        }
        View viewMo58585nc = this.f65758GS.f65826lu.mo58585nc();
        View.OnClickListener onClickListener = (View.OnClickListener) viewMo58585nc.getTag(viewMo58585nc.getId());
        if (onClickListener != null) {
            YFl yFl = new YFl(this.f65758GS, viewMo58585nc, onClickListener);
            viewMo58585nc.setOnClickListener(yFl);
            viewMo58585nc.setOnTouchListener(yFl);
        }
    }

    /* JADX INFO: renamed from: lG */
    static /* synthetic */ int m58414lG(Wwa wwa) {
        int i3 = wwa.f65773iY;
        wwa.f65773iY = i3 + 1;
        return i3;
    }

    static /* synthetic */ int pDU(Wwa wwa) {
        int i3 = wwa.f65766VB;
        wwa.f65766VB = i3 + 1;
        return i3;
    }

    static /* synthetic */ int rkt(Wwa wwa) {
        int i3 = wwa.f65760Jc;
        wwa.f65760Jc = i3 + 1;
        return i3;
    }

    public void AlY(boolean z2) {
        if (this.YFl == null || this.f65758GS.f65810UI.isFinishing()) {
            return;
        }
        this.f65758GS.UZM.m58525wN(z2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z2);
            this.YFl.YFl("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public boolean AlY() {
        return this.BPI;
    }

    public boolean BPI() {
        return this.f65765UI;
    }

    public void Cfr() {
        C6244eT c6244eT = this.f65787wN;
        if (c6244eT != null) {
            c6244eT.YFl(System.currentTimeMillis());
        }
    }

    public void DSW() {
        C5500Sg c5500SgBPI = this.f65771eT.BPI();
        if (c5500SgBPI == null) {
            return;
        }
        String strM55739t = c5500SgBPI.m55739t();
        this.f65777lL = strM55739t;
        if (TextUtils.isEmpty(strM55739t)) {
            return;
        }
        this.f65777lL = YFl(this.f65777lL, this.f65771eT, this.f65757GA, this.rkt, this.f65756EH);
        this.Wwa.setWebViewClient(new C6835wN(C6707lG.YFl(), this.f65764Sg, this.f65771eT.mo59374zz(), this.f65787wN, this.f65771eT.Sco() || C6711Ne.DSW(this.f65771eT)) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                InterfaceC6225wN interfaceC6225wN = Wwa.this.qsH;
                if (interfaceC6225wN != null) {
                    interfaceC6225wN.mo57834vc();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                InterfaceC6225wN interfaceC6225wN = Wwa.this.qsH;
                if (interfaceC6225wN != null) {
                    interfaceC6225wN.mo57835wN();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i3, String str, String str2) {
                if (Wwa.this.YFl(str2)) {
                    return;
                }
                Wwa.this.f65762Ne = false;
                Wwa wwa = Wwa.this;
                wwa.f65786vc = i3;
                wwa.DSW = str;
                if (wwa.qsH != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i3);
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        }
                        Wwa.this.qsH.YFl(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i3, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !Wwa.this.YFl(webResourceRequest.getUrl().toString())) {
                    Wwa.this.f65762Ne = false;
                    if (Wwa.this.qsH != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                            }
                            Wwa.this.qsH.YFl(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        Wwa.this.f65786vc = webResourceError.getErrorCode();
                        Wwa.this.DSW = String.valueOf(webResourceError.getDescription());
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    Wwa.this.f65762Ne = false;
                    if (webResourceResponse != null) {
                        Wwa.this.f65786vc = webResourceResponse.getStatusCode();
                        Wwa.this.DSW = "onReceivedHttpError";
                    }
                }
                if (Wwa.this.qsH != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                        }
                        Wwa.this.qsH.YFl(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }
        });
        this.Wwa.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f65764Sg, this.f65787wN) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                super.onProgressChanged(webView, i3);
                if (!Wwa.this.f65758GS.DSW || Wwa.this.f65758GS.f65825lL == null) {
                    return;
                }
                Wwa.this.f65758GS.f65825lL.YFl(webView, i3, Wwa.this.f65774ib);
            }
        });
        com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.Wwa, this.f65777lL);
        this.f65762Ne = true;
    }

    /* JADX INFO: renamed from: EH */
    public void m58426EH() {
        C5500Sg c5500SgBPI;
        if (C6711Ne.m59221wN(this.f65771eT)) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f65771eT;
            if (wwa != null && (c5500SgBPI = wwa.BPI()) != null) {
                this.AlY = c5500SgBPI.m55739t();
            }
        } else {
            this.AlY = C6711Ne.m59210GA(this.f65771eT);
        }
        String strYFl = YFl(this.AlY, this.f65771eT, this.f65757GA, this.rkt, this.f65756EH);
        this.AlY = strYFl;
        if (TextUtils.isEmpty(strYFl)) {
            return;
        }
        this.f65768ZU = this.AlY.contains("use_second_endcard=1");
    }

    /* JADX INFO: renamed from: GA */
    public C6706hQ m58427GA() {
        return this.f65764Sg;
    }

    /* JADX INFO: renamed from: GS */
    public void m58428GS() {
        C6957GS.YFl((View) this.Wwa, 8);
    }

    /* JADX INFO: renamed from: Ga */
    public void m58429Ga() {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.qsH();
        }
    }

    /* JADX INFO: renamed from: Ne */
    public void m58430Ne() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        if (alY != null) {
            alY.NjR();
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = this.Wwa;
        if (alY2 != null) {
            alY2.NjR();
        }
        if (this.f65775ko == 0) {
            this.f65775ko = SystemClock.elapsedRealtime();
        }
        C6706hQ c6706hQ = this.YFl;
        if (c6706hQ != null) {
            c6706hQ.m59177nc();
            com.bytedance.sdk.component.NjR.AlY alY3 = this.f65776lG;
            if (alY3 != null) {
                if (alY3.getVisibility() == 0) {
                    this.YFl.m59173Sg(true);
                    m58433Sg(this.YFl, true);
                    YFl(this.YFl, false, true);
                    if (C6711Ne.m59217nc(this.f65771eT) && !this.f65765UI && this.f65758GS.f65809Sg.xSx()) {
                        NjR();
                    }
                } else {
                    this.YFl.m59173Sg(false);
                    m58433Sg(this.YFl, false);
                    YFl(this.YFl, true, false);
                }
            }
        }
        if (this.f65764Sg != null && C6711Ne.qsH(this.f65771eT)) {
            this.f65764Sg.m59177nc();
            com.bytedance.sdk.component.NjR.AlY alY4 = this.Wwa;
            if (alY4 != null) {
                if (alY4.getVisibility() == 0) {
                    this.f65764Sg.m59173Sg(true);
                    m58433Sg(this.f65764Sg, true);
                    YFl(this.f65764Sg, false, true);
                    if (!this.f65765UI && this.f65758GS.f65809Sg.xSx()) {
                        fIu();
                    }
                } else {
                    this.f65764Sg.m59173Sg(false);
                    m58433Sg(this.f65764Sg, false);
                    YFl(this.f65764Sg, true, false);
                }
            }
        }
        C6244eT c6244eT = this.f65787wN;
        if (c6244eT != null) {
            c6244eT.DSW();
        }
    }

    public void NjR() {
        this.YFl.YFl("showPlayableEndCardOverlay", (JSONObject) null);
        this.f65758GS.f65837zG.sendEmptyMessageDelayed(600, 1000L);
        this.f65758GS.f65837zG.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.6
            @Override // java.lang.Runnable
            public void run() {
                Wwa.this.m58413ko();
            }
        }, 1000L);
        InterfaceC6975eT interfaceC6975eT = this.f65758GS.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl(0L);
        }
    }

    public void Sco() {
        C6957GS.YFl((View) this.f65776lG, 0);
        C6957GS.YFl((View) this.Wwa, 8);
    }

    /* JADX INFO: renamed from: Sg */
    void m58431Sg() {
        com.bytedance.sdk.openadsdk.common.YoT yoT;
        this.f65769bZ = this.f65758GS.f65810UI.findViewById(R.id.content);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65758GS;
        boolean z2 = yFl.DSW;
        this.Sco = z2;
        if (!z2 || (yoT = this.f65788zB) == null) {
            com.bytedance.sdk.component.NjR.AlY alY = (com.bytedance.sdk.component.NjR.AlY) yFl.f65827mB.findViewById(C6956GA.pDU);
            this.f65776lG = alY;
            if (alY == null || !com.bytedance.sdk.openadsdk.core.model.Wwa.m59377Sg(this.f65771eT)) {
                C6957GS.YFl((View) this.f65776lG, 8);
            } else {
                this.f65776lG.m56775f_();
            }
        } else {
            this.f65776lG = yoT.AlY();
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = (com.bytedance.sdk.component.NjR.AlY) this.f65758GS.f65827mB.findViewById(C6956GA.rkt);
        this.Wwa = alY2;
        if (alY2 != null && C6711Ne.DSW(this.f65771eT) && C6711Ne.qsH(this.f65771eT)) {
            this.Wwa.m56775f_();
            this.Wwa.setDisplayZoomControls(false);
        } else {
            C6957GS.YFl((View) this.Wwa, 8);
        }
        com.bytedance.sdk.component.NjR.AlY alY3 = this.f65776lG;
        if (alY3 != null) {
            alY3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (Wwa.this.f65776lG == null || Wwa.this.f65776lG.getViewTreeObserver() == null) {
                        return;
                    }
                    Wwa.this.f65776lG.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = Wwa.this.f65776lG.getMeasuredWidth();
                    int measuredHeight = Wwa.this.f65776lG.getMeasuredHeight();
                    if (Wwa.this.f65776lG.getVisibility() == 0) {
                        Wwa.this.YFl(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        com.bytedance.sdk.component.NjR.AlY alY4 = this.Wwa;
        if (alY4 != null) {
            alY4.setLandingPage(true);
            this.Wwa.setTag(C6711Ne.DSW(this.f65771eT) ? this.YoT : "landingpage_endcard");
            this.Wwa.setWebViewClient(new com.bytedance.sdk.component.NjR.AlY.YFl());
            this.Wwa.setMaterialMeta(this.f65771eT.mo59256JT());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58432Sg(int i3) {
        C6957GS.YFl((View) this.f65776lG, i3);
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        if (alY != null) {
            C6957GS.YFl((View) alY.getWebView(), i3);
        }
        if (this.f65776lG != null && (this.f65771eT.Sco() || C6711Ne.DSW(this.f65771eT))) {
            this.f65776lG.setLandingPage(true);
            this.f65776lG.setTag(C6711Ne.DSW(this.f65771eT) ? this.YoT : "landingpage_endcard");
            this.f65776lG.setMaterialMeta(this.f65771eT.mo59256JT());
        }
        if (i3 == 0 && C6711Ne.qsH(this.f65771eT)) {
            DSW();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58433Sg(C6706hQ c6706hQ, boolean z2) {
        try {
            this.f65758GS.UZM.AlY(z2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z2 ? 1 : 0);
            c6706hQ.YFl(C14170v8.g.f104089U, jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58434Sg(boolean z2) {
        YFl(this.YFl, z2);
    }

    /* JADX INFO: renamed from: UI */
    public boolean m58435UI() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        return alY == null || alY.getWebView() == null;
    }

    public String UZM() {
        return this.AlY;
    }

    public int VOe() {
        return this.f65786vc;
    }

    public boolean Wwa() {
        return this.aIu.get();
    }

    public void YFl() {
        if (this.VOe) {
            return;
        }
        this.VOe = true;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65758GS;
        this.f65757GA = yFl.Cqy;
        this.f65756EH = yFl.f65805Jc;
        this.rkt = yFl.f65808RX;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m58431Sg();
        this.f65763RX = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void YFl(float f3) {
        C6957GS.YFl(this.f65776lG, f3);
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.DSW
    public void YFl(int i3) {
        int i4 = this.Vmj;
        if (i4 <= 0 && i3 > 0) {
            AlY(false);
        } else if (i4 > 0 && i3 == 0) {
            AlY(true);
        }
        this.Vmj = i3;
    }

    public void YFl(int i3, int i4) {
        if (this.YFl == null || this.f65758GS.f65810UI.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i3);
            jSONObject.put("height", i4);
            this.YFl.YFl("resize", jSONObject);
        } catch (Exception e3) {
            Log.e("TTAD.RFWVM", "", e3);
        }
    }

    public void YFl(DownloadListener downloadListener) {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        if (alY == null || downloadListener == null) {
            return;
        }
        alY.setDownloadListener(downloadListener);
    }

    public void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        if (alY == null) {
            return;
        }
        C6833tN.YFl(this.f65758GS.f65810UI).YFl(false).m59761Sg(false).YFl(alY.getWebView());
        alY.setUserAgentString(com.bytedance.sdk.openadsdk.utils.rkt.YFl(alY.getWebView(), BuildConfig.VERSION_CODE));
        alY.setMixedContentMode(0);
    }

    public void YFl(InterfaceC6321wN interfaceC6321wN, String str, final InterfaceC6596Sg interfaceC6596Sg) {
        if (this.f65776lG == null) {
            return;
        }
        HashMap map = new HashMap();
        if (C6711Ne.DSW(this.f65771eT)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        this.qsH = m58412iY();
        C6706hQ c6706hQ = new C6706hQ(this.f65758GS.f65810UI);
        this.YFl = c6706hQ;
        c6706hQ.YFl(this.f65758GS.f65815ZU);
        String strMo59299cC = this.f65771eT.mo59299cC();
        this.YFl.m59171Sg(this.f65776lG).YFl(this.f65771eT).m59178tN(this.f65771eT.mo59374zz()).AlY(this.f65771eT.uGS()).m59170Sg(this.f65771eT.TMt() ? 7 : 5).YFl(new C6528Sg(this.f65776lG)).m59186wN(strMo59299cC).YFl(this.f65776lG).m59172Sg(m58441lG() ? "landingpage_endcard" : str).YFl(map).YFl(this.qsH).YFl(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.16
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
            public void YFl() {
                if (Wwa.this.f65779mB != null) {
                    Wwa.this.f65779mB.m59774Sg();
                }
                InterfaceC6596Sg interfaceC6596Sg2 = interfaceC6596Sg;
                if (interfaceC6596Sg2 != null) {
                    interfaceC6596Sg2.AlY();
                }
            }
        }).YFl(new C6706hQ.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.15
            @Override // com.bytedance.sdk.openadsdk.core.C6706hQ.YFl
            public void YFl() {
                Wwa.this.m58413ko();
            }
        });
        HashMap map2 = new HashMap();
        if (C6711Ne.qsH(this.f65771eT)) {
            map2.put("click_scence", 2);
        }
        C6706hQ c6706hQ2 = new C6706hQ(this.f65758GS.f65810UI);
        this.f65764Sg = c6706hQ2;
        c6706hQ2.YFl(this.f65758GS.f65815ZU);
        C6706hQ c6706hQM59186wN = this.f65764Sg.m59171Sg(this.Wwa).YFl(this.f65771eT).m59178tN(this.f65771eT.mo59374zz()).AlY(this.f65771eT.uGS()).m59170Sg(this.f65771eT.TMt() ? 7 : 5).YFl(new C6528Sg(this.Wwa)).YFl(this.Wwa).m59186wN(strMo59299cC);
        if (m58441lG()) {
            str = "landingpage_endcard";
        }
        c6706hQM59186wN.m59172Sg(str).YFl(map2).YFl(this.qsH).YFl(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
            public void YFl() {
                if (Wwa.this.f65779mB != null) {
                    Wwa.this.f65779mB.m59774Sg();
                }
            }
        }).YFl(new C6706hQ.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.17
            @Override // com.bytedance.sdk.openadsdk.core.C6706hQ.YFl
            public void YFl() {
                Wwa.this.m58413ko();
            }
        });
        this.YFl.YFl(new C6529tN(this.f65776lG));
        this.f65764Sg.YFl(new C6529tN(this.Wwa));
        this.YFl.YFl(this.f65758GS.f65826lu.mo58585nc()).YFl(this.f65758GS.Hjb).YFl(interfaceC6321wN).YFl(this.f65758GS.UZM.m58513eT()).YFl(new InterfaceC6318Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.19
            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg
            public void YFl() {
                Wwa.this.f65789zG = true;
                Wwa.this.f65758GS.f65826lu.mo58585nc().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg
            public void YFl(boolean z2, int i3, String str2) {
                if (z2) {
                    Wwa wwa = Wwa.this;
                    wwa.f65781nc = true;
                    if (wwa.f65785tQ) {
                        Wwa.this.f65785tQ = false;
                        Wwa wwa2 = Wwa.this;
                        wwa2.YFl(wwa2.f65758GS.f65820iY, true);
                    }
                }
                if (!com.bytedance.sdk.openadsdk.core.model.Wwa.AlY(Wwa.this.f65758GS.f65809Sg) || C6711Ne.DSW(Wwa.this.f65758GS.f65809Sg)) {
                    return;
                }
                Wwa.this.YFl(z2, i3, str2);
            }
        });
        this.YFl.m59188wN(this.f65768ZU);
        this.f65764Sg.YFl(this.f65758GS.f65826lu.mo58585nc()).YFl(new InterfaceC6318Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.2
            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg
            public void YFl() {
                Wwa.this.f65789zG = true;
                Wwa.this.f65758GS.f65826lu.mo58585nc().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6318Sg
            public void YFl(boolean z2, int i3, String str2) {
            }
        });
    }

    public void YFl(com.bytedance.sdk.openadsdk.common.YoT yoT) {
        this.f65788zB = yoT;
    }

    public void YFl(C6706hQ c6706hQ, boolean z2) {
        if (this.YFl == null || this.f65758GS.f65810UI.isFinishing()) {
            return;
        }
        c6706hQ.m59173Sg(z2);
    }

    public void YFl(C6706hQ c6706hQ, boolean z2, boolean z3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z2);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z3);
            AbstractC6421vc abstractC6421vc = this.f65758GS.f65811UT;
            if (abstractC6421vc != null) {
                jSONObject.put("multi_ads_show", abstractC6421vc.VOe().m58074vc());
            }
            c6706hQ.YFl("endcard_control_event", jSONObject);
            if (!z3) {
                this.f65785tQ = false;
            } else {
                if (this.wXo) {
                    return;
                }
                this.f65785tQ = true;
            }
        } catch (Exception unused) {
        }
    }

    public void YFl(String str, final InterfaceC6596Sg interfaceC6596Sg) {
        YFl(str, new AlY() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.AlY
            public void YFl(WebView webView, int i3) {
                try {
                    if (C6711Ne.Wwa(Wwa.this.f65758GS.f65809Sg) && Wwa.this.f65758GS.f65809Sg.mo59366ww() && !Wwa.this.f65758GS.f65810UI.isFinishing()) {
                        Wwa.this.f65758GS.UZM.m58516tN(i3);
                    } else {
                        if (!Wwa.this.f65758GS.DSW || Wwa.this.f65758GS.f65825lL == null) {
                            return;
                        }
                        Wwa.this.f65758GS.f65825lL.YFl(webView, i3, Wwa.this.f65774ib);
                    }
                } catch (Exception unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.AlY
            public void YFl(WebView webView, String str2) {
                if (Wwa.this.f65758GS.f65810UI.isFinishing()) {
                    return;
                }
                Wwa.this.f65758GS.UZM.m58512Sg(Wwa.this.Wwa());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.AlY
            public void YFl(WebView webView, String str2, Bitmap bitmap) {
                if (Wwa.this.f65778lu || !C6711Ne.Wwa(Wwa.this.f65758GS.f65809Sg)) {
                    return;
                }
                Wwa.this.f65778lu = true;
                Wwa.this.f65758GS.UZM.YFl(Wwa.this.f65758GS.f65834vc, Wwa.this.f65758GS.f65809Sg, Wwa.this.f65758GS.f65809Sg.TMt());
                if (!C6711Ne.qsH(Wwa.this.f65771eT)) {
                    Wwa.this.f65758GS.f65837zG.sendEmptyMessageDelayed(600, Wwa.this.f65758GS.UZM.NjR() * 1000);
                }
                Wwa.this.f65758GS.UZM.m58515nc();
                Wwa.this.f65758GS.f65815ZU.mo58116eT();
            }
        });
        if (C6711Ne.Wwa(this.f65758GS.f65809Sg)) {
            YFl(this.Wwa);
            this.f65758GS.UZM.YFl(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.13
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j3) {
                    Wwa.this.f65758GS.f65816bZ.m58350Sg();
                    InterfaceC6596Sg interfaceC6596Sg2 = interfaceC6596Sg;
                    if (interfaceC6596Sg2 != null) {
                        interfaceC6596Sg2.AlY();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65758GS;
        yFl.UZM.m58518tN(yFl.Hjb);
        YFl(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa.14
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j3) {
                Wwa.this.f65758GS.f65816bZ.m58350Sg();
                InterfaceC6596Sg interfaceC6596Sg2 = interfaceC6596Sg;
                if (interfaceC6596Sg2 != null) {
                    interfaceC6596Sg2.AlY();
                }
            }
        });
    }

    public void YFl(boolean z2) {
        this.f65784tN = z2;
    }

    public void YFl(boolean z2, int i3, String str) {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN == null) {
            return;
        }
        if (z2) {
            interfaceC6225wN.mo57822Sg();
        } else {
            interfaceC6225wN.YFl(i3, str);
        }
    }

    public void YFl(boolean z2, boolean z3) {
        YFl(this.YFl, z2, z3);
    }

    /* JADX INFO: renamed from: YI */
    public boolean m58436YI() {
        if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT)) {
            return this.f65768ZU && !this.BPI && this.f65758GS.f65836zB.YoT();
        }
        return this.f65768ZU && !this.BPI && this.aIu.get() && this.wXo;
    }

    public C6706hQ YoT() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: ZU */
    public void m58437ZU() {
        C6244eT c6244eT = this.f65787wN;
        if (c6244eT != null) {
            c6244eT.m57892wN();
        }
    }

    public void aIu() {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.NjR();
        }
        C6244eT c6244eT = this.f65787wN;
        if (c6244eT != null) {
            c6244eT.qsH();
        }
    }

    /* JADX INFO: renamed from: bZ */
    public String m58438bZ() {
        return this.DSW;
    }

    public void dXO() {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.DSW();
        }
    }

    /* JADX INFO: renamed from: eT */
    public com.bytedance.sdk.component.NjR.AlY m58439eT() {
        return this.Wwa;
    }

    /* JADX INFO: renamed from: hQ */
    public boolean m58440hQ() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: lG */
    public boolean m58441lG() {
        String str = this.AlY;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: lu */
    public boolean m58442lu() {
        return this.wXo && this.aIu.get();
    }

    /* JADX INFO: renamed from: mB */
    public boolean m58443mB() {
        return this.f65790zz;
    }

    /* JADX INFO: renamed from: mn */
    public void m58444mn() {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.mo57830nc();
        }
    }

    /* JADX INFO: renamed from: nc */
    public com.bytedance.sdk.component.NjR.AlY m58445nc() {
        return this.f65776lG;
    }

    public C6244eT pDU() {
        return this.f65787wN;
    }

    /* JADX INFO: renamed from: pq */
    public void m58446pq() {
        InterfaceC6225wN interfaceC6225wN = this.qsH;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.mo57824tN();
            this.qsH.AlY();
        }
    }

    /* JADX INFO: renamed from: qO */
    public boolean m58447qO() {
        return this.wXo;
    }

    public void qsH() {
        if (this.f65776lG == null) {
            return;
        }
        this.aIu.set(this.f65762Ne);
        if (this.Wwa.getVisibility() == 0 && this.f65762Ne) {
            fIu();
            return;
        }
        this.f65758GS.Sco.m58499tN(false);
        this.f65758GS.UZM.DSW(qsH.f65879tN);
        YFl(this.YFl, true, false);
        m58433Sg(this.YFl, false);
        YFl(this.YFl, false);
        this.f65776lG.YoT();
        if (this.f65762Ne) {
            this.Wwa.setVisibility(0);
            YFl(this.f65764Sg, this.f65758GS.f65820iY, true);
            m58433Sg(this.f65764Sg, true);
            YFl(this.f65764Sg, true);
            this.f65758GS.f65837zG.removeMessages(600);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65758GS;
            if (!yFl.f65803GS.m58538tN(yFl.Vmj)) {
                this.f65758GS.Vmj.m58339bZ();
            }
        } else {
            if (this.f65758GS.UZM.YFl()) {
                this.f65758GS.UZM.YFl(5);
            }
            this.f65758GS.f65803GS.AlY();
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65758GS;
            yFl2.f65800Bn.YFl(yFl2.qsH);
        }
        this.f65790zz = true;
    }

    public void rkt() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        if (alY != null) {
            C6846zB.YFl(alY.getWebView());
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = this.Wwa;
        if (alY2 != null) {
            C6846zB.YFl(alY2.getWebView());
        }
        long j3 = this.fIu;
        if (j3 > 0) {
            if (this.f65775ko > 0) {
                this.fIu = j3 + (SystemClock.elapsedRealtime() - this.f65775ko);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT) ? 7 : 0);
            } catch (Throwable unused) {
            }
            C6247tN.YFl(this.f65758GS.f65809Sg, this.YoT, "second_endcard_duration", jSONObject, this.fIu);
        }
        this.f65776lG = null;
        if (this.qsH != null && !com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(this.f65771eT) && !com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f65771eT) && !com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT)) {
            this.qsH.YFl(true);
            this.qsH.YoT();
        }
        C6706hQ c6706hQ = this.YFl;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        C6706hQ c6706hQ2 = this.f65764Sg;
        if (c6706hQ2 != null) {
            c6706hQ2.m59176eT();
        }
        C6244eT c6244eT = this.f65787wN;
        if (c6244eT != null) {
            c6244eT.m57889tN(this.f65771eT.Sco() || C6711Ne.DSW(this.f65771eT));
        }
        DeviceUtils.AudioInfoReceiver.m60073Sg(this);
    }

    /* JADX INFO: renamed from: tN */
    public void m58448tN(boolean z2) {
        m58433Sg(this.YFl, z2);
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58449tN() {
        return this.f65789zG;
    }

    /* JADX INFO: renamed from: vc */
    public void m58450vc() {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(this.f65758GS.BPI, this.f65771eT))) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f65771eT;
            if (wwa != null && !wwa.mo59263MZ() && this.Cqy == null && m58441lG()) {
                this.f65761Ld = this.f65771eT.DjU();
                this.Cqy = C6263Sg.YFl().m57970Sg();
                int iYFl = C6263Sg.YFl().YFl(this.Cqy, this.f65761Ld);
                this.f65755Bh = iYFl;
                this.dGX = iYFl > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.f65761Ld)) {
                    C6244eT c6244eT = this.f65787wN;
                    if (c6244eT != null) {
                        c6244eT.YFl(this.dGX);
                    }
                    C6247tN.YFl.YFl(this.f65763RX, this.f65771eT, "landingpage_endcard", this.Cqy, this.f65761Ld);
                }
            }
            if ((!TextUtils.isEmpty(this.AlY) && this.AlY.contains("play.google.com/store")) || com.bytedance.sdk.openadsdk.core.model.rkt.m59497wN(this.f65771eT) || com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f65771eT)) {
                this.NjR = true;
                return;
            }
            if (this.f65784tN) {
                if (this.f65776lG == null || TextUtils.isEmpty(this.AlY) || !com.bytedance.sdk.openadsdk.core.model.Wwa.m59377Sg(this.f65771eT)) {
                    if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT)) {
                        this.f65758GS.f65836zB.m58368tN();
                        return;
                    }
                    return;
                }
                if (this.f65770dd) {
                    return;
                }
                String str = this.AlY + "&is_pre_render=1";
                Objects.toString(this.f65776lG.getWebView());
                C6244eT c6244eT2 = this.f65787wN;
                if (c6244eT2 != null) {
                    c6244eT2.AlY();
                }
                if (C6711Ne.DSW(this.f65771eT)) {
                    com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().m58893Sg(this.f65771eT);
                }
                com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.f65776lG, str);
                this.f65758GS.UZM.YFl(str);
                this.f65770dd = true;
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58451vc(boolean z2) {
        this.f65790zz = z2;
    }

    /* JADX INFO: renamed from: wN */
    public void m58452wN() {
        if (C6711Ne.m59221wN(this.f65771eT)) {
            return;
        }
        m58450vc();
    }

    /* JADX INFO: renamed from: wN */
    public void m58453wN(boolean z2) {
        this.BPI = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT) ? 7 : 0);
        } catch (Throwable unused) {
        }
        C6247tN.m57909Sg(this.f65771eT, this.YoT, "use_second_endcard", jSONObject);
        this.f65775ko = SystemClock.elapsedRealtime();
        try {
            if (!com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.f65771eT)) {
                this.YFl.YFl("click_endcard_close", (JSONObject) null);
            } else if (z2) {
                this.f65758GS.f65836zB.qsH();
                C6247tN.m57909Sg(this.f65771eT, this.YoT, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65758GS;
        yFl.f65800Bn.YFl(yFl.qsH);
    }

    public void wXo() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65776lG;
        if (alY != null) {
            alY.m56774eT();
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = this.Wwa;
        if (alY2 != null) {
            alY2.m56774eT();
        }
        if (this.f65775ko > 0) {
            this.fIu += SystemClock.elapsedRealtime() - this.f65775ko;
            this.f65775ko = 0L;
        }
        C6706hQ c6706hQ = this.YFl;
        if (c6706hQ != null) {
            c6706hQ.m59173Sg(false);
            m58433Sg(this.YFl, false);
            YFl(this.YFl, true, false);
        }
        if (this.f65764Sg == null || !C6711Ne.qsH(this.f65771eT)) {
            return;
        }
        this.f65764Sg.m59173Sg(false);
        m58433Sg(this.f65764Sg, false);
        YFl(this.f65764Sg, true, false);
    }

    /* JADX INFO: renamed from: zB */
    public boolean m58454zB() {
        C6706hQ c6706hQ = this.YFl;
        if (c6706hQ == null) {
            return false;
        }
        return c6706hQ.qsH();
    }

    /* JADX INFO: renamed from: zG */
    public boolean m58455zG() {
        return this.f65781nc;
    }
}
