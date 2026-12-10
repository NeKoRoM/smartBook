package com.bytedance.sdk.openadsdk.AlY;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.NjR.C5937tN;
import com.bytedance.sdk.component.utils.C6129eT;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.eT */
/* JADX INFO: loaded from: classes2.dex */
public class C6244eT {

    /* JADX INFO: renamed from: Sg */
    private static final int[] f65006Sg = {10, 30, 50, 75, 100};
    private long AlY;
    private volatile long BPI;

    /* JADX INFO: renamed from: Bh */
    private long f65007Bh;
    private WeakReference<WebView> Cfr;
    private final AtomicBoolean DSW;

    /* JADX INFO: renamed from: EH */
    private C6834vc f65008EH;

    /* JADX INFO: renamed from: GA */
    private String f65009GA;

    /* JADX INFO: renamed from: GS */
    private final AtomicInteger f65010GS;

    /* JADX INFO: renamed from: Ga */
    private final boolean f65011Ga;

    /* JADX INFO: renamed from: Ld */
    private String f65012Ld;

    /* JADX INFO: renamed from: Ne */
    private long f65013Ne;
    private final AtomicBoolean NjR;
    private volatile long Sco;

    /* JADX INFO: renamed from: UI */
    private volatile int f65014UI;
    private long UZM;
    private long VOe;
    private qsH Wwa;
    public C6834vc.YFl YFl;

    /* JADX INFO: renamed from: YI */
    private boolean f65015YI;
    private String YoT;

    /* JADX INFO: renamed from: ZU */
    private int f65016ZU;
    private String aIu;

    /* JADX INFO: renamed from: bZ */
    private long f65017bZ;
    private final AtomicBoolean dGX;
    private final AtomicInteger dXO;

    /* JADX INFO: renamed from: eT */
    private boolean f65018eT;
    private final AtomicBoolean fIu;

    /* JADX INFO: renamed from: hQ */
    private boolean f65019hQ;

    /* JADX INFO: renamed from: iY */
    private String f65020iY;

    /* JADX INFO: renamed from: ko */
    private volatile long f65021ko;

    /* JADX INFO: renamed from: lG */
    private com.bytedance.sdk.openadsdk.p185qO.qsH f65022lG;

    /* JADX INFO: renamed from: lu */
    private final AtomicInteger f65023lu;

    /* JADX INFO: renamed from: mB */
    private final AtomicBoolean f65024mB;

    /* JADX INFO: renamed from: mn */
    private boolean f65025mn;

    /* JADX INFO: renamed from: nc */
    private int f65026nc;
    private final Context pDU;

    /* JADX INFO: renamed from: pq */
    private InterfaceC6225wN f65027pq;

    /* JADX INFO: renamed from: qO */
    private final Wwa f65028qO;
    private final AtomicBoolean qsH;
    private boolean rkt;

    /* JADX INFO: renamed from: tN */
    private int f65029tN;

    /* JADX INFO: renamed from: vc */
    private final AtomicBoolean f65030vc;

    /* JADX INFO: renamed from: wN */
    private int f65031wN;
    private long wXo;

    /* JADX INFO: renamed from: zB */
    private InterfaceC6246nc f65032zB;

    /* JADX INFO: renamed from: zG */
    private volatile long f65033zG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.eT$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    private class YFl {
        private YFl() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i3 = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i3 = 100;
                } else if (iIntValue >= 0) {
                    i3 = iIntValue;
                }
            } catch (Throwable unused) {
            }
            C6244eT.this.dXO.set(i3);
        }
    }

    public C6244eT(Wwa wwa, WebView webView) {
        this.f65029tN = 0;
        this.AlY = -1L;
        this.f65031wN = 1;
        this.f65030vc = new AtomicBoolean(false);
        this.DSW = new AtomicBoolean(false);
        this.qsH = new AtomicBoolean(false);
        this.NjR = new AtomicBoolean(false);
        this.f65026nc = -1;
        this.aIu = "landingpage";
        this.wXo = 0L;
        this.f65013Ne = 0L;
        this.VOe = 0L;
        this.f65017bZ = 0L;
        this.UZM = 0L;
        this.f65015YI = false;
        this.f65011Ga = false;
        this.dXO = new AtomicInteger(0);
        this.f65019hQ = false;
        this.f65025mn = false;
        this.Sco = 0L;
        this.f65010GS = new AtomicInteger(0);
        this.f65023lu = new AtomicInteger(0);
        this.f65024mB = new AtomicBoolean(false);
        this.f65014UI = 0;
        this.f65016ZU = -1;
        this.fIu = new AtomicBoolean(false);
        this.dGX = new AtomicBoolean(false);
        Context contextYFl = C6707lG.YFl();
        this.pDU = contextYFl;
        this.f65028qO = wwa;
        if (webView == null) {
            return;
        }
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.Cfr = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (wwa != null && wwa.fIu()) {
            C6834vc c6834vc = new C6834vc(webView2, wwa, contextYFl);
            this.f65008EH = c6834vc;
            this.YFl = c6834vc.m59771tN();
        }
        if (wwa != null && wwa.mo59311iY() && com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59651dU()) {
            this.Wwa = new qsH(wwa, webView);
        }
        if (webView instanceof C5937tN) {
            this.f65007Bh = ((C5937tN) webView2).YFl;
        } else {
            this.f65007Bh = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new YFl(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("LandingPageLog", "addJavascriptInterface exception", e3);
        }
        if (wwa != null && wwa.mo59254JB() != null) {
            this.AlY = wwa.mo59254JB().optLong("page_id", -1L);
        }
        this.f65012Ld = String.valueOf(SystemClock.elapsedRealtime());
    }

    public C6244eT(Wwa wwa, WebView webView, InterfaceC6246nc interfaceC6246nc, int i3) {
        this(wwa, webView);
        this.f65032zB = interfaceC6246nc;
        this.f65016ZU = i3;
    }

    private boolean NjR() {
        Wwa wwa;
        return this.f65025mn && (wwa = this.f65028qO) != null && wwa.mo59263MZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.DSW.f66952Sg)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.DSW.f66952Sg);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, YFl().mo59374zz());
            jSONObject.putOpt("ad_id", YFl().mo59374zz());
            jSONObject.put("log_extra", YFl().uGS());
            Sco.YFl(sb, "\"/** adInfo **/\"", jSONObject.toString());
            Sco.YFl(sb, "\"/** first_page **/\"", String.valueOf(i3));
            Sco.YFl(sb, "\"/** ix_to_externalurl **/\"", this.AlY != -1 ? "1" : "0");
            Sco.YFl(sb, "\"/** preload_status **/\"", this.f65016ZU == 2 ? "2" : "0");
            Sco.YFl(sb, "\"/** scene_state **/\"", str);
            Sco.YFl(sb, "\"/** web_init_time **/\"", String.valueOf(this.f65007Bh));
            Sco.YFl(sb, "\"/** channel_name **/\"", "\"" + YFl().DjU() + "\"");
            Sco.YFl(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            Sco.YFl(sb, "\"/** web_url **/\"", "\"" + YFl().Cqy() + "\"");
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            final String strM57883tN = m57883tN(string);
            WeakReference<WebView> weakReference = this.Cfr;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strM57883tN) || webView == null) {
                return;
            }
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.eT.3
                @Override // java.lang.Runnable
                public void run() {
                    C6129eT.YFl(webView, strM57883tN);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
        }
    }

    private void YFl(String str, String str2, long j3) {
        if (this.qsH.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int iIndexOf = str.indexOf(38, 200);
                    int i3 = 300;
                    if (iIndexOf == -1 || iIndexOf > 300) {
                        iIndexOf = str.indexOf(63);
                    }
                    if (iIndexOf != -1 && iIndexOf <= 300) {
                        i3 = iIndexOf;
                    }
                    str = str.substring(0, i3);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            YFl("load_finish_progress", jSONObject, j3);
        }
    }

    private void YFl(String str, JSONObject jSONObject) {
        YFl(str, jSONObject, -1L);
    }

    private void YFl(final String str, final JSONObject jSONObject, final long j3) {
        if (!this.f65019hQ || this.f65028qO == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.p185qO.qsH qsh = this.f65022lG;
        final int iM59940GS = qsh != null ? qsh.m59940GS() : -1;
        C6247tN.YFl(System.currentTimeMillis(), this.f65028qO, this.aIu, str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.eT.1
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    boolean zM59213Sg = C6711Ne.m59213Sg(C6244eT.this.f65028qO);
                    jSONObject.put("is_playable", zM59213Sg ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().YFl(C6244eT.this.f65028qO) ? 1 : 0);
                    if (zM59213Sg && ("load_finish".equals(str) || "load_fail".equals(str))) {
                        jSONObject.put("playable_has_show", iM59940GS);
                    }
                } catch (JSONException unused) {
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        long j4 = j3;
                        if (j4 > 0) {
                            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j4);
                        }
                    } catch (JSONException unused2) {
                    }
                    return jSONObject2;
                } catch (JSONException unused3) {
                    return null;
                }
            }
        });
    }

    private void YFl(boolean z2, final String str) {
        if (z2) {
            final int iM57882nc = m57882nc();
            C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.AlY.eT.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.DSW dswUZM = C6707lG.AlY().UZM();
                        boolean zYFl = C6244eT.this.YFl(dswUZM, str);
                        if (zYFl) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.DSW.f66952Sg)) {
                                C6244eT.this.YFl(iM57882nc, str);
                                return;
                            }
                            if (TextUtils.isEmpty(dswUZM.f66953tN) || !zYFl) {
                                return;
                            }
                            String str2 = dswUZM.f66953tN;
                            C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
                            c5915SgM56734tN.m56729Sg(str2);
                            HashMap map = new HashMap();
                            map.put("content-type", "application/json; charset=utf-8");
                            c5915SgM56734tN.AlY(map);
                            c5915SgM56734tN.YFl(9);
                            c5915SgM56734tN.YFl("sendPrefLog");
                            c5915SgM56734tN.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.eT.2.1
                                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                                public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.DSW.f66952Sg = c5913Sg.AlY();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        C6244eT.this.YFl(iM57882nc, str);
                                    } catch (Exception e3) {
                                        com.bytedance.sdk.component.utils.YoT.YFl("LandingPageLog", "TTWebViewClient : onPageFinished", e3);
                                    }
                                }

                                @Override // com.bytedance.sdk.component.DSW.YFl.YFl
                                public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(com.bytedance.sdk.openadsdk.core.settings.DSW dsw, String str) {
        str.hashCode();
        switch (str) {
            case "0":
                return dsw.AlY;
            case "1":
                return dsw.f66955wN;
            case "2":
                return dsw.f66954vc;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: nc */
    private int m57882nc() {
        WeakReference<WebView> weakReference = this.Cfr;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                    return 1;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: tN */
    private String m57883tN(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public void AlY() {
        if (NjR()) {
            this.BPI = SystemClock.elapsedRealtime();
            C6247tN.YFl(this.f65028qO, this.f65020iY);
        }
    }

    public void DSW() {
        if (this.UZM == 0) {
            this.UZM = System.currentTimeMillis();
        }
        this.wXo = System.currentTimeMillis();
        if ("landingpage".equals(this.aIu) || "landingpage_endcard".equals(this.aIu) || "landingpage_split_screen".equals(this.aIu) || "landingpage_direct".equals(this.aIu) || "aggregate_page".equals(this.aIu)) {
            if (this.dGX.compareAndSet(false, true)) {
                C6988Sg.YFl().YFl("landingStart", this.f65028qO, this.f65012Ld);
            } else {
                C6988Sg.YFl().YFl("landingContinue", this.f65028qO, this.f65012Ld);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC6225wN m57884Sg() {
        return this.f65027pq;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57885Sg(int i3) {
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc == null || !this.rkt) {
            return;
        }
        c6834vc.YFl(i3);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57886Sg(WebView webView, String str, boolean z2) {
        qsH qsh = this.Wwa;
        if (qsh == null || !z2) {
            return;
        }
        qsh.YFl(webView, str);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57887Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f65020iY = str;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57888Sg(boolean z2) {
        this.f65025mn = z2;
    }

    public C6244eT YFl(boolean z2) {
        this.f65019hQ = z2;
        return this;
    }

    public Wwa YFl() {
        return this.f65028qO;
    }

    public void YFl(int i3) {
        this.f65016ZU = i3;
    }

    public void YFl(long j3) {
        this.f65013Ne = j3;
    }

    public void YFl(MotionEvent motionEvent) {
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc != null && this.rkt) {
            c6834vc.YFl(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.Sco != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.f65023lu.incrementAndGet();
                if (this.f65024mB.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.f65028qO.Cqy());
                } catch (JSONException unused) {
                }
                YFl("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.Sco, 0L));
            }
        }
    }

    public void YFl(WebView webView, int i3) {
        if (webView == null) {
            return;
        }
        if (this.Sco == 0) {
            this.Sco = SystemClock.elapsedRealtime();
        }
        if (this.VOe == 0 && i3 > 0) {
            this.VOe = System.currentTimeMillis();
        } else if (this.f65017bZ == 0 && i3 == 100) {
            this.f65017bZ = System.currentTimeMillis();
        }
        if (this.f65029tN != f65006Sg.length && ("landingpage".equals(this.aIu) || "landingpage_endcard".equals(this.aIu) || "landingpage_split_screen".equals(this.aIu) || "landingpage_direct".equals(this.aIu) || "aggregate_page".equals(this.aIu))) {
            int i4 = this.f65029tN;
            while (true) {
                int[] iArr = f65006Sg;
                if (i4 >= iArr.length || i3 < iArr[this.f65029tN]) {
                    break;
                }
                int i5 = i4 + 1;
                this.f65029tN = i5;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j3 = this.AlY;
                    if (j3 != -1) {
                        jSONObject.put("page_id", j3);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i4]);
                } catch (Exception unused) {
                }
                YFl("progress_load_finish", jSONObject);
                i4 = i5;
            }
        }
        if (i3 == 100) {
            YFl(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.f65017bZ - this.VOe, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    public void YFl(WebView webView, int i3, String str, String str2, String str3, boolean z2) {
        InterfaceC6225wN interfaceC6225wN = this.f65027pq;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.YFl((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.f65031wN != 2) {
            this.f65031wN = 3;
        }
        this.f65026nc = i3;
        this.YoT = str;
        this.f65009GA = str2;
        this.f65018eT = z2;
    }

    public void YFl(WebView webView, String str, Bitmap bitmap, boolean z2) {
        this.rkt = z2;
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc != null && z2) {
            c6834vc.m59770Sg(str);
            this.f65008EH.m59769Sg();
        }
        qsH qsh = this.Wwa;
        if (qsh != null && z2) {
            qsh.YFl(str);
        }
        WeakReference<WebView> weakReference = this.Cfr;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.f65014UI) {
                    this.f65010GS.incrementAndGet();
                }
                this.f65014UI = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("LandingPageLog", "copyBackForwardList exception", e3);
            }
        }
        if (this.Sco == 0) {
            this.Sco = SystemClock.elapsedRealtime();
        }
        InterfaceC6225wN interfaceC6225wN = this.f65027pq;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.mo57835wN();
        }
        if (this.f65030vc.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i3 = this.f65016ZU;
                if (i3 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i3));
                }
            } catch (Exception unused) {
            }
            YFl("load_start", jSONObject);
        }
    }

    public void YFl(WebView webView, String str, boolean z2) {
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc != null && z2) {
            c6834vc.YFl();
        }
        InterfaceC6225wN interfaceC6225wN = this.f65027pq;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.mo57834vc();
        }
        qsH qsh = this.Wwa;
        if (qsh != null && z2) {
            qsh.m57900Sg(str);
        }
        if (webView != null && !this.f65015YI && this.f65019hQ) {
            this.f65015YI = true;
            C6129eT.YFl(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.DSW.compareAndSet(false, true)) {
            if (this.f65031wN != 3) {
                this.f65031wN = 2;
            }
            this.wXo = System.currentTimeMillis();
            boolean z3 = this.f65031wN == 2;
            int iM57882nc = m57882nc();
            if (!z3) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.f65026nc);
                    jSONObject.put("error_msg", this.YoT);
                    jSONObject.put("error_url", this.f65009GA);
                    jSONObject.put("first_page", iM57882nc);
                    int i3 = this.f65016ZU;
                    if (i3 >= 0) {
                        jSONObject.put("preload_status", i3);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.f65028qO.Cqy());
                    jSONObject.put("preload_h5_type", this.f65028qO.rnG());
                } catch (Exception unused) {
                }
                YFl(z2, "2");
                YFl("load_fail", jSONObject);
                if (NjR()) {
                    C6247tN.YFl(this.f65028qO, this.f65020iY, SystemClock.elapsedRealtime() - this.BPI, this.f65026nc, this.YoT, this.f65009GA);
                }
                if (this.f65018eT) {
                    jSONObject.remove("render_type");
                    jSONObject.remove("render_type_2");
                    YFl("load_fail_main", jSONObject);
                    return;
                }
                return;
            }
            long j3 = this.f65017bZ - this.VOe;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.f65026nc);
                jSONObject2.put("error_msg", this.YoT);
                jSONObject2.put("error_url", this.f65009GA);
                int i4 = this.f65016ZU;
                if (i4 >= 0) {
                    jSONObject2.put("preload_status", i4);
                }
                jSONObject2.put("first_page", iM57882nc);
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.f65028qO.Cqy());
                jSONObject2.put("preload_h5_type", this.f65028qO.rnG());
            } catch (Exception unused2) {
            }
            YFl(z2, "0");
            long jMin = Math.min(j3, TTAdConstant.AD_MAX_EVENT_TIME);
            YFl("load_finish", jSONObject2, jMin);
            if (NjR()) {
                this.f65021ko = SystemClock.elapsedRealtime();
                m57891vc();
                C6247tN.YFl(this.f65028qO, this.f65020iY, this.f65021ko - this.BPI);
            }
            YFl(str, "load_finish", jMin);
            InterfaceC6246nc interfaceC6246nc = this.f65032zB;
            if (interfaceC6246nc != null) {
                interfaceC6246nc.YFl(iM57882nc);
            }
        }
    }

    public void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        int iHjb;
        Bitmap bitmapYFl;
        Wwa wwa;
        if ((!"landingpage".equals(this.aIu) && !"landingpage_endcard".equals(this.aIu) && !"landingpage_split_screen".equals(this.aIu) && !"landingpage_direct".equals(this.aIu) && !"aggregate_page".equals(this.aIu)) || (iHjb = C6707lG.AlY().Hjb()) == 0 || new Random().nextInt(100) + 1 > iHjb || alY == null || alY.getWebView() == null || alY.getVisibility() != 0 || (bitmapYFl = C6957GS.YFl(alY)) == null || (wwa = this.f65028qO) == null) {
            return;
        }
        C6957GS.YFl(wwa, this.aIu, "landing_page_blank", bitmapYFl, alY.getUrl(), this.AlY);
    }

    public void YFl(InterfaceC6225wN interfaceC6225wN) {
        this.f65027pq = interfaceC6225wN;
    }

    public void YFl(com.bytedance.sdk.openadsdk.p185qO.qsH qsh) {
        this.f65022lG = qsh;
    }

    public void YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc != null) {
            c6834vc.YFl(str);
        }
        qsH qsh = this.Wwa;
        if (qsh != null) {
            qsh.AlY(str);
        }
        this.aIu = str;
    }

    public void YFl(String str, boolean z2) {
        C6834vc c6834vc = this.f65008EH;
        if (c6834vc != null && z2) {
            c6834vc.m59772tN(str);
        }
        qsH qsh = this.Wwa;
        if (qsh == null || !z2) {
            return;
        }
        qsh.m57901tN(str);
    }

    public void qsH() {
        if (("landingpage".equals(this.aIu) || "landingpage_endcard".equals(this.aIu) || "landingpage_split_screen".equals(this.aIu) || "landingpage_direct".equals(this.aIu) || "aggregate_page".equals(this.aIu)) && this.f65031wN == 2) {
            if (this.f65013Ne > 0 || !m57890tN()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.wXo, this.f65013Ne);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.f65031wN);
                    jSONObject.put("max_scroll_percent", this.dXO.get());
                    jSONObject.put("jump_times", this.f65010GS.getAndSet(0));
                    jSONObject.put("click_times", this.f65023lu.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.NjR.set(true);
                YFl("stay_page", jSONObject, Math.min(jCurrentTimeMillis, TTAdConstant.AD_MAX_EVENT_TIME));
                C6988Sg.YFl().YFl("landingPause", this.f65028qO, this.f65012Ld);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57889tN(boolean z2) {
        WeakReference<WebView> weakReference = this.Cfr;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("LandingPageLog", "removeJavascriptInterface exception", e3);
            }
        }
        if (this.DSW.compareAndSet(false, true)) {
            YFl(z2, "1");
            if (this.f65019hQ) {
                C6247tN.YFl(this.f65028qO, this.aIu, System.currentTimeMillis() - this.UZM, this.f65016ZU, m57882nc());
            }
        } else if (this.f65031wN == 2 && !this.NjR.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.f65031wN);
                jSONObject.put("max_scroll_percent", this.dXO.get());
                jSONObject.put("jump_times", this.f65010GS.getAndSet(0));
                jSONObject.put("click_times", this.f65023lu.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            YFl("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.aIu) || "landingpage_endcard".equals(this.aIu) || "landingpage_split_screen".equals(this.aIu) || "landingpage_direct".equals(this.aIu) || "aggregate_page".equals(this.aIu)) {
            C6988Sg.YFl().YFl("landingFinish", this.f65028qO, this.f65012Ld);
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m57890tN() {
        return this.f65025mn;
    }

    /* JADX INFO: renamed from: vc */
    public void m57891vc() {
        if (NjR() && this.f65033zG > 0 && this.f65021ko > 0 && !this.fIu.getAndSet(true)) {
            C6247tN.m57903Sg(this.f65021ko - this.f65033zG, this.f65028qO, this.f65020iY, (String) null);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m57892wN() {
        if (NjR()) {
            this.f65033zG = SystemClock.elapsedRealtime();
            m57891vc();
        }
    }
}
