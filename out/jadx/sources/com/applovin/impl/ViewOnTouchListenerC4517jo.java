package com.applovin.impl;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.applovin.impl.jo */
/* JADX INFO: loaded from: classes9.dex */
final class ViewOnTouchListenerC4517jo extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C5242wg.a {

    /* JADX INFO: renamed from: c */
    private final a f55564c;

    /* JADX INFO: renamed from: d */
    private final float f55565d;

    /* JADX INFO: renamed from: e */
    private final GestureDetector f55566e;

    /* JADX INFO: renamed from: a */
    private final PointF f55562a = new PointF();

    /* JADX INFO: renamed from: b */
    private final PointF f55563b = new PointF();

    /* JADX INFO: renamed from: f */
    private volatile float f55567f = 3.1415927f;

    /* JADX INFO: renamed from: com.applovin.impl.jo$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo49103a(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public ViewOnTouchListenerC4517jo(Context context, a aVar, float f3) {
        this.f55564c = aVar;
        this.f55565d = f3;
        this.f55566e = new GestureDetector(context, this);
    }

    @Override // com.applovin.impl.C5242wg.a
    /* JADX INFO: renamed from: a */
    public void mo49102a(float[] fArr, float f3) {
        this.f55567f = -f3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f55562a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
        float x2 = (motionEvent2.getX() - this.f55562a.x) / this.f55565d;
        float y2 = motionEvent2.getY();
        PointF pointF = this.f55562a;
        float f5 = (y2 - pointF.y) / this.f55565d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d3 = this.f55567f;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        PointF pointF2 = this.f55563b;
        pointF2.x -= (fCos * x2) - (fSin * f5);
        float f6 = pointF2.y + (fSin * x2) + (fCos * f5);
        pointF2.y = f6;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f6));
        this.f55564c.mo49103a(this.f55563b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f55564c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f55566e.onTouchEvent(motionEvent);
    }
}
