package com.bytedance.sdk.openadsdk.p185qO;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class qsH {

    /* JADX INFO: renamed from: Af */
    private float f67287Af;
    private InterfaceC6920tN AfY;
    public final String AlY;
    private String BPI;

    /* JADX INFO: renamed from: Bh */
    private int f67288Bh;

    /* JADX INFO: renamed from: Bn */
    private int f67289Bn;
    private long Cfr;
    private int Cqy;
    private final String DSW;
    private WeakReference<View> DjU;
    private int EAq;
    private String ECi;

    /* JADX INFO: renamed from: EH */
    private C6900Sg f67290EH;

    /* JADX INFO: renamed from: GA */
    private Runnable f67291GA;

    /* JADX INFO: renamed from: GS */
    private long f67292GS;

    /* JADX INFO: renamed from: Ga */
    private long f67293Ga;
    private Map<String, String> Gmi;
    private String Gnp;
    private int HVP;
    private int Hjb;
    private String IXB;

    /* JADX INFO: renamed from: JB */
    private String f67294JB;
    private String JGG;

    /* JADX INFO: renamed from: JT */
    private int f67295JT;

    /* JADX INFO: renamed from: Jc */
    private String f67296Jc;
    private int JwO;

    /* JADX INFO: renamed from: LL */
    private boolean f67297LL;

    /* JADX INFO: renamed from: Ld */
    private int f67298Ld;

    /* JADX INFO: renamed from: Lx */
    private int f67299Lx;

    /* JADX INFO: renamed from: Ne */
    private boolean f67300Ne;
    private Runnable NjR;

    /* JADX INFO: renamed from: PT */
    private float f67301PT;

    /* JADX INFO: renamed from: RX */
    private boolean f67302RX;
    private int SVa;
    private long Sco;

    /* JADX INFO: renamed from: Sg */
    public final String f67303Sg;
    private List<JSONObject> TMt;

    /* JADX INFO: renamed from: UI */
    private String f67304UI;

    /* JADX INFO: renamed from: UT */
    @Nullable
    private WebView f67305UT;
    private String UZM;

    /* JADX INFO: renamed from: Uv */
    private String f67306Uv;

    /* JADX INFO: renamed from: VB */
    private int f67307VB;
    private String VJb;
    private boolean VOe;
    private JSONObject Vmj;
    private boolean Wwa;
    private volatile boolean Xrd;
    public final String YFl;

    /* JADX INFO: renamed from: YI */
    private long f67308YI;

    /* JADX INFO: renamed from: YP */
    private C6921vc f67309YP;
    private final Handler YoT;
    private Context ZLB;

    /* JADX INFO: renamed from: ZS */
    private float f67310ZS;

    /* JADX INFO: renamed from: ZU */
    private String f67311ZU;
    private String aIu;
    private boolean agS;

    /* JADX INFO: renamed from: bZ */
    private boolean f67312bZ;

    /* JADX INFO: renamed from: cC */
    private boolean f67313cC;
    private String dBO;
    private int dGX;

    /* JADX INFO: renamed from: dU */
    private JSONObject f67314dU;
    private int dXO;

    /* JADX INFO: renamed from: dc */
    private boolean f67315dc;

    /* JADX INFO: renamed from: dd */
    private int f67316dd;

    /* JADX INFO: renamed from: eT */
    private Runnable f67317eT;

    /* JADX INFO: renamed from: ep */
    private int f67318ep;
    private int fIu;

    /* JADX INFO: renamed from: hQ */
    private long f67319hQ;

    /* JADX INFO: renamed from: hf */
    private volatile boolean f67320hf;

    /* JADX INFO: renamed from: iY */
    private boolean f67321iY;

    /* JADX INFO: renamed from: ib */
    private int f67322ib;

    /* JADX INFO: renamed from: id */
    private boolean f67323id;

    /* JADX INFO: renamed from: in */
    private int f67324in;

    /* JADX INFO: renamed from: iv */
    private boolean f67325iv;

    /* JADX INFO: renamed from: jz */
    private String f67326jz;

    /* JADX INFO: renamed from: kA */
    private int f67327kA;

    /* JADX INFO: renamed from: kU */
    private ViewTreeObserver.OnGlobalLayoutListener f67328kU;

    /* JADX INFO: renamed from: ko */
    private int f67329ko;

    /* JADX INFO: renamed from: ks */
    private int f67330ks;

    /* JADX INFO: renamed from: lG */
    private boolean f67331lG;

    /* JADX INFO: renamed from: lL */
    private long f67332lL;

    /* JADX INFO: renamed from: lu */
    private long f67333lu;

    /* JADX INFO: renamed from: mB */
    private long f67334mB;

    /* JADX INFO: renamed from: mn */
    private long f67335mn;

    /* JADX INFO: renamed from: nc */
    private Runnable f67336nc;

    /* JADX INFO: renamed from: ni */
    private String f67337ni;

    /* JADX INFO: renamed from: oa */
    private String f67338oa;
    private Runnable pDU;

    /* JADX INFO: renamed from: pm */
    private int f67339pm;

    /* JADX INFO: renamed from: pq */
    private long f67340pq;

    /* JADX INFO: renamed from: qO */
    private Set<String> f67341qO;

    /* JADX INFO: renamed from: qf */
    private int f67342qf;
    private JSONObject qjy;
    private final Handler qsH;

    /* JADX INFO: renamed from: rE */
    private com.bytedance.sdk.openadsdk.p185qO.YFl f67343rE;
    private boolean rkt;
    private int rog;

    /* JADX INFO: renamed from: tN */
    public final String f67344tN;

    /* JADX INFO: renamed from: tQ */
    private int f67345tQ;
    private boolean toy;
    private YFl uGS;

    /* JADX INFO: renamed from: vc */
    private final String f67346vc;

    /* JADX INFO: renamed from: wN */
    public final String f67347wN;
    private String wXo;
    private int wqc;

    /* JADX INFO: renamed from: ww */
    private boolean f67348ww;

    /* JADX INFO: renamed from: xg */
    private String f67349xg;

    /* JADX INFO: renamed from: yn */
    private JSONObject f67350yn;

    /* JADX INFO: renamed from: zB */
    private long f67351zB;

    /* JADX INFO: renamed from: zG */
    private String f67352zG;

    /* JADX INFO: renamed from: zl */
    private boolean f67353zl;

    /* JADX INFO: renamed from: zz */
    private long f67354zz;

    /* JADX INFO: loaded from: classes9.dex */
    public enum YFl {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private qsH(Context context, int i3, InterfaceC6920tN interfaceC6920tN, com.bytedance.sdk.openadsdk.p185qO.YFl yFl) {
        this.f67346vc = "playable_stuck_check_ping";
        this.DSW = "playable_apply_media_permission_callback";
        this.qsH = new Handler(Looper.getMainLooper());
        this.YoT = new Handler(Looper.getMainLooper());
        this.rkt = true;
        this.f67331lG = true;
        this.Wwa = true;
        this.YFl = "PL_sdk_playable_global_viewable";
        this.f67303Sg = "PL_sdk_page_screen_blank";
        this.f67344tN = "PL_sdk_playable_destroy_analyze_summary";
        this.AlY = "PL_sdk_playable_hardware_dialog_cancel";
        this.f67347wN = "PL_sdk_playable_hardware_dialog_setting";
        this.f67341qO = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.aIu = null;
        this.wXo = "embeded_ad";
        this.f67300Ne = true;
        this.VOe = true;
        this.f67312bZ = false;
        this.UZM = "";
        this.f67308YI = 10L;
        this.f67293Ga = 10L;
        this.dXO = IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
        this.Cfr = 0L;
        this.f67319hQ = 0L;
        this.f67340pq = -1L;
        this.f67335mn = -1L;
        this.f67351zB = -1L;
        this.Sco = -1L;
        this.f67292GS = -1L;
        this.f67333lu = -1L;
        this.f67334mB = -1L;
        this.f67304UI = "";
        this.f67311ZU = "";
        this.BPI = "";
        this.f67352zG = "";
        this.f67329ko = 0;
        this.fIu = 0;
        this.f67321iY = false;
        this.f67288Bh = 0;
        this.dGX = -1;
        this.f67298Ld = 0;
        this.Cqy = 0;
        this.f67307VB = 0;
        this.f67296Jc = null;
        this.f67302RX = false;
        this.f67345tQ = 0;
        this.f67322ib = 0;
        this.Hjb = 0;
        this.f67316dd = 0;
        this.f67332lL = 0L;
        this.f67354zz = 0L;
        this.f67324in = -2;
        this.f67289Bn = 0;
        this.f67327kA = 0;
        this.SVa = 0;
        this.qjy = new JSONObject();
        this.Gmi = new HashMap();
        this.f67314dU = new JSONObject();
        this.f67349xg = "";
        this.f67287Af = 0.0f;
        this.f67310ZS = 0.0f;
        this.f67315dc = false;
        this.f67348ww = false;
        this.f67323id = false;
        this.TMt = new ArrayList();
        this.f67325iv = true;
        this.f67320hf = true;
        this.Xrd = true;
        this.f67328kU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) qsH.this.DjU.get();
                    if (view == null) {
                        return;
                    }
                    qsH.this.m59925Sg(view);
                } catch (Throwable th) {
                    DSW.YFl("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.f67330ks = -1;
        this.f67324in = i3;
        this.uGS = YFl.LAND_PAGE;
        YFl(context, interfaceC6920tN, yFl);
    }

    private qsH(Context context, WebView webView, InterfaceC6920tN interfaceC6920tN, com.bytedance.sdk.openadsdk.p185qO.YFl yFl, YFl yFl2) {
        this.f67346vc = "playable_stuck_check_ping";
        this.DSW = "playable_apply_media_permission_callback";
        this.qsH = new Handler(Looper.getMainLooper());
        this.YoT = new Handler(Looper.getMainLooper());
        this.rkt = true;
        this.f67331lG = true;
        this.Wwa = true;
        this.YFl = "PL_sdk_playable_global_viewable";
        this.f67303Sg = "PL_sdk_page_screen_blank";
        this.f67344tN = "PL_sdk_playable_destroy_analyze_summary";
        this.AlY = "PL_sdk_playable_hardware_dialog_cancel";
        this.f67347wN = "PL_sdk_playable_hardware_dialog_setting";
        this.f67341qO = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.aIu = null;
        this.wXo = "embeded_ad";
        this.f67300Ne = true;
        this.VOe = true;
        this.f67312bZ = false;
        this.UZM = "";
        this.f67308YI = 10L;
        this.f67293Ga = 10L;
        this.dXO = IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
        this.Cfr = 0L;
        this.f67319hQ = 0L;
        this.f67340pq = -1L;
        this.f67335mn = -1L;
        this.f67351zB = -1L;
        this.Sco = -1L;
        this.f67292GS = -1L;
        this.f67333lu = -1L;
        this.f67334mB = -1L;
        this.f67304UI = "";
        this.f67311ZU = "";
        this.BPI = "";
        this.f67352zG = "";
        this.f67329ko = 0;
        this.fIu = 0;
        this.f67321iY = false;
        this.f67288Bh = 0;
        this.dGX = -1;
        this.f67298Ld = 0;
        this.Cqy = 0;
        this.f67307VB = 0;
        this.f67296Jc = null;
        this.f67302RX = false;
        this.f67345tQ = 0;
        this.f67322ib = 0;
        this.Hjb = 0;
        this.f67316dd = 0;
        this.f67332lL = 0L;
        this.f67354zz = 0L;
        this.f67324in = -2;
        this.f67289Bn = 0;
        this.f67327kA = 0;
        this.SVa = 0;
        this.qjy = new JSONObject();
        this.Gmi = new HashMap();
        this.f67314dU = new JSONObject();
        this.f67349xg = "";
        this.f67287Af = 0.0f;
        this.f67310ZS = 0.0f;
        this.f67315dc = false;
        this.f67348ww = false;
        this.f67323id = false;
        this.TMt = new ArrayList();
        this.f67325iv = true;
        this.f67320hf = true;
        this.Xrd = true;
        this.f67328kU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) qsH.this.DjU.get();
                    if (view == null) {
                        return;
                    }
                    qsH.this.m59925Sg(view);
                } catch (Throwable th) {
                    DSW.YFl("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.f67330ks = -1;
        this.f67324in = 0;
        this.uGS = yFl2;
        this.f67305UT = webView;
        NjR.YFl(webView);
        YFl(webView);
        YFl(context, interfaceC6920tN, yFl);
    }

    private String AlY(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.ECi = str3;
        return str3;
    }

    private void BPI() {
        Runnable runnable;
        Runnable runnable2;
        this.f67290EH.YFl(System.currentTimeMillis());
        Handler handler = this.YoT;
        if (handler != null) {
            int i3 = this.f67324in;
            if (i3 == 0 && (runnable2 = this.f67291GA) != null) {
                handler.post(runnable2);
            } else if ((i3 == 1 || i3 == 2) && (runnable = this.pDU) != null) {
                handler.post(runnable);
            }
            this.f67290EH.YFl(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        }
    }

    /* JADX INFO: renamed from: GA */
    static /* synthetic */ int m59923GA(qsH qsh) {
        int i3 = qsh.fIu;
        qsh.fIu = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59925Sg(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.f67327kA == view.getWidth() && this.SVa == view.getHeight()) {
                return;
            }
            this.f67327kA = view.getWidth();
            this.SVa = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f67327kA);
            jSONObject.put("height", this.SVa);
            YFl("resize", jSONObject);
            this.qjy = jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    /* JADX INFO: renamed from: UI */
    private void m59928UI() {
        this.f67290EH = new C6900Sg(this, this.dXO);
        this.NjR = new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.5
            @Override // java.lang.Runnable
            public void run() {
                if (qsH.this.f67300Ne) {
                    qsH.this.f67300Ne = false;
                    qsH.this.qsH.removeCallbacks(qsH.this.f67336nc);
                    qsH.this.YFl(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.f67336nc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.6
            @Override // java.lang.Runnable
            public void run() {
                if (qsH.this.f67300Ne) {
                    qsH.this.f67300Ne = false;
                    qsH.this.f67320hf = false;
                    qsH.this.qsH.removeCallbacks(qsH.this.NjR);
                    qsH.this.YFl(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.f67291GA = new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.7
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (qsH.this.f67305UT != null) {
                    qsH.this.f67305UT.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.7.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (qsH.this.f67290EH != null) {
                                qsH.this.f67290EH.YFl(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (qsH.this.YoT != null) {
                    qsH.this.YoT.postDelayed(this, 500L);
                }
            }
        };
        this.pDU = new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.8
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                qsH.this.YFl("playable_stuck_check_ping", new JSONObject());
                if (qsH.this.YoT != null) {
                    qsH.this.YoT.postDelayed(this, 500L);
                }
            }
        };
        this.f67317eT = new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.9
            @Override // java.lang.Runnable
            public void run() {
                if (qsH.this.f67354zz <= 0) {
                    qsH.this.m59948Sg(1, "Clicking on the hot zone causes the program to freeze.");
                } else {
                    if (qsH.this.f67354zz - qsH.this.f67332lL > qsH.this.dXO) {
                        qsH.this.m59948Sg(1, "Clicking on the hot zone causes the program to freeze.");
                        return;
                    }
                    qsH.this.m59963pq();
                    qsH.this.f67332lL = 0L;
                    qsH.this.f67354zz = 0L;
                }
            }
        };
    }

    public static qsH YFl(Context context, @Nullable WebView webView, InterfaceC6920tN interfaceC6920tN, com.bytedance.sdk.openadsdk.p185qO.YFl yFl) {
        if (interfaceC6920tN == null || yFl == null) {
            return null;
        }
        return webView == null ? new qsH(context, 0, interfaceC6920tN, yFl) : new qsH(context, webView, interfaceC6920tN, yFl, YFl.LAND_PAGE);
    }

    private void YFl(Context context, InterfaceC6920tN interfaceC6920tN, com.bytedance.sdk.openadsdk.p185qO.YFl yFl) {
        this.aIu = UUID.randomUUID().toString();
        this.ZLB = context;
        this.f67343rE = yFl;
        this.AfY = interfaceC6920tN;
        C6908nc.YFl(yFl);
        this.f67309YP = new C6921vc(this);
        m59928UI();
        if (this.f67305UT == null) {
            this.f67330ks = 4;
            this.qsH.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.4
                @Override // java.lang.Runnable
                public void run() {
                    qsH.this.YFl(5, "webview is null");
                }
            });
        }
    }

    static /* synthetic */ int YoT(qsH qsh) {
        int i3 = qsh.f67329ko;
        qsh.f67329ko = i3 + 1;
        return i3;
    }

    private boolean YoT(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    /* JADX INFO: renamed from: ZU */
    private void m59929ZU() {
        String str;
        if (this.f67314dU == null || (str = this.ECi) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.f67314dU.optString(BidResponsedEx.KEY_CID);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.ECi).getHost();
        if (TextUtils.isEmpty(host)) {
            this.ECi += "/cid_" + strOptString;
            return;
        }
        this.ECi = this.ECi.replace(host, host + "/cid_" + strOptString);
    }

    /* JADX INFO: renamed from: tN */
    private String m59933tN(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.IXB) && !TextUtils.isEmpty(this.f67349xg)) {
            Uri uri = Uri.parse(this.f67349xg);
            String host = uri.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.IXB = builderAppendQueryParameter.toString();
        }
        return this.IXB;
    }

    /* JADX INFO: renamed from: tN */
    private void m59934tN(int i3, String str) {
        com.bytedance.sdk.openadsdk.p185qO.YFl yFl = this.f67343rE;
        if (yFl != null) {
            yFl.YFl(i3, str);
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m59937wN(String str, JSONObject jSONObject) {
        try {
            int i3 = this.f67324in;
            if (i3 == 0) {
                if (this.uGS != YFl.LAND_PAGE && !YoT(this.ECi)) {
                    m59929ZU();
                }
                jSONObject.put("playable_url", this.ECi);
            } else if (i3 == 3 || i3 == 4) {
                jSONObject.put("playable_url", AlY(this.JGG, this.f67338oa));
            } else if (i3 == 1 || i3 == 2) {
                jSONObject.put("playable_url", m59933tN(this.f67294JB, this.f67306Uv));
            }
            jSONObject.put("playable_render_type", this.f67324in);
            if (this.f67343rE != null) {
                if (this.f67324in == 0 && (this.uGS != YFl.LAND_PAGE || YoT(this.ECi))) {
                    this.f67343rE.YFl(jSONObject);
                } else if (this.f67324in != 0) {
                    this.f67343rE.YFl(jSONObject);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public qsH AlY(String str) {
        this.f67337ni = str;
        return this;
    }

    public qsH AlY(boolean z2) {
        this.f67297LL = z2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f67297LL);
            YFl("change_playable_click", jSONObject);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public String AlY() {
        return this.Gnp;
    }

    public JSONObject AlY(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (DSW.YFl() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject jSONObjectYFl = this.f67309YP.YFl(str, jSONObject);
        if (DSW.YFl()) {
            System.currentTimeMillis();
            if (jSONObjectYFl != null) {
                jSONObjectYFl.toString();
            }
        }
        return jSONObjectYFl;
    }

    public void AlY(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f67296Jc = jSONObject.optString("section");
        }
    }

    public void Cfr() {
        int i3;
        int i4 = this.f67324in;
        if (i4 == 0 || i4 == 1 || i4 == 2) {
            if (this.f67320hf) {
                this.qsH.postDelayed(this.NjR, this.f67308YI * 1000);
            }
            if ((this.Xrd && YoT(this.ECi)) || (i3 = this.f67324in) == 1 || i3 == 2) {
                this.qsH.postDelayed(this.f67336nc, this.f67293Ga * 1000);
            }
        }
    }

    public qsH DSW(String str) {
        int iIndexOf;
        String strDecode;
        this.f67349xg = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if ("http".equalsIgnoreCase(scheme) || HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(scheme)) {
                m59943Sg(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            } else {
                String host = uri.getHost();
                if (C14170v8.h.f104145K.equalsIgnoreCase(host) || (host != null && host.contains(C14170v8.h.f104145K))) {
                    m59943Sg(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                } else if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.f67324in == -1) {
                        m59943Sg(2);
                    } else {
                        m59943Sg(1);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.ECi = str;
        return this;
    }

    public String DSW() {
        return this.dBO;
    }

    public JSONObject DSW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return YoT();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : pDU();
        }
        return m59939GA();
    }

    /* JADX INFO: renamed from: EH */
    public JSONObject m59938EH() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.uGS.ordinal());
            jSONObject.put("safe_area_top_height", this.f67287Af);
            jSONObject.put("safe_area_bottom_height", this.f67310ZS);
            jSONObject.put("playable_enter_from", this.Cqy);
            jSONObject.put("playable_retry_count", this.f67298Ld);
            jSONObject.put("playable_card_session", this.f67304UI);
            jSONObject.put("playable_video_session", this.f67311ZU);
            jSONObject.put("playable_network_type", rkt());
            jSONObject.put("aweme_id", this.f67352zG);
            return jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: GA */
    public JSONObject m59939GA() {
        try {
            boolean zYFl = C6922wN.YFl(this.ZLB, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zYFl);
            return jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: GS */
    public int m59940GS() {
        return (this.f67335mn == -1 || !this.f67353zl) ? 1 : 2;
    }

    /* JADX INFO: renamed from: Ga */
    public void m59941Ga() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f67292GS > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.f67292GS);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.f67351zB > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.f67351zB);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            m59969tN("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: Ne */
    public void m59942Ne() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f67292GS > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.f67292GS);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.f67351zB > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f67351zB;
                this.f67334mB = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            m59969tN("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void NjR(String str) {
        WebView webView;
        boolean z2 = this.f67289Bn == -1;
        this.f67289Bn = 2;
        if (!z2) {
            this.VJb = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.Sco = jCurrentTimeMillis;
                long j3 = this.f67351zB;
                jSONObject.put("playable_html_load_start_duration", j3 != -1 ? jCurrentTimeMillis - j3 : 0L);
                jSONObject.put("playable_has_show", m59940GS());
            } catch (Throwable th) {
                DSW.YFl("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            m59969tN("PL_sdk_html_load_finish", jSONObject);
        }
        this.f67320hf = false;
        this.qsH.removeCallbacks(this.NjR);
        try {
            if (this.f67324in == 0) {
                if (this.rkt && (webView = this.f67305UT) != null) {
                    this.rkt = false;
                    webView.evaluateJavascript(m59958lu(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                m59963pq();
            }
        } catch (Throwable th2) {
            DSW.YFl("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public void NjR(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("success", true);
            if (zOptBoolean) {
                this.f67289Bn = 3;
                m59963pq();
            } else {
                this.f67289Bn = -2;
            }
            if (zOptBoolean || !this.f67300Ne) {
                return;
            }
            this.f67300Ne = false;
            this.f67320hf = false;
            this.Xrd = false;
            this.qsH.removeCallbacks(this.NjR);
            this.qsH.removeCallbacks(this.f67336nc);
            YFl(4, "CaseRenderFail");
        }
    }

    public boolean NjR() {
        return this.f67353zl;
    }

    public void Sco() {
        if (this.f67323id) {
            return;
        }
        this.f67323id = true;
        this.f67319hQ = 0L;
        this.f67331lG = true;
        m59978zB();
        try {
            View view = this.DjU.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f67328kU);
            }
        } catch (Throwable unused) {
        }
        try {
            C6900Sg c6900Sg = this.f67290EH;
            if (c6900Sg != null) {
                c6900Sg.YFl();
                this.f67290EH = null;
            }
            Handler handler = this.YoT;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.ECi)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.f67329ko);
                jSONObject.put("playable_hit_times", this.fIu);
                int i3 = this.f67329ko;
                if (i3 > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.fIu) / (((double) i3) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                m59969tN("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused2) {
        }
        try {
            if (!TextUtils.isEmpty(this.ECi)) {
                if (this.f67340pq != -1) {
                    this.Cfr += System.currentTimeMillis() - this.f67340pq;
                    this.f67340pq = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.Cfr);
                m59969tN("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused3) {
        }
        this.f67320hf = false;
        this.Xrd = false;
        this.qsH.removeCallbacks(this.NjR);
        this.qsH.removeCallbacks(this.f67336nc);
        this.qsH.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: Sg */
    public qsH m59943Sg(int i3) {
        this.f67324in = i3;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public qsH m59944Sg(long j3) {
        if (j3 <= 0) {
            this.f67293Ga = 10L;
        } else {
            this.f67293Ga = j3;
        }
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public qsH m59945Sg(String str) {
        this.Gnp = str;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public qsH m59946Sg(boolean z2) {
        this.toy = z2;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public Map<String, String> m59947Sg() {
        return this.Gmi;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59948Sg(int i3, String str) {
        this.dGX = i3;
        if (this.Vmj == null) {
            this.Vmj = new JSONObject();
        }
        try {
            this.Vmj.put("playable_stuck_type", i3);
            this.Vmj.put("playable_stuck_reason", str);
            if (this.f67333lu > 0) {
                this.Vmj.put("playable_stuck_duration", System.currentTimeMillis() - this.f67333lu);
            } else {
                this.Vmj.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        m59969tN("PL_sdk_page_stuck", this.Vmj);
        m59960mn();
        if (this.f67343rE == null || i3 != 2) {
            return;
        }
        this.Vmj = new JSONObject();
    }

    /* JADX INFO: renamed from: Sg */
    public void m59949Sg(String str, String str2) {
        Bitmap bitmapYFl;
        if (TextUtils.isEmpty(str2) || (bitmapYFl = C6922wN.YFl(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.ZLB.getContentResolver(), bitmapYFl, str, "");
    }

    /* JADX INFO: renamed from: Sg */
    protected void m59950Sg(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m59937wN(str, jSONObject);
    }

    /* JADX INFO: renamed from: Sg */
    public void m59951Sg(JSONObject jSONObject) {
        if (this.f67343rE != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public void UZM() {
        if (this.f67343rE != null) {
            YFl yFl = YFl.LAND_PAGE;
        }
    }

    public void VOe() {
        this.dGX = 2;
    }

    public JSONObject Wwa() {
        if (this.qjy.isNull("width")) {
            View view = this.DjU.get();
            if (view == null) {
                return this.qjy;
            }
            m59925Sg(view);
        }
        return this.qjy;
    }

    public Context YFl() {
        return this.ZLB;
    }

    public qsH YFl(float f3) {
        this.f67301PT = f3;
        return this;
    }

    public qsH YFl(long j3) {
        if (j3 <= 0) {
            this.f67308YI = 10L;
        } else {
            this.f67308YI = j3;
        }
        return this;
    }

    public qsH YFl(String str) {
        this.f67326jz = str;
        return this;
    }

    public qsH YFl(String str, String str2) {
        this.Gmi.put(str, str2);
        return this;
    }

    public qsH YFl(boolean z2) {
        this.agS = z2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.agS);
            YFl("volumeChange", jSONObject);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public void YFl(int i3) {
        this.f67330ks = i3;
    }

    protected void YFl(int i3, String str) {
        m59960mn();
        m59934tN(i3, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i3);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "reportRenderFatal error", th);
        }
        m59969tN("PL_sdk_global_faild", jSONObject);
    }

    public void YFl(int i3, String str, String str2) {
        this.f67289Bn = -1;
        this.VJb = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i3);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", m59940GS());
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "onWebReceivedError error", th);
        }
        m59969tN("PL_sdk_html_load_error", jSONObject);
        if (this.f67300Ne) {
            this.f67300Ne = false;
            this.f67320hf = false;
            this.Xrd = false;
            this.qsH.removeCallbacks(this.NjR);
            this.qsH.removeCallbacks(this.f67336nc);
            YFl(1, "ContainerLoadFail");
        }
    }

    public void YFl(View view) {
        if (view == null) {
            return;
        }
        try {
            this.DjU = new WeakReference<>(view);
            m59925Sg(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f67328kU);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public void YFl(String str, JSONObject jSONObject) {
        if (DSW.YFl() && jSONObject != null) {
            jSONObject.toString();
        }
        InterfaceC6920tN interfaceC6920tN = this.AfY;
        if (interfaceC6920tN != null) {
            interfaceC6920tN.YFl(str, jSONObject);
        }
    }

    public void YFl(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.p185qO.YFl yFl = this.f67343rE;
        if (yFl == null || yFl.m59909Sg(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            m59949Sg(strOptString2, strOptString);
        }
    }

    public void YFl(boolean z2, String str, int i3) {
        if (z2) {
            this.f67289Bn = -1;
            this.VJb = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i3);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", m59940GS());
            } catch (Throwable th) {
                DSW.YFl("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            m59969tN("PL_sdk_html_load_error", jSONObject);
            if (this.f67300Ne) {
                this.f67300Ne = false;
                this.f67320hf = false;
                this.Xrd = false;
                this.qsH.removeCallbacks(this.NjR);
                this.qsH.removeCallbacks(this.f67336nc);
                YFl(1, "ContainerLoadFail");
            }
        }
    }

    /* JADX INFO: renamed from: YI */
    public void m59952YI() {
        if (this.f67343rE != null) {
            YFl yFl = YFl.LAND_PAGE;
        }
    }

    public JSONObject YoT() {
        try {
            boolean zYFl = C6922wN.YFl(this.ZLB, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zYFl);
            return jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject aIu() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.f67301PT);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.f67339pm);
            jSONObject2.put("height", this.wqc);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.f67342qf);
            jSONObject3.put("y", this.JwO);
            jSONObject3.put("width", this.HVP);
            jSONObject3.put("height", this.f67318ep);
            jSONObject.put(C14170v8.h.f104145K, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.EAq);
            jSONObject4.put("y", this.f67299Lx);
            jSONObject4.put("width", this.rog);
            jSONObject4.put("height", this.f67295JT);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: bZ */
    public void m59953bZ() {
        this.f67302RX = true;
    }

    public void dXO() {
        C6900Sg c6900Sg;
        this.f67354zz = System.currentTimeMillis();
        int i3 = this.f67324in;
        if ((i3 == 1 || i3 == 2) && (c6900Sg = this.f67290EH) != null) {
            c6900Sg.YFl(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: eT */
    public Set<String> m59954eT() {
        return this.f67309YP.YFl();
    }

    /* JADX INFO: renamed from: eT */
    public void m59955eT(String str) {
        this.qsH.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.3
            @Override // java.lang.Runnable
            public void run() {
                qsH.m59923GA(qsH.this);
            }
        });
    }

    /* JADX INFO: renamed from: hQ */
    public void m59956hQ() {
        this.Xrd = false;
        this.qsH.removeCallbacks(this.f67336nc);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f67351zB > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.f67351zB);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            m59969tN("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: lG */
    public com.bytedance.sdk.openadsdk.p185qO.YFl m59957lG() {
        return this.f67343rE;
    }

    /* JADX INFO: renamed from: lu */
    public String m59958lu() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    /* JADX INFO: renamed from: mB */
    public int m59959mB() {
        return this.f67330ks;
    }

    /* JADX INFO: renamed from: mn */
    public void m59960mn() {
        try {
            C6900Sg c6900Sg = this.f67290EH;
            if (c6900Sg != null) {
                c6900Sg.YFl();
            }
            Handler handler = this.YoT;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX INFO: renamed from: nc */
    public JSONObject m59961nc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f67297LL);
            return jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: nc */
    public void m59962nc(String str) {
        this.qsH.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.2
            @Override // java.lang.Runnable
            public void run() {
                qsH.YoT(qsH.this);
            }
        });
    }

    public JSONObject pDU() {
        boolean zYFl;
        boolean zYFl2;
        try {
            boolean z2 = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zYFl = C6922wN.YFl(this.ZLB, "android.permission.READ_MEDIA_IMAGES");
                zYFl2 = true;
            } else {
                zYFl = C6922wN.YFl(this.ZLB, "android.permission.READ_EXTERNAL_STORAGE");
                zYFl2 = C6922wN.YFl(this.ZLB, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zYFl);
            jSONObject.put("isHasWrite", zYFl2);
            if (!zYFl || !zYFl2) {
                z2 = false;
            }
            jSONObject.put("result", z2);
            return jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: pq */
    public void m59963pq() {
        if (this.VOe) {
            this.f67333lu = System.currentTimeMillis();
            if (this.uGS == YFl.FEED_AWEME) {
                if (this.f67353zl && this.f67289Bn == 3) {
                    C6900Sg c6900Sg = this.f67290EH;
                    if (c6900Sg != null && c6900Sg.m59908Sg()) {
                        BPI();
                        return;
                    } else {
                        if (this.f67290EH == null) {
                            this.f67290EH = new C6900Sg(this, this.dXO);
                            BPI();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.f67353zl && this.f67289Bn == 2) {
                C6900Sg c6900Sg2 = this.f67290EH;
                if (c6900Sg2 != null && c6900Sg2.m59908Sg()) {
                    BPI();
                } else if (this.f67290EH == null) {
                    this.f67290EH = new C6900Sg(this, this.dXO);
                    BPI();
                }
            }
        }
    }

    /* JADX INFO: renamed from: qO */
    public JSONObject m59964qO() {
        return this.f67314dU;
    }

    public JSONObject qsH(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    if (iOptInt == 3) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject2.put("result", C6922wN.YFl(this.ZLB));
                        } else {
                            jSONObject2.put("result", false);
                        }
                    }
                    return jSONObject2;
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    jSONObject2.put("result", C6922wN.m59986Sg(this.ZLB, "android.permission.CAMERA"));
                } else {
                    jSONObject2.put("result", false);
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                jSONObject2.put("result", C6922wN.m59986Sg(this.ZLB, "android.permission.RECORD_AUDIO"));
            } else {
                jSONObject2.put("result", false);
            }
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void qsH(String str) {
        this.f67289Bn = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f67351zB = jCurrentTimeMillis;
            long j3 = this.f67335mn;
            jSONObject.put("playable_page_show_duration", j3 != -1 ? jCurrentTimeMillis - j3 : 0L);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        m59969tN("PL_sdk_html_load_start", jSONObject);
        this.f67320hf = true;
        this.Xrd = true;
        if (this.f67325iv) {
            Cfr();
            this.f67320hf = false;
            this.Xrd = false;
        }
        if (this.f67331lG) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (C6922wN.YFl(this.ZLB, C6922wN.YoT)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (C6922wN.m59986Sg(this.ZLB, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C6922wN.YFl(this.ZLB, C6922wN.f67363eT)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C6922wN.YFl(this.ZLB, C6922wN.f67364nc)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C6922wN.YFl(this.ZLB, C6922wN.NjR)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C6922wN.YFl(this.ZLB, C6922wN.qsH)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (C6922wN.m59986Sg(this.ZLB, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C6922wN.YFl(this.ZLB, C6922wN.DSW)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (C6922wN.YFl(this.ZLB)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                m59969tN("PL_sdk_hardware_detect", jSONObject2);
                this.f67331lG = false;
            } catch (Throwable th2) {
                DSW.YFl("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public boolean qsH() {
        return this.agS;
    }

    public String rkt() {
        com.bytedance.sdk.openadsdk.p185qO.YFl yFl;
        if (TextUtils.isEmpty(this.BPI) && (yFl = this.f67343rE) != null) {
            this.BPI = yFl.YFl().toString();
        }
        return this.BPI;
    }

    /* JADX INFO: renamed from: tN */
    public qsH m59965tN(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.f67350yn = jSONObject;
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "setPlayableStyle error", th);
        }
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public qsH m59966tN(JSONObject jSONObject) {
        this.f67314dU = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public qsH m59967tN(boolean z2) {
        if (this.f67330ks == -1 || this.f67353zl == z2) {
            return this;
        }
        this.f67353zl = z2;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.f67353zl) {
                jSONObject.put("playable_background_show_type", this.f67322ib);
            }
        } catch (JSONException unused) {
        }
        m59969tN(this.f67353zl ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.f67335mn == -1 && this.f67353zl) {
            this.f67335mn = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("render_type", this.f67330ks == 1 ? 1 : 2);
                int i3 = this.f67330ks;
                if (i3 != -1) {
                    jSONObject2.put("webview_state", i3);
                }
            } catch (JSONException unused2) {
            }
            m59969tN("PL_sdk_page_show", jSONObject2);
        }
        if (this.f67335mn != -1 && !this.f67353zl && !this.f67315dc) {
            this.f67315dc = true;
        }
        if (this.f67353zl) {
            this.f67340pq = System.currentTimeMillis();
        } else if (this.f67340pq != -1) {
            this.Cfr += System.currentTimeMillis() - this.f67340pq;
            this.f67340pq = -1L;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("viewStatus", this.f67353zl);
            YFl(C14170v8.g.f104089U, jSONObject3);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "setViewable error", th);
        }
        if (this.f67353zl) {
            m59963pq();
        } else {
            m59960mn();
        }
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public JSONObject m59968tN() {
        return this.f67350yn;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: tN */
    public void m59969tN(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.f67321iY && this.fIu > 0) {
                this.f67321iY = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.f67313cC ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.f67353zl);
            jSONObject.put("playable_session_id", this.aIu);
            int i3 = this.f67324in;
            if (i3 == 0) {
                if (this.uGS != YFl.LAND_PAGE && !YoT(this.ECi)) {
                    m59929ZU();
                }
                jSONObject.put("playable_url", this.ECi);
            } else if (i3 == 3 || i3 == 4) {
                jSONObject.put("playable_url", AlY(this.JGG, this.f67338oa));
            } else if (i3 == 1 || i3 == 2) {
                jSONObject.put("playable_url", m59933tN(this.f67294JB, this.f67306Uv));
            }
            jSONObject.put("playable_full_url", this.f67349xg);
            jSONObject.put("playable_replay_count", this.f67288Bh);
            jSONObject.put("playable_is_prerender", this.toy);
            jSONObject.put("playable_is_preload", this.f67321iY);
            jSONObject.put("playable_render_type", this.f67324in);
            jSONObject.put("playable_scenes_type", this.uGS.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.f67294JB) ? "" : this.f67294JB);
            if (!TextUtils.isEmpty(this.f67306Uv)) {
                str2 = this.f67306Uv;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.JGG);
            jSONObject.put("playable_minigamelite_schema", this.f67338oa);
            jSONObject.put("playable_is_debug", this.f67348ww);
            jSONObject.put("playable_retry_count", this.f67298Ld);
            jSONObject.put("playable_enter_from", this.Cqy);
            jSONObject.put("playable_sequence", this.f67307VB);
            jSONObject.put("playable_current_section", this.f67296Jc);
            jSONObject.put("is_playable_finish", this.f67302RX);
            jSONObject.put("playable_card_session", this.f67304UI);
            jSONObject.put("playable_video_session", this.f67311ZU);
            jSONObject.put("playable_network_type", rkt());
            jSONObject.put("playable_lynx_version", this.UZM);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put("tag", this.wXo);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.f67314dU.opt(BidResponsedEx.KEY_CID));
            jSONObject2.put("log_extra", this.f67314dU.opt("log_extra"));
            int i4 = this.f67324in;
            if (i4 != -1 && i4 != -2) {
                if (this.f67343rE != null) {
                    List<JSONObject> list = this.TMt;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.TMt.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.f67324in);
                                jSONObjectOptJSONObject.put("playable_url", this.ECi);
                            }
                            this.f67343rE.YFl(jSONObjectOptJSONObject);
                        }
                        this.TMt.clear();
                    }
                    if (this.f67324in == 0 && (this.uGS != YFl.LAND_PAGE || YoT(this.ECi))) {
                        this.f67343rE.YFl(jSONObject);
                        return;
                    } else {
                        if (this.f67324in != 0) {
                            this.f67343rE.YFl(jSONObject);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.TMt == null) {
                this.TMt = new ArrayList();
            }
            this.TMt.add(jSONObject2);
        } catch (Throwable th) {
            DSW.YFl("PlayablePlugin", "reportEvent error", th);
        }
    }

    /* JADX INFO: renamed from: vc */
    public qsH m59970vc(String str) {
        this.wXo = str;
        return this;
    }

    /* JADX INFO: renamed from: vc */
    public String m59971vc() {
        return this.f67337ni;
    }

    /* JADX INFO: renamed from: vc */
    public void m59972vc(JSONObject jSONObject) {
        m59948Sg(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    /* JADX INFO: renamed from: vc */
    public void m59973vc(boolean z2) {
        this.f67313cC = z2;
    }

    /* JADX INFO: renamed from: wN */
    public qsH m59974wN(String str) {
        this.dBO = str;
        return this;
    }

    /* JADX INFO: renamed from: wN */
    public qsH m59975wN(boolean z2) {
        this.f67325iv = z2;
        return this;
    }

    /* JADX INFO: renamed from: wN */
    public String m59976wN() {
        return this.f67326jz;
    }

    /* JADX INFO: renamed from: wN */
    public void m59977wN(JSONObject jSONObject) {
        this.Vmj = jSONObject;
        this.f67307VB++;
        m59960mn();
        this.qsH.removeCallbacks(this.f67317eT);
        if (this.VOe) {
            this.f67333lu = System.currentTimeMillis();
            this.f67332lL = System.currentTimeMillis();
            this.f67354zz = 0L;
            int i3 = this.f67324in;
            if (i3 == 0) {
                WebView webView = this.f67305UT;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.qO.qsH.10
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            qsH.this.f67354zz = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i3 == 1 || i3 == 2) {
                YFl("playable_stuck_check_ping", new JSONObject());
            }
            this.qsH.postDelayed(this.f67317eT, this.dXO);
        }
    }

    public void wXo() {
        com.bytedance.sdk.openadsdk.p185qO.YFl yFl = this.f67343rE;
        if (yFl != null) {
            yFl.mo58400Sg();
        }
    }

    /* JADX INFO: renamed from: zB */
    public void m59978zB() {
        this.f67327kA = 0;
        this.SVa = 0;
        this.f67301PT = 0.0f;
        this.f67339pm = 0;
        this.wqc = 0;
        this.JwO = 0;
        this.f67342qf = 0;
        this.HVP = 0;
        this.f67318ep = 0;
        this.f67299Lx = 0;
        this.EAq = 0;
        this.rog = 0;
        this.f67295JT = 0;
    }
}
