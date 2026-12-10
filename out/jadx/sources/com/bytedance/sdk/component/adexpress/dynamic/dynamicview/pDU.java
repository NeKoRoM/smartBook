package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes11.dex */
public class pDU extends C6043vc {
    public pDU(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        ImageView imageView = new ImageView(context);
        this.f64346EH = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            this.qsH = Math.max(dynamicRootView.getLogoUnionHeight(), this.qsH);
        }
        addView(this.f64346EH, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        ((ImageView) this.f64346EH).setImageResource(C6133qO.AlY(getContext(), "tt_ad_logo"));
        ((ImageView) this.f64346EH).setColorFilter(this.YoT.DSW(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
