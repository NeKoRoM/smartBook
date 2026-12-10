package com.bytedance.adsdk.ugeno.NjR.p101vc;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.YFl.C5867vc;
import com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN;
import com.bytedance.adsdk.ugeno.core.IAnimation;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends TextView implements InterfaceC5868wN, IAnimation {

    /* JADX INFO: renamed from: Sg */
    private float f63491Sg;
    private InterfaceC5887tN YFl;

    /* JADX INFO: renamed from: tN */
    private C5867vc f63492tN;

    public YFl(Context context) {
        super(context);
        this.f63492tN = new C5867vc(this);
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.YFl = interfaceC5887tN;
    }

    public float getBorderRadius() {
        return this.f63492tN.YFl();
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.f63491Sg;
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN
    public float getShine() {
        return this.f63492tN.getShine();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(canvas, this);
            this.YFl.YFl(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(i3, i4, i5, i6);
        }
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN == null) {
            super.onMeasure(i3, i4);
        } else {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            super.onMeasure(iArrYFl[0], iArrYFl[1]);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i5);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f63492tN.YFl(i3);
    }

    public void setBorderRadius(float f3) {
        C5867vc c5867vc = this.f63492tN;
        if (c5867vc != null) {
            c5867vc.YFl(f3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f3) {
        this.f63491Sg = f3;
        C5867vc c5867vc = this.f63492tN;
        if (c5867vc != null) {
            c5867vc.m56567Sg(f3);
        }
        postInvalidate();
    }

    public void setShine(float f3) {
        C5867vc c5867vc = this.f63492tN;
        if (c5867vc != null) {
            c5867vc.m56568tN(f3);
        }
    }
}
