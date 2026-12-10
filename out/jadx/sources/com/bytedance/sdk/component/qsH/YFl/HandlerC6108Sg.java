package com.bytedance.sdk.component.qsH.YFl;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.YFl.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class HandlerC6108Sg extends HandlerC6128bZ implements InterfaceC6112tN {

    /* JADX INFO: renamed from: Sg */
    private final HandlerThread f64580Sg;

    HandlerC6108Sg(HandlerThread handlerThread, HandlerC6128bZ.YFl yFl) {
        super(handlerThread.getLooper(), yFl);
        this.f64580Sg = handlerThread;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57416Sg() {
        HandlerThread handlerThread = this.f64580Sg;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // com.bytedance.sdk.component.qsH.YFl.InterfaceC6112tN
    public void YFl() {
        removeCallbacksAndMessages(null);
        WeakReference<HandlerC6128bZ.YFl> weakReference = this.YFl;
        if (weakReference != null) {
            weakReference.clear();
            this.YFl = null;
        }
    }

    public void YFl(HandlerC6128bZ.YFl yFl) {
        this.YFl = new WeakReference<>(yFl);
    }
}
