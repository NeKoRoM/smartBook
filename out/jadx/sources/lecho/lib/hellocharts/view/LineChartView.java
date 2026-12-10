package lecho.lib.hellocharts.view;

import android.content.Context;
import android.util.AttributeSet;
import lecho.lib.hellocharts.listener.DummyLineChartOnValueSelectListener;
import lecho.lib.hellocharts.listener.LineChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.provider.LineChartDataProvider;
import lecho.lib.hellocharts.renderer.LineChartRenderer;

/* JADX INFO: loaded from: classes13.dex */
public class LineChartView extends AbstractChartView implements LineChartDataProvider {

    /* JADX INFO: renamed from: l */
    protected LineChartData f183441l;

    /* JADX INFO: renamed from: m */
    protected LineChartOnValueSelectListener f183442m;

    public LineChartView(Context context) {
        this(context, null, 0);
    }

    public LineChartView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f183442m = new DummyLineChartOnValueSelectListener();
        setChartRenderer(new LineChartRenderer(context, this, this));
        setLineChartData(LineChartData.m160979n());
    }

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: b */
    public void mo161152b() {
        SelectedValue selectedValueMo161048h = this.f183427f.mo161048h();
        if (!selectedValueMo161048h.m161014e()) {
            this.f183442m.mo160882g();
        } else {
            this.f183442m.mo160883a(selectedValueMo161048h.m161011b(), selectedValueMo161048h.m161012c(), (PointValue) ((Line) this.f183441l.m160981p().get(selectedValueMo161048h.m161011b())).m160964l().get(selectedValueMo161048h.m161012c()));
        }
    }

    @Override // lecho.lib.hellocharts.view.AbstractChartView, lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.f183441l;
    }

    @Override // lecho.lib.hellocharts.provider.LineChartDataProvider
    public LineChartData getLineChartData() {
        return this.f183441l;
    }

    public LineChartOnValueSelectListener getOnValueTouchListener() {
        return this.f183442m;
    }

    public void setLineChartData(LineChartData lineChartData) {
        if (lineChartData == null) {
            this.f183441l = LineChartData.m160979n();
        } else {
            this.f183441l = lineChartData;
        }
        super.m161150d();
    }

    public void setOnValueTouchListener(LineChartOnValueSelectListener lineChartOnValueSelectListener) {
        if (lineChartOnValueSelectListener != null) {
            this.f183442m = lineChartOnValueSelectListener;
        }
    }
}
