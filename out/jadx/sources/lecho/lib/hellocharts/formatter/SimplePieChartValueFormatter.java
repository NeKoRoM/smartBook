package lecho.lib.hellocharts.formatter;

import lecho.lib.hellocharts.model.SliceValue;

/* JADX INFO: loaded from: classes2.dex */
public class SimplePieChartValueFormatter implements PieChartValueFormatter {

    /* JADX INFO: renamed from: a */
    private ValueFormatterHelper f183129a;

    public SimplePieChartValueFormatter() {
        ValueFormatterHelper valueFormatterHelper = new ValueFormatterHelper();
        this.f183129a = valueFormatterHelper;
        valueFormatterHelper.m160834b();
    }

    @Override // lecho.lib.hellocharts.formatter.PieChartValueFormatter
    /* JADX INFO: renamed from: a */
    public int mo160832a(char[] cArr, SliceValue sliceValue) {
        return this.f183129a.m160838f(cArr, sliceValue.m161022e(), sliceValue.m161021d());
    }
}
