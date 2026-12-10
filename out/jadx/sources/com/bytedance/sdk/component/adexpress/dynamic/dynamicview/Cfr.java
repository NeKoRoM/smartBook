package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.C5977tN;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes11.dex */
public class Cfr extends C6043vc implements InterfaceC6046tN {
    private boolean YFl;

    public Cfr(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        if (dynamicRootView.getRenderRequest() != null) {
            this.YFl = dynamicRootView.getRenderRequest().m56942GA();
        }
        this.DSW = this.qsH;
        ImageView imageView = new ImageView(context);
        this.f64346EH = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().UZM()) {
            return;
        }
        this.f64346EH.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        Drawable drawableM57505tN;
        super.NjR();
        ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableYFl = C5977tN.YFl(getContext(), this.YoT);
        if (drawableYFl != null) {
            ((ImageView) this.f64346EH).setBackground(drawableYFl);
        }
        if (this.YFl) {
            drawableM57505tN = C6133qO.m57505tN(getContext(), "tt_close_btn");
        } else {
            drawableM57505tN = C6133qO.m57505tN(getContext(), "tt_skip_btn");
            if (drawableM57505tN != null) {
                drawableM57505tN.setAutoMirrored(true);
            }
        }
        if (drawableM57505tN != null) {
            ((ImageView) this.f64346EH).setImageDrawable(drawableM57505tN);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN
    public void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        int i4 = 0;
        if (!z2 && !z3) {
            i4 = 8;
        }
        setVisibility(i4);
    }
}
