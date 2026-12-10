package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.eT */
/* JADX INFO: loaded from: classes11.dex */
public class C6017eT extends AlY {
    public C6017eT(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 == null || !(viewGroup2 instanceof AbstractC6044wN)) {
                return;
            }
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 == null || !(viewGroup3 instanceof AbstractC6044wN)) {
                return;
            }
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        float f3;
        float fM57133eT = (float) this.f64289Sg.m57133eT();
        float fYoT = (float) this.f64289Sg.YoT();
        String strRkt = this.f64289Sg.rkt();
        float f4 = 1.0f;
        if ("reverse".equals(strRkt) || "alternate-reverse".equals(strRkt)) {
            f3 = 1.0f;
        } else {
            f4 = fM57133eT;
            f3 = fYoT;
            fM57133eT = 1.0f;
            fYoT = 1.0f;
        }
        this.f64290tN.setTag(2097610710, this.f64289Sg.m57129Sg());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "scaleX", fM57133eT, f4).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f64290tN, "scaleY", fYoT, f3).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        arrayList.add(YFl(duration2));
        return arrayList;
    }
}
