package lecho.lib.hellocharts.gesture;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes5.dex */
public class PreviewChartTouchHandler extends ChartTouchHandler {

    /* JADX INFO: loaded from: classes.dex */
    protected class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PreviewChartTouchHandler f183170a;

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            if (!this.f183170a.f183146h) {
                return false;
            }
            float currentSpan = scaleGestureDetector.getCurrentSpan() / scaleGestureDetector.getPreviousSpan();
            if (Float.isInfinite(currentSpan)) {
                currentSpan = 1.0f;
            }
            PreviewChartTouchHandler previewChartTouchHandler = this.f183170a;
            return previewChartTouchHandler.f183142d.m160866c(previewChartTouchHandler.f183144f, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), currentSpan);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    protected class PreviewChartGestureListener extends ChartTouchHandler.ChartGestureListener {
        @Override // lecho.lib.hellocharts.gesture.ChartTouchHandler.ChartGestureListener, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            return super.onFling(motionEvent, motionEvent2, -f3, -f4);
        }

        @Override // lecho.lib.hellocharts.gesture.ChartTouchHandler.ChartGestureListener, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            return super.onScroll(motionEvent, motionEvent2, -f3, -f4);
        }
    }
}
