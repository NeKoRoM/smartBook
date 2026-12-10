package lecho.lib.hellocharts.gesture;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.core.widget.ScrollerCompat;
import lecho.lib.hellocharts.view.PieChartView;

/* JADX INFO: loaded from: classes2.dex */
public class PieChartTouchHandler extends ChartTouchHandler {

    /* JADX INFO: renamed from: q */
    protected ScrollerCompat f183166q;

    /* JADX INFO: renamed from: r */
    protected PieChartView f183167r;

    /* JADX INFO: renamed from: s */
    private boolean f183168s;

    /* JADX INFO: loaded from: classes14.dex */
    private class ChartGestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PieChartTouchHandler f183169b;

        /* JADX INFO: renamed from: a */
        private float m160872a(float f3, float f4, float f5, float f6) {
            return ((float) Math.sqrt((f3 * f3) + (f4 * f4))) * Math.signum(((-f6) * f3) + (f5 * f4));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!this.f183169b.f183168s) {
                return false;
            }
            this.f183169b.f183166q.m28748a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            if (!this.f183169b.f183168s) {
                return false;
            }
            RectF circleOval = this.f183169b.f183167r.getCircleOval();
            float fM160872a = m160872a(f3, f4, motionEvent2.getX() - circleOval.centerX(), motionEvent2.getY() - circleOval.centerY());
            this.f183169b.f183166q.m28748a();
            PieChartTouchHandler pieChartTouchHandler = this.f183169b;
            pieChartTouchHandler.f183166q.m28750e(0, pieChartTouchHandler.f183167r.getChartRotation(), 0, ((int) fM160872a) / 4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            if (!this.f183169b.f183168s) {
                return false;
            }
            RectF circleOval = this.f183169b.f183167r.getCircleOval();
            float fM160872a = m160872a(f3, f4, motionEvent2.getX() - circleOval.centerX(), motionEvent2.getY() - circleOval.centerY());
            PieChartView pieChartView = this.f183169b.f183167r;
            pieChartView.m161153f(pieChartView.getChartRotation() - (((int) fM160872a) / 4), false);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            return false;
        }
    }

    @Override // lecho.lib.hellocharts.gesture.ChartTouchHandler
    /* JADX INFO: renamed from: e */
    public boolean mo160853e() {
        if (this.f183168s && this.f183166q.m28749b()) {
            this.f183167r.m161153f(this.f183166q.m28752g(), false);
        }
        return false;
    }

    @Override // lecho.lib.hellocharts.gesture.ChartTouchHandler
    /* JADX INFO: renamed from: i */
    public boolean mo160855i(MotionEvent motionEvent) {
        boolean zMo160855i = super.mo160855i(motionEvent);
        if (this.f183168s) {
            return this.f183139a.onTouchEvent(motionEvent) || zMo160855i;
        }
        return zMo160855i;
    }

    /* JADX INFO: renamed from: r */
    public void m160871r(boolean z2) {
        this.f183168s = z2;
    }
}
