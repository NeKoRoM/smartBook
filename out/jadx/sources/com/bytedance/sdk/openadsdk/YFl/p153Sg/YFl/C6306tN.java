package com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.C6299Sg;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.qsH;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.YFl;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C6306tN extends qsH {
    protected AdSlot NjR;
    private boolean YoT;

    /* JADX INFO: renamed from: eT */
    protected String f65295eT;

    /* JADX INFO: renamed from: nc */
    protected C6766qO f65296nc;
    protected final Context qsH;

    public C6306tN(@NonNull Context context, Wwa wwa, AdSlot adSlot) {
        super(context, wwa, 5, true);
        this.f65295eT = "embeded_ad";
        this.YoT = false;
        this.f65297Sg.qsH(1);
        this.AlY.YFl(this);
        this.qsH = context;
        this.NjR = adSlot;
        YFl();
        m58033Sg();
    }

    /* JADX INFO: renamed from: Sg */
    private void m58033Sg() {
        C6766qO c6766qO = this.f65296nc;
        if (c6766qO != null) {
            c6766qO.setBackupListener(new InterfaceC5987tN() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.tN.1
                @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN
                public boolean YFl(ViewGroup viewGroup, int i3) {
                    YFl yFl = new YFl(C6306tN.this.f65296nc.getContext());
                    yFl.setExtraFuncationHelper(((qsH) C6306tN.this).AlY);
                    yFl.YFl(C6306tN.this.f65296nc);
                    return true;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(float f3, float f4) {
        C6766qO c6766qO = this.f65296nc;
        if (c6766qO != null && C6700tN.YFl(c6766qO.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.f65296nc.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.f65296nc.setLayoutParams(layoutParams);
            return;
        }
        int iM60090tN = C6957GS.m60090tN(this.qsH, f3);
        int iM60090tN2 = C6957GS.m60090tN(this.qsH, f4);
        ViewGroup.LayoutParams layoutParams2 = this.f65296nc.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iM60090tN, iM60090tN2);
        } else {
            layoutParams2.width = iM60090tN;
            layoutParams2.height = iM60090tN2;
        }
        this.f65296nc.setLayoutParams(layoutParams2);
    }

    public C6766qO AlY() {
        return this.f65296nc;
    }

    protected void YFl() {
        this.f65296nc = new C6766qO(this.qsH, this.f65297Sg, this.NjR, this.f65295eT);
        m58037tN();
    }

    public void YFl(boolean z2) {
        this.YoT = z2;
    }

    /* JADX INFO: renamed from: tN */
    protected void m58037tN() {
        C6766qO c6766qO = this.f65296nc;
        if (c6766qO != null) {
            c6766qO.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.tN.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i3) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i3) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f3, float f4) {
                    if (!C6306tN.this.f65296nc.m59579GA()) {
                        C6306tN.this.YFl(f3, f4);
                        if (C6306tN.this.YoT) {
                            C6306tN.this.f65296nc.qsH();
                            return;
                        }
                        return;
                    }
                    C6306tN c6306tN = C6306tN.this;
                    Context context = c6306tN.qsH;
                    Wwa wwa = ((qsH) c6306tN).f65297Sg;
                    C6306tN c6306tN2 = C6306tN.this;
                    C6299Sg c6299Sg = new C6299Sg(context, wwa, 5, c6306tN2.NjR, ((qsH) c6306tN2).AlY, ((qsH) C6306tN.this).YFl);
                    C6306tN c6306tN3 = C6306tN.this;
                    if (c6306tN3 instanceof C6305Sg) {
                        c6299Sg.YFl(((com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6306tN3.AlY()).getVideoAdListener());
                    }
                    ((qsH) C6306tN.this).AlY.YFl((YFl) C6306tN.this.f65296nc.getClickCreativeListener());
                    PAGMediaView pAGMediaViewNjR = ((qsH) C6306tN.this).AlY.NjR();
                    if (pAGMediaViewNjR == null) {
                        pAGMediaViewNjR = new PAGMediaView(C6306tN.this.qsH);
                    }
                    C6306tN.this.f65296nc.addView(pAGMediaViewNjR);
                }
            });
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58038wN() {
        C6766qO c6766qO = this.f65296nc;
        if (c6766qO != null) {
            c6766qO.NjR();
        }
    }
}
