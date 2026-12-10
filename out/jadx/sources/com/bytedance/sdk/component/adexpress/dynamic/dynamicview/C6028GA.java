package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.GA */
/* JADX INFO: loaded from: classes13.dex */
public class C6028GA extends C6043vc {
    public C6028GA(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        TextView textView = new TextView(context);
        this.f64346EH = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
    }

    private boolean YFl() {
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.YoT.f64173Sg) && this.YoT.f64173Sg.contains("adx:")) || C6070eT.m57343Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        this.f64346EH.setTextAlignment(this.YoT.qsH());
        ((TextView) this.f64346EH).setTextColor(this.YoT.DSW());
        ((TextView) this.f64346EH).setTextSize(this.YoT.m57123wN());
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            ((TextView) this.f64346EH).setIncludeFontPadding(false);
            ((TextView) this.f64346EH).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.qsH) - this.YoT.m57096Sg()) - this.YoT.YFl()) - 0.5f, this.YoT.m57123wN()));
            ((TextView) this.f64346EH).setText(C6133qO.YFl(getContext(), "tt_logo_en"));
            return true;
        }
        if (!YFl()) {
            ((TextView) this.f64346EH).setText(C6133qO.m57502Sg(getContext(), "tt_logo_cn"));
            return true;
        }
        if (C6070eT.m57343Sg()) {
            ((TextView) this.f64346EH).setText(C6070eT.YFl());
            return true;
        }
        ((TextView) this.f64346EH).setText(C6070eT.YFl(this.YoT.f64173Sg));
        return true;
    }
}
