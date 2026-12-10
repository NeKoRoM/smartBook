package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.core.widget.ScrollerCompat;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes13.dex */
public class ChartScroller {

    /* JADX INFO: renamed from: a */
    private Viewport f183134a = new Viewport();

    /* JADX INFO: renamed from: b */
    private Point f183135b = new Point();

    /* JADX INFO: renamed from: c */
    private ScrollerCompat f183136c;

    /* JADX INFO: loaded from: classes8.dex */
    public static class ScrollResult {

        /* JADX INFO: renamed from: a */
        public boolean f183137a;

        /* JADX INFO: renamed from: b */
        public boolean f183138b;
    }

    public ChartScroller(Context context) {
        this.f183136c = ScrollerCompat.m28746c(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m160843a(ChartComputator chartComputator) {
        if (!this.f183136c.m28749b()) {
            return false;
        }
        Viewport viewportM160814n = chartComputator.m160814n();
        chartComputator.m160806f(this.f183135b);
        chartComputator.m160801B(viewportM160814n.f183303b + ((viewportM160814n.m161040j() * this.f183136c.m28751f()) / this.f183135b.x), viewportM160814n.f183304c - ((viewportM160814n.m161033c() * this.f183136c.m28752g()) / this.f183135b.y));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m160844b(int i3, int i4, ChartComputator chartComputator) {
        chartComputator.m160806f(this.f183135b);
        this.f183134a.m161037g(chartComputator.m160812l());
        int iM161040j = (int) ((this.f183135b.x * (this.f183134a.f183303b - chartComputator.m160814n().f183303b)) / chartComputator.m160814n().m161040j());
        int iM161033c = (int) ((this.f183135b.y * (chartComputator.m160814n().f183304c - this.f183134a.f183304c)) / chartComputator.m160814n().m161033c());
        this.f183136c.m28748a();
        int iWidth = chartComputator.m160810j().width();
        int iHeight = chartComputator.m160810j().height();
        ScrollerCompat scrollerCompat = this.f183136c;
        Point point = this.f183135b;
        scrollerCompat.m28750e(iM161040j, iM161033c, i3, i4, 0, (point.x - iWidth) + 1, 0, (point.y - iHeight) + 1);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m160845c(ChartComputator chartComputator, float f3, float f4, ScrollResult scrollResult) {
        Viewport viewportM160814n = chartComputator.m160814n();
        Viewport viewportMo160815o = chartComputator.mo160815o();
        Viewport viewportM160812l = chartComputator.m160812l();
        Rect rectM160810j = chartComputator.m160810j();
        boolean z2 = viewportM160812l.f183303b > viewportM160814n.f183303b;
        boolean z3 = viewportM160812l.f183305d < viewportM160814n.f183305d;
        boolean z4 = viewportM160812l.f183304c < viewportM160814n.f183304c;
        boolean z5 = viewportM160812l.f183306f > viewportM160814n.f183306f;
        boolean z6 = (z2 && f3 <= 0.0f) || (z3 && f3 >= 0.0f);
        boolean z7 = (z4 && f4 <= 0.0f) || (z5 && f4 >= 0.0f);
        if (z6 || z7) {
            chartComputator.m160806f(this.f183135b);
            chartComputator.m160801B(viewportM160812l.f183303b + ((f3 * viewportMo160815o.m161040j()) / rectM160810j.width()), viewportM160812l.f183304c + (((-f4) * viewportMo160815o.m161033c()) / rectM160810j.height()));
        }
        scrollResult.f183137a = z6;
        scrollResult.f183138b = z7;
        return z6 || z7;
    }

    /* JADX INFO: renamed from: d */
    public boolean m160846d(ChartComputator chartComputator) {
        this.f183136c.m28748a();
        this.f183134a.m161037g(chartComputator.m160812l());
        return true;
    }
}
