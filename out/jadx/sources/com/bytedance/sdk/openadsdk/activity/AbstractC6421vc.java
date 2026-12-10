package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.vc */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6421vc {
    public int NjR;
    private final C6328Sg YFl;
    protected InterfaceC6321wN YoT = new InterfaceC6321wN() { // from class: com.bytedance.sdk.openadsdk.activity.vc.1
        @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN
        public void YFl() {
            AbstractC6421vc.this.pDU();
        }
    };

    /* JADX INFO: renamed from: eT */
    protected IListenerManager f65538eT;

    /* JADX INFO: renamed from: nc */
    public boolean f65539nc;
    protected final Wwa qsH;

    public AbstractC6421vc(C6328Sg c6328Sg, Wwa wwa, int i3) {
        this.YFl = c6328Sg;
        this.qsH = wwa;
        this.NjR = i3;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58209Sg(final String str) {
        C6979mn.m60182tN(new qsH("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.vc.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC6421vc.this.m58213tN(1).executeFullVideoCallback(AbstractC6421vc.this.aIu(), str);
                } catch (Throwable th) {
                    YoT.YFl("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private void YFl(final String str, final boolean z2, final int i3, final String str2, final int i4, final String str3) {
        C6979mn.m60182tN(new qsH("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.vc.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC6421vc.this.m58213tN(0).executeRewardVideoCallback(AbstractC6421vc.this.aIu(), str, z2, i3, str2, i4, str3);
                } catch (Throwable th) {
                    YoT.YFl("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void AlY(Activity activity) {
    }

    /* JADX INFO: renamed from: EH */
    public void mo58196EH() {
    }

    /* JADX INFO: renamed from: Ga */
    protected void m58210Ga() {
        if (this.YFl.m58065EH()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl("onAdShow");
        } else {
            this.YFl.YoT();
        }
        this.YFl.rkt();
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58199Sg(Activity activity) {
    }

    protected void UZM() {
        if (this.qsH != null) {
            C6988Sg.YFl().YFl("videoForceBreak", this.qsH);
        }
        this.YFl.YFl(this);
    }

    public C6328Sg VOe() {
        return this.YFl;
    }

    public abstract View YFl();

    public void YFl(Activity activity) {
    }

    public void YFl(Activity activity, Bundle bundle) {
    }

    public void YFl(Activity activity, C6328Sg.wN wNVar) {
    }

    public void YFl(AbstractC6421vc abstractC6421vc, AbstractC6421vc abstractC6421vc2, C6328Sg.wN wNVar) {
    }

    protected void YFl(String str) {
        if (mo58054a_()) {
            YFl(str, false, 0, "", 0, "");
        } else {
            m58209Sg(str);
        }
    }

    protected final void YFl(boolean z2, int i3, String str, int i4, String str2) {
        if (this.YFl.m58066GA()) {
            return;
        }
        if (C6863Sg.m59812tN()) {
            YFl("onRewardVerify", z2, i3, str, i4, str2);
        } else {
            this.YFl.YFl(this, z2, i3, str, i4, str2);
        }
        this.YFl.pDU();
    }

    protected void YFl(boolean z2, boolean z3, boolean z4, int i3) {
        this.YFl.YFl(this, z2, z3, z4, i3);
    }

    /* JADX INFO: renamed from: YI */
    public void m58211YI() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdClose");
        } else {
            this.YFl.m58069eT();
        }
    }

    protected abstract String aIu();

    /* JADX INFO: renamed from: a_ */
    protected abstract boolean mo58054a_();

    /* JADX INFO: renamed from: bZ */
    public Activity m58212bZ() {
        return this.YFl.m58072tN();
    }

    /* JADX INFO: renamed from: b_ */
    public abstract String mo58055b_();

    protected final void dXO() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdVideoBarClick");
        } else {
            this.YFl.m58071nc();
        }
    }

    /* JADX INFO: renamed from: lG */
    public void mo58200lG() {
    }

    public void pDU() {
    }

    /* JADX INFO: renamed from: qO */
    public abstract boolean mo58201qO();

    /* JADX INFO: renamed from: tN */
    protected final IListenerManager m58213tN(int i3) {
        if (this.f65538eT == null) {
            this.f65538eT = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(i3));
        }
        return this.f65538eT;
    }

    /* JADX INFO: renamed from: tN */
    public void mo58058tN(Activity activity) {
    }

    /* JADX INFO: renamed from: wN */
    public void mo58203wN(Activity activity) {
    }
}
