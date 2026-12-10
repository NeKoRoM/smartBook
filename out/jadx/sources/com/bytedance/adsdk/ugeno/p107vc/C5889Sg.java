package com.bytedance.adsdk.ugeno.p107vc;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.vc.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C5889Sg extends YFl<AbstractViewOnTouchListenerC5858Sg> {

    /* JADX INFO: renamed from: tN */
    private InterfaceC5887tN f63728tN;

    public C5889Sg(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.p107vc.YFl
    public View DSW(int i3) {
        return ((AbstractViewOnTouchListenerC5858Sg) this.YFl.get(i3)).NjR();
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.f63728tN = interfaceC5887tN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63728tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63728tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.f63728tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56544vc();
        }
        super.onLayout(z2, i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN2 = this.f63728tN;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.YFl(i3, i4, i5, i6);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.f63728tN;
        if (interfaceC5887tN != null) {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            super.onMeasure(iArrYFl[0], iArrYFl[1]);
        } else {
            super.onMeasure(i3, i4);
        }
        InterfaceC5887tN interfaceC5887tN2 = this.f63728tN;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.mo56545wN();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.f63728tN;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }
}
