package androidx.media3.exoplayer.video.spherical;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes12.dex */
final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {

    /* JADX INFO: renamed from: b */
    private final PointF f43902b;

    /* JADX INFO: renamed from: c */
    private final PointF f43903c;

    /* JADX INFO: renamed from: d */
    private final Listener f43904d;

    /* JADX INFO: renamed from: f */
    private final float f43905f;

    /* JADX INFO: renamed from: g */
    private final GestureDetector f43906g;

    /* JADX INFO: renamed from: h */
    private volatile float f43907h;

    public interface Listener {
        /* JADX INFO: renamed from: b */
        void mo37158b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
    /* JADX INFO: renamed from: a */
    public void mo37119a(float[] fArr, float f3) {
        this.f43907h = -f3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f43902b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
        float x2 = (motionEvent2.getX() - this.f43902b.x) / this.f43905f;
        float y2 = motionEvent2.getY();
        PointF pointF = this.f43902b;
        float f5 = (y2 - pointF.y) / this.f43905f;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d3 = this.f43907h;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        PointF pointF2 = this.f43903c;
        pointF2.x -= (fCos * x2) - (fSin * f5);
        float f6 = pointF2.y + (fSin * x2) + (fCos * f5);
        pointF2.y = f6;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f6));
        this.f43904d.mo37158b(this.f43903c);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f43904d.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f43906g.onTouchEvent(motionEvent);
    }
}
