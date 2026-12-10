package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.EH */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC6744EH extends C6611vc implements View.OnClickListener {
    private boolean rkt;

    public ViewOnClickListenerC6744EH(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, com.bytedance.sdk.openadsdk.AlY.DSW dsw) {
        super(context, wwa, false, str, false, false, dsw);
        this.rkt = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void Wwa() {
        DSW();
        RelativeLayout relativeLayout = this.DSW;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                C6859tN.YFl().YFl(this.YFl.BPI().m55743x(), this.YFl.BPI().m55710E(), this.YFl.BPI().m55730k(), this.qsH, this.YFl);
            }
        }
        m59542lG();
    }

    /* JADX INFO: renamed from: lG */
    private void m59542lG() {
        C6957GS.YFl((View) this.DSW, 0);
        C6957GS.YFl((View) this.qsH, 0);
        C6957GS.YFl((View) this.f66168nc, 8);
    }

    public void AlY() {
        ImageView imageView = this.f66168nc;
        if (imageView != null) {
            C6957GS.YFl((View) imageView, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc
    /* JADX INFO: renamed from: Sg */
    protected void mo58849Sg() {
        if (!this.f66173wN || !VOe.m59549Sg(this.YoT)) {
            this.AlY = false;
        }
        super.mo58849Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc
    protected void YFl(boolean z2) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.NjR;
        if (imageView != null && imageView.getVisibility() == 0) {
            C6957GS.m60097wN(this.DSW);
        }
        mo58853tN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc, android.view.View
    public void onWindowFocusChanged(boolean z2) {
        ImageView imageView = this.NjR;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z2);
        } else {
            Wwa();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc, android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        ImageView imageView = this.NjR;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i3);
        } else {
            Wwa();
        }
    }

    public void setCanInterruptVideoPlay(boolean z2) {
        this.rkt = z2;
    }

    public void setShouldCheckNetChange(boolean z2) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.mo55673wN(z2);
        }
    }

    public void setShowAdInteractionView(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc
    /* JADX INFO: renamed from: tN */
    protected void mo58853tN() {
        if (this.rkt) {
            super.mo58853tN();
        }
    }

    /* JADX INFO: renamed from: wN */
    protected void m59543wN() {
        DSW();
        C6957GS.YFl((View) this.DSW, 0);
    }
}
