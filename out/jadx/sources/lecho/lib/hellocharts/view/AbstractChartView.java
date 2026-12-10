package lecho.lib.hellocharts.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.animation.ChartAnimationListener;
import lecho.lib.hellocharts.animation.ChartDataAnimator;
import lecho.lib.hellocharts.animation.ChartDataAnimatorV14;
import lecho.lib.hellocharts.animation.ChartViewportAnimator;
import lecho.lib.hellocharts.animation.ChartViewportAnimatorV14;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.gesture.ChartTouchHandler;
import lecho.lib.hellocharts.gesture.ContainerScrollType;
import lecho.lib.hellocharts.gesture.ZoomType;
import lecho.lib.hellocharts.listener.ViewportChangeListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.renderer.AxesRenderer;
import lecho.lib.hellocharts.renderer.ChartRenderer;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractChartView extends View implements Chart {

    /* JADX INFO: renamed from: b */
    protected ChartComputator f183424b;

    /* JADX INFO: renamed from: c */
    protected AxesRenderer f183425c;

    /* JADX INFO: renamed from: d */
    protected ChartTouchHandler f183426d;

    /* JADX INFO: renamed from: f */
    protected ChartRenderer f183427f;

    /* JADX INFO: renamed from: g */
    protected ChartDataAnimator f183428g;

    /* JADX INFO: renamed from: h */
    protected ChartViewportAnimator f183429h;

    /* JADX INFO: renamed from: i */
    protected boolean f183430i;

    /* JADX INFO: renamed from: j */
    protected boolean f183431j;

    /* JADX INFO: renamed from: k */
    protected ContainerScrollType f183432k;

    public AbstractChartView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f183430i = true;
        this.f183431j = false;
        this.f183424b = new ChartComputator();
        this.f183426d = new ChartTouchHandler(context, this);
        this.f183425c = new AxesRenderer(context, this);
        this.f183429h = new ChartViewportAnimatorV14(this);
        this.f183428g = new ChartDataAnimatorV14(this);
    }

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: a */
    public void mo161148a() {
        getChartData().finish();
        this.f183427f.mo161086f();
        ViewCompat.m27938m0(this);
    }

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: c */
    public void mo161149c(float f3) {
        getChartData().mo160920f(f3);
        this.f183427f.mo161086f();
        ViewCompat.m27938m0(this);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        if (getZoomLevel() <= 1.0d) {
            return false;
        }
        Viewport currentViewport = getCurrentViewport();
        Viewport maximumViewport = getMaximumViewport();
        if (i3 < 0) {
            return currentViewport.f183303b > maximumViewport.f183303b;
        }
        return currentViewport.f183305d < maximumViewport.f183305d;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f183430i && this.f183426d.mo160853e()) {
            ViewCompat.m27938m0(this);
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m161150d() {
        this.f183424b.m160820t();
        this.f183427f.mo161049l();
        this.f183425c.m161074r();
        ViewCompat.m27938m0(this);
    }

    /* JADX INFO: renamed from: e */
    protected void m161151e() {
        this.f183427f.mo161043a();
        this.f183425c.m161076x();
        this.f183426d.m160857k();
    }

    public AxesRenderer getAxesRenderer() {
        return this.f183425c;
    }

    @Override // lecho.lib.hellocharts.view.Chart
    public ChartComputator getChartComputator() {
        return this.f183424b;
    }

    @Override // lecho.lib.hellocharts.view.Chart
    public abstract /* synthetic */ ChartData getChartData();

    @Override // lecho.lib.hellocharts.view.Chart
    public ChartRenderer getChartRenderer() {
        return this.f183427f;
    }

    public Viewport getCurrentViewport() {
        return getChartRenderer().mo161045d();
    }

    public float getMaxZoom() {
        return this.f183424b.m160813m();
    }

    public Viewport getMaximumViewport() {
        return this.f183427f.mo161051n();
    }

    public SelectedValue getSelectedValue() {
        return this.f183427f.mo161048h();
    }

    public ChartTouchHandler getTouchHandler() {
        return this.f183426d;
    }

    public float getZoomLevel() {
        Viewport maximumViewport = getMaximumViewport();
        Viewport currentViewport = getCurrentViewport();
        return Math.max(maximumViewport.m161040j() / currentViewport.m161040j(), maximumViewport.m161033c() / currentViewport.m161033c());
    }

    public ZoomType getZoomType() {
        return this.f183426d.m160854h();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isEnabled()) {
            canvas.drawColor(ChartUtils.f183414a);
            return;
        }
        this.f183425c.m161072d(canvas);
        int iSave = canvas.save();
        canvas.clipRect(this.f183424b.m160810j());
        this.f183427f.mo161088j(canvas);
        canvas.restoreToCount(iSave);
        this.f183427f.mo161087i(canvas);
        this.f183425c.m161073e(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f183424b.m160821u(getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        this.f183427f.mo161089k();
        this.f183425c.m161075t();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (!this.f183430i) {
            return false;
        }
        if (!(this.f183431j ? this.f183426d.m160856j(motionEvent, getParent(), this.f183432k) : this.f183426d.mo160855i(motionEvent))) {
            return true;
        }
        ViewCompat.m27938m0(this);
        return true;
    }

    public void setChartRenderer(ChartRenderer chartRenderer) {
        this.f183427f = chartRenderer;
        m161151e();
        ViewCompat.m27938m0(this);
    }

    @Override // lecho.lib.hellocharts.view.Chart
    public void setCurrentViewport(Viewport viewport) {
        if (viewport != null) {
            this.f183427f.setCurrentViewport(viewport);
        }
        ViewCompat.m27938m0(this);
    }

    public void setCurrentViewportWithAnimation(Viewport viewport) {
        if (viewport != null) {
            this.f183429h.mo160785b();
            this.f183429h.mo160786c(getCurrentViewport(), viewport);
        }
        ViewCompat.m27938m0(this);
    }

    public void setDataAnimationListener(ChartAnimationListener chartAnimationListener) {
        this.f183428g.mo160782a(chartAnimationListener);
    }

    public void setInteractive(boolean z2) {
        this.f183430i = z2;
    }

    public void setMaxZoom(float f3) {
        this.f183424b.m160826z(f3);
        ViewCompat.m27938m0(this);
    }

    public void setMaximumViewport(Viewport viewport) {
        this.f183427f.mo161047g(viewport);
        ViewCompat.m27938m0(this);
    }

    public void setScrollEnabled(boolean z2) {
        this.f183426d.m160858l(z2);
    }

    public void setValueSelectionEnabled(boolean z2) {
        this.f183426d.m160859m(z2);
    }

    public void setValueTouchEnabled(boolean z2) {
        this.f183426d.m160860n(z2);
    }

    public void setViewportAnimationListener(ChartAnimationListener chartAnimationListener) {
        this.f183429h.mo160784a(chartAnimationListener);
    }

    public void setViewportCalculationEnabled(boolean z2) {
        this.f183427f.mo161050m(z2);
    }

    public void setViewportChangeListener(ViewportChangeListener viewportChangeListener) {
        this.f183424b.m160800A(viewportChangeListener);
    }

    public void setZoomEnabled(boolean z2) {
        this.f183426d.m160861o(z2);
    }

    public void setZoomType(ZoomType zoomType) {
        this.f183426d.m160862p(zoomType);
    }
}
