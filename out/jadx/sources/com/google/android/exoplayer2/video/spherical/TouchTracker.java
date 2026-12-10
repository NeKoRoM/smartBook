package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {

    /* JADX INFO: renamed from: d */
    private final Listener f80974d;

    /* JADX INFO: renamed from: f */
    private final float f80975f;

    /* JADX INFO: renamed from: g */
    private final GestureDetector f80976g;

    /* JADX INFO: renamed from: b */
    private final PointF f80972b = new PointF();

    /* JADX INFO: renamed from: c */
    private final PointF f80973c = new PointF();

    /* JADX INFO: renamed from: h */
    private volatile float f80977h = 3.1415927f;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        /* JADX INFO: renamed from: b */
        void mo74369b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public TouchTracker(Context context, Listener listener, float f3) {
        this.f80974d = listener;
        this.f80975f = f3;
        this.f80976g = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.OrientationListener.Listener
    /* JADX INFO: renamed from: a */
    public void mo74330a(float[] fArr, float f3) {
        this.f80977h = -f3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f80972b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
        float x2 = (motionEvent2.getX() - this.f80972b.x) / this.f80975f;
        float y2 = motionEvent2.getY();
        PointF pointF = this.f80972b;
        float f5 = (y2 - pointF.y) / this.f80975f;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d3 = this.f80977h;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        PointF pointF2 = this.f80973c;
        pointF2.x -= (fCos * x2) - (fSin * f5);
        float f6 = pointF2.y + (fSin * x2) + (fCos * f5);
        pointF2.y = f6;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f6));
        this.f80974d.mo74369b(this.f80973c);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f80974d.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f80976g.onTouchEvent(motionEvent);
    }
}
