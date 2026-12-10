package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;

/* JADX INFO: loaded from: classes7.dex */
final class my1 extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, q91.InterfaceC22305a {

    /* JADX INFO: renamed from: c */
    private final InterfaceC22099a f155748c;

    /* JADX INFO: renamed from: e */
    private final GestureDetector f155750e;

    /* JADX INFO: renamed from: a */
    private final PointF f155746a = new PointF();

    /* JADX INFO: renamed from: b */
    private final PointF f155747b = new PointF();

    /* JADX INFO: renamed from: d */
    private final float f155749d = 25.0f;

    /* JADX INFO: renamed from: f */
    private volatile float f155751f = 3.1415927f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.my1$a */
    public interface InterfaceC22099a {
    }

    public my1(Context context, InterfaceC22099a interfaceC22099a) {
        this.f155748c = interfaceC22099a;
        this.f155750e = new GestureDetector(context, this);
    }

    @Override // com.yandex.mobile.ads.impl.q91.InterfaceC22305a
    @BinderThread
    /* JADX INFO: renamed from: a */
    public final void mo139003a(float[] fArr, float f3) {
        this.f155751f = -f3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f155746a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
        float x2 = (motionEvent2.getX() - this.f155746a.x) / this.f155749d;
        float y2 = motionEvent2.getY();
        PointF pointF = this.f155746a;
        float f5 = (y2 - pointF.y) / this.f155749d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d3 = this.f155751f;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        PointF pointF2 = this.f155747b;
        pointF2.x -= (fCos * x2) - (fSin * f5);
        float f6 = (fCos * f5) + (fSin * x2) + pointF2.y;
        pointF2.y = f6;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f6));
        ((uu1.C22583a) this.f155748c).m141785a(this.f155747b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return ((uu1.C22583a) this.f155748c).m141786a(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f155750e.onTouchEvent(motionEvent);
    }
}
