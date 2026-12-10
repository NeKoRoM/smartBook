package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6537qO;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.vc */
/* JADX INFO: loaded from: classes8.dex */
public class C6574vc {
    private C6537qO AlY;

    /* JADX INFO: renamed from: Sg */
    @Nullable
    private RFEndCardBackUpLayout f65987Sg;
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f65988tN;

    /* JADX INFO: renamed from: wN */
    private boolean f65989wN;

    public C6574vc(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.YFl = yFl;
    }

    public void AlY() {
        C6537qO c6537qO = this.AlY;
        if (c6537qO != null) {
            c6537qO.m58505Sg();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58604Sg() {
        this.f65989wN = true;
        C6957GS.YFl((View) this.f65987Sg, 0);
    }

    public void YFl() {
        if (this.f65988tN) {
            return;
        }
        this.f65988tN = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.YFl.f65827mB.findViewById(C6956GA.qjy);
        this.f65987Sg = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.YFl);
        }
        if (this.YFl.f65809Sg.mo59368yn()) {
            this.AlY = new C6537qO(this.YFl);
        }
    }

    public void YFl(int i3) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.f65987Sg;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i3);
    }

    public void YFl(AbstractC6642wN abstractC6642wN) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.f65987Sg;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        C6957GS.YFl(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.vc.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        C6537qO c6537qO = this.AlY;
        if (c6537qO != null) {
            c6537qO.YFl(abstractC6642wN);
        }
    }

    public boolean YFl(C6535lG c6535lG) {
        this.f65989wN = true;
        C6537qO c6537qO = this.AlY;
        if (c6537qO == null || !c6537qO.YFl(c6535lG)) {
            return false;
        }
        C6957GS.YFl((View) this.f65987Sg, 0);
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public void m58605tN() {
        C6537qO c6537qO = this.AlY;
        if (c6537qO != null) {
            c6537qO.YFl();
        }
    }

    /* JADX INFO: renamed from: vc */
    public boolean m58606vc() {
        return this.f65989wN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m58607wN() {
        C6537qO c6537qO = this.AlY;
        if (c6537qO != null) {
            return c6537qO.m58506tN();
        }
        return false;
    }
}
