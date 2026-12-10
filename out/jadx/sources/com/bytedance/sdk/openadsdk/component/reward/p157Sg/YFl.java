package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.YFl.Wwa;
import com.bytedance.sdk.openadsdk.component.reward.YFl.pDU;
import com.bytedance.sdk.openadsdk.component.reward.view.C6568Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.C6572nc;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes3.dex */
public class YFl {
    protected int AlY;
    protected final Wwa DSW;
    protected InterfaceC6596Sg NjR;

    /* JADX INFO: renamed from: Sg */
    protected com.bytedance.sdk.openadsdk.core.model.Wwa f65713Sg;
    protected com.bytedance.sdk.openadsdk.component.reward.YFl.YFl YFl;

    /* JADX INFO: renamed from: nc */
    protected HandlerC6128bZ f65714nc;
    protected final pDU qsH;

    /* JADX INFO: renamed from: tN */
    protected int f65715tN;

    /* JADX INFO: renamed from: vc */
    protected final C6572nc f65716vc;

    /* JADX INFO: renamed from: wN */
    protected final C6535lG f65717wN;

    public YFl(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.YFl = yFl;
        this.f65713Sg = yFl.f65809Sg;
        this.f65715tN = yFl.f65805Jc;
        this.AlY = yFl.f65808RX;
        this.f65717wN = yFl.VOe;
        this.f65716vc = yFl.f65826lu;
        this.DSW = yFl.f65828mn;
        this.qsH = yFl.Sco;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean mo58342Sg() {
        if (!rkt.m59483Sg(this.YFl.f65809Sg) || !this.YFl.f65831qO.get()) {
            return (this.YFl.f65829nc.get() || this.YFl.f65818eT.get() || C6711Ne.Wwa(this.YFl.f65809Sg)) ? false : true;
        }
        FrameLayout frameLayoutMo58588vc = this.YFl.f65826lu.mo58588vc();
        frameLayoutMo58588vc.setVisibility(4);
        frameLayoutMo58588vc.setVisibility(0);
        return false;
    }

    public void YFl(InterfaceC6596Sg interfaceC6596Sg, HandlerC6128bZ handlerC6128bZ) {
        this.NjR = interfaceC6596Sg;
        this.f65714nc = handlerC6128bZ;
    }

    public void YFl(boolean z2) {
        if (this.YFl.f65829nc.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f65713Sg;
        if (wwa != null && wwa.mo59270Pj()) {
            this.qsH.m58499tN(false);
            this.qsH.YFl(true);
            this.YFl.f65826lu.mo58582Sg(8);
            this.YFl.f65826lu.mo58587tN(8);
            return;
        }
        if (z2) {
            this.qsH.YFl(this.YFl.f65809Sg.Gnp());
            if (C6711Ne.Wwa(this.YFl.f65809Sg) || YFl()) {
                this.qsH.m58499tN(true);
            }
            if (YFl() || ((this instanceof DSW) && this.YFl.f65809Sg.YFl())) {
                this.qsH.AlY(true);
            } else {
                this.qsH.m58500vc();
                this.YFl.f65826lu.mo58590wN(0);
            }
        } else {
            this.qsH.m58499tN(false);
            this.qsH.YFl(false);
            this.qsH.AlY(false);
            this.YFl.f65826lu.mo58590wN(8);
        }
        if (!z2) {
            this.YFl.f65826lu.mo58582Sg(4);
            this.YFl.f65826lu.mo58587tN(8);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl.f65812VB != C6568Sg.YFl) {
            yFl.f65826lu.mo58582Sg(8);
            this.YFl.f65826lu.mo58587tN(8);
        } else {
            yFl.f65826lu.mo58582Sg(0);
            this.YFl.f65826lu.mo58587tN(0);
        }
    }

    public boolean YFl() {
        return this.YFl.f65809Sg.mo59368yn() || this.YFl.f65809Sg.ZLB() == 15 || this.YFl.f65809Sg.ZLB() == 5 || this.YFl.f65809Sg.ZLB() == 50;
    }

    /* JADX INFO: renamed from: tN */
    protected void m58343tN() {
        if (C6711Ne.m59213Sg(this.YFl.f65809Sg) && DeviceUtils.DSW() == 0) {
            this.YFl.f65820iY = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        yFl.Sco.m58497Sg(yFl.f65820iY);
    }
}
