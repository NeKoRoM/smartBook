package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.EH */
/* JADX INFO: loaded from: classes4.dex */
public class C6014EH extends AlY {
    public C6014EH(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        float f3;
        float fYFl = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.m57141vc());
        float fYFl2 = com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.DSW());
        float f4 = 0.0f;
        if ("reverse".equals(this.f64289Sg.rkt())) {
            f4 = fYFl;
            f3 = fYFl2;
            fYFl = 0.0f;
            fYFl2 = 0.0f;
        } else {
            f3 = 0.0f;
        }
        if (C5975Sg.YFl(this.f64290tN.getContext())) {
            fYFl = -fYFl;
            f4 = -f4;
        }
        this.f64290tN.setTranslationX(fYFl);
        this.f64290tN.setTranslationY(fYFl2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationX", fYFl, f4).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f64290tN, "translationY", fYFl2, f3).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        arrayList.add(YFl(duration2));
        return arrayList;
    }
}
