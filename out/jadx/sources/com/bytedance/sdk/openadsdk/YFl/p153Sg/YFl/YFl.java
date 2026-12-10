package com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;

/* JADX INFO: loaded from: classes.dex */
public class YFl extends com.bytedance.sdk.openadsdk.core.qsH.YFl {

    /* JADX INFO: renamed from: GA */
    private com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl f65294GA;
    private C6766qO YFl;

    public YFl(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    protected void YFl(View view, int i3, pDU pdu) {
        C6766qO c6766qO = this.YFl;
        if (c6766qO != null) {
            c6766qO.YFl(view, i3, pdu);
        }
    }

    public void YFl(C6766qO c6766qO) {
        this.YFl = c6766qO;
        c6766qO.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl yFl) {
        this.f65294GA = yFl;
    }
}
