package com.bytedance.sdk.openadsdk.core.p168eT.AlY;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.NjR.AlY.C5852tN;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.InterfaceC5871GA;
import com.bytedance.adsdk.ugeno.core.NjR;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.AlY;
import com.bytedance.sdk.component.adexpress.p116Sg.DSW;
import com.bytedance.sdk.component.adexpress.p116Sg.pDU;
import com.bytedance.sdk.component.adexpress.p116Sg.qsH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.YFl.C6688Sg;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.AlY.tN */
/* JADX INFO: loaded from: classes.dex */
public class C6683tN implements InterfaceC5871GA, YoT, AlY<View>, com.bytedance.sdk.component.adexpress.dynamic.AlY {
    private static float Cfr = 0.0f;

    /* JADX INFO: renamed from: Ga */
    private static float f66485Ga = 0.0f;
    private static long UZM = 0;

    /* JADX INFO: renamed from: YI */
    private static float f66486YI = 0.0f;
    private static float dXO = 0.0f;

    /* JADX INFO: renamed from: qO */
    protected static int f66487qO = 24;
    protected JSONObject AlY;
    protected FrameLayout DSW;

    /* JADX INFO: renamed from: EH */
    protected float f66488EH;

    /* JADX INFO: renamed from: GA */
    protected float f66489GA;

    /* JADX INFO: renamed from: Ne */
    protected JSONObject f66491Ne;
    protected pDU NjR;

    /* JADX INFO: renamed from: Sg */
    protected Context f66492Sg;
    private DSW VOe;
    protected NjR YFl;
    protected float YoT;
    protected WeakReference<View> aIu;

    /* JADX INFO: renamed from: bZ */
    private final boolean f66493bZ;

    /* JADX INFO: renamed from: eT */
    protected AbstractViewOnTouchListenerC5858Sg f66494eT;

    /* JADX INFO: renamed from: hQ */
    private AlY f66495hQ;

    /* JADX INFO: renamed from: lG */
    protected long f66496lG;

    /* JADX INFO: renamed from: mn */
    private C6766qO f66498mn;
    protected float pDU;

    /* JADX INFO: renamed from: pq */
    private String f66500pq;
    protected qsH qsH;
    protected long rkt;

    /* JADX INFO: renamed from: tN */
    protected AbstractViewOnTouchListenerC5858Sg<View> f66501tN;

    /* JADX INFO: renamed from: vc */
    protected YFl f66502vc;

    /* JADX INFO: renamed from: wN */
    protected Wwa f66503wN;
    protected boolean Wwa = true;
    public SparseArray<AbstractViewOnClickListenerC6640tN.YFl> wXo = new SparseArray<>();

    /* JADX INFO: renamed from: zB */
    private String f66504zB = "";
    private final com.bytedance.sdk.component.qsH.qsH Sco = new com.bytedance.sdk.component.qsH.qsH("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.eT.AlY.tN.1
        @Override // java.lang.Runnable
        public void run() {
            C6683tN c6683tN = C6683tN.this;
            c6683tN.AlY = c6683tN.YFl();
            if (C6683tN.this.f66498mn != null) {
                C6683tN c6683tN2 = C6683tN.this;
                c6683tN2.f66504zB = c6683tN2.f66498mn.getUgenTemplateErrorReason();
            } else {
                C6683tN.this.f66504zB = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.pDU.m59523tN().post(C6683tN.this.f66490GS);
        }
    };

    /* JADX INFO: renamed from: GS */
    private final Runnable f66490GS = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.eT.AlY.tN.2
        @Override // java.lang.Runnable
        public void run() {
            if (C6683tN.this.VOe != null) {
                C6683tN c6683tN = C6683tN.this;
                c6683tN.m59107Sg(c6683tN.VOe);
            }
        }
    };

    /* JADX INFO: renamed from: lu */
    private boolean f66497lu = false;

    /* JADX INFO: renamed from: nc */
    protected AtomicBoolean f66499nc = new AtomicBoolean(false);

    static {
        if (C6707lG.YFl() != null) {
            f66487qO = C6707lG.m59190Sg();
        }
    }

    public C6683tN(Context context, Wwa wwa, boolean z2, YFl yFl, ViewGroup viewGroup) {
        this.f66492Sg = context;
        this.f66493bZ = z2;
        this.YFl = new NjR(context);
        this.f66503wN = wwa;
        this.f66502vc = yFl;
        this.DSW = new FrameLayout(context);
        if (viewGroup instanceof C6766qO) {
            this.f66498mn = (C6766qO) viewGroup;
        }
        this.f66500pq = yFl.AlY();
        JSONObject jSONObjectMo59111Sg = mo59111Sg();
        this.f66491Ne = jSONObjectMo59111Sg;
        this.f66495hQ = new AlY(this.f66492Sg, this.f66503wN, this.f66500pq, jSONObjectMo59111Sg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59107Sg(DSW dsw) {
        this.f66502vc.Cfr().YFl();
        if (this.AlY == null) {
            dsw.YFl(133, "ugen template is null real reason is " + this.f66504zB);
            return;
        }
        if (this.f66491Ne == null) {
            dsw.YFl(133, "ugen data is null");
            return;
        }
        int iAlY = AlY();
        if (iAlY != 0) {
            dsw.YFl(iAlY, "ugen render fail");
            return;
        }
        if (this.f66501tN == null) {
            dsw.YFl(TsExtractor.TS_STREAM_TYPE_DTS, "ugen render error");
            return;
        }
        C6682Sg c6682Sg = new C6682Sg();
        this.NjR = c6682Sg;
        c6682Sg.YFl(true);
        this.NjR.YFl(mo56938tN());
        setSoundMute(this.f66493bZ);
        m59110vc();
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg = this.f66501tN.m56526Sg("video");
        this.f66494eT = abstractViewOnTouchListenerC5858SgM56526Sg;
        if (abstractViewOnTouchListenerC5858SgM56526Sg != 0 && (abstractViewOnTouchListenerC5858SgM56526Sg instanceof C6688Sg)) {
            ((C6682Sg) this.NjR).YFl((FrameLayout) ((C6688Sg) abstractViewOnTouchListenerC5858SgM56526Sg).BPI());
        }
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg2 = this.f66501tN.m56526Sg("feedback");
        AlY alY = this.f66495hQ;
        if (alY != null) {
            alY.YFl();
        }
        if (abstractViewOnTouchListenerC5858SgM56526Sg2 != 0 && abstractViewOnTouchListenerC5858SgM56526Sg2.NjR() != null) {
            this.aIu = new WeakReference<>(abstractViewOnTouchListenerC5858SgM56526Sg2.NjR());
        }
        this.DSW.addView(this.f66501tN.NjR(), new FrameLayout.LayoutParams(this.f66501tN.m56540pq(), this.f66501tN.m56538mn()));
        float fM59101YI = this.f66502vc.m59101YI();
        float fM59100Ga = this.f66502vc.m59100Ga();
        float fM60090tN = C6957GS.m60090tN(this.f66492Sg, fM59101YI);
        float fM60090tN2 = C6957GS.m60090tN(this.f66492Sg, fM59100Ga);
        if (mo56938tN() != 7) {
            this.DSW.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else if (fM59100Ga <= 0.0f) {
            this.DSW.setLayoutParams(new FrameLayout.LayoutParams((int) fM60090tN, -2));
        } else {
            this.DSW.setLayoutParams(new FrameLayout.LayoutParams((int) fM60090tN, (int) fM60090tN2));
        }
        if (fM59100Ga <= 0.0f || fM59101YI <= 0.0f) {
            this.DSW.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iAlY2 = C6957GS.AlY(this.f66492Sg, this.DSW.getMeasuredWidth());
            int iAlY3 = C6957GS.AlY(this.f66492Sg, this.DSW.getMeasuredHeight());
            this.NjR.YFl(iAlY2);
            this.NjR.m56996Sg(iAlY3);
        } else {
            this.NjR.YFl(fM59101YI);
            this.NjR.m56996Sg(fM59100Ga);
        }
        if (this.f66499nc.get()) {
            dsw.YFl(137, "ugen render timeout");
        } else {
            dsw.YFl(this.DSW, this.NjR);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m59108Sg(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        View viewNjR;
        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg = this.f66501tN;
        if (abstractViewOnTouchListenerC5858Sg == null || (abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg("skip")) == 0 || (viewNjR = abstractViewOnTouchListenerC5858SgM56526Sg.NjR()) == null) {
            return;
        }
        int i4 = 0;
        if (!z2 && !z3) {
            i4 = 8;
        }
        viewNjR.setVisibility(i4);
    }

    private void YFl(C5879nc c5879nc) {
        JSONObject jSONObjectAlY;
        boolean zYFl;
        int i3;
        String str;
        AlY alY;
        AlY alY2;
        AlY alY3;
        int i4 = 5;
        boolean z2 = true;
        if (this.qsH == null) {
            return;
        }
        String strOptString = c5879nc.m56597tN().optString("type");
        if ("swiperLeft".equals(strOptString) && (alY3 = this.f66495hQ) != null) {
            alY3.m59098Sg();
            return;
        }
        if ("swiperRight".equals(strOptString) && (alY2 = this.f66495hQ) != null) {
            alY2.m59099tN();
            return;
        }
        if (!"swiperClick".equals(strOptString) || (alY = this.f66495hQ) == null) {
            jSONObjectAlY = null;
            zYFl = false;
            i3 = 0;
        } else {
            zYFl = alY.YFl(c5879nc);
            jSONObjectAlY = this.f66495hQ.AlY();
            i3 = 2;
        }
        strOptString.hashCode();
        switch (strOptString) {
            case "privacy":
                i4 = 7;
                break;
            case "feedback":
                i4 = 3;
                break;
            case "mute":
                break;
            case "skip":
                i4 = 6;
                break;
            case "video":
                i4 = 4;
                break;
            case "creative":
                i4 = 2;
                break;
            default:
                i4 = i3;
                break;
        }
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858SgYFl = c5879nc.YFl();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.aIu;
        if (weakReference != null) {
            int[] iArrYFl = C6957GS.YFl(weakReference.get());
            if (iArrYFl != null) {
                iArr = iArrYFl;
            }
            int[] iArrM60093tN = C6957GS.m60093tN(this.aIu.get());
            if (iArrM60093tN != null) {
                iArr2 = iArrM60093tN;
            }
        }
        com.bytedance.sdk.openadsdk.core.model.pDU.YFl YFl = new com.bytedance.sdk.openadsdk.core.model.pDU.YFl().AlY(this.YoT).m59464tN(this.f66489GA).m59459Sg(this.pDU).YFl(this.f66488EH).m59461Sg(this.rkt).YFl(this.f66496lG).m59465tN(iArr[0]).AlY(iArr[1]).m59467wN(iArr2[0]).m59466vc(iArr2[1]).YFl(this.wXo);
        if (c5879nc.m56595Sg() == 1 && !this.Wwa) {
            z2 = false;
        }
        com.bytedance.sdk.openadsdk.core.model.pDU.YFl YFl2 = YFl.YFl(z2);
        if (abstractViewOnTouchListenerC5858SgYFl == null) {
            str = "";
        } else {
            str = abstractViewOnTouchListenerC5858SgYFl.m56535hQ() + "_" + abstractViewOnTouchListenerC5858SgYFl.Cfr();
        }
        this.qsH.YFl(c5879nc.YFl().NjR(), i4, YFl2.YFl(str).m59463Sg(zYFl).m59462Sg(jSONObjectAlY).YFl());
    }

    private void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        int i4;
        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg = this.f66501tN;
        if (abstractViewOnTouchListenerC5858Sg == null || (abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg("countdown")) == 0) {
            return;
        }
        View viewNjR = abstractViewOnTouchListenerC5858SgM56526Sg.NjR();
        if (viewNjR instanceof TextView) {
            try {
                i4 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.YoT.YFl("UGenRender", "parse duration exception", charSequence);
                i4 = 0;
            }
            if (z3 || i4 <= 0 || this.f66497lu) {
                viewNjR.setVisibility(8);
                return;
            }
            viewNjR.setVisibility(0);
            if (!z2 && this.f66502vc.YFl() && com.bytedance.sdk.component.adexpress.AlY.DSW.m56892Sg(this.f66502vc.AlY())) {
                ((TextView) viewNjR).setText(String.format(C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_reward_full_skip"), Integer.valueOf(i3)));
                return;
            }
            if (!"open_ad".equals(this.f66502vc.AlY()) && this.f66502vc.YFl()) {
                this.f66497lu = true;
                viewNjR.setVisibility(8);
            } else {
                ((TextView) viewNjR).setText(((Object) charSequence) + "s");
            }
        }
    }

    private void YFl(JSONObject jSONObject) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        if (this.f66501tN == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (abstractViewOnTouchListenerC5858SgM56526Sg = this.f66501tN.m56526Sg(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            abstractViewOnTouchListenerC5858SgM56526Sg.m56542tN(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            abstractViewOnTouchListenerC5858SgM56526Sg.m56542tN(8);
        }
    }

    /* JADX INFO: renamed from: vc */
    private void m59110vc() {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg = this.f66501tN;
        if (abstractViewOnTouchListenerC5858Sg == null || (abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg("skip")) == 0 || !(abstractViewOnTouchListenerC5858SgM56526Sg instanceof C5852tN)) {
            return;
        }
        if (!rkt.JwO().pDU(String.valueOf(this.f66503wN.mo59319kU())) || this.f66503wN.rkt() == 5 || this.f66503wN.rkt() == 6 || this.f66503wN.JGG() == 3) {
            ((C5852tN) abstractViewOnTouchListenerC5858SgM56526Sg).m56502wN("local://tt_close_btn");
            abstractViewOnTouchListenerC5858SgM56526Sg.mo56466Sg();
        }
    }

    protected int AlY() {
        this.YFl.YFl((YoT) this);
        this.YFl.YFl((InterfaceC5871GA) this);
        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgYFl = this.YFl.YFl(this.AlY);
        this.f66501tN = abstractViewOnTouchListenerC5858SgYFl;
        AlY alY = this.f66495hQ;
        if (alY != null && abstractViewOnTouchListenerC5858SgYFl != null) {
            alY.YFl(abstractViewOnTouchListenerC5858SgYFl);
        }
        this.f66502vc.Cfr().mo56570Sg();
        this.f66502vc.Cfr().mo56571tN();
        this.YFl.m56573Sg(this.f66491Ne);
        return 0;
    }

    /* JADX INFO: renamed from: Sg */
    protected JSONObject mo59111Sg() {
        return this.f66502vc.dXO();
    }

    protected JSONObject YFl() {
        return this.f66502vc.m56950tN();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5871GA
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        int i3;
        int action = motionEvent.getAction();
        int i4 = 1;
        if (action != 0) {
            int i5 = -1;
            if (action == 1) {
                this.pDU = motionEvent.getRawX();
                this.f66488EH = motionEvent.getRawY();
                if (Math.abs(this.pDU - this.YoT) < f66487qO || Math.abs(this.f66488EH - this.f66489GA) >= f66487qO) {
                    this.Wwa = false;
                }
                this.f66496lG = System.currentTimeMillis();
                i3 = i5;
            } else if (action != 2) {
                i3 = -1;
            } else {
                dXO += Math.abs(motionEvent.getX() - f66486YI);
                Cfr += Math.abs(motionEvent.getY() - f66485Ga);
                f66486YI = motionEvent.getX();
                f66485Ga = motionEvent.getY();
                if (System.currentTimeMillis() - UZM > 200) {
                    float f3 = dXO;
                    int i6 = f66487qO;
                    if (f3 <= i6 && Cfr <= i6) {
                        i4 = 2;
                    }
                } else {
                    i4 = 2;
                }
                if (Math.abs(motionEvent.getRawX() - this.YoT) >= f66487qO || Math.abs(motionEvent.getRawY() - this.f66489GA) >= f66487qO) {
                    this.Wwa = false;
                }
                i5 = i4;
                this.pDU = motionEvent.getRawX();
                this.f66488EH = motionEvent.getRawY();
                if (Math.abs(this.pDU - this.YoT) < f66487qO) {
                    this.Wwa = false;
                } else {
                    this.Wwa = false;
                }
                this.f66496lG = System.currentTimeMillis();
                i3 = i5;
            }
        } else {
            this.rkt = System.currentTimeMillis();
            this.YoT = motionEvent.getRawX();
            this.f66489GA = motionEvent.getRawY();
            this.Wwa = true;
            UZM = System.currentTimeMillis();
            C6637tN.YFl(motionEvent);
            i3 = 0;
        }
        this.wXo.put(motionEvent.getActionMasked(), new AbstractViewOnClickListenerC6640tN.YFl(i3, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(C5879nc c5879nc, YoT.InterfaceC5877Sg interfaceC5877Sg, YoT.YFl yFl) {
        if (c5879nc == null) {
            return;
        }
        if (c5879nc.m56595Sg() == 1 || c5879nc.m56595Sg() == 4) {
            YFl(c5879nc);
        }
        if (c5879nc.m56595Sg() == 10) {
            YFl(c5879nc.m56597tN());
        }
        if (interfaceC5877Sg == null || c5879nc.AlY() == null) {
            return;
        }
        interfaceC5877Sg.YFl(c5879nc.AlY());
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(DSW dsw) {
        this.VOe = dsw;
        C6979mn.m60174Sg(this.Sco);
    }

    public void YFl(qsH qsh) {
        this.qsH = qsh;
    }

    public void YFl(InterfaceC6844vc interfaceC6844vc) {
        AlY alY = this.f66495hQ;
        if (alY != null) {
            alY.YFl(interfaceC6844vc);
        }
    }

    public void YFl(boolean z2) {
        this.f66499nc.set(z2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setSoundMute(boolean z2) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg;
        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg = this.f66501tN;
        if (abstractViewOnTouchListenerC5858Sg == null || (abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) == 0) {
            return;
        }
        if (z2) {
            ((C5852tN) abstractViewOnTouchListenerC5858SgM56526Sg).m56502wN("local://tt_reward_full_mute");
        } else {
            ((C5852tN) abstractViewOnTouchListenerC5858SgM56526Sg).m56502wN("local://tt_reward_full_unmute");
        }
        abstractViewOnTouchListenerC5858SgM56526Sg.mo56466Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTime(CharSequence charSequence, int i3, int i4, boolean z2) {
        if (this.f66501tN == null) {
            return;
        }
        boolean z3 = i3 == 1;
        YFl(charSequence, z3, i4, z2);
        m59108Sg(charSequence, z3, i4, z2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTimeUpdate(int i3) {
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: tN */
    public int mo56938tN() {
        return this.f66503wN.UZM();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: wN */
    public View mo56939wN() {
        return this.DSW;
    }
}
