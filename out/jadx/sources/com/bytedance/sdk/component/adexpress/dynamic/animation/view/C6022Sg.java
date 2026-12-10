package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.view.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6022Sg extends ImageView implements IAnimation {
    private float AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64299Sg;
    C6023tN YFl;

    /* JADX INFO: renamed from: tN */
    private float f64300tN;

    /* JADX INFO: renamed from: vc */
    private DSW f64301vc;

    /* JADX INFO: renamed from: wN */
    private float f64302wN;

    public C6022Sg(Context context) {
        super(context);
        this.YFl = new C6023tN();
    }

    public DSW getBrickNativeValue() {
        return this.f64301vc;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.f64299Sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.f64300tN;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.f64302wN;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        DSW dsw;
        super.onDraw(canvas);
        this.YFl.YFl(canvas, this, this);
        if (getRippleValue() == 0.0f || (dsw = this.f64301vc) == null || dsw.m57096Sg() <= 0) {
            return;
        }
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.YFl.YFl(this, i3, i4);
    }

    public void setBrickNativeValue(DSW dsw) {
        this.f64301vc = dsw;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f3) {
        this.AlY = f3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f3) {
        this.f64299Sg = f3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f3) {
        this.f64300tN = f3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f3) {
        this.f64302wN = f3;
        this.YFl.YFl(this, f3);
    }
}
