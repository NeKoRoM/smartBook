package lecho.lib.hellocharts.formatter;

import lecho.lib.hellocharts.model.SubcolumnValue;

/* JADX INFO: loaded from: classes14.dex */
public class SimpleColumnChartValueFormatter implements ColumnChartValueFormatter {

    /* JADX INFO: renamed from: a */
    private ValueFormatterHelper f183127a;

    public SimpleColumnChartValueFormatter() {
        ValueFormatterHelper valueFormatterHelper = new ValueFormatterHelper();
        this.f183127a = valueFormatterHelper;
        valueFormatterHelper.m160834b();
    }

    @Override // lecho.lib.hellocharts.formatter.ColumnChartValueFormatter
    /* JADX INFO: renamed from: a */
    public int mo160830a(char[] cArr, SubcolumnValue subcolumnValue) {
        return this.f183127a.m160838f(cArr, subcolumnValue.m161029e(), subcolumnValue.m161028d());
    }
}
