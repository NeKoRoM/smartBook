package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.C5977tN;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nc */
/* JADX INFO: loaded from: classes7.dex */
public class C6039nc extends C6043vc {
    public C6039nc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            ImageView imageView = new ImageView(context);
            this.f64346EH = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.DSW = this.qsH;
        } else {
            this.f64346EH = new TextView(context);
        }
        this.f64346EH.setTag(3);
        addView(this.f64346EH, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f64346EH);
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().qsH() && dynamicRootView.getRenderRequest().UZM()) {
                return;
            }
            this.f64346EH.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            Drawable drawableYFl = C5977tN.YFl(getContext(), this.YoT);
            if (drawableYFl != null) {
                ((ImageView) this.f64346EH).setBackground(drawableYFl);
            }
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iAlY = C6133qO.AlY(getContext(), "tt_reward_full_feedback");
            if (iAlY > 0) {
                ((ImageView) this.f64346EH).setImageResource(iAlY);
            }
            return true;
        }
        ((TextView) this.f64346EH).setText(getText());
        this.f64346EH.setTextAlignment(this.YoT.qsH());
        ((TextView) this.f64346EH).setTextColor(this.YoT.DSW());
        ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN());
        this.f64346EH.setBackground(getBackgroundDrawable());
        if (this.YoT.m57094Ne()) {
            int iVOe = this.YoT.VOe();
            if (iVOe > 0) {
                ((TextView) this.f64346EH).setLines(iVOe);
                ((TextView) this.f64346EH).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.f64346EH).setMaxLines(1);
            ((TextView) this.f64346EH).setGravity(17);
            ((TextView) this.f64346EH).setEllipsize(TextUtils.TruncateAt.END);
        }
        this.f64346EH.setPadding((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57096Sg()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.YFl()));
        ((TextView) this.f64346EH).setGravity(17);
        return true;
    }

    public String getText() {
        return C6133qO.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), "tt_reward_feedback");
    }
}
