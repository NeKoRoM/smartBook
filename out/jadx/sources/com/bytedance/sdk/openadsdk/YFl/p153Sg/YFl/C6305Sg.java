package com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6305Sg extends C6306tN {
    public C6305Sg(@NonNull Context context, Wwa wwa, AdSlot adSlot) {
        super(context, wwa, adSlot);
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m58031Sg() {
        C6766qO c6766qO = this.f65296nc;
        if (c6766qO != null) {
            return ((com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6766qO).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6306tN
    protected void YFl() {
        com.bytedance.sdk.openadsdk.core.qsH.Wwa wwa = new com.bytedance.sdk.openadsdk.core.qsH.Wwa(((C6306tN) this).qsH, this.f65297Sg, ((C6306tN) this).NjR, this.f65295eT);
        this.f65296nc = wwa;
        this.YFl.YFl(wwa.getVideoController());
        m58037tN();
    }
}
