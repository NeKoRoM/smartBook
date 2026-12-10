package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.top.C6564tN;
import com.bytedance.sdk.openadsdk.component.reward.view.C6571eT;
import com.bytedance.sdk.openadsdk.component.reward.view.C6572nc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.RunnableC6985vc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes13.dex */
public class YFl {
    public final boolean AlY;
    public final Context BPI;

    /* JADX INFO: renamed from: Bn */
    public InterfaceC6975eT f65800Bn;
    public final C6541vc Cfr;
    public final boolean DSW;
    private long DjU;

    /* JADX INFO: renamed from: GS */
    public final C6542wN f65803GS;

    /* JADX INFO: renamed from: Ga */
    public final YoT f65804Ga;
    public boolean Hjb;

    /* JADX INFO: renamed from: Jc */
    public int f65805Jc;

    /* JADX INFO: renamed from: Ld */
    public boolean f65806Ld;

    /* JADX INFO: renamed from: RX */
    public int f65808RX;

    @NonNull
    public final pDU Sco;

    /* JADX INFO: renamed from: Sg */
    public final com.bytedance.sdk.openadsdk.core.model.Wwa f65809Sg;

    /* JADX INFO: renamed from: UI */
    @NonNull
    public final Activity f65810UI;

    /* JADX INFO: renamed from: UT */
    @Nullable
    public AbstractC6421vc f65811UT;
    public final qsH UZM;

    /* JADX INFO: renamed from: VB */
    public float f65812VB;

    @NonNull
    public final C6535lG VOe;
    public AbstractC6491Sg Vmj;
    public final int YFl;

    /* JADX INFO: renamed from: YI */
    public final com.bytedance.sdk.openadsdk.component.reward.view.qsH f65813YI;

    /* JADX INFO: renamed from: YP */
    private long f65814YP;
    public C6564tN ZLB;

    /* JADX INFO: renamed from: ZU */
    public final InterfaceC6596Sg f65815ZU;

    /* JADX INFO: renamed from: bZ */
    public final AlY f65816bZ;
    public int dGX;
    public final C6534eT dXO;
    public String fIu;

    /* JADX INFO: renamed from: hQ */
    public final C6540tN f65819hQ;

    /* JADX INFO: renamed from: iY */
    public boolean f65820iY;

    /* JADX INFO: renamed from: ib */
    public boolean f65821ib;

    /* JADX INFO: renamed from: in */
    public boolean f65822in;

    /* JADX INFO: renamed from: ko */
    public final boolean f65823ko;

    /* JADX INFO: renamed from: lL */
    public com.bytedance.sdk.openadsdk.common.YoT f65825lL;

    /* JADX INFO: renamed from: lu */
    public final C6572nc f65826lu;

    /* JADX INFO: renamed from: mB */
    public final com.bytedance.sdk.openadsdk.component.reward.view.DSW f65827mB;

    /* JADX INFO: renamed from: mn */
    public final Wwa f65828mn;

    /* JADX INFO: renamed from: pq */
    public com.bytedance.sdk.openadsdk.YoT.qsH f65830pq;

    /* JADX INFO: renamed from: tN */
    public final boolean f65832tN;

    /* JADX INFO: renamed from: tQ */
    public boolean f65833tQ;
    public boolean uGS;

    /* JADX INFO: renamed from: vc */
    public final int f65834vc;

    /* JADX INFO: renamed from: wN */
    public final String f65835wN;

    /* JADX INFO: renamed from: zB */
    public final C6498EH f65836zB;

    /* JADX INFO: renamed from: zG */
    public final HandlerC6128bZ f65837zG;

    /* JADX INFO: renamed from: zz */
    public boolean f65838zz;
    public int qsH = 0;
    public int NjR = 0;

    /* JADX INFO: renamed from: nc */
    public final AtomicBoolean f65829nc = new AtomicBoolean(false);

    /* JADX INFO: renamed from: eT */
    public final AtomicBoolean f65818eT = new AtomicBoolean(false);
    public final AtomicBoolean YoT = new AtomicBoolean(false);

    /* JADX INFO: renamed from: GA */
    public final AtomicBoolean f65802GA = new AtomicBoolean(false);
    public final AtomicBoolean pDU = new AtomicBoolean(false);

    /* JADX INFO: renamed from: EH */
    public final AtomicBoolean f65801EH = new AtomicBoolean(false);
    public final AtomicBoolean rkt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lG */
    public final AtomicBoolean f65824lG = new AtomicBoolean(false);
    public final AtomicBoolean Wwa = new AtomicBoolean(false);

    /* JADX INFO: renamed from: qO */
    public final AtomicBoolean f65831qO = new AtomicBoolean(false);
    public final AtomicBoolean aIu = new AtomicBoolean(false);
    public final AtomicBoolean wXo = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ne */
    public final AtomicBoolean f65807Ne = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Bh */
    public boolean f65799Bh = false;
    public int Cqy = 1;

    /* JADX INFO: renamed from: dd */
    public long f65817dd = 0;

    public YFl(@NonNull Activity activity, HandlerC6128bZ handlerC6128bZ, @NonNull com.bytedance.sdk.openadsdk.core.model.Wwa wwa, InterfaceC6596Sg interfaceC6596Sg, int i3) {
        this.f65810UI = activity;
        this.f65815ZU = interfaceC6596Sg;
        Context contextYFl = C6707lG.YFl();
        this.BPI = contextYFl;
        this.f65809Sg = wwa;
        this.YFl = i3;
        this.f65823ko = i3 == 0 || i3 == 2;
        this.f65822in = i3 == 0 || i3 == 1;
        this.f65837zG = handlerC6128bZ;
        boolean z2 = wwa.mo59342pq().getDurationSlotType() == 7;
        this.AlY = z2;
        this.f65835wN = z2 ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.f65838zz = wwa.YFl();
        this.DSW = com.bytedance.sdk.openadsdk.core.model.rkt.NjR(wwa);
        int iMo59319kU = wwa.mo59319kU();
        this.f65834vc = iMo59319kU;
        this.f65820iY = C6707lG.AlY().mo59663lG(String.valueOf(iMo59319kU));
        this.f65832tN = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().pDU(String.valueOf(iMo59319kU));
        this.f65804Ga = i3 == 2 ? new C6499GA(this) : new YoT(this);
        this.f65826lu = i3 == 2 ? new C6571eT(this) : wwa.YFl() ? new C6572nc(this) : new com.bytedance.sdk.openadsdk.component.reward.view.NjR(this);
        this.f65827mB = new com.bytedance.sdk.openadsdk.component.reward.view.DSW(this);
        this.VOe = new C6535lG(this);
        this.f65816bZ = new AlY(this);
        this.UZM = new qsH(this, wwa);
        this.f65813YI = new com.bytedance.sdk.openadsdk.component.reward.view.qsH(this);
        this.f65828mn = new Wwa(this);
        this.f65836zB = new C6498EH(this);
        this.Sco = new pDU(this);
        this.f65803GS = new C6542wN(this);
        this.dXO = new C6534eT(this);
        this.Cfr = new C6541vc(this);
        this.f65819hQ = new C6540tN(this);
        this.f65830pq = new com.bytedance.sdk.openadsdk.YoT.qsH(contextYFl);
        this.f65800Bn = RunnableC6985vc.YFl(activity, new RunnableC6985vc.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.YFl.1
            @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58077Sg() {
                pDU pdu = YFl.this.Sco;
                if (pdu != null) {
                    pdu.m58500vc();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
            public View YFl() {
                C6572nc c6572nc = YFl.this.f65826lu;
                if (c6572nc != null) {
                    return c6572nc.mo58585nc();
                }
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m58456Sg() {
        if (this.DjU <= 0) {
            this.DjU = SystemClock.elapsedRealtime();
        }
        this.f65814YP += SystemClock.elapsedRealtime() - this.DjU;
    }

    public void YFl() {
        this.DjU = SystemClock.elapsedRealtime();
    }

    public void YFl(boolean z2) {
        this.f65821ib = z2;
        this.Sco.AlY(z2);
    }

    /* JADX INFO: renamed from: tN */
    public long m58457tN() {
        return this.f65814YP + (SystemClock.elapsedRealtime() - this.DjU);
    }
}
