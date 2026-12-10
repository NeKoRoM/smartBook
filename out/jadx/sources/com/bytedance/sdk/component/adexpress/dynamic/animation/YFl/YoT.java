package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class YoT extends AlY {
    public YoT(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> YFl() {
        int i3;
        int i4;
        this.f64290tN.setTag(2097610711, Integer.valueOf(this.f64289Sg.AlY()));
        View view = this.f64290tN;
        if (view == null || !C5975Sg.YFl(view.getContext())) {
            i3 = 0;
            i4 = 1;
        } else {
            i3 = 1;
            i4 = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "shineValue", i3, i4).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        return arrayList;
    }
}
