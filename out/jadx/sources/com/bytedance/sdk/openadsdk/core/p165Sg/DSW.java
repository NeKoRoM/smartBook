package com.bytedance.sdk.openadsdk.core.p165Sg;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.YoT.YFl;
import com.bytedance.sdk.openadsdk.utils.C6956GA;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DSW extends AbstractViewOnClickListenerC6640tN {

    /* JADX INFO: renamed from: Sg */
    private final YFl f66282Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private AbstractViewOnClickListenerC6640tN f66283tN;

    public DSW(String str, YFl yFl) {
        this(str, yFl, null);
    }

    public DSW(String str, YFl yFl, AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN) {
        this.YFl = str;
        this.f66282Sg = yFl;
        this.f66283tN = abstractViewOnClickListenerC6640tN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    protected void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        YFl yFl = this.f66282Sg;
        if (yFl != null) {
            yFl.m59020wN(this.YFl);
        }
        if (view != null) {
            if (view.getId() == C6956GA.f67505tN) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == C6956GA.DSW) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.YFl);
            }
        }
        AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN = this.f66283tN;
        if (abstractViewOnClickListenerC6640tN != null) {
            abstractViewOnClickListenerC6640tN.UZM = this.UZM;
            abstractViewOnClickListenerC6640tN.f66303YI = this.f66303YI;
            abstractViewOnClickListenerC6640tN.f66301Ga = this.f66301Ga;
            int i3 = this.f66301Ga;
            abstractViewOnClickListenerC6640tN.dXO = i3;
            abstractViewOnClickListenerC6640tN.Cfr = i3;
            abstractViewOnClickListenerC6640tN.YFl(view, f3, f4, f5, f6, sparseArray, z2);
        }
    }

    public void YFl(AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN) {
        this.f66283tN = abstractViewOnClickListenerC6640tN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }
}
