package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class DSW extends C6043vc {
    public DSW(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.YFl yFl = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.YFl(context);
        this.f64346EH = yFl;
        yFl.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (TextUtils.equals("download-progress-button", this.f64347GA.m57167nc().m57288Sg()) && TextUtils.isEmpty(this.YoT.m57116nc())) {
            this.f64346EH.setVisibility(4);
            return true;
        }
        this.f64346EH.setTextAlignment(this.YoT.qsH());
        ((TextView) this.f64346EH).setText(this.YoT.m57116nc());
        ((TextView) this.f64346EH).setTextColor(this.YoT.DSW());
        ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN());
        ((TextView) this.f64346EH).setGravity(17);
        ((TextView) this.f64346EH).setIncludeFontPadding(false);
        if ("fillButton".equals(this.f64347GA.m57167nc().m57288Sg())) {
            this.f64346EH.setPadding(0, 0, 0, 0);
        } else {
            this.f64346EH.setPadding(this.YoT.m57120tN(), this.YoT.m57096Sg(), this.YoT.AlY(), this.YoT.YFl());
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg() || !"fillButton".equals(this.f64347GA.m57167nc().m57288Sg())) {
            return super.getWidgetLayoutParams();
        }
        ((TextView) this.f64346EH).setEllipsize(TextUtils.TruncateAt.END);
        ((TextView) this.f64346EH).setMaxLines(1);
        FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
        widgetLayoutParams.width -= this.YoT.Wwa() * 2;
        widgetLayoutParams.height -= this.YoT.Wwa() * 2;
        widgetLayoutParams.topMargin += this.YoT.Wwa();
        int iWwa = widgetLayoutParams.leftMargin + this.YoT.Wwa();
        widgetLayoutParams.leftMargin = iWwa;
        widgetLayoutParams.setMarginStart(iWwa);
        widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
        return widgetLayoutParams;
    }
}
