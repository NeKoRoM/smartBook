package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.wN */
/* JADX INFO: loaded from: classes11.dex */
public class C6581wN implements InterfaceC6293Sg {

    /* JADX INFO: renamed from: Sg */
    private final AtomicBoolean f66057Sg = new AtomicBoolean(false);
    private final PAGAppOpenAdInteractionListener YFl;

    public C6581wN(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.YFl = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg
    /* JADX INFO: renamed from: Sg */
    public void mo58015Sg() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.YFl;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg
    public void YFl() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.YFl;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.YFl;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg
    /* JADX INFO: renamed from: tN */
    public void mo58016tN() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (this.f66057Sg.getAndSet(true) || (pAGAppOpenAdInteractionListener = this.YFl) == null) {
            return;
        }
        pAGAppOpenAdInteractionListener.onAdDismissed();
    }
}
