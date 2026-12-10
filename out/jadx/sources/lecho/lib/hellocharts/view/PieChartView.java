package lecho.lib.hellocharts.view;

import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.animation.PieChartRotationAnimator;
import lecho.lib.hellocharts.gesture.ChartTouchHandler;
import lecho.lib.hellocharts.gesture.PieChartTouchHandler;
import lecho.lib.hellocharts.listener.PieChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.PieChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SliceValue;
import lecho.lib.hellocharts.provider.PieChartDataProvider;
import lecho.lib.hellocharts.renderer.PieChartRenderer;

/* JADX INFO: loaded from: classes.dex */
public class PieChartView extends AbstractChartView implements PieChartDataProvider {

    /* JADX INFO: renamed from: l */
    protected PieChartData f183443l;

    /* JADX INFO: renamed from: m */
    protected PieChartOnValueSelectListener f183444m;

    /* JADX INFO: renamed from: n */
    protected PieChartRenderer f183445n;

    /* JADX INFO: renamed from: o */
    protected PieChartRotationAnimator f183446o;

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: b */
    public void mo161152b() {
        SelectedValue selectedValueMo161048h = this.f183427f.mo161048h();
        if (!selectedValueMo161048h.m161014e()) {
            this.f183444m.mo160882g();
        } else {
            this.f183444m.mo160884c(selectedValueMo161048h.m161011b(), (SliceValue) this.f183443l.m160985A().get(selectedValueMo161048h.m161011b()));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m161153f(int i3, boolean z2) {
        if (z2) {
            this.f183446o.mo160794b();
            this.f183446o.mo160793a(this.f183445n.m161134x(), i3);
        } else {
            this.f183445n.m161130C(i3);
        }
        ViewCompat.m27938m0(this);
    }

    @Override // lecho.lib.hellocharts.view.AbstractChartView, lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.f183443l;
    }

    public int getChartRotation() {
        return this.f183445n.m161134x();
    }

    public float getCircleFillRatio() {
        return this.f183445n.m161135y();
    }

    public RectF getCircleOval() {
        return this.f183445n.m161136z();
    }

    public PieChartOnValueSelectListener getOnValueTouchListener() {
        return this.f183444m;
    }

    @Override // lecho.lib.hellocharts.provider.PieChartDataProvider
    public PieChartData getPieChartData() {
        return this.f183443l;
    }

    public void setChartRotationEnabled(boolean z2) {
        ChartTouchHandler chartTouchHandler = this.f183426d;
        if (chartTouchHandler instanceof PieChartTouchHandler) {
            ((PieChartTouchHandler) chartTouchHandler).m160871r(z2);
        }
    }

    public void setCircleFillRatio(float f3) {
        this.f183445n.m161131D(f3);
        ViewCompat.m27938m0(this);
    }

    public void setCircleOval(RectF rectF) {
        this.f183445n.m161132E(rectF);
        ViewCompat.m27938m0(this);
    }

    public void setOnValueTouchListener(PieChartOnValueSelectListener pieChartOnValueSelectListener) {
        if (pieChartOnValueSelectListener != null) {
            this.f183444m = pieChartOnValueSelectListener;
        }
    }

    public void setPieChartData(PieChartData pieChartData) {
        if (pieChartData == null) {
            this.f183443l = PieChartData.m160984n();
        } else {
            this.f183443l = pieChartData;
        }
        super.m161150d();
    }
}
