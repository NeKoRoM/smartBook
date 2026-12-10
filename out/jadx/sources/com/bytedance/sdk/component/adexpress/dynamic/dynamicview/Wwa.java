package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: loaded from: classes6.dex */
public class Wwa extends C6043vc {
    public C6031Sg YFl;

    public Wwa(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        return super.NjR();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    protected GradientDrawable YFl(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        C6031Sg c6031Sg = new C6031Sg(orientation, iArr);
        this.YFl = c6031Sg;
        return c6031Sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    protected C6031Sg YFl(Bitmap bitmap) {
        YFl yFl = new YFl(bitmap, this.YFl);
        this.YFl = yFl;
        return yFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    protected GradientDrawable getDrawable() {
        C6031Sg c6031Sg = new C6031Sg();
        this.YFl = c6031Sg;
        return c6031Sg;
    }
}
