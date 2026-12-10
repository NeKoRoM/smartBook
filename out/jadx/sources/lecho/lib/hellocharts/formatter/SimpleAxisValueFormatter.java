package lecho.lib.hellocharts.formatter;

import lecho.lib.hellocharts.model.AxisValue;

/* JADX INFO: loaded from: classes7.dex */
public class SimpleAxisValueFormatter implements AxisValueFormatter {

    /* JADX INFO: renamed from: a */
    private ValueFormatterHelper f183125a;

    public SimpleAxisValueFormatter() {
        ValueFormatterHelper valueFormatterHelper = new ValueFormatterHelper();
        this.f183125a = valueFormatterHelper;
        valueFormatterHelper.m160834b();
    }

    @Override // lecho.lib.hellocharts.formatter.AxisValueFormatter
    /* JADX INFO: renamed from: a */
    public int mo160827a(char[] cArr, AxisValue axisValue) {
        return this.f183125a.m160838f(cArr, axisValue.m160916b(), axisValue.m160915a());
    }

    @Override // lecho.lib.hellocharts.formatter.AxisValueFormatter
    /* JADX INFO: renamed from: b */
    public int mo160828b(char[] cArr, float f3, int i3) {
        return this.f183125a.m160836d(cArr, f3, i3);
    }
}
