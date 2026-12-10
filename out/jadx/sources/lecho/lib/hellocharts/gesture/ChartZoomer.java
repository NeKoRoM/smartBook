package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes9.dex */
public class ChartZoomer {

    /* JADX INFO: renamed from: a */
    private ZoomerCompat f183158a;

    /* JADX INFO: renamed from: b */
    private ZoomType f183159b;

    /* JADX INFO: renamed from: c */
    private PointF f183160c = new PointF();

    /* JADX INFO: renamed from: d */
    private PointF f183161d = new PointF();

    /* JADX INFO: renamed from: e */
    private Viewport f183162e = new Viewport();

    public ChartZoomer(Context context, ZoomType zoomType) {
        this.f183158a = new ZoomerCompat(context);
        this.f183159b = zoomType;
    }

    /* JADX INFO: renamed from: d */
    private void m160863d(ChartComputator chartComputator, float f3, float f4, float f5, float f6) {
        Viewport viewportM160812l = chartComputator.m160812l();
        ZoomType zoomType = ZoomType.HORIZONTAL_AND_VERTICAL;
        ZoomType zoomType2 = this.f183159b;
        if (zoomType == zoomType2) {
            chartComputator.m160822v(f3, f4, f5, f6);
        } else if (ZoomType.HORIZONTAL == zoomType2) {
            chartComputator.m160822v(f3, viewportM160812l.f183304c, f5, viewportM160812l.f183306f);
        } else if (ZoomType.VERTICAL == zoomType2) {
            chartComputator.m160822v(viewportM160812l.f183303b, f4, viewportM160812l.f183305d, f6);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m160864a(ChartComputator chartComputator) {
        if (!this.f183158a.m160874a()) {
            return false;
        }
        float fM160876c = (1.0f - this.f183158a.m160876c()) * this.f183162e.m161040j();
        float fM160876c2 = (1.0f - this.f183158a.m160876c()) * this.f183162e.m161033c();
        float f3 = this.f183160c.x;
        Viewport viewport = this.f183162e;
        float fM161040j = (f3 - viewport.f183303b) / viewport.m161040j();
        float f4 = this.f183160c.y;
        Viewport viewport2 = this.f183162e;
        float fM161033c = (f4 - viewport2.f183306f) / viewport2.m161033c();
        PointF pointF = this.f183160c;
        float f5 = pointF.x;
        float f6 = pointF.y;
        m160863d(chartComputator, f5 - (fM160876c * fM161040j), f6 + ((1.0f - fM161033c) * fM160876c2), f5 + (fM160876c * (1.0f - fM161040j)), f6 - (fM160876c2 * fM161033c));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public ZoomType m160865b() {
        return this.f183159b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m160866c(ChartComputator chartComputator, float f3, float f4, float f5) {
        float fM161040j = chartComputator.m160812l().m161040j() * f5;
        float fM161033c = f5 * chartComputator.m160812l().m161033c();
        if (!chartComputator.m160819s(f3, f4, this.f183161d)) {
            return false;
        }
        float fWidth = this.f183161d.x - ((f3 - chartComputator.m160810j().left) * (fM161040j / chartComputator.m160810j().width()));
        float fHeight = this.f183161d.y + ((f4 - chartComputator.m160810j().top) * (fM161033c / chartComputator.m160810j().height()));
        m160863d(chartComputator, fWidth, fHeight, fWidth + fM161040j, fHeight - fM161033c);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m160867e(ZoomType zoomType) {
        this.f183159b = zoomType;
    }

    /* JADX INFO: renamed from: f */
    public boolean m160868f(MotionEvent motionEvent, ChartComputator chartComputator) {
        this.f183158a.m160875b(true);
        this.f183162e.m161037g(chartComputator.m160812l());
        if (!chartComputator.m160819s(motionEvent.getX(), motionEvent.getY(), this.f183160c)) {
            return false;
        }
        this.f183158a.m160877d(0.25f);
        return true;
    }
}
