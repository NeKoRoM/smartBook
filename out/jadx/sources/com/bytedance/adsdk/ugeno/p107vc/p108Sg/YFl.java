package com.bytedance.adsdk.ugeno.p107vc.p108Sg;

import android.view.View;
import com.bytedance.adsdk.ugeno.qsH.C5886tN;

/* JADX INFO: loaded from: classes11.dex */
public class YFl implements C5886tN.wN {
    final float YFl = 0.8f;

    /* JADX INFO: renamed from: Sg */
    final float f63729Sg = 0.5f;

    @Override // com.bytedance.adsdk.ugeno.qsH.C5886tN.wN
    public void YFl(View view, float f3) {
        float f4 = ((f3 < 0.0f ? 0.19999999f : -0.19999999f) * f3) + 1.0f;
        float f5 = (f3 * (f3 < 0.0f ? 0.5f : -0.5f)) + 1.0f;
        if (f3 < 0.0f) {
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight() / 2);
        } else {
            view.setPivotX(0.0f);
            view.setPivotY(view.getHeight() / 2);
        }
        view.setScaleX(f4);
        view.setScaleY(f4);
        view.setAlpha(Math.abs(f5));
    }
}
