package lecho.lib.hellocharts.view;

import lecho.lib.hellocharts.listener.ColumnChartOnValueSelectListener;
import lecho.lib.hellocharts.model.Column;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SubcolumnValue;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;

/* JADX INFO: loaded from: classes12.dex */
public class ColumnChartView extends AbstractChartView implements ColumnChartDataProvider {

    /* JADX INFO: renamed from: l */
    private ColumnChartData f183435l;

    /* JADX INFO: renamed from: m */
    private ColumnChartOnValueSelectListener f183436m;

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: b */
    public void mo161152b() {
        SelectedValue selectedValueMo161048h = this.f183427f.mo161048h();
        if (!selectedValueMo161048h.m161014e()) {
            this.f183436m.mo160882g();
        } else {
            this.f183436m.mo160879f(selectedValueMo161048h.m161011b(), selectedValueMo161048h.m161012c(), (SubcolumnValue) ((Column) this.f183435l.m160947p().get(selectedValueMo161048h.m161011b())).m160940c().get(selectedValueMo161048h.m161012c()));
        }
    }

    @Override // lecho.lib.hellocharts.view.AbstractChartView, lecho.lib.hellocharts.view.Chart
    public ColumnChartData getChartData() {
        return this.f183435l;
    }

    @Override // lecho.lib.hellocharts.provider.ColumnChartDataProvider
    public ColumnChartData getColumnChartData() {
        return this.f183435l;
    }

    public ColumnChartOnValueSelectListener getOnValueTouchListener() {
        return this.f183436m;
    }

    public void setColumnChartData(ColumnChartData columnChartData) {
        if (columnChartData == null) {
            this.f183435l = ColumnChartData.m160945n();
        } else {
            this.f183435l = columnChartData;
        }
        super.m161150d();
    }

    public void setOnValueTouchListener(ColumnChartOnValueSelectListener columnChartOnValueSelectListener) {
        if (columnChartOnValueSelectListener != null) {
            this.f183436m = columnChartOnValueSelectListener;
        }
    }
}
