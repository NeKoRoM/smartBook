package com.bytedance.adsdk.ugeno.NjR.p099Sg;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class YFl extends FrameLayout {

    /* JADX INFO: renamed from: Sg */
    private Map<Integer, C5879nc> f63476Sg;
    private InterfaceC5887tN YFl;

    public YFl(Context context) {
        super(context);
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.YFl = interfaceC5887tN;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, C5879nc> map = this.f63476Sg;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56544vc();
        }
        super.onLayout(z2, i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN2 = this.YFl;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.YFl(i3, i4, i5, i6);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            super.onMeasure(iArrYFl[0], iArrYFl[1]);
        } else {
            super.onMeasure(i3, i4);
        }
        InterfaceC5887tN interfaceC5887tN2 = this.YFl;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.mo56545wN();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.YFl;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    public void setEventMap(Map<Integer, C5879nc> map) {
        this.f63476Sg = map;
    }
}
