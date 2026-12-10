package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.C5977tN;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes7.dex */
public class NjR extends C6043vc {
    public NjR(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            this.f64346EH = new ImageView(context);
        } else {
            this.f64346EH = new com.bytedance.sdk.component.adexpress.p124vc.NjR(context);
        }
        this.f64346EH.setTag(3);
        addView(this.f64346EH, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f64346EH);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            Drawable drawableYFl = C5977tN.YFl(getContext(), this.YoT);
            if (drawableYFl != null) {
                this.f64346EH.setBackground(drawableYFl);
            }
            int iAlY = C6133qO.AlY(getContext(), "tt_close_btn");
            if (iAlY > 0) {
                ((ImageView) this.f64346EH).setImageResource(iAlY);
            }
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57111lG());
        View view = this.f64346EH;
        if (view instanceof com.bytedance.sdk.component.adexpress.p124vc.NjR) {
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) view).setRadius((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57088EH()));
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) this.f64346EH).setStrokeWidth(iYFl);
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) this.f64346EH).setStrokeColor(this.YoT.rkt());
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) this.f64346EH).setBgColor(this.YoT.dXO());
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) this.f64346EH).setDislikeColor(this.YoT.DSW());
            ((com.bytedance.sdk.component.adexpress.p124vc.NjR) this.f64346EH).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, 1.0f));
        }
        return true;
    }
}
