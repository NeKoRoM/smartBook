package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.renderer.ChartRenderer;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes6.dex */
public class ChartTouchHandler {

    /* JADX INFO: renamed from: a */
    protected GestureDetector f183139a;

    /* JADX INFO: renamed from: b */
    protected ScaleGestureDetector f183140b;

    /* JADX INFO: renamed from: c */
    protected ChartScroller f183141c;

    /* JADX INFO: renamed from: d */
    protected ChartZoomer f183142d;

    /* JADX INFO: renamed from: e */
    protected Chart f183143e;

    /* JADX INFO: renamed from: f */
    protected ChartComputator f183144f;

    /* JADX INFO: renamed from: g */
    protected ChartRenderer f183145g;

    /* JADX INFO: renamed from: h */
    protected boolean f183146h = true;

    /* JADX INFO: renamed from: i */
    protected boolean f183147i = true;

    /* JADX INFO: renamed from: j */
    protected boolean f183148j = true;

    /* JADX INFO: renamed from: k */
    protected boolean f183149k = false;

    /* JADX INFO: renamed from: l */
    protected SelectedValue f183150l = new SelectedValue();

    /* JADX INFO: renamed from: m */
    protected SelectedValue f183151m = new SelectedValue();

    /* JADX INFO: renamed from: n */
    protected SelectedValue f183152n = new SelectedValue();

    /* JADX INFO: renamed from: o */
    protected ViewParent f183153o;

    /* JADX INFO: renamed from: p */
    protected ContainerScrollType f183154p;

    /* JADX INFO: loaded from: classes8.dex */
    protected class ChartGestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: b */
        protected ChartScroller.ScrollResult f183155b = new ChartScroller.ScrollResult();

        protected ChartGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ChartTouchHandler chartTouchHandler = ChartTouchHandler.this;
            if (chartTouchHandler.f183146h) {
                return chartTouchHandler.f183142d.m160868f(motionEvent, chartTouchHandler.f183144f);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            ChartTouchHandler chartTouchHandler = ChartTouchHandler.this;
            if (!chartTouchHandler.f183147i) {
                return false;
            }
            chartTouchHandler.m160852g();
            ChartTouchHandler chartTouchHandler2 = ChartTouchHandler.this;
            return chartTouchHandler2.f183141c.m160846d(chartTouchHandler2.f183144f);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            ChartTouchHandler chartTouchHandler = ChartTouchHandler.this;
            if (chartTouchHandler.f183147i) {
                return chartTouchHandler.f183141c.m160844b((int) (-f3), (int) (-f4), chartTouchHandler.f183144f);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            ChartTouchHandler chartTouchHandler = ChartTouchHandler.this;
            if (!chartTouchHandler.f183147i) {
                return false;
            }
            boolean zM160845c = chartTouchHandler.f183141c.m160845c(chartTouchHandler.f183144f, f3, f4, this.f183155b);
            ChartTouchHandler.this.m160849c(this.f183155b);
            return zM160845c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    protected class ChartScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        protected ChartScaleGestureListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            if (!ChartTouchHandler.this.f183146h) {
                return false;
            }
            float scaleFactor = 2.0f - scaleGestureDetector.getScaleFactor();
            if (Float.isInfinite(scaleFactor)) {
                scaleFactor = 1.0f;
            }
            ChartTouchHandler chartTouchHandler = ChartTouchHandler.this;
            return chartTouchHandler.f183142d.m160866c(chartTouchHandler.f183144f, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), scaleFactor);
        }
    }

    public ChartTouchHandler(Context context, Chart chart) {
        this.f183143e = chart;
        this.f183144f = chart.getChartComputator();
        this.f183145g = chart.getChartRenderer();
        this.f183139a = new GestureDetector(context, new ChartGestureListener());
        this.f183140b = new ScaleGestureDetector(context, new ChartScaleGestureListener());
        this.f183141c = new ChartScroller(context);
        this.f183142d = new ChartZoomer(context, ZoomType.HORIZONTAL_AND_VERTICAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m160849c(ChartScroller.ScrollResult scrollResult) {
        if (this.f183153o != null) {
            if (ContainerScrollType.HORIZONTAL == this.f183154p && !scrollResult.f183137a && !this.f183140b.isInProgress()) {
                this.f183153o.requestDisallowInterceptTouchEvent(false);
            } else {
                if (ContainerScrollType.VERTICAL != this.f183154p || scrollResult.f183138b || this.f183140b.isInProgress()) {
                    return;
                }
                this.f183153o.requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m160850d(float f3, float f4) {
        this.f183152n.m161016g(this.f183151m);
        this.f183151m.m161010a();
        if (this.f183145g.mo161085b(f3, f4)) {
            this.f183151m.m161016g(this.f183145g.mo161048h());
        }
        if (this.f183152n.m161014e() && this.f183151m.m161014e() && !this.f183152n.equals(this.f183151m)) {
            return false;
        }
        return this.f183145g.mo161046e();
    }

    /* JADX INFO: renamed from: f */
    private boolean m160851f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            boolean zMo161046e = this.f183145g.mo161046e();
            if (zMo161046e != m160850d(motionEvent.getX(), motionEvent.getY())) {
                if (!this.f183149k) {
                    return true;
                }
                this.f183150l.m161010a();
                if (!zMo161046e || this.f183145g.mo161046e()) {
                    return true;
                }
                this.f183143e.mo161152b();
                return true;
            }
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3 && this.f183145g.mo161046e()) {
                    this.f183145g.mo161044c();
                    return true;
                }
            } else if (this.f183145g.mo161046e() && !m160850d(motionEvent.getX(), motionEvent.getY())) {
                this.f183145g.mo161044c();
                return true;
            }
        } else if (this.f183145g.mo161046e()) {
            if (!m160850d(motionEvent.getX(), motionEvent.getY())) {
                this.f183145g.mo161044c();
                return true;
            }
            if (!this.f183149k) {
                this.f183143e.mo161152b();
                this.f183145g.mo161044c();
                return true;
            }
            if (this.f183150l.equals(this.f183151m)) {
                return true;
            }
            this.f183150l.m161016g(this.f183151m);
            this.f183143e.mo161152b();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m160852g() {
        ViewParent viewParent = this.f183153o;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean mo160853e() {
        boolean z2 = this.f183147i && this.f183141c.m160843a(this.f183144f);
        if (this.f183146h && this.f183142d.m160864a(this.f183144f)) {
            return true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public ZoomType m160854h() {
        return this.f183142d.m160865b();
    }

    /* JADX INFO: renamed from: i */
    public boolean mo160855i(MotionEvent motionEvent) {
        boolean z2 = true;
        boolean z3 = this.f183140b.onTouchEvent(motionEvent) || this.f183139a.onTouchEvent(motionEvent);
        if (this.f183146h && this.f183140b.isInProgress()) {
            m160852g();
        }
        if (!this.f183148j) {
            return z3;
        }
        if (!m160851f(motionEvent) && !z3) {
            z2 = false;
        }
        return z2;
    }

    /* JADX INFO: renamed from: j */
    public boolean m160856j(MotionEvent motionEvent, ViewParent viewParent, ContainerScrollType containerScrollType) {
        this.f183153o = viewParent;
        this.f183154p = containerScrollType;
        return mo160855i(motionEvent);
    }

    /* JADX INFO: renamed from: k */
    public void m160857k() {
        this.f183144f = this.f183143e.getChartComputator();
        this.f183145g = this.f183143e.getChartRenderer();
    }

    /* JADX INFO: renamed from: l */
    public void m160858l(boolean z2) {
        this.f183147i = z2;
    }

    /* JADX INFO: renamed from: m */
    public void m160859m(boolean z2) {
        this.f183149k = z2;
    }

    /* JADX INFO: renamed from: n */
    public void m160860n(boolean z2) {
        this.f183148j = z2;
    }

    /* JADX INFO: renamed from: o */
    public void m160861o(boolean z2) {
        this.f183146h = z2;
    }

    /* JADX INFO: renamed from: p */
    public void m160862p(ZoomType zoomType) {
        this.f183142d.m160867e(zoomType);
    }
}
