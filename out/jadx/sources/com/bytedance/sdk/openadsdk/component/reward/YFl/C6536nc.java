package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.nc */
/* JADX INFO: loaded from: classes7.dex */
public class C6536nc implements com.bytedance.sdk.openadsdk.YoT.DSW {
    protected volatile boolean DSW;

    /* JADX INFO: renamed from: EH */
    protected boolean f65860EH;

    /* JADX INFO: renamed from: GA */
    protected boolean f65861GA;

    @NonNull
    protected final com.bytedance.sdk.openadsdk.core.model.Wwa NjR;
    protected AtomicBoolean Wwa = new AtomicBoolean(false);
    protected boolean YoT;

    /* JADX INFO: renamed from: eT */
    protected final YFl f65862eT;

    /* JADX INFO: renamed from: lG */
    protected com.bytedance.sdk.openadsdk.p185qO.YFl.YFl f65863lG;

    /* JADX INFO: renamed from: nc */
    protected final String f65864nc;
    protected boolean pDU;
    protected final Activity qsH;
    protected FrameLayout rkt;

    public C6536nc(YFl yFl) {
        this.f65862eT = yFl;
        this.qsH = yFl.f65810UI;
        this.f65864nc = yFl.f65835wN;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl.f65809Sg;
        this.NjR = wwa;
        this.f65861GA = C6711Ne.m59221wN(wwa);
    }

    private void DSW() {
        int iIXB = this.NjR.IXB();
        if (iIXB == -1) {
            if (C6711Ne.NjR(this.NjR)) {
                com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.f65863lG;
                if (yFl == null || !yFl.m59920wN()) {
                    this.f65862eT.Vmj.m58339bZ();
                    return;
                } else {
                    this.f65862eT.f65831qO.set(true);
                    this.f65862eT.Vmj.m58334EH();
                }
            } else {
                this.f65862eT.f65831qO.set(true);
                this.f65862eT.Vmj.m58334EH();
            }
        } else {
            if (iIXB < 0) {
                return;
            }
            this.f65862eT.Sco.AlY(false);
            if (C6711Ne.NjR(this.NjR)) {
                com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl2 = this.f65863lG;
                if (yFl2 == null || !yFl2.m59920wN()) {
                    this.f65862eT.f65837zG.sendEmptyMessageDelayed(1, iIXB);
                    return;
                }
                this.f65862eT.f65837zG.sendEmptyMessageDelayed(600, iIXB);
            } else {
                this.f65862eT.f65837zG.sendEmptyMessageDelayed(600, iIXB);
            }
        }
        InterfaceC6975eT interfaceC6975eT = this.f65862eT.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl(iIXB);
        }
    }

    public void AlY() {
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl;
        if (!this.f65861GA || this.Wwa.get() || (yFl = this.f65863lG) == null) {
            return;
        }
        yFl.m59917Sg();
    }

    public boolean NjR() {
        return false;
    }

    /* JADX INFO: renamed from: Sg */
    protected InterfaceC6321wN mo58352Sg() {
        return new InterfaceC6321wN() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.nc.1
            @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN
            public void YFl() {
                C6536nc.this.f65862eT.f65815ZU.YFl(false);
            }
        };
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58353Sg(int i3) {
    }

    /* JADX INFO: renamed from: Sg */
    public void m58493Sg(boolean z2) {
        if (this.f65861GA && this.f65863lG != null && this.DSW) {
            this.f65863lG.YFl(z2);
        }
    }

    public void YFl() {
        if (this.f65861GA && !this.YoT) {
            this.YoT = true;
            DeviceUtils.AudioInfoReceiver.YFl(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.DSW
    public void YFl(int i3) {
        if (this.f65862eT.f65830pq.m58044Sg()) {
            YFl yFl = this.f65862eT;
            boolean z2 = yFl.f65820iY;
            yFl.f65830pq.YFl();
            if (i3 == 0) {
                this.f65862eT.Sco.m58497Sg(true);
                m58493Sg(true);
                return;
            } else {
                this.f65862eT.Sco.m58497Sg(false);
                m58493Sg(false);
                return;
            }
        }
        this.f65862eT.f65830pq.YFl(-1);
        YFl yFl2 = this.f65862eT;
        boolean z3 = yFl2.f65820iY;
        yFl2.f65830pq.YFl();
        YFl yFl3 = this.f65862eT;
        if (yFl3.f65799Bh) {
            if (i3 == 0) {
                yFl3.f65820iY = true;
                yFl3.Sco.m58497Sg(true);
                m58493Sg(true);
            } else {
                yFl3.f65820iY = false;
                yFl3.Sco.m58497Sg(false);
                m58493Sg(false);
            }
        }
    }

    public void YFl(long j3) {
    }

    public void YFl(AbstractC6642wN abstractC6642wN) {
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl;
        if (this.f65861GA && (yFl = this.f65863lG) != null) {
            yFl.YFl(abstractC6642wN);
        }
    }

    public void YFl(boolean z2) {
        if (this.f65861GA) {
            YFl yFl = this.f65862eT;
            if (yFl.f65823ko) {
                FrameLayout frameLayout = (FrameLayout) yFl.f65827mB.findViewById(C6956GA.ynx);
                this.rkt = frameLayout;
                if (frameLayout != null) {
                    YFl yFl2 = this.f65862eT;
                    com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl3 = new com.bytedance.sdk.openadsdk.p185qO.YFl.YFl(yFl2.BPI, this.NjR, yFl2.Cqy, z2, frameLayout);
                    this.f65863lG = yFl3;
                    yFl3.YFl(true, mo58352Sg());
                }
            }
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m58494eT() {
        if (!this.Wwa.compareAndSet(false, true)) {
            this.f65862eT.f65828mn.NjR();
            return;
        }
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.f65863lG;
        if (yFl != null) {
            yFl.YFl(true);
        }
        this.f65862eT.f65828mn.m58451vc(true);
        YFl yFl2 = this.f65862eT;
        yFl2.f65803GS.YFl(true, yFl2.Vmj);
        if (this.f65862eT.f65803GS.DSW()) {
            YFl yFl3 = this.f65862eT;
            yFl3.f65800Bn.YFl(yFl3.qsH);
            return;
        }
        YFl yFl4 = this.f65862eT;
        yFl4.f65828mn.YFl(yFl4.f65820iY, true);
        this.f65862eT.f65828mn.m58448tN(true);
        this.f65862eT.f65828mn.m58434Sg(true);
        this.f65862eT.f65837zG.removeMessages(600);
    }

    /* JADX INFO: renamed from: nc */
    public boolean m58495nc() {
        return this.DSW;
    }

    public void qsH() {
    }

    /* JADX INFO: renamed from: tN */
    public void mo58354tN() {
        if (this.f65861GA) {
            this.DSW = true;
            this.f65863lG.YFl();
            DSW();
            if (C6711Ne.m59217nc(this.NjR)) {
                this.f65862eT.f65828mn.m58450vc();
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public void mo58355vc() {
        if (this.f65861GA && !this.f65860EH) {
            this.f65860EH = true;
            com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.f65863lG;
            if (yFl != null) {
                yFl.AlY();
            }
            FrameLayout frameLayout = this.rkt;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            DeviceUtils.AudioInfoReceiver.m60073Sg(this);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void mo58356wN() {
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl;
        if (!this.f65861GA || this.Wwa.get() || (yFl = this.f65863lG) == null) {
            return;
        }
        yFl.m59918tN();
    }
}
