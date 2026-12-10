package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6035eT;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.GA */
/* JADX INFO: loaded from: classes7.dex */
public class C6015GA extends AlY {
    public C6015GA(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        View view = this.f64290tN;
        if ((view instanceof ImageView) && (view.getParent() instanceof C6035eT)) {
            View view2 = (View) this.f64290tN.getParent();
            this.f64290tN = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.f64290tN.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        return arrayList;
    }
}
