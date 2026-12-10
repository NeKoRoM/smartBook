package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C6020vc extends AlY {
    public C6020vc(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        float f3 = this.f64290tN.getLayoutParams().width;
        this.f64290tN.setTranslationX(f3);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationX", f3, 0.0f).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f64290tN, "alpha", 0.0f, 1.0f).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        arrayList.add(YFl(duration2));
        return arrayList;
    }
}
