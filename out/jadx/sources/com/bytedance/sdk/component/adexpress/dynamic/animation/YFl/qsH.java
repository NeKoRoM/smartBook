package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class qsH extends AlY {
    public qsH(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> YFl() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ((ViewGroup) this.f64290tN.getParent()).setClipChildren(false);
        ((ViewGroup) this.f64290tN.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.f64290tN.getParent().getParent().getParent()).setClipChildren(false);
        this.f64290tN.setTag(2097610712, this.f64289Sg.qsH());
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        return arrayList;
    }
}
