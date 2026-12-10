package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.core.InterfaceC5870EH;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.C5983Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.C5988vc;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5989wN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6245lG;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.C6740pq;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6684wN;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.qsH.YFl.C6757Sg;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.qO */
/* JADX INFO: loaded from: classes12.dex */
public class C6766qO extends C6824tN implements InterfaceC5981EH, com.bytedance.sdk.component.adexpress.p116Sg.qsH, com.bytedance.sdk.component.adexpress.dynamic.AlY, com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl, pDU {
    public static int wXo = 500;
    private TTDislikeDialogAbstract AlY;
    private final ViewTreeObserver.OnScrollChangedListener BPI;

    /* JADX INFO: renamed from: Bh */
    private VOe f66873Bh;

    /* JADX INFO: renamed from: Bn */
    private long f66874Bn;
    private String Cfr;
    private com.bytedance.sdk.component.adexpress.p116Sg.rkt Cqy;
    private NjR DSW;

    /* JADX INFO: renamed from: EH */
    protected InterfaceC5987tN f66875EH;

    /* JADX INFO: renamed from: GA */
    protected boolean f66876GA;

    /* JADX INFO: renamed from: GS */
    private com.bytedance.sdk.openadsdk.core.tN.AlY.YFl f66877GS;

    /* JADX INFO: renamed from: Ga */
    protected C5983Sg f66878Ga;
    private int Hjb;

    /* JADX INFO: renamed from: Jc */
    private com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.AlY f66879Jc;

    /* JADX INFO: renamed from: Ld */
    private List<InterfaceC5985nc> f66880Ld;

    /* JADX INFO: renamed from: Ne */
    public boolean f66881Ne;
    protected String NjR;

    /* JADX INFO: renamed from: RX */
    private C6683tN f66882RX;
    private String Sco;

    /* JADX INFO: renamed from: Sg */
    private int f66883Sg;

    /* JADX INFO: renamed from: UI */
    private final AtomicBoolean f66884UI;
    public com.bytedance.sdk.openadsdk.AlY.DSW UZM;

    /* JADX INFO: renamed from: VB */
    private C5988vc f66885VB;
    int VOe;
    private float Vmj;
    protected int Wwa;
    private boolean YFl;

    /* JADX INFO: renamed from: YI */
    long f66886YI;
    public FrameLayout YoT;

    /* JADX INFO: renamed from: ZU */
    private C6767tN f66887ZU;
    protected HashSet<String> aIu;

    /* JADX INFO: renamed from: bZ */
    boolean f66888bZ;
    private InterfaceC5985nc.YFl dGX;
    public com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> dXO;

    /* JADX INFO: renamed from: dd */
    private final SparseArray<AbstractViewOnClickListenerC6640tN.YFl> f66889dd;

    /* JADX INFO: renamed from: eT */
    protected com.bytedance.sdk.openadsdk.core.model.Wwa f66890eT;
    private final Runnable fIu;

    /* JADX INFO: renamed from: hQ */
    private float f66891hQ;

    /* JADX INFO: renamed from: iY */
    private ThemeStatusBroadcastReceiver f66892iY;

    /* JADX INFO: renamed from: ib */
    private C5982GA f66893ib;

    /* JADX INFO: renamed from: in */
    private float f66894in;

    /* JADX INFO: renamed from: ko */
    private final Runnable f66895ko;

    /* JADX INFO: renamed from: lG */
    boolean f66896lG;

    /* JADX INFO: renamed from: lL */
    private float f66897lL;

    /* JADX INFO: renamed from: lu */
    private boolean f66898lu;

    /* JADX INFO: renamed from: mB */
    private wXo f66899mB;

    /* JADX INFO: renamed from: mn */
    private InterfaceC6225wN f66900mn;

    /* JADX INFO: renamed from: nc */
    protected AdSlot f66901nc;
    protected boolean pDU;

    /* JADX INFO: renamed from: pq */
    private float f66902pq;

    /* JADX INFO: renamed from: qO */
    protected String f66903qO;
    protected final Context qsH;
    protected boolean rkt;

    /* JADX INFO: renamed from: tN */
    private C6947tN f66904tN;

    /* JADX INFO: renamed from: tQ */
    private com.bytedance.sdk.component.adexpress.p116Sg.NjR f66905tQ;
    private com.bytedance.sdk.openadsdk.core.p174tN.DSW uGS;

    /* JADX INFO: renamed from: vc */
    private qsH f66906vc;

    /* JADX INFO: renamed from: wN */
    private PAGExpressAdWrapperListener f66907wN;

    /* JADX INFO: renamed from: zB */
    private String f66908zB;

    /* JADX INFO: renamed from: zG */
    private final Runnable f66909zG;

    /* JADX INFO: renamed from: zz */
    private float f66910zz;

    public C6766qO(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, AdSlot adSlot, String str) {
        super(context);
        this.YFl = true;
        this.f66883Sg = 0;
        this.NjR = "embeded_ad";
        this.Cfr = null;
        this.pDU = false;
        this.rkt = false;
        this.f66896lG = true;
        this.Wwa = -1;
        this.f66908zB = "";
        this.f66881Ne = false;
        this.f66898lu = true;
        this.VOe = -1;
        this.UZM = new com.bytedance.sdk.openadsdk.AlY.DSW();
        this.f66886YI = 0L;
        this.f66884UI = new AtomicBoolean(false);
        this.BPI = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                C6766qO c6766qO = C6766qO.this;
                if (c6766qO.f66896lG) {
                    c6766qO.wXo();
                    C6766qO c6766qO2 = C6766qO.this;
                    c6766qO2.removeCallbacks(c6766qO2.f66909zG);
                    C6766qO c6766qO3 = C6766qO.this;
                    c6766qO3.postDelayed(c6766qO3.f66909zG, 500L);
                }
            }
        };
        this.f66909zG = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.2
            @Override // java.lang.Runnable
            public void run() {
                if (!C6740pq.YFl(C6766qO.this, 0, 5)) {
                    C6766qO.this.m59584wN(8);
                } else {
                    C6766qO c6766qO = C6766qO.this;
                    c6766qO.m59584wN(c6766qO.getVisibility());
                }
            }
        };
        this.f66895ko = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.3
            @Override // java.lang.Runnable
            public void run() {
                C6766qO.this.m59584wN(0);
            }
        };
        this.fIu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.4
            @Override // java.lang.Runnable
            public void run() {
                C6766qO.this.m59584wN(8);
            }
        };
        this.Hjb = 8;
        this.f66889dd = new SparseArray<>();
        this.f66897lL = -1.0f;
        this.f66910zz = -1.0f;
        this.Vmj = -1.0f;
        this.f66894in = -1.0f;
        this.f66874Bn = 0L;
        this.NjR = str;
        this.qsH = context;
        this.f66890eT = wwa;
        this.f66901nc = adSlot;
        this.f66881Ne = false;
        mo58303vc();
    }

    public C6766qO(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, AdSlot adSlot, String str, boolean z2, boolean z3) {
        super(context);
        this.YFl = true;
        this.f66883Sg = 0;
        this.NjR = "embeded_ad";
        this.Cfr = null;
        this.pDU = false;
        this.rkt = false;
        this.f66896lG = true;
        this.Wwa = -1;
        this.f66908zB = "";
        this.f66881Ne = false;
        this.f66898lu = true;
        this.VOe = -1;
        this.UZM = new com.bytedance.sdk.openadsdk.AlY.DSW();
        this.f66886YI = 0L;
        this.f66884UI = new AtomicBoolean(false);
        this.BPI = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                C6766qO c6766qO = C6766qO.this;
                if (c6766qO.f66896lG) {
                    c6766qO.wXo();
                    C6766qO c6766qO2 = C6766qO.this;
                    c6766qO2.removeCallbacks(c6766qO2.f66909zG);
                    C6766qO c6766qO3 = C6766qO.this;
                    c6766qO3.postDelayed(c6766qO3.f66909zG, 500L);
                }
            }
        };
        this.f66909zG = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.2
            @Override // java.lang.Runnable
            public void run() {
                if (!C6740pq.YFl(C6766qO.this, 0, 5)) {
                    C6766qO.this.m59584wN(8);
                } else {
                    C6766qO c6766qO = C6766qO.this;
                    c6766qO.m59584wN(c6766qO.getVisibility());
                }
            }
        };
        this.f66895ko = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.3
            @Override // java.lang.Runnable
            public void run() {
                C6766qO.this.m59584wN(0);
            }
        };
        this.fIu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.4
            @Override // java.lang.Runnable
            public void run() {
                C6766qO.this.m59584wN(8);
            }
        };
        this.Hjb = 8;
        this.f66889dd = new SparseArray<>();
        this.f66897lL = -1.0f;
        this.f66910zz = -1.0f;
        this.Vmj = -1.0f;
        this.f66894in = -1.0f;
        this.f66874Bn = 0L;
        this.NjR = str;
        this.qsH = context;
        this.f66890eT = wwa;
        this.f66901nc = adSlot;
        this.f66881Ne = z2;
        this.f66898lu = z3;
        mo58303vc();
    }

    private void DSW() {
        com.bytedance.sdk.openadsdk.core.model.Wwa.YFl yFlMo59327lu = this.f66890eT.mo59327lu();
        if (!TextUtils.equals(this.NjR, "embeded_ad") || yFlMo59327lu == null) {
            return;
        }
        String strYoT = yFlMo59327lu.YoT();
        if (TextUtils.isEmpty(strYoT)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strYoT);
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.f66902pq = iOptInt2;
            this.f66891hQ = iOptInt;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Ne */
    private boolean m59571Ne() {
        return com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.f66890eT);
    }

    private boolean UZM() {
        return TextUtils.equals(this.NjR, "fullscreen_interstitial_ad") || TextUtils.equals(this.NjR, "rewarded_video") || TextUtils.equals("open_ad", this.NjR) || VOe.m59549Sg(this.NjR) || TextUtils.equals(this.NjR, "embeded_ad");
    }

    private void VOe() {
        List<InterfaceC5985nc> list = this.f66880Ld;
        if (list == null) {
            return;
        }
        Iterator<InterfaceC5985nc> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void Wwa() {
        this.f66883Sg = this.f66890eT.UZM();
        try {
            m59575qO();
            aIu();
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NativeExpressView", "NativeExpressView dynamicRender fail", e3);
        }
        boolean z2 = this.f66890eT.mo59286YI() == 1;
        this.YFl = z2;
        if (z2) {
            C5988vc c5988vc = new C5988vc(this.qsH, this.f66893ib, new aIu(this, this.f66892iY, this.f66893ib));
            this.f66885VB = c5988vc;
            this.f66880Ld.add(c5988vc);
        }
        Objects.toString(this.f66880Ld);
        this.dGX = new com.bytedance.sdk.component.adexpress.p116Sg.YoT(this.f66880Ld, this.f66905tQ);
    }

    public static JSONObject YFl(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put(TtmlNode.LEFT, iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private void aIu() {
        com.bytedance.sdk.openadsdk.core.p175vc.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.core.p175vc.YFl.YFl();
        int i3 = this.f66883Sg;
        if (i3 == 3) {
            com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW dsw = new com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW();
            Context applicationContext = this.qsH.getApplicationContext();
            C5982GA c5982ga = this.f66893ib;
            ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.f66892iY;
            boolean z2 = this.f66881Ne;
            C5983Sg c5983Sg = new C5983Sg(applicationContext, c5982ga, themeStatusBroadcastReceiver, z2, dsw, this, yFl, new C6768vc(this.qsH, themeStatusBroadcastReceiver, z2, dsw, c5982ga, yFl));
            this.f66878Ga = c5983Sg;
            this.f66880Ld.add(c5983Sg);
            return;
        }
        if (i3 == 7) {
            C6683tN c6683tN = new C6683tN(this.qsH, this.f66890eT, this.f66881Ne, (com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl) this.f66893ib, this);
            this.f66882RX = c6683tN;
            com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.AlY alY = new com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.AlY(this.qsH, c6683tN, this, this.f66893ib);
            this.f66879Jc = alY;
            this.f66880Ld.add(alY);
            return;
        }
        if (i3 == 10) {
            com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.AlY(this.qsH, new C6684wN(this.qsH, this.f66890eT, this.f66881Ne, (com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl) this.f66893ib, this), this, this.f66893ib);
            this.f66879Jc = alY2;
            this.f66880Ld.add(alY2);
            return;
        }
        VOe vOe = new VOe(this.qsH, this.f66893ib, this.f66892iY, this.f66900mn, this.f66890eT);
        this.f66873Bh = vOe;
        com.bytedance.sdk.component.adexpress.p116Sg.rkt rktVar = new com.bytedance.sdk.component.adexpress.p116Sg.rkt(this.qsH, this.f66893ib, vOe, this);
        this.Cqy = rktVar;
        this.f66880Ld.add(rktVar);
    }

    /* JADX INFO: renamed from: bZ */
    private void m59573bZ() {
        List<InterfaceC5985nc> list = this.f66880Ld;
        if (list == null) {
            return;
        }
        Iterator<InterfaceC5985nc> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private int getAdSlotType() {
        String str = this.NjR;
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }

    /* JADX INFO: renamed from: lG */
    private void m59574lG() {
        if (this.f66890eT.mo59283Uv() == 1 && this.f66890eT.mo59368yn()) {
            C5988vc c5988vc = new C5988vc(this.qsH, this.f66893ib, new aIu(this, this.f66892iY, this.f66893ib));
            this.f66885VB = c5988vc;
            this.f66880Ld.add(c5988vc);
            this.dGX = new com.bytedance.sdk.component.adexpress.p116Sg.YoT(this.f66880Ld, this.f66905tQ);
            return;
        }
        if (UZM()) {
            Wwa();
            return;
        }
        try {
            m59575qO();
            VOe vOe = new VOe(this.qsH, this.f66893ib, this.f66892iY, this.f66900mn, this.f66890eT);
            this.f66873Bh = vOe;
            com.bytedance.sdk.component.adexpress.p116Sg.rkt rktVar = new com.bytedance.sdk.component.adexpress.p116Sg.rkt(this.qsH, this.f66893ib, vOe, this);
            this.Cqy = rktVar;
            this.f66880Ld.add(rktVar);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("NativeExpressView", "NativeExpressView dynamicRender fail", e3);
        }
        C5988vc c5988vc2 = new C5988vc(this.qsH, this.f66893ib, new aIu(this, this.f66892iY, this.f66893ib));
        this.f66885VB = c5988vc2;
        this.f66880Ld.add(c5988vc2);
        this.dGX = new com.bytedance.sdk.component.adexpress.p116Sg.YoT(this.f66880Ld, this.f66905tQ);
    }

    /* JADX INFO: renamed from: qO */
    private void m59575qO() {
        if (com.bytedance.sdk.openadsdk.core.pDU.m59525wN()) {
            return;
        }
        YoT.YFl();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    private void rkt() {
        long jOptLong;
        boolean z2;
        C5982GA.YFl yFl;
        C6245lG c6245lG = new C6245lG(1, this.NjR, this.f66890eT);
        this.f66900mn = c6245lG;
        this.f66905tQ = new C6745GA(c6245lG, this.NjR, this.f66890eT, this.Cfr);
        final boolean zMo59330mB = this.f66890eT.mo59330mB();
        try {
            com.bytedance.sdk.openadsdk.core.model.Wwa.YFl yFlMo59327lu = this.f66890eT.mo59327lu();
            if (yFlMo59327lu != null) {
                String strM59390eT = yFlMo59327lu.m59390eT();
                if (TextUtils.isEmpty(strM59390eT)) {
                    jOptLong = 0;
                } else {
                    jOptLong = new JSONObject(strM59390eT).optLong("render_delay_time");
                }
            } else {
                jOptLong = 0;
            }
        } catch (Exception unused) {
        }
        try {
            z2 = !com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.f66890eT) && C6707lG.AlY().mo59626GA(this.Cfr) == 1;
            try {
                if (!com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().pDU(this.Cfr) || this.f66890eT.rkt() == 5 || this.f66890eT.rkt() == 6 || this.f66890eT.JGG() == 3) {
                    z2 = true;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            z2 = false;
        }
        long jMin = Math.min(Math.max(jOptLong, 0L), 10000L);
        int renderTimeout = getRenderTimeout();
        double dM55713H = this.f66890eT.BPI() != null ? this.f66890eT.BPI().m55713H() * ((double) this.f66890eT.BPI().m55727h()) : 0.0d;
        int i3 = this.VOe;
        this.f66888bZ = i3 != -1 && i3 < ((int) dM55713H);
        if (C6700tN.YFl(this.f66890eT) || C6700tN.m59135Sg(this.f66890eT)) {
            com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl.C28305YFl c28305YFl = new com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl.C28305YFl();
            if (C6700tN.YFl(this.f66890eT)) {
                c28305YFl.YFl(C6700tN.YFl(this.f66890eT, this.NjR));
            }
            c28305YFl.YFl((InterfaceC5870EH) this.f66905tQ);
            c28305YFl.YFl(this.f66891hQ);
            c28305YFl.m59104Sg(this.f66902pq);
            yFl = c28305YFl;
        } else {
            yFl = new C5982GA.YFl();
        }
        yFl.m56979wN(zMo59330mB);
        yFl.YFl(this.NjR).m56971Sg(this.f66890eT.mo59374zz()).m56974tN(this.f66890eT.mo59299cC()).AlY(this.f66890eT.uGS()).YFl(this.f66905tQ).AlY(this.f66890eT.mo59262Lx()).YFl(renderTimeout).m56972Sg(this.f66890eT.Gnp()).m56975tN(this.f66898lu).m56970Sg(this.f66890eT.dXO()).YFl(jMin).m56973tN(this.f66890eT.mo59320ko()).YFl(C6757Sg.YFl(this.f66890eT)).AlY(z2).m56977wN(this.VOe).YFl(this.f66888bZ).YFl(dM55713H).m56976vc(com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().AfY()).YFl(new InterfaceC5989wN() { // from class: com.bytedance.sdk.openadsdk.core.qsH.qO.5
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5989wN
            public JSONObject YFl() {
                C6766qO c6766qO = C6766qO.this;
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa = c6766qO.f66890eT;
                if (wwa == null) {
                    c6766qO.f66908zB = "material is null";
                    return null;
                }
                if (zMo59330mB) {
                    c6766qO.f66899mB = new wXo();
                    float f3 = C6766qO.this.f66891hQ;
                    float f4 = C6766qO.this.f66902pq;
                    C6766qO c6766qO2 = C6766qO.this;
                    JSONObject jSONObjectYFl = C6757Sg.YFl(f3, f4, c6766qO2.pDU, c6766qO2.f66890eT, c6766qO2.f66899mB);
                    C6766qO.this.f66908zB = C6757Sg.YFl();
                    return jSONObjectYFl;
                }
                if (!C6700tN.YFl(wwa)) {
                    float f5 = C6766qO.this.f66891hQ;
                    float f6 = C6766qO.this.f66902pq;
                    C6766qO c6766qO3 = C6766qO.this;
                    JSONObject jSONObjectYFl2 = C6757Sg.YFl(f5, f6, c6766qO3.pDU, c6766qO3.f66890eT);
                    C6766qO.this.YFl(jSONObjectYFl2);
                    return jSONObjectYFl2;
                }
                C6766qO.this.f66899mB = new wXo();
                C6766qO c6766qO4 = C6766qO.this;
                JSONObject jSONObjectYFl3 = C6700tN.YFl(c6766qO4.f66890eT, c6766qO4.f66899mB);
                C6766qO.this.f66908zB = C6700tN.YFl();
                return jSONObjectYFl3;
            }
        });
        YFl(yFl);
        this.f66893ib = yFl.YFl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wXo() {
        if (this.f66884UI.get()) {
            this.UZM.YFl(System.currentTimeMillis(), C6740pq.YFl(this));
        }
    }

    public int AlY() {
        return 0;
    }

    /* JADX INFO: renamed from: EH */
    public boolean m59578EH() {
        return this.f66884UI.get();
    }

    /* JADX INFO: renamed from: GA */
    public boolean m59579GA() {
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        return alY != null && alY.mo56938tN() == 1;
    }

    public void NjR() {
        if (this.f66890eT == null) {
            return;
        }
        this.f66886YI = SystemClock.elapsedRealtime();
        if (this.f66890eT.mo59290ZS()) {
            C6767tN c6767tN = this.f66887ZU;
            if (c6767tN == null) {
                mo56940a_(106);
                return;
            } else {
                c6767tN.YFl((InterfaceC5981EH) this);
                this.f66887ZU.YFl();
                return;
            }
        }
        this.f66900mn.YFl();
        InterfaceC5985nc.YFl yFl = this.dGX;
        if (yFl != null) {
            yFl.YFl(this);
        }
        try {
            this.dGX.YFl();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58301Sg() {
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58533Sg(int i3) {
    }

    /* JADX INFO: renamed from: Sg */
    protected void m59580Sg(int i3, int i4) {
        int iMin;
        if (TextUtils.equals(this.NjR, "banner_ad")) {
            return;
        }
        int i5 = this.VOe;
        int i6 = ((i4 < i5 || i5 < 0 || !(this.f66888bZ || TextUtils.equals(this.NjR, "open_ad"))) && !((i3 == 0 && TextUtils.equals(this.NjR, "open_ad")) || AlY() == 5)) ? 0 : 1;
        if (i4 <= this.VOe) {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66890eT;
            iMin = (wwa == null || wwa.BPI() == null) ? this.VOe - i4 : (int) (Math.min(this.VOe, this.f66890eT.BPI().m55713H() * ((double) this.f66890eT.BPI().m55727h())) - ((double) i4));
        } else {
            iMin = 0;
        }
        C5983Sg c5983Sg = this.f66878Ga;
        if (c5983Sg != null && c5983Sg.m56989Sg() != null) {
            this.f66878Ga.m56989Sg().setTime(String.valueOf(i3), i6, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY instanceof C6683tN) {
            ((C6683tN) alY).setTime(String.valueOf(i3), i6, iMin, false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59581Sg(int i3, String str) {
        C6706hQ c6706hQRkt;
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY == null || !(alY instanceof VOe) || (c6706hQRkt = ((VOe) alY).rkt()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i3);
            jSONObject.put("flag", str);
            c6706hQRkt.YFl("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public JSONObject YFl(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (!(this.dXO instanceof VOe)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (wwa != null) {
                if (wwa.mo59327lu() != null && wwa.mo59327lu().pDU()) {
                    jSONObject.put("engine_version", wwa.mo59327lu().m59387GA());
                } else if (wwa.mo59280UI() != null) {
                    jSONObject.put("engine_version", "v3");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
        } catch (Exception e3) {
            e3.getMessage();
        }
        return jSONObject;
    }

    public void YFl() {
    }

    public void YFl(int i3) {
    }

    public void YFl(int i3, String str) {
    }

    public void YFl(int i3, boolean z2, boolean z3) {
        this.f66896lG = z2;
        removeCallbacks(this.fIu);
        removeCallbacks(this.f66895ko);
        if (i3 == 0) {
            if (z3) {
                this.f66895ko.run();
                return;
            } else {
                postDelayed(this.f66895ko, 50L);
                return;
            }
        }
        if (z3) {
            this.fIu.run();
        } else {
            postDelayed(this.fIu, 50L);
        }
    }

    public void YFl(View view, int i3, InterfaceC6075tN interfaceC6075tN) {
        View view2;
        com.bytedance.sdk.openadsdk.utils.aIu.YFl("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i3));
        if (i3 == -1 || interfaceC6075tN == null) {
            return;
        }
        HashMap map = new HashMap();
        if (C6711Ne.m59219tN(this.f66890eT)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.pDU pdu = (com.bytedance.sdk.openadsdk.core.model.pDU) interfaceC6075tN;
        qsH qsh = this.f66906vc;
        if (qsh != null) {
            qsh.AlY(getDynamicShowType());
            this.f66906vc.YFl(map);
        }
        NjR njR = this.DSW;
        if (njR != null) {
            njR.AlY(getDynamicShowType());
            this.DSW.YFl(map);
        }
        float f3 = pdu.YFl;
        float f4 = pdu.f66755Sg;
        float f5 = pdu.f66759tN;
        float f6 = pdu.AlY;
        boolean z2 = pdu.f66753EH;
        SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray = pdu.pDU;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.f66889dd;
        }
        SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray2 = sparseArray;
        String str = pdu.f66756eT;
        JSONObject jSONObjectYFl = null;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectYFl = view != this ? YFl(view) : null;
            view2 = view;
        }
        pdu.YoT = i3;
        if (jSONObjectYFl != null && pdu.f66754GA == null) {
            pdu.f66754GA = jSONObjectYFl;
        }
        switch (i3) {
            case 1:
                FrameLayout frameLayout = this.YoT;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66890eT;
                if (wwa == null || wwa.Wwa() != 1 || z2) {
                    NjR njR2 = this.DSW;
                    if (njR2 != null) {
                        njR2.YFl(pdu);
                        this.DSW.YFl(str);
                        this.DSW.YFl(view2, f3, f4, f5, f6, sparseArray2, z2);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.f66907wN;
                    if (pAGExpressAdWrapperListener != null && !pdu.Wwa) {
                        pAGExpressAdWrapperListener.onAdClicked();
                        break;
                    }
                }
                break;
            case 2:
                if (pdu.rkt > 0) {
                    C6708mn.YFl(true);
                }
                qsH qsh2 = this.f66906vc;
                if (qsh2 != null) {
                    qsh2.YFl(pdu);
                    this.f66906vc.YFl(str);
                    this.f66906vc.YFl(view2, f3, f4, f5, f6, sparseArray2, z2);
                }
                PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.f66907wN;
                if (pAGExpressAdWrapperListener2 != null && !pdu.Wwa) {
                    pAGExpressAdWrapperListener2.onAdClicked();
                }
                C6708mn.YFl(false);
                C6287wN.YFl(this.f66890eT, 9);
                break;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.AlY;
                if (tTDislikeDialogAbstract == null) {
                    C6947tN c6947tN = this.f66904tN;
                    if (c6947tN == null) {
                        TTDelegateActivity.YFl(this.f66890eT, this.Sco);
                    } else {
                        c6947tN.YFl();
                    }
                } else {
                    tTDislikeDialogAbstract.show();
                }
                break;
            case 4:
                FrameLayout frameLayout2 = this.YoT;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.f66890eT;
                if (wwa2 == null || wwa2.Wwa() != 1 || z2) {
                    Sco.m60126tN(this.f66890eT);
                    if ("embeded_ad".equals(this.NjR) && m59571Ne() && !this.f66876GA && Sco.m60126tN(this.f66890eT)) {
                        qsH qsh3 = this.f66906vc;
                        if (qsh3 != null) {
                            qsh3.YFl(pdu);
                            this.f66906vc.YFl(str);
                            this.f66906vc.YFl(view2, f3, f4, f5, f6, sparseArray2, z2);
                        }
                    } else {
                        NjR njR3 = this.DSW;
                        if (njR3 != null) {
                            njR3.YFl(pdu);
                            this.DSW.YFl(str);
                            this.DSW.YFl(view2, f3, f4, f5, f6, sparseArray2, z2);
                        }
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.f66907wN;
                    if (pAGExpressAdWrapperListener3 != null && !pdu.Wwa) {
                        pAGExpressAdWrapperListener3.onAdClicked();
                        break;
                    }
                }
                break;
            case 5:
                YFl(!this.f66881Ne);
                break;
            case 6:
                YFl();
                break;
            case 7:
                TTWebsiteActivity.YFl(this.qsH, this.f66890eT, this.NjR);
                break;
        }
    }

    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY, com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
        this.f66884UI.set(true);
        this.dXO = alY;
        if (this.Hjb != getWindowVisibility()) {
            m59584wN(getWindowVisibility());
        }
        alY.mo56938tN();
        if (alY.mo56938tN() == 3 && (wwa = this.f66890eT) != null && wwa.rkt() == 1) {
            this.f66890eT.mo59273Sg(0);
        }
        if (alY.mo56938tN() != 1) {
            View viewMo56939wN = alY.mo56939wN();
            if (viewMo56939wN.getParent() != null) {
                ((ViewGroup) viewMo56939wN.getParent()).removeView(viewMo56939wN);
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                arrayList.add(getChildAt(i3));
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (arrayList.get(i4) instanceof com.bytedance.sdk.component.NjR.AlY) {
                    removeView((View) arrayList.get(i4));
                }
            }
            addView(alY.mo56939wN());
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.f66890eT;
        if (wwa2 != null) {
            C6897tN.YFl(wwa2.m59384Sg(), this.f66886YI, this.NjR, alY.mo56938tN());
        }
        com.bytedance.sdk.component.adexpress.p116Sg.NjR njR = this.f66905tQ;
        if (njR != null) {
            ((C6745GA) njR).m59545eT();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.f66907wN;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) pdu.AlY(), (float) pdu.m57007wN());
        }
        if (YFl(pdu)) {
            C6287wN.YFl(this, this.f66890eT, mo58565tN(getDynamicShowType()));
        }
        wXo wxo = this.f66899mB;
        if (wxo != null) {
            wxo.YFl(this.f66890eT, this.NjR);
        }
    }

    protected void YFl(C5982GA.YFl yFl) {
    }

    protected void YFl(JSONObject jSONObject) {
    }

    public void YFl(boolean z2) {
    }

    protected boolean YFl(com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        return true;
    }

    public void YoT() {
        try {
            FrameLayout frameLayout = this.YoT;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.YoT);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH
    /* JADX INFO: renamed from: a_ */
    public void mo56940a_(int i3) {
        com.bytedance.sdk.component.adexpress.p116Sg.NjR njR = this.f66905tQ;
        if (njR != null) {
            if (!this.YFl) {
                njR.qsH();
            }
            this.f66905tQ.NjR();
            ((C6745GA) this.f66905tQ).m59545eT();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.f66907wN;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.qsH.YFl(i3), i3);
        }
        wXo wxo = this.f66899mB;
        if (wxo != null) {
            wxo.YFl(this.f66890eT, this.NjR);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i3;
        qsH qsh = this.f66906vc;
        if (qsh != null) {
            qsh.m58957Sg(motionEvent.getDeviceId());
            this.f66906vc.YFl(motionEvent.getSource());
            this.f66906vc.m58959tN(motionEvent.getToolType(0));
        }
        NjR njR = this.DSW;
        if (njR != null) {
            njR.m58957Sg(motionEvent.getDeviceId());
            this.DSW.YFl(motionEvent.getSource());
            this.DSW.m58959tN(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f66897lL = motionEvent.getRawX();
            this.f66910zz = motionEvent.getRawY();
            this.f66874Bn = System.currentTimeMillis();
            i3 = 0;
        } else if (actionMasked == 1) {
            i3 = 3;
        } else if (actionMasked != 2) {
            i3 = actionMasked != 3 ? -1 : 4;
        } else {
            this.Vmj += Math.abs(motionEvent.getX() - this.f66897lL);
            this.f66894in += Math.abs(motionEvent.getY() - this.f66910zz);
            this.f66897lL = motionEvent.getX();
            this.f66910zz = motionEvent.getY();
            i3 = (System.currentTimeMillis() - this.f66874Bn <= 200 || (this.Vmj <= 8.0f && this.f66894in <= 8.0f)) ? 2 : 1;
        }
        SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray = this.f66889dd;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC6640tN.YFl(i3, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: eT */
    public void m59582eT() {
        try {
            C6767tN c6767tN = this.f66887ZU;
            if (c6767tN != null) {
                c6767tN.m59590Sg();
            }
            pDU();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<InterfaceC5985nc> list = this.f66880Ld;
            if (list != null) {
                Iterator<InterfaceC5985nc> it = list.iterator();
                while (it.hasNext()) {
                    it.next().YFl();
                }
            }
            C6287wN.YFl(this.f66890eT);
            this.f66904tN = null;
            this.AlY = null;
            this.f66901nc = null;
            this.f66890eT = null;
            this.f66907wN = null;
            this.f66906vc = null;
            this.f66875EH = null;
            this.DSW = null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("NativeExpressView", "detach error", th);
        }
    }

    public com.bytedance.sdk.openadsdk.AlY.DSW getAdShowTime() {
        return this.UZM;
    }

    public C6767tN getBrandBannerController() {
        return this.f66887ZU;
    }

    public qsH getClickCreativeListener() {
        return this.f66906vc;
    }

    public NjR getClickListener() {
        return this.DSW;
    }

    public String getClosedListenerKey() {
        return this.Sco;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY != null) {
            return alY.mo56938tN();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.f66902pq).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.f66891hQ).intValue();
    }

    public C6706hQ getJsObject() {
        VOe vOe = this.f66873Bh;
        if (vOe != null) {
            return vOe.rkt();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        C6765nc c6765ncM59556EH;
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (!(alY instanceof VOe) || (c6765ncM59556EH = ((VOe) alY).m59556EH()) == null) {
            return 0;
        }
        return c6765ncM59556EH.YFl();
    }

    protected int getRenderTimeout() {
        return C6707lG.AlY().mo59629Ga();
    }

    public String getUgenTemplateErrorReason() {
        return this.f66908zB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.p174tN.DSW dsw = this.uGS;
        if (dsw != null) {
            return dsw.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.NjR.AlY getWebView() {
        VOe vOe = this.f66873Bh;
        if (vOe == null) {
            return null;
        }
        return vOe.YFl();
    }

    /* JADX INFO: renamed from: nc */
    public void m59583nc() {
        VOe vOe = this.f66873Bh;
        if (vOe == null || vOe.mo56939wN() == null) {
            return;
        }
        this.f66873Bh.mo57404vc();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        wXo();
        VOe();
        com.bytedance.sdk.component.utils.YoT.YFl("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.BPI);
        com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().YFl(this.Sco, this.f66877GS);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.BPI);
        com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58925vc(this.Sco);
        m59573bZ();
        com.bytedance.sdk.component.utils.YoT.YFl("webviewpool", "onDetachedFromWindow===");
        YFl(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.YoT.YFl("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        wXo();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.YoT.YFl("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z2 ? getVisibility() : 8);
        }
        wXo();
        if (z2) {
            C6287wN.YFl(this.f66890eT, 4);
        } else {
            C6287wN.YFl(this.f66890eT, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        YFl(i3, true, false);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void onvideoComplate() {
    }

    public void pDU() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66890eT;
        if (wwa == null || wwa.mo59235Af() == null || this.f66890eT.mo59235Af().YFl() == null) {
            return;
        }
        this.f66890eT.mo59235Af().YFl().m58993wN(getVideoProgress());
    }

    public void qsH() {
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY instanceof VOe) {
            if (alY == null) {
                return;
            } else {
                ((VOe) alY).qsH();
            }
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66890eT;
        if (wwa == null || wwa.mo59235Af() == null || this.f66890eT.mo59235Af().YFl() == null) {
            return;
        }
        this.f66890eT.mo59235Af().YFl().YFl(0L);
    }

    public void setBackupListener(InterfaceC5987tN interfaceC5987tN) {
        this.f66875EH = interfaceC5987tN;
        C5988vc c5988vc = this.f66885VB;
        if (c5988vc != null) {
            c5988vc.YFl(interfaceC5987tN);
        }
    }

    public void setBannerClickClosedListener(com.bytedance.sdk.openadsdk.core.tN.AlY.YFl yFl) {
        this.f66877GS = yFl;
    }

    public void setClickCreativeListener(qsH qsh) {
        this.f66906vc = qsh;
        if (qsh != null) {
            qsh.YFl((com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl) this);
        }
    }

    public void setClickListener(NjR njR) {
        this.DSW = njR;
    }

    public void setClosedListenerKey(String str) {
        this.Sco = str;
        C6767tN c6767tN = this.f66887ZU;
        if (c6767tN != null) {
            c6767tN.YFl(str);
        }
    }

    public void setDislike(C6947tN c6947tN) {
        YFl yFl;
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY != null && (alY instanceof aIu) && (yFl = (YFl) alY.mo56939wN()) != null) {
            yFl.setDislikeInner(c6947tN);
        }
        C6767tN c6767tN = this.f66887ZU;
        if (c6767tN != null) {
            c6767tN.YFl(c6947tN);
        }
        this.f66904tN = c6947tN;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.f66907wN = pAGExpressAdWrapperListener;
        C6767tN c6767tN = this.f66887ZU;
        if (c6767tN != null) {
            c6767tN.YFl(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(InterfaceC6844vc interfaceC6844vc) {
        if (this.f66873Bh != null && getJsObject() != null) {
            getJsObject().YFl(interfaceC6844vc);
        }
        C6683tN c6683tN = this.f66882RX;
        if (c6683tN != null) {
            c6683tN.YFl(interfaceC6844vc);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        YFl yFl;
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY != null && (alY instanceof aIu) && (yFl = (YFl) alY.mo56939wN()) != null) {
            yFl.setDislikeOuter(tTDislikeDialogAbstract);
        }
        C6767tN c6767tN = this.f66887ZU;
        if (c6767tN != null) {
            c6767tN.YFl(tTDislikeDialogAbstract);
        }
        this.AlY = tTDislikeDialogAbstract;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setSoundMute(boolean z2) {
        this.f66881Ne = z2;
        C5983Sg c5983Sg = this.f66878Ga;
        if (c5983Sg != null && c5983Sg.m56989Sg() != null) {
            this.f66878Ga.m56989Sg().setSoundMute(z2);
        }
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if ((alY instanceof C6683tN) && alY.mo56938tN() == 7) {
            ((C6683tN) this.dXO).setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTime(CharSequence charSequence, int i3, int i4, boolean z2) {
        m59580Sg(Integer.parseInt(String.valueOf(charSequence)), i3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTimeUpdate(int i3) {
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.p174tN.DSW dsw) {
        this.uGS = dsw;
    }

    /* JADX INFO: renamed from: tN */
    public long mo58534tN() {
        return 0L;
    }

    /* JADX INFO: renamed from: tN */
    protected C6287wN.YFl mo58565tN(int i3) {
        return new C6287wN.YFl(i3);
    }

    /* JADX INFO: renamed from: vc */
    protected void mo58303vc() {
        this.aIu = new HashSet<>();
        this.f66892iY = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.f66901nc;
        if (adSlot != null) {
            this.f66891hQ = adSlot.getExpressViewAcceptedWidth();
            this.f66902pq = this.f66901nc.getExpressViewAcceptedHeight();
            DSW();
            this.Cfr = this.f66901nc.getCodeId();
            if (TextUtils.equals(this.NjR, "fullscreen_interstitial_ad")) {
                this.VOe = C6707lG.AlY().mo59674qO(this.Cfr);
            } else if (TextUtils.equals(this.NjR, "rewarded_video")) {
                this.VOe = C6707lG.AlY().mo59668nc(this.Cfr);
            } else if (TextUtils.equals(this.NjR, "open_ad")) {
                int iMo59633Ne = C6707lG.AlY().mo59633Ne(this.Cfr);
                this.VOe = iMo59633Ne;
                if (iMo59633Ne < 0) {
                    this.VOe = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.f66890eT.mo59290ZS()) {
            this.f66887ZU = new C6767tN(this.qsH, this, this.f66890eT, this.NjR);
            return;
        }
        rkt();
        this.f66880Ld = new ArrayList();
        m59574lG();
        com.bytedance.sdk.component.adexpress.p116Sg.rkt rktVar = this.Cqy;
        if (rktVar != null) {
            this.f66873Bh = (VOe) rktVar.m57011Sg();
        }
        C6706hQ jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.m59185vc(this.NjR);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void mo58304wN() {
    }

    /* JADX INFO: renamed from: wN */
    public void m59584wN(int i3) {
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY == null || !(alY instanceof VOe)) {
            return;
        }
        ((VOe) alY).YFl(i3);
        this.Hjb = i3;
    }
}
