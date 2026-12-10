package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.component.reward.C6576wN;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6534eT;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6541vc;
import com.bytedance.sdk.openadsdk.component.reward.YFl.qsH;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6494vc;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6495wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6973bZ;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.YoT;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements HandlerC6128bZ.YFl, InterfaceC6596Sg {
    final HandlerC6128bZ AlY;

    /* JADX INFO: renamed from: GA */
    private final AtomicBoolean f65374GA;
    int NjR;

    /* JADX INFO: renamed from: Sg */
    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65375Sg;
    public final String YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private boolean f65376eT;

    /* JADX INFO: renamed from: nc */
    protected InterfaceC6321wN f65377nc;
    boolean qsH;

    /* JADX INFO: renamed from: tN */
    @Nullable
    protected AbstractC6491Sg f65378tN;

    /* JADX INFO: renamed from: vc */
    int f65379vc;

    /* JADX INFO: renamed from: wN */
    protected IListenerManager f65380wN;

    public TTBaseVideoActivity() {
        this.YFl = mo58117lG() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.AlY = new HandlerC6128bZ(Looper.getMainLooper(), this);
        this.f65376eT = false;
        this.YoT = 0;
        this.NjR = 1;
        this.f65374GA = new AtomicBoolean(false);
        this.f65377nc = new InterfaceC6321wN() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN
            public void YFl() {
                TTBaseVideoActivity.this.pDU();
            }
        };
    }

    private void YFl(Wwa wwa, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.component.reward.YFl.YFl(this, this.AlY, wwa, this, 0);
        this.f65375Sg = yFl;
        C6508Sg.YFl(yFl, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            YFl(intent);
            wwa.YFl(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.f65375Sg.f65821ib) {
            YFl();
        }
        AbstractC6491Sg abstractC6491SgYFl = C6494vc.YFl(this.f65375Sg);
        this.f65378tN = abstractC6491SgYFl;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
        yFl2.Vmj = abstractC6491SgYFl;
        YoT.YFl(yFl2);
        Objects.toString(this.f65378tN);
    }

    private void aIu() {
        this.f65378tN.YFl(this.f65377nc);
        this.f65379vc = (int) this.f65375Sg.VOe.dXO();
        rkt();
        mo58119tN();
        if (this.f65375Sg.f65809Sg.mo59235Af() == null || this.f65375Sg.f65809Sg.mo59235Af().YFl() == null) {
            return;
        }
        this.f65375Sg.f65809Sg.mo59235Af().YFl().YFl(0L);
    }

    /* JADX INFO: renamed from: qO */
    private void m58112qO() {
        setContentView(this.f65375Sg.f65827mB);
        this.f65375Sg.f65827mB.YFl(this.f65378tN);
        this.f65378tN.YFl(this, this.AlY);
        this.f65378tN.m58340eT();
    }

    private boolean wXo() {
        if (this.f65375Sg.f65829nc.get() && this.f65375Sg.DSW) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.f65375Sg.f65829nc.get();
        }
        return true;
    }

    protected void DSW() {
        if (Wwa() && !this.f65376eT) {
            this.f65376eT = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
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
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = tTBaseVideoActivity.f65375Sg;
                    C6541vc c6541vc = yFl.Cfr;
                    float[] fArrYFl = yFl.f65804Ga.YFl(tTBaseVideoActivity.NjR);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    c6541vc.YFl(fArrYFl, tTBaseVideoActivity2, tTBaseVideoActivity2.f65378tN);
                }
            });
        }
    }

    /* JADX INFO: renamed from: EH */
    protected void m58113EH() {
        this.AlY.removeMessages(CommonGatewayClient.CODE_400);
    }

    /* JADX INFO: renamed from: GA */
    protected void m58114GA() {
        Message message = new Message();
        message.what = CommonGatewayClient.CODE_400;
        if (mo58117lG()) {
            YFl(10000);
        }
        this.AlY.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void NjR() {
        this.f65375Sg.VOe.Cfr();
    }

    /* JADX INFO: renamed from: Sg */
    protected IListenerManager m58115Sg(int i3) {
        if (this.f65380wN == null) {
            this.f65380wN = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(i3));
        }
        return this.f65380wN;
    }

    public boolean Wwa() {
        return false;
    }

    protected abstract void YFl();

    protected void YFl(@NonNull Intent intent) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.YFl(message);
    }

    public void YFl(boolean z2, int i3) {
        YFl(z2, false, i3);
    }

    public void YFl(boolean z2, boolean z3, int i3) {
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.YFl(z2, z3, false, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YoT() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: eT */
    public void mo58116eT() {
        if (!this.f65375Sg.pDU.getAndSet(true) || C6711Ne.m59219tN(this.f65375Sg.f65809Sg)) {
            this.f65375Sg.dXO.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.f65375Sg == null) {
            return;
        }
        if (C6973bZ.m60165wN()) {
            C6957GS.m60081Sg((Activity) this);
        }
        if (C6711Ne.DSW(this.f65375Sg.f65809Sg) && !this.f65375Sg.f65829nc.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        } else {
            if (!C6711Ne.m59221wN(this.f65375Sg.f65809Sg) || this.f65375Sg.UZM.qsH(qsH.f65878Sg)) {
                return;
            }
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        }
    }

    /* JADX INFO: renamed from: lG */
    public abstract boolean mo58117lG();

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: nc */
    public View mo58118nc() {
        return this.f65375Sg.VOe.m58483hQ();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null) {
            return;
        }
        yFl.f65804Ga.YFl();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC6491Sg abstractC6491Sg;
        if (this.f65375Sg == null || (abstractC6491Sg = this.f65378tN) == null) {
            super.onBackPressed();
        } else {
            abstractC6491Sg.VOe();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl;
        super.onCreate(bundle);
        aIu.YFl("BVA", "onCreate ".concat(String.valueOf(this)));
        C6707lG.m59191Sg(getApplicationContext());
        if (!pDU.m59525wN()) {
            finish();
            return;
        }
        Wwa wwaYFl = C6508Sg.YFl(getIntent(), bundle, this);
        if (wwaYFl == null) {
            finish();
            return;
        }
        C6963Sg.YFl(wwaYFl);
        this.NjR = wwaYFl.SVa();
        YFl(wwaYFl, bundle);
        if (bundle != null) {
            if (wwaYFl.PVM()) {
                this.f65374GA.set(true);
            }
            if (wwaYFl.mo59250GT() && (yFl = this.f65375Sg) != null) {
                yFl.f65802GA.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
            if (yFl2 != null) {
                yFl2.dXO.DSW();
            }
        }
        try {
            m58112qO();
            aIu();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.BVA", "onCreate: ", th);
            C6897tN.m59896Sg();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        aIu.YFl("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || this.f65378tN == null) {
            return;
        }
        if (yFl.f65817dd > 0 && yFl.f65802GA.get()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.f65375Sg.f65817dd);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
            C6247tN.YFl(strValueOf, yFl2.f65809Sg, this.YFl, yFl2.VOe.YFl());
            this.f65375Sg.f65817dd = 0L;
        }
        this.f65375Sg.f65819hQ.m58532Sg();
        this.AlY.removeCallbacksAndMessages(null);
        this.f65378tN.m58337Ne();
        C6287wN.YFl(this.f65375Sg.f65809Sg);
        final AdSlot adSlotMo59342pq = this.f65375Sg.f65809Sg.mo59342pq();
        if (!this.f65375Sg.VOe.m58481bZ() && adSlotMo59342pq != null && TextUtils.isEmpty(adSlotMo59342pq.getBidAdm())) {
            pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TTBaseVideoActivity.this.mo58117lG()) {
                        com.bytedance.sdk.openadsdk.component.reward.YoT.YFl(C6707lG.YFl()).YFl(adSlotMo59342pq);
                    } else {
                        C6576wN.YFl(C6707lG.YFl()).YFl(adSlotMo59342pq);
                    }
                }
            });
        }
        YoT.YFl();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        aIu.YFl("BVA", "onPause ".concat(String.valueOf(this)));
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.aIu();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        Wwa wwa;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || (wwa = yFl.f65809Sg) == null) {
            return;
        }
        if (this.DSW && !wwa.ECi() && !TextUtils.isEmpty(Wwa.YFl(this, wwa))) {
            finish();
        }
        if (wwa.ECi()) {
            wwa.mo59364wN(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        AbstractC6491Sg abstractC6491Sg;
        super.onResume();
        aIu.YFl("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.f65375Sg == null || (abstractC6491Sg = this.f65378tN) == null) {
            return;
        }
        abstractC6491Sg.mo58332lG();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        yFl.f65799Bh = true;
        yFl.f65804Ga.mo58374Sg(this.AlY);
        if (wXo()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
            yFl2.Sco.YFl(yFl2.f65809Sg.Gnp());
        }
        this.f65375Sg.f65826lu.mo58579EH();
        this.f65375Sg.f65828mn.m58430Ne();
        this.f65375Sg.UZM.m58508GA();
        if (this.f65378tN.mo58342Sg()) {
            this.f65375Sg.VOe.YFl(this.f65378tN);
            this.f65375Sg.VOe.YFl(false, this, this.YoT != 0);
        }
        this.YoT++;
        DSW();
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh = this.f65375Sg.f65813YI;
        if (qsh != null) {
            qsh.DSW();
        }
        this.f65375Sg.f65804Ga.YFl(this.AlY);
        this.f65378tN.mo58333qO();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (yFl.f65802GA.get()) {
            this.f65375Sg.f65809Sg.qsH(true);
        }
        if (this.f65374GA.get()) {
            this.f65375Sg.f65809Sg.mo59303eA();
        }
        C6508Sg.YFl(this.f65375Sg, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        aIu.YFl("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null) {
            return;
        }
        yFl.f65828mn.m58444mn();
        C6984tN.YFl(this, this.f65375Sg.f65809Sg);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        aIu.YFl("BVA", "onStop ".concat(String.valueOf(this)));
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.wXo();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        C6534eT c6534eT;
        super.onWindowFocusChanged(z2);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl != null && (c6534eT = yFl.dXO) != null) {
            c6534eT.m58464Sg(z2);
            this.f65375Sg.dXO.m58466tN(z2);
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
        if (yFl2 != null) {
            AbstractC6491Sg abstractC6491Sg = yFl2.Vmj;
            if (abstractC6491Sg instanceof C6495wN) {
                ((C6495wN) abstractC6491Sg).m58349Sg(z2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void qsH() {
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.mo58335GA();
    }

    protected abstract void rkt();

    /* JADX INFO: renamed from: tN */
    protected void mo58119tN() {
        if (C6711Ne.m59219tN(this.f65375Sg.f65809Sg)) {
            YFl(false, C6228Sg.Sg.f64941tN);
            return;
        }
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg != null) {
            abstractC6491Sg.YFl(this.f65375Sg.f65826lu.mo58588vc());
            this.f65378tN.mo58338YI();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: vc */
    public final void mo58120vc() {
        if (this.f65374GA.compareAndSet(false, true)) {
            aIu.YFl("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            mo58121wN();
        }
    }

    /* JADX INFO: renamed from: wN */
    protected abstract void mo58121wN();
}
