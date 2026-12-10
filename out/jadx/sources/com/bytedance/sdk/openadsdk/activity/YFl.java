package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.AbstractC5506Sg;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6541vc;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6542wN;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6494vc;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.YoT;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class YFl extends AbstractC6421vc implements HandlerC6128bZ.YFl, C6542wN.YFl, InterfaceC6596Sg {
    protected int AlY;
    private Bundle DSW;

    /* JADX INFO: renamed from: EH */
    private boolean f65520EH;

    /* JADX INFO: renamed from: GA */
    private int f65521GA;

    /* JADX INFO: renamed from: Sg */
    @Nullable
    protected AbstractC6491Sg f65522Sg;
    protected final HandlerC6128bZ YFl;
    private boolean pDU;

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65523tN;

    /* JADX INFO: renamed from: vc */
    private int f65524vc;

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f65525wN;

    public YFl(C6328Sg c6328Sg, Wwa wwa, int i3) {
        super(c6328Sg, wwa, i3);
        this.YFl = new HandlerC6128bZ(Looper.getMainLooper(), this);
        this.f65525wN = new AtomicBoolean(false);
        this.f65524vc = 1;
        this.f65521GA = 0;
        this.pDU = false;
    }

    private void Cfr() {
        this.f65522Sg.YFl(this.YoT);
        this.AlY = (int) this.f65523tN.VOe.dXO();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl.uGS) {
            YFl(yFl.dXO.m58468wN());
            YFl(this.f65523tN.dXO.AlY());
        }
        mo58057tN();
        m58194mn();
        if (this.f65523tN.f65809Sg.mo59235Af() == null || this.f65523tN.f65809Sg.mo59235Af().YFl() == null) {
            return;
        }
        this.f65523tN.f65809Sg.mo59235Af().YFl().YFl(0L);
    }

    /* JADX INFO: renamed from: Ne */
    private void m58192Ne() {
        this.f65523tN.f65827mB.YFl(this.f65522Sg);
        this.f65522Sg.YFl(this, this.YFl);
        this.f65522Sg.m58340eT();
    }

    private void YFl(C6639Sg c6639Sg) {
        if (c6639Sg != null) {
            HashMap map = new HashMap();
            map.put("ad_show_order", Integer.valueOf(this.NjR + 1));
            c6639Sg.YFl(map);
        }
    }

    private void YFl(Wwa wwa, Bundle bundle) {
        Activity activityM58212bZ = m58212bZ();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.component.reward.YFl.YFl(activityM58212bZ, this.YFl, wwa, this, 1);
        this.f65523tN = yFl;
        yFl.uGS = VOe().YFl();
        this.f65523tN.ZLB = VOe().DSW();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65523tN;
        yFl2.f65811UT = this;
        yFl2.f65830pq = VOe().m58070lG();
        Intent intent = activityM58212bZ.getIntent();
        C6508Sg.YFl(this.f65523tN, intent, bundle);
        if (intent != null) {
            C6508Sg.YFl(intent, this.f65523tN);
            wwa.YFl(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.f65523tN.f65821ib) {
            mo58053Sg();
        }
        AbstractC6491Sg abstractC6491SgYFl = C6494vc.YFl(this.f65523tN);
        this.f65522Sg = abstractC6491SgYFl;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.f65523tN;
        yFl3.Vmj = abstractC6491SgYFl;
        yFl3.f65803GS.YFl(this);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.f65523tN;
        if (yFl4.uGS) {
            yFl4.VOe.YFl(new com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl() { // from class: com.bytedance.sdk.openadsdk.activity.YFl.1
                @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl
                public void YFl(int i3) {
                    C6328Sg c6328SgVOe = YFl.this.VOe();
                    if (c6328SgVOe == null) {
                        return;
                    }
                    c6328SgVOe.YFl(i3);
                }
            });
            VOe().DSW().setShowSound(Wwa.m59383wN(wwa));
        }
        YoT.YFl(this.f65523tN);
        Objects.toString(this.f65522Sg);
    }

    /* JADX INFO: renamed from: hQ */
    private boolean m58193hQ() {
        if (this.f65523tN.f65829nc.get() && this.f65523tN.DSW) {
            return false;
        }
        if (this.qsH.YFl()) {
            return this.f65523tN.f65829nc.get();
        }
        return true;
    }

    /* JADX INFO: renamed from: mn */
    private void m58194mn() {
        if (this.qsH.YFl()) {
            return;
        }
        if (C6711Ne.Wwa(this.f65523tN.f65809Sg)) {
            YFl(false, C6228Sg.Sg.f64941tN);
            return;
        }
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg != null) {
            abstractC6491Sg.YFl(this.f65523tN.f65826lu.mo58588vc());
            this.f65522Sg.mo58338YI();
        }
    }

    /* JADX INFO: renamed from: pq */
    private void m58195pq() {
        if (this.qsH.YFl() && !this.pDU) {
            this.pDU = true;
            YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.YFl.2
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public void run() {
                    YFl yFl = YFl.this;
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = yFl.f65523tN;
                    C6541vc c6541vc = yFl2.Cfr;
                    float[] fArrYFl = yFl2.f65804Ga.YFl(yFl.f65524vc);
                    YFl yFl3 = YFl.this;
                    c6541vc.YFl(fArrYFl, yFl3, yFl3.f65522Sg);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void AlY() {
        dXO();
        this.f65523tN.f65809Sg.OPr();
        this.f65523tN.f65809Sg.YFl(true);
        if (Wwa.m59383wN(this.f65523tN.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
            Wwa wwa = yFl.f65809Sg;
            C6247tN.m57908Sg(wwa, yFl.f65835wN, wwa.iyg());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final void AlY(Activity activity) {
        super.AlY(activity);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl == null) {
            return;
        }
        yFl.f65828mn.m58444mn();
        C6984tN.YFl(activity, this.f65523tN.f65809Sg);
    }

    protected abstract void DSW();

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: EH */
    public void mo58196EH() {
        super.mo58196EH();
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.m58337Ne();
    }

    /* JADX INFO: renamed from: GA */
    protected final void m58197GA() {
        this.YFl.removeMessages(CommonGatewayClient.CODE_400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void NjR() {
        this.f65523tN.VOe.Cfr();
    }

    /* JADX INFO: renamed from: Sg */
    protected C6328Sg.wN m58198Sg(int i3) {
        C6328Sg.wN wNVar = new C6328Sg.wN(i3);
        wNVar.f65353tN = this.f65523tN.f65820iY;
        return wNVar;
    }

    /* JADX INFO: renamed from: Sg */
    protected abstract void mo58053Sg();

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: Sg */
    public final void mo58199Sg(Activity activity) {
        AbstractC6491Sg abstractC6491Sg;
        super.mo58199Sg(activity);
        if (this.f65523tN == null || (abstractC6491Sg = this.f65522Sg) == null) {
            return;
        }
        abstractC6491Sg.mo58332lG();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        yFl.f65799Bh = true;
        yFl.f65804Ga.mo58374Sg(this.YFl);
        if (m58193hQ()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65523tN;
            yFl2.Sco.YFl(yFl2.f65809Sg.Gnp());
        }
        this.f65523tN.f65826lu.mo58579EH();
        this.f65523tN.f65828mn.m58430Ne();
        this.f65523tN.UZM.m58508GA();
        if (this.f65522Sg.mo58342Sg()) {
            this.f65523tN.VOe.YFl(this.f65522Sg);
            this.f65523tN.VOe.YFl(false, this, this.f65521GA != 0);
        }
        this.f65521GA++;
        m58195pq();
        qsH qsh = this.f65523tN.f65813YI;
        if (qsh != null) {
            qsh.DSW();
        }
        this.f65523tN.f65804Ga.YFl(this.YFl);
        this.f65522Sg.mo58333qO();
    }

    public void Wwa() {
        C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.qsH.dBO()).YFl(), this.qsH);
        c6613SgYFl.YFl("material_meta", this.qsH);
        c6613SgYFl.YFl("ad_slot", this.qsH.mo59342pq());
        com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, new AbstractC5506Sg() { // from class: com.bytedance.sdk.openadsdk.activity.YFl.3
            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
            public void YFl(C5501tN c5501tN, int i3) {
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
            public void YFl(C5501tN c5501tN, int i3, String str) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final View YFl() {
        return this.f65523tN.f65827mB;
    }

    public void YFl(float f3) {
        C6328Sg c6328SgVOe = VOe();
        if (c6328SgVOe == null) {
            return;
        }
        c6328SgVOe.YFl(f3);
        if (this.f65520EH || f3 < this.qsH.ENV() / 100.0f) {
            return;
        }
        this.f65520EH = true;
        AbstractC6421vc abstractC6421vcQsH = c6328SgVOe.qsH();
        if (abstractC6421vcQsH instanceof YFl) {
            ((YFl) abstractC6421vcQsH).Wwa();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(Activity activity) {
        super.YFl(activity);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl == null) {
            return;
        }
        yFl.f65804Ga.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final void YFl(Activity activity, Bundle bundle) {
        this.DSW = bundle;
        super.YFl(activity, bundle);
        YFl(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(Activity activity, C6328Sg.wN wNVar) {
        super.YFl(activity, wNVar);
        this.f65524vc = this.qsH.SVa();
        YFl(this.qsH, this.DSW);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl.uGS && this.NjR > 0) {
            yFl.f65820iY = wNVar.f65353tN;
        }
        try {
            m58192Ne();
            Cfr();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdScene", "onCreate: ", th);
            C6897tN.m59896Sg();
            UZM();
        }
    }

    public abstract void YFl(Bundle bundle);

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public final void YFl(Message message) {
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.YFl(message);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(AbstractC6421vc abstractC6421vc, AbstractC6421vc abstractC6421vc2, C6328Sg.wN wNVar) {
        super.YFl(abstractC6421vc, abstractC6421vc2, wNVar);
        if (abstractC6421vc == this && (abstractC6421vc2 instanceof C6420tN)) {
            int i3 = wNVar.f65352Sg;
            if (i3 == 3) {
                C6535lG c6535lG = this.f65523tN.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 2);
            } else if (i3 == 6) {
                C6535lG c6535lG2 = this.f65523tN.VOe;
                c6535lG2.YFl(!c6535lG2.m58475Ga() ? 1 : 0, !this.f65523tN.VOe.m58475Ga() ? 1 : 0);
            } else if (i3 == 5 && !Wwa.m59383wN(this.f65523tN.f65809Sg) && wNVar.AlY) {
                this.f65523tN.VOe.YFl("skip", true);
            }
            this.f65523tN.Sco.YFl(false);
            this.f65523tN.Sco.AlY(false);
        }
        if (abstractC6421vc2.NjR != 0 || this.NjR == 0) {
            return;
        }
        this.qsH.NjR("0");
        Map<String, Object> mapAfY = this.qsH.AfY();
        if (mapAfY != null) {
            mapAfY.put("price", "0");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(boolean z2) {
    }

    public final void YFl(boolean z2, int i3) {
        YFl(z2, false, i3);
    }

    public final void YFl(boolean z2, boolean z3, int i3) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        yFl.f65803GS.YFl(z2, z3, false, yFl.Vmj, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6542wN.YFl
    public void YFl(boolean z2, boolean z3, boolean z4, AbstractC6491Sg abstractC6491Sg, int i3) {
        YFl(z2, z3, z4, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YoT() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    protected String aIu() {
        return this.f65523tN.fIu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: eT */
    public final void mo58116eT() {
        if (!this.f65523tN.pDU.getAndSet(true) || C6711Ne.m59219tN(this.f65523tN.f65809Sg)) {
            this.f65523tN.dXO.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: lG */
    public void mo58200lG() {
        super.mo58200lG();
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg != null) {
            abstractC6491Sg.VOe();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: nc */
    public final View mo58118nc() {
        return this.f65523tN.VOe.m58483hQ();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void pDU() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: qO */
    public boolean mo58201qO() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        return yFl != null && yFl.VOe.m58481bZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void qsH() {
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.mo58335GA();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.C6542wN.YFl
    public void rkt() {
        C6420tN c6420tNM58075wN;
        C6328Sg c6328SgVOe = VOe();
        if (c6328SgVOe == null || (c6420tNM58075wN = c6328SgVOe.m58075wN()) == null) {
            return;
        }
        c6420tNM58075wN.m58208wN();
    }

    /* JADX INFO: renamed from: tN */
    protected abstract void mo58057tN();

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: tN */
    public void mo58058tN(Activity activity) {
        super.mo58058tN(activity);
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.wXo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: vc */
    public final void mo58120vc() {
        if (this.f65525wN.compareAndSet(false, true)) {
            aIu.YFl("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            DSW();
        }
    }

    /* JADX INFO: renamed from: wN */
    protected final void m58202wN() {
        Message message = new Message();
        message.what = CommonGatewayClient.CODE_400;
        if (this.qsH.TMt()) {
            YFl(10000);
        }
        this.YFl.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: wN */
    public final void mo58203wN(Activity activity) {
        super.mo58203wN(activity);
        AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.aIu();
    }

    public void wXo() {
        VOe().YFl(this, m58198Sg(C6228Sg.Sg.f64940Sg));
    }
}
