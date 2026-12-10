package lecho.lib.hellocharts.model;

/* JADX INFO: loaded from: classes12.dex */
public class ComboLineColumnChartData extends AbstractChartData {

    /* JADX INFO: renamed from: k */
    private ColumnChartData f183233k;

    /* JADX INFO: renamed from: l */
    private LineChartData f183234l;

    @Override // lecho.lib.hellocharts.model.ChartData
    /* JADX INFO: renamed from: f */
    public void mo160920f(float f3) {
        this.f183233k.mo160920f(f3);
        this.f183234l.mo160920f(f3);
    }

    @Override // lecho.lib.hellocharts.model.ChartData
    public void finish() {
        this.f183233k.finish();
        this.f183234l.finish();
    }

    /* JADX INFO: renamed from: n */
    public ColumnChartData m160951n() {
        return this.f183233k;
    }

    /* JADX INFO: renamed from: o */
    public LineChartData m160952o() {
        return this.f183234l;
    }
}
