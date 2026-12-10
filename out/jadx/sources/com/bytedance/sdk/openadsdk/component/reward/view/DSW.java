package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;

/* JADX INFO: loaded from: classes7.dex */
public class DSW extends C6824tN {
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl YFl;

    public DSW(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        super(yFl.BPI);
        this.YFl = yFl;
        if (yFl.f65811UT == null) {
            setFitsSystemWindows(true);
        }
    }

    private void YFl(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void YFl(AbstractC6491Sg abstractC6491Sg) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutQsH;
        abstractC6491Sg.YFl(this);
        if (this.YFl.YFl != 1 && (rFEndCardBackUpLayoutQsH = abstractC6491Sg.qsH()) != null) {
            addView(rFEndCardBackUpLayoutQsH, new FrameLayout.LayoutParams(-1, -1));
        }
        YFl(abstractC6491Sg.NjR(), this);
        YFl(abstractC6491Sg.m58341nc(), this);
    }
}
