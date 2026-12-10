package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.C5977tN;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hQ */
/* JADX INFO: loaded from: classes11.dex */
public class C6036hQ extends C6043vc implements InterfaceC6046tN {
    private boolean YFl;

    public C6036hQ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.DSW = this.qsH;
        ImageView imageView = new ImageView(context);
        this.f64346EH = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().UZM()) {
                this.f64346EH.setVisibility(8);
                setVisibility(8);
            }
            this.YFl = dynamicRootView.getRenderRequest().m56942GA();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        View view = this.f64346EH;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawableYFl = C5977tN.YFl(getContext(), this.YoT);
            if (drawableYFl != null) {
                ((ImageView) this.f64346EH).setBackground(drawableYFl);
            }
            Drawable drawableM57505tN = this.YFl ? C6133qO.m57505tN(getContext(), "tt_close_btn") : C6133qO.m57505tN(getContext(), "tt_skip_btn");
            if (drawableM57505tN != null) {
                drawableM57505tN.setAutoMirrored(true);
                ((ImageView) this.f64346EH).setImageDrawable(drawableM57505tN);
            }
            int iYFl = (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57096Sg());
            this.f64346EH.setPadding(iYFl, iYFl, iYFl, iYFl);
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
