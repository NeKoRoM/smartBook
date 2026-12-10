package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.YFl.YFl;
import com.bytedance.sdk.openadsdk.component.reward.YFl.qsH;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes13.dex */
public class NjR extends AbstractC6491Sg {
    public NjR(YFl yFl) {
        super(yFl);
    }

    public static boolean YFl(Wwa wwa) {
        return C6711Ne.DSW(wwa) || C6711Ne.Wwa(wwa);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void DSW() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void aIu() {
        super.aIu();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.f65714nc.removeMessages(600);
            this.YFl.UZM.m58517tN("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: lG */
    public void mo58332lG() {
        if (C6711Ne.qsH(this.f65713Sg) && this.YFl.f65828mn.m58443mB() && !this.YFl.f65828mn.BPI()) {
            Wwa();
        }
        if (C6711Ne.DSW(this.YFl.f65809Sg)) {
            if (DeviceUtils.DSW() == 0) {
                this.YFl.f65820iY = true;
            }
            YFl yFl = this.YFl;
            if (yFl.f65820iY) {
                yFl.Sco.m58497Sg(true);
                this.YFl.f65830pq.YFl(true);
            }
        }
        this.YFl.f65800Bn.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: qO */
    public void mo58333qO() {
        if (this.YFl.UZM.qsH(qsH.f65879tN) && C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.YFl.UZM.m58517tN("return_foreground");
            DialogC6829Sg dialogC6829Sg = this.f65710GA;
            if ((dialogC6829Sg == null || !dialogC6829Sg.isShowing()) && this.YFl.UZM.m58509Sg() >= 0.0f) {
                this.YFl.UZM.m58524wN(0);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo58325vc() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: wN */
    public boolean mo58326wN() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void wXo() {
        super.wXo();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.f65714nc.removeMessages(600);
            this.YFl.UZM.m58517tN("go_background");
        }
    }
}
