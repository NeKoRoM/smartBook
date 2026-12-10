package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class YFl extends AlY {
    public YFl(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        float fWwa = this.f64289Sg.Wwa() / 100.0f;
        float fM57136qO = this.f64289Sg.m57136qO() / 100.0f;
        if ("reverse".equals(this.f64289Sg.rkt()) && this.f64289Sg.pDU() <= 0.0d) {
            fM57136qO = fWwa;
            fWwa = fM57136qO;
        }
        this.f64290tN.setAlpha(fWwa);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "alpha", fWwa, fM57136qO).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        return arrayList;
    }
}
