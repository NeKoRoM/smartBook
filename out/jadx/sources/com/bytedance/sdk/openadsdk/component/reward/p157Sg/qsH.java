package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.YFl;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: loaded from: classes14.dex */
public class qsH extends AbstractC6491Sg {

    /* JADX INFO: renamed from: EH */
    private YFl f65718EH;

    public qsH(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        super(yFl);
    }

    public static boolean YFl(Wwa wwa) {
        return (wwa.TMt() || wwa.qjy() == 100.0f) ? false : true;
    }

    /* JADX INFO: renamed from: hQ */
    private boolean m58344hQ() {
        return Wwa.m59383wN(this.f65713Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public AbstractC6491Sg.YFl AlY() {
        return new AbstractC6491Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.Sg.qsH.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg.YFl
            public void YFl(boolean z2) {
                if (qsH.this.f65718EH != null) {
                    qsH.this.f65718EH.setIsMute(z2);
                }
            }
        };
    }

    public FrameLayout Cfr() {
        YFl yFl = this.f65718EH;
        if (yFl != null) {
            return yFl.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void DSW() {
        this.f65716vc.mo58587tN(8);
        this.f65716vc.mo58582Sg(8);
        if (this.f65713Sg.mo59266Ne() == 2) {
            this.qsH.YFl(false);
            this.qsH.m58499tN(false);
            this.qsH.AlY(false);
            this.f65716vc.mo58590wN(8);
            return;
        }
        this.qsH.YFl(this.f65713Sg.Gnp());
        this.qsH.m58499tN(m58344hQ());
        this.qsH.AlY(m58344hQ());
        if (m58344hQ()) {
            this.f65716vc.mo58590wN(8);
        } else {
            this.qsH.m58500vc();
            this.f65716vc.mo58590wN(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(FrameLayout frameLayout) {
        YFl yFl = new YFl(this.YFl.f65810UI, this.f65711eT);
        this.f65718EH = yFl;
        yFl.setDownloadListener(this.YoT);
        YFl yFl2 = this.f65718EH;
        Wwa wwa = this.f65713Sg;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        yFl2.YFl(wwa, yFl3.f65812VB, yFl3.Cqy, this.f65715tN, this.AlY);
        frameLayout.addView(this.f65718EH.getInteractionStyleRootView());
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo58325vc() {
        return m58344hQ();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: wN */
    public boolean mo58326wN() {
        return m58344hQ();
    }
}
