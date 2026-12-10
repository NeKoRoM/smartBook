package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.widget.C6838eT;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NjR implements Handler.Callback, com.bytedance.sdk.openadsdk.YoT.DSW {

    /* JADX INFO: renamed from: nc */
    private static final com.bytedance.sdk.openadsdk.qO.DSW.YFl f65739nc = new com.bytedance.sdk.openadsdk.qO.DSW.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.1
        @Override // com.bytedance.sdk.openadsdk.qO.DSW.YFl
        public void YFl(String str, String str2, Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl(str, str2, th);
        }
    };

    /* JADX INFO: renamed from: EH */
    private final YFl f65740EH;

    /* JADX INFO: renamed from: GA */
    @NonNull
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f65741GA;

    /* JADX INFO: renamed from: Ne */
    private com.bytedance.sdk.openadsdk.p185qO.qsH f65743Ne;
    private boolean NjR;
    private boolean UZM;
    private boolean VOe;

    /* JADX INFO: renamed from: YI */
    private boolean f65745YI;
    private final Activity YoT;

    /* JADX INFO: renamed from: bZ */
    private volatile boolean f65746bZ;

    /* JADX INFO: renamed from: eT */
    private volatile boolean f65747eT;

    /* JADX INFO: renamed from: lG */
    private Wwa f65748lG;
    private final String pDU;

    /* JADX INFO: renamed from: qO */
    private C6838eT f65749qO;
    private boolean qsH;
    private HomeWatcherReceiver wXo;
    protected final AtomicBoolean YFl = new AtomicBoolean(false);
    private final Handler rkt = new Handler(this);

    /* JADX INFO: renamed from: Sg */
    boolean f65744Sg = false;

    /* JADX INFO: renamed from: tN */
    boolean f65750tN = false;
    long AlY = 0;

    /* JADX INFO: renamed from: wN */
    int f65752wN = 0;

    /* JADX INFO: renamed from: vc */
    int f65751vc = 0;
    int DSW = 0;
    private int Wwa = 1;
    private boolean aIu = true;

    /* JADX INFO: renamed from: Ga */
    private final com.bytedance.sdk.openadsdk.YoT.AlY f65742Ga = new com.bytedance.sdk.openadsdk.YoT.AlY() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.8
        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        /* JADX INFO: renamed from: Sg */
        public void mo58041Sg() {
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        public void YFl() {
            if (!NjR.this.f65740EH.f65810UI.isFinishing() && NjR.this.f65740EH.f65809Sg.mo59366ww() && C6711Ne.rkt(NjR.this.f65740EH.f65809Sg)) {
                NjR.this.rkt.removeMessages(800);
                NjR.this.rkt.sendMessage(NjR.YFl(1, 0));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        public void YFl(int i3) {
        }
    };

    public NjR(YFl yFl) {
        this.qsH = true;
        this.f65740EH = yFl;
        this.YoT = yFl.f65810UI;
        this.pDU = yFl.f65835wN;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl.f65809Sg;
        this.f65741GA = wwa;
        this.qsH = C6711Ne.DSW(wwa);
    }

    /* JADX INFO: renamed from: Ne */
    private boolean m58375Ne() {
        if (this.f65749qO == null) {
            return false;
        }
        if (this.f65741GA.mo59366ww() && C6711Ne.Wwa(this.f65741GA)) {
            this.f65749qO.m59779Sg(this.f65741GA, this.Wwa);
            return true;
        }
        this.f65749qO.m59780tN();
        return false;
    }

    private String VOe() {
        String strMo59644YI = C6707lG.AlY().mo59644YI();
        if (TextUtils.isEmpty(strMo59644YI) || this.f65741GA.mo59314in() == null) {
            return strMo59644YI;
        }
        String strM59502Sg = this.f65741GA.mo59314in().m59502Sg();
        double dAlY = this.f65741GA.mo59314in().AlY();
        int iM59508wN = this.f65741GA.mo59314in().m59508wN();
        String strYFl = (this.f65741GA.dGX() == null || TextUtils.isEmpty(this.f65741GA.dGX().YFl())) ? "" : this.f65741GA.dGX().YFl();
        String strMo59374zz = this.f65741GA.mo59374zz();
        String strM59505tN = this.f65741GA.mo59314in().m59505tN();
        String strYFl2 = this.f65741GA.mo59314in().YFl();
        String strM59502Sg2 = this.f65741GA.mo59314in().m59502Sg();
        String strHjb = this.f65741GA.Hjb();
        StringBuilder sb = new StringBuilder();
        sb.append("appname=");
        sb.append(URLEncoder.encode(strM59502Sg));
        sb.append("&stars=");
        sb.append(dAlY);
        sb.append("&comments=");
        sb.append(iM59508wN);
        sb.append("&icon=");
        sb.append(URLEncoder.encode(strYFl));
        sb.append("&downloading=true&id=");
        sb.append(URLEncoder.encode(strMo59374zz));
        sb.append("&packageName=");
        sb.append(URLEncoder.encode(strM59505tN));
        sb.append("&downloadUrl=");
        sb.append(URLEncoder.encode(strYFl2));
        sb.append("&name=");
        sb.append(URLEncoder.encode(strM59502Sg2));
        sb.append("&orientation=");
        sb.append(this.Wwa == 1 ? C14170v8.h.f104131D : C14170v8.h.f104129C);
        sb.append("&apptitle=");
        sb.append(URLEncoder.encode(strHjb));
        return strMo59644YI + "?" + ((Object) sb);
    }

    public static Message YFl(int i3, int i4) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 800;
        messageObtain.arg1 = i3;
        if (i3 == 3) {
            messageObtain.arg2 = i4;
        }
        return messageObtain;
    }

    private void YFl(Context context) {
        if (this.qsH) {
            try {
                this.wXo.YFl(null);
                context.getApplicationContext().unregisterReceiver(this.wXo);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static com.bytedance.sdk.openadsdk.p185qO.AlY aIu() {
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

    private void wXo() {
        if (this.qsH) {
            this.f65749qO = (C6838eT) this.f65740EH.f65827mB.findViewById(C6956GA.f67447Ja);
        }
    }

    public int AlY(int i3) {
        return this.DSW - (this.f65751vc - i3);
    }

    public void AlY() {
        if (this.qsH) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.wXo = homeWatcherReceiver;
                homeWatcherReceiver.YFl(new HomeWatcherReceiver.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.YFl
                    /* JADX INFO: renamed from: Sg */
                    public void mo57473Sg() {
                        NjR.this.f65750tN = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.YFl
                    public void YFl() {
                        NjR.this.f65750tN = true;
                    }
                });
                this.YoT.getApplicationContext().registerReceiver(this.wXo, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public void AlY(boolean z2) {
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh;
        if (this.qsH && (qsh = this.f65743Ne) != null) {
            qsh.m59967tN(z2);
        }
    }

    public void DSW() {
        if (this.qsH && !this.f65749qO.isShown()) {
            C6838eT c6838eT = this.f65749qO;
            if (c6838eT != null) {
                c6838eT.m59779Sg(this.f65741GA, this.Wwa);
                this.f65749qO.setProgress(this.f65740EH.f65828mn.m58445nc() != null ? this.f65740EH.f65828mn.m58445nc().getProgress() : 0);
            }
            com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
            if (qsh != null) {
                qsh.Cfr();
            }
        }
    }

    /* JADX INFO: renamed from: EH */
    public boolean m58381EH() {
        return this.f65746bZ;
    }

    /* JADX INFO: renamed from: GA */
    public void m58382GA() {
        if (this.qsH) {
            this.rkt.removeMessages(900);
            this.rkt.removeMessages(600);
        }
    }

    public int NjR() {
        return this.f65751vc;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58383Sg() {
        if (this.qsH && !this.YFl.getAndSet(true)) {
            this.f65748lG.Sco();
            if (C6711Ne.qsH(this.f65741GA)) {
                this.f65748lG.DSW();
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58384Sg(int i3) {
        if (this.qsH) {
            if (i3 == 5) {
                this.NjR = true;
                if (C6711Ne.VOe(this.f65741GA)) {
                    this.rkt.removeMessages(900);
                    this.f65740EH.f65837zG.sendEmptyMessage(600);
                }
            }
            this.rkt.sendMessage(YFl(i3, 0));
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58385Sg(String str) {
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
        if (qsh != null) {
            if (!this.qsH) {
                return;
            }
            qsh.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f65741GA));
            this.f65743Ne.NjR(str);
        }
        if (m58381EH()) {
            this.f65740EH.f65828mn.AlY(true);
            this.f65740EH.f65830pq.YFl(true);
            this.f65740EH.f65820iY = true;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58386Sg(boolean z2) {
        if (this.qsH) {
            if (z2) {
                try {
                    if (!TextUtils.isEmpty(this.f65748lG.UZM()) && this.f65748lG.VOe() != 0) {
                        C6897tN.YFl().YFl(this.f65748lG.UZM(), this.f65748lG.VOe(), this.f65748lG.m58438bZ());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z2) {
                try {
                    if (TextUtils.isEmpty(this.f65748lG.UZM())) {
                        return;
                    }
                    C6897tN.YFl().m59902Sg(this.f65748lG.UZM());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public com.bytedance.sdk.openadsdk.p185qO.qsH Wwa() {
        return this.f65743Ne;
    }

    public void YFl() {
        if (this.qsH && !this.VOe) {
            this.VOe = true;
            YFl yFl = this.f65740EH;
            this.f65748lG = yFl.f65828mn;
            this.Wwa = yFl.Cqy;
            wXo();
            if (C6711Ne.DSW(this.f65741GA)) {
                DeviceUtils.AudioInfoReceiver.YFl(this);
            }
            if (m58375Ne() && C6711Ne.Wwa(this.f65741GA) && C6711Ne.rkt(this.f65741GA)) {
                Handler handler = this.rkt;
                handler.sendMessageDelayed(handler.obtainMessage(800, 2, C6711Ne.YFl(2)), C6711Ne.aIu(this.f65741GA) * 1000);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.DSW
    public void YFl(int i3) {
        if (this.qsH) {
            if (!C6711Ne.m59218qO(this.f65740EH.f65809Sg) || this.f65740EH.f65829nc.get()) {
                if (C6711Ne.Wwa(this.f65740EH.f65809Sg) || C6711Ne.m59218qO(this.f65740EH.f65809Sg)) {
                    if (this.f65740EH.f65830pq.m58044Sg()) {
                        YFl yFl = this.f65740EH;
                        boolean z2 = yFl.f65820iY;
                        yFl.f65830pq.YFl();
                        if (i3 == 0) {
                            this.f65740EH.Sco.m58497Sg(true);
                            this.f65740EH.VOe.m58478Sg(true);
                            return;
                        } else {
                            this.f65740EH.Sco.m58497Sg(false);
                            this.f65740EH.VOe.m58478Sg(false);
                            return;
                        }
                    }
                    this.f65740EH.f65830pq.YFl(-1);
                    YFl yFl2 = this.f65740EH;
                    boolean z3 = yFl2.f65820iY;
                    yFl2.f65830pq.YFl();
                    YFl yFl3 = this.f65740EH;
                    if (yFl3.f65799Bh) {
                        if (i3 == 0) {
                            yFl3.f65820iY = true;
                            yFl3.Sco.m58497Sg(true);
                            this.f65740EH.VOe.m58478Sg(true);
                        } else {
                            yFl3.f65820iY = false;
                            yFl3.Sco.m58497Sg(false);
                            this.f65740EH.VOe.m58478Sg(false);
                        }
                    }
                }
            }
        }
    }

    public void YFl(int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, boolean z2) {
        if (this.qsH && wwa != null) {
            this.f65751vc = wwa.VJb();
            this.DSW = C6707lG.AlY().YFl(String.valueOf(i3), z2);
        }
    }

    public void YFl(int i3, String str, String str2) {
        if (this.qsH) {
            try {
                com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
                if (qsh != null) {
                    qsh.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f65741GA));
                    this.f65743Ne.YFl(i3, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void YFl(long j3) {
        if (this.qsH) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = m58389nc();
            this.rkt.sendMessageDelayed(messageObtain, j3);
        }
    }

    public void YFl(DownloadListener downloadListener) {
        com.bytedance.sdk.component.NjR.AlY alYM58439eT;
        if (this.qsH && (alYM58439eT = this.f65748lG.m58439eT()) != null) {
            String strVOe = VOe();
            if (TextUtils.isEmpty(strVOe)) {
                return;
            }
            alYM58439eT.setWebViewClient(new C6835wN(this.YoT, this.f65748lG.m58427GA(), this.f65741GA.mo59374zz(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.6
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (NjR.this.aIu) {
                        C6247tN.YFl(System.currentTimeMillis(), NjR.this.f65741GA, NjR.this.pDU, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i3, String str, String str2) {
                    super.onReceivedError(webView, i3, str, str2);
                    NjR.this.aIu = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    NjR.this.aIu = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    NjR.this.aIu = false;
                }
            });
            alYM58439eT.m56772a_(strVOe);
            alYM58439eT.setDisplayZoomControls(false);
            alYM58439eT.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f65748lG.m58427GA(), this.f65748lG.pDU()));
            alYM58439eT.setDownloadListener(downloadListener);
        }
    }

    public void YFl(final InterfaceC6321wN interfaceC6321wN, boolean z2) {
        InterfaceC6891Sg interfaceC6891Sg;
        C5968lG c5968lGYFl;
        if (this.qsH && C6711Ne.DSW(this.f65741GA) && this.f65740EH.f65823ko) {
            if (com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58916lG()) {
                com.bytedance.sdk.openadsdk.p185qO.DSW.YFl(f65739nc);
            }
            com.bytedance.sdk.openadsdk.p185qO.YFl yFl = new com.bytedance.sdk.openadsdk.p185qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.2
                @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58400Sg() {
                    NjR.this.f65740EH.f65828mn.YoT().m59182tN(true);
                    InterfaceC6321wN interfaceC6321wN2 = interfaceC6321wN;
                    if (interfaceC6321wN2 != null) {
                        interfaceC6321wN2.YFl();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
                public com.bytedance.sdk.openadsdk.p185qO.AlY YFl() {
                    return NjR.aIu();
                }

                @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
                public void YFl(int i3, String str) {
                    super.YFl(i3, str);
                    if (NjR.this.f65749qO == null || !NjR.this.f65749qO.isShown()) {
                        return;
                    }
                    NjR.this.rkt.sendMessage(NjR.YFl(3, C6711Ne.YFl(i3)));
                }

                @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
                public void YFl(JSONObject jSONObject) {
                    C6247tN.m57909Sg(NjR.this.f65741GA, NjR.this.pDU, "playable_track", jSONObject);
                }
            };
            InterfaceC6920tN interfaceC6920tN = new InterfaceC6920tN() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.3
                @Override // com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN
                public void YFl(String str, JSONObject jSONObject) {
                    NjR.this.f65740EH.f65828mn.YoT().YFl(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.f65741GA.mo59374zz());
                jSONObject.put("log_extra", this.f65741GA.uGS());
                com.bytedance.sdk.openadsdk.p185qO.qsH qshM59975wN = com.bytedance.sdk.openadsdk.p185qO.qsH.YFl(C6707lG.YFl(), this.f65740EH.f65828mn.m58445nc().getWebView(), interfaceC6920tN, yFl).DSW(this.f65740EH.f65828mn.UZM()).m59974wN(com.bytedance.sdk.openadsdk.common.YFl.YFl(C6707lG.YFl())).YFl(com.bytedance.sdk.openadsdk.common.YFl.YFl()).m59966tN(jSONObject).YFl("sdkEdition", com.bytedance.sdk.openadsdk.common.YFl.m58252tN()).m59945Sg(com.bytedance.sdk.openadsdk.common.YFl.m58254wN()).AlY(com.bytedance.sdk.openadsdk.common.YFl.AlY()).AlY(false).YFl(z2).YFl(C6711Ne.aIu(this.f65741GA)).m59944Sg(C6711Ne.aIu(this.f65741GA)).m59975wN(C6711Ne.Wwa(this.f65741GA));
                this.f65743Ne = qshM59975wN;
                if (qshM59975wN == null) {
                    interfaceC6891Sg = new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.4
                        @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                        public InterfaceC6895tN getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("PlayablePlugin_init").m59842Sg(jSONObject2.toString());
                        }
                    };
                    C6897tN.YFl("PlayablePlugin_init", false, interfaceC6891Sg);
                }
            } catch (Exception unused) {
                if (this.f65743Ne == null) {
                    interfaceC6891Sg = new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.4
                        @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                        public InterfaceC6895tN getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("PlayablePlugin_init").m59842Sg(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.f65743Ne == null) {
                    C6897tN.YFl("PlayablePlugin_init", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.4
                        @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                        public InterfaceC6895tN getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("PlayablePlugin_init").m59842Sg(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (this.f65743Ne != null && !TextUtils.isEmpty(C6711Ne.m59215eT(this.f65741GA))) {
                this.f65743Ne.m59965tN(C6711Ne.m59215eT(this.f65741GA));
            }
            com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
            if (qsh != null) {
                Set<String> setM59954eT = qsh.m59954eT();
                final WeakReference weakReference = new WeakReference(this.f65743Ne);
                for (String str : setM59954eT) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (c5968lGYFl = this.f65740EH.f65828mn.YoT().YFl()) != null) {
                        c5968lGYFl.YFl(str, new AbstractC5974wN<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.NjR.5
                            @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
                            public JSONObject YFl(@NonNull JSONObject jSONObject2, @NonNull C5973vc c5973vc) {
                                try {
                                    com.bytedance.sdk.openadsdk.p185qO.qsH qsh2 = (com.bytedance.sdk.openadsdk.p185qO.qsH) weakReference.get();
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
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void YFl(AbstractC6642wN abstractC6642wN) {
        C6838eT c6838eT;
        if (!this.qsH || (c6838eT = this.f65749qO) == null || c6838eT.getDownloadButton() == null) {
            return;
        }
        if (C6711Ne.Wwa(this.f65741GA) || C6711Ne.VOe(this.f65741GA)) {
            this.f65749qO.getDownloadButton().setOnClickListener(abstractC6642wN);
            this.f65749qO.getDownloadButton().setOnTouchListener(abstractC6642wN);
        }
    }

    public void YFl(String str) {
        if (this.qsH && this.f65750tN) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.AlY);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFPM", "sendPlayableEvent error", e3);
            }
            C6247tN.m57909Sg(this.f65741GA, this.pDU, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.f65750tN = false;
            }
        }
    }

    public void YFl(JSONObject jSONObject) {
        if (this.qsH && jSONObject != null) {
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.AlY);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFPM", "endShow json error", e3);
            }
        }
    }

    public void YFl(boolean z2) {
        if (this.qsH && z2) {
            this.f65748lG.m58445nc().setDomStorageEnabled(true);
        }
    }

    public void YFl(boolean z2, String str, int i3) {
        if (this.qsH) {
            try {
                com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
                if (qsh != null) {
                    qsh.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f65741GA));
                    this.f65743Ne.YFl(z2, str, i3);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void YoT() {
        if (this.qsH) {
            com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
            if (qsh != null) {
                qsh.m59967tN(false);
            }
            this.rkt.removeMessages(900);
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m58387eT() {
        if (this.qsH && this.f65743Ne != null && C6957GS.AlY(this.f65740EH.f65828mn.m58445nc())) {
            this.f65743Ne.m59967tN(true);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C6838eT c6838eT;
        Wwa wwa;
        int i3 = message.what;
        if (i3 == 900) {
            if (!this.f65747eT || !C6711Ne.Wwa(this.f65740EH.f65809Sg)) {
                return true;
            }
            int i4 = message.arg1;
            if (i4 > 0) {
                this.f65740EH.Sco.AlY(true);
                int iM58510Sg = this.f65740EH.UZM.m58510Sg(i4);
                if (iM58510Sg == i4) {
                    this.f65740EH.Sco.YFl(String.valueOf(i4), null);
                } else if (iM58510Sg > 0) {
                    this.f65740EH.Sco.YFl(String.valueOf(i4), String.format(C6133qO.YFl(this.f65740EH.f65810UI.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(iM58510Sg)));
                } else if (!C6711Ne.qsH(this.f65741GA) || m58381EH()) {
                    this.f65740EH.f65831qO.set(true);
                    this.f65740EH.Vmj.m58334EH();
                } else {
                    this.f65740EH.Sco.YFl(String.valueOf(i4), C6133qO.YFl(this.f65740EH.f65810UI.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.f65740EH.Sco.m58502wN(true);
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = i4 - 1;
                this.rkt.sendMessageDelayed(messageObtain, 1000L);
                m58398wN(i4);
            } else {
                if (!C6711Ne.qsH(this.f65741GA) || (C6711Ne.VOe(this.f65741GA) && this.f65740EH.UZM.DSW())) {
                    this.f65740EH.Sco.AlY(false);
                    this.f65740EH.f65831qO.set(true);
                    this.f65740EH.Vmj.m58334EH();
                } else {
                    this.f65740EH.Sco.m58498tN();
                    this.f65740EH.Sco.m58502wN(true);
                }
                if (!this.NjR) {
                    this.UZM = true;
                }
            }
            this.f65740EH.f65815ZU.pDU();
        } else {
            if (i3 != 800 || ((c6838eT = this.f65749qO) != null && (!c6838eT.isShown() || this.f65749qO.AlY()))) {
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            long displayDuration = 0;
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i5 = message.arg2;
                if (i5 != 0) {
                    jSONObject.put("remove_loading_page_reason", i5);
                }
                String strYoT = C6711Ne.YoT(this.f65741GA);
                YFl yFl = this.f65740EH;
                if (yFl != null && (wwa = yFl.f65828mn) != null) {
                    String strUZM = wwa.UZM();
                    if (!TextUtils.isEmpty(strUZM)) {
                        strYoT = strUZM;
                    }
                }
                jSONObject.put("playable_url", strYoT);
                C6838eT c6838eT2 = this.f65749qO;
                displayDuration = c6838eT2 != null ? c6838eT2.getDisplayDuration() : 0L;
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, displayDuration);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFPM", "handleMessage json error", e3);
            }
            long j3 = displayDuration;
            YFl yFl2 = this.f65740EH;
            C6247tN.YFl(yFl2.f65809Sg, yFl2.f65835wN, "remove_loading_page", jSONObject, j3);
            this.rkt.removeMessages(800);
            if (!this.YoT.isFinishing()) {
                this.f65740EH.UZM.m58523wN();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: lG */
    public boolean m58388lG() {
        C6838eT c6838eT = this.f65749qO;
        return c6838eT != null && c6838eT.isShown();
    }

    /* JADX INFO: renamed from: nc */
    public int m58389nc() {
        return this.f65752wN;
    }

    public com.bytedance.sdk.openadsdk.YoT.AlY pDU() {
        return this.f65742Ga;
    }

    public boolean qsH() {
        return this.f65747eT;
    }

    public boolean rkt() {
        return this.UZM;
    }

    /* JADX INFO: renamed from: tN */
    public void m58390tN() {
        if (this.qsH && !this.f65745YI) {
            this.f65745YI = true;
            m58393tN(false);
            YFl(this.YoT.getApplicationContext());
            com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
            if (qsh != null) {
                qsh.Sco();
            }
            this.rkt.removeCallbacksAndMessages(null);
            DeviceUtils.AudioInfoReceiver.m60073Sg(this);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58391tN(int i3) {
        C6838eT c6838eT;
        if (this.qsH && (c6838eT = this.f65749qO) != null) {
            c6838eT.setProgress(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58392tN(String str) {
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
        if (qsh == null || !this.qsH) {
            return;
        }
        qsh.m59973vc(com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(this.f65741GA));
        this.f65743Ne.qsH(str);
    }

    /* JADX INFO: renamed from: tN */
    public void m58393tN(boolean z2) {
        if (this.qsH) {
            this.f65747eT = z2;
            if (z2) {
                return;
            }
            this.rkt.removeMessages(900);
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58394vc() {
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh;
        InterfaceC6975eT interfaceC6975eT;
        if (this.qsH) {
            if (!C6711Ne.qsH(this.f65741GA) && this.f65749qO.isShown() && (interfaceC6975eT = this.f65740EH.f65800Bn) != null) {
                interfaceC6975eT.YFl(NjR() * 1000);
            }
            if (C6711Ne.m59218qO(this.f65741GA) && this.f65749qO.isShown()) {
                YFl yFl = this.f65740EH;
                yFl.f65803GS.m58536Sg(yFl.Vmj);
            }
            C6838eT c6838eT = this.f65749qO;
            if (c6838eT != null) {
                c6838eT.m59780tN();
            }
            if (this.YFl.getAndSet(true)) {
                return;
            }
            if (this.f65740EH.f65828mn.m58442lu() && (qsh = this.f65743Ne) != null) {
                qsh.YFl(1);
            }
            if (C6711Ne.DSW(this.f65741GA) && C6711Ne.VOe(this.f65741GA)) {
                Wwa wwa = this.f65740EH.f65828mn;
                if (wwa == null || wwa.m58442lu()) {
                    YFl yFl2 = this.f65740EH;
                    yFl2.f65803GS.YFl(yFl2.Vmj);
                    return;
                }
                int i3 = !this.f65740EH.f65828mn.Wwa() ? 2 : 3;
                com.bytedance.sdk.openadsdk.p185qO.qsH qsh2 = this.f65743Ne;
                if (qsh2 != null) {
                    qsh2.YFl(i3);
                }
                if (C6711Ne.Wwa(this.f65740EH.f65809Sg)) {
                    YFl yFl3 = this.f65740EH;
                    int i4 = yFl3.f65834vc;
                    com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = yFl3.f65809Sg;
                    YFl(i4, wwa2, wwa2.TMt());
                    m58397wN();
                    this.f65740EH.f65815ZU.mo58116eT();
                }
                this.f65740EH.f65803GS.YFl(false);
                this.f65740EH.f65828mn.m58428GS();
                this.f65746bZ = true;
                this.f65740EH.Sco.m58499tN(false);
                this.f65740EH.f65830pq.YFl(true);
                this.f65740EH.f65820iY = true;
                if (C6711Ne.m59218qO(this.f65741GA)) {
                    this.rkt.removeMessages(900);
                    this.f65740EH.Sco.AlY(false);
                    HandlerC6128bZ handlerC6128bZ = this.f65740EH.f65837zG;
                    if (handlerC6128bZ != null) {
                        handlerC6128bZ.removeMessages(1);
                        this.f65740EH.f65837zG.sendEmptyMessageDelayed(600, 1000L);
                    }
                }
                com.bytedance.sdk.openadsdk.p185qO.qsH qsh3 = this.f65743Ne;
                if (qsh3 != null) {
                    qsh3.m59967tN(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58395vc(int i3) {
        this.f65752wN = i3;
    }

    /* JADX INFO: renamed from: vc */
    public void m58396vc(boolean z2) {
        if (this.qsH && z2 && !this.f65740EH.UZM.DSW()) {
            com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65743Ne;
            if (qsh != null) {
                qsh.YFl(1);
            }
            boolean zWwa = C6711Ne.Wwa(this.f65741GA);
            if ((zWwa || C6711Ne.VOe(this.f65741GA)) && this.f65741GA.mo59366ww() && !C6711Ne.rkt(this.f65741GA)) {
                Handler handler = this.rkt;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (zWwa) {
                this.f65740EH.UZM.qsH();
                this.f65740EH.f65828mn.m58434Sg(true);
                this.f65740EH.f65828mn.m58448tN(true);
                C6247tN.YFl(System.currentTimeMillis(), this.f65740EH.f65809Sg, this.pDU, "py_loading_success");
            }
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58397wN() {
        if (this.qsH && this.AlY <= 0) {
            this.AlY = System.currentTimeMillis();
            Handler handler = this.rkt;
            handler.sendMessage(handler.obtainMessage(900, NjR(), 0));
            m58393tN(true);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58398wN(int i3) {
        this.f65752wN = i3 - 1;
    }

    /* JADX INFO: renamed from: wN */
    public void m58399wN(boolean z2) {
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh;
        if (this.qsH && (qsh = this.f65743Ne) != null) {
            qsh.YFl(z2);
        }
    }
}
