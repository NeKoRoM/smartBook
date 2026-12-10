package lecho.lib.hellocharts.view;

import lecho.lib.hellocharts.listener.ComboLineColumnChartOnValueSelectListener;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.Column;
import lecho.lib.hellocharts.model.ColumnChartData;
import lecho.lib.hellocharts.model.ComboLineColumnChartData;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.SubcolumnValue;
import lecho.lib.hellocharts.provider.ColumnChartDataProvider;
import lecho.lib.hellocharts.provider.ComboLineColumnChartDataProvider;
import lecho.lib.hellocharts.provider.LineChartDataProvider;

/* JADX INFO: loaded from: classes6.dex */
public class ComboLineColumnChartView extends AbstractChartView implements ComboLineColumnChartDataProvider {

    /* JADX INFO: renamed from: l */
    protected ComboLineColumnChartData f183437l;

    /* JADX INFO: renamed from: m */
    protected ComboLineColumnChartOnValueSelectListener f183438m;

    /* JADX INFO: loaded from: classes13.dex */
    private class ComboColumnChartDataProvider implements ColumnChartDataProvider {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ComboLineColumnChartView f183439b;

        @Override // lecho.lib.hellocharts.provider.ColumnChartDataProvider
        public ColumnChartData getColumnChartData() {
            return this.f183439b.f183437l.m160951n();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ComboLineChartDataProvider implements LineChartDataProvider {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ComboLineColumnChartView f183440b;

        @Override // lecho.lib.hellocharts.provider.LineChartDataProvider
        public LineChartData getLineChartData() {
            return this.f183440b.f183437l.m160952o();
        }
    }

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: b */
    public void mo161152b() {
        SelectedValue selectedValueMo161048h = this.f183427f.mo161048h();
        if (!selectedValueMo161048h.m161014e()) {
            this.f183438m.mo160882g();
            return;
        }
        if (SelectedValue.SelectedValueType.COLUMN.equals(selectedValueMo161048h.m161013d())) {
            this.f183438m.mo160880b(selectedValueMo161048h.m161011b(), selectedValueMo161048h.m161012c(), (SubcolumnValue) ((Column) this.f183437l.m160951n().m160947p().get(selectedValueMo161048h.m161011b())).m160940c().get(selectedValueMo161048h.m161012c()));
        } else if (SelectedValue.SelectedValueType.LINE.equals(selectedValueMo161048h.m161013d())) {
            this.f183438m.mo160881d(selectedValueMo161048h.m161011b(), selectedValueMo161048h.m161012c(), (PointValue) ((Line) this.f183437l.m160952o().m160981p().get(selectedValueMo161048h.m161011b())).m160964l().get(selectedValueMo161048h.m161012c()));
        } else {
            throw new IllegalArgumentException("Invalid selected value type " + selectedValueMo161048h.m161013d().name());
        }
    }

    @Override // lecho.lib.hellocharts.view.AbstractChartView, lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.f183437l;
    }

    public ComboLineColumnChartData getComboLineColumnChartData() {
        return this.f183437l;
    }

    public ComboLineColumnChartOnValueSelectListener getOnValueTouchListener() {
        return this.f183438m;
    }

    public void setComboLineColumnChartData(ComboLineColumnChartData comboLineColumnChartData) {
        if (comboLineColumnChartData == null) {
            this.f183437l = null;
        } else {
            this.f183437l = comboLineColumnChartData;
        }
        super.m161150d();
    }

    public void setOnValueTouchListener(ComboLineColumnChartOnValueSelectListener comboLineColumnChartOnValueSelectListener) {
        if (comboLineColumnChartOnValueSelectListener != null) {
            this.f183438m = comboLineColumnChartOnValueSelectListener;
        }
    }
}
