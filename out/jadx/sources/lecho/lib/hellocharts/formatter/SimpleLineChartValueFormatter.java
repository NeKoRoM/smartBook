package lecho.lib.hellocharts.formatter;

import lecho.lib.hellocharts.model.PointValue;

/* JADX INFO: loaded from: classes.dex */
public class SimpleLineChartValueFormatter implements LineChartValueFormatter {

    /* JADX INFO: renamed from: a */
    private ValueFormatterHelper f183128a;

    public SimpleLineChartValueFormatter() {
        ValueFormatterHelper valueFormatterHelper = new ValueFormatterHelper();
        this.f183128a = valueFormatterHelper;
        valueFormatterHelper.m160834b();
    }

    @Override // lecho.lib.hellocharts.formatter.LineChartValueFormatter
    /* JADX INFO: renamed from: a */
    public int mo160831a(char[] cArr, PointValue pointValue) {
        return this.f183128a.m160838f(cArr, pointValue.m161006d(), pointValue.m161004b());
    }
}
