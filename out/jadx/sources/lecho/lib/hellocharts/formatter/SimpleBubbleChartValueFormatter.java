package lecho.lib.hellocharts.formatter;

import lecho.lib.hellocharts.model.BubbleValue;

/* JADX INFO: loaded from: classes12.dex */
public class SimpleBubbleChartValueFormatter implements BubbleChartValueFormatter {

    /* JADX INFO: renamed from: a */
    private ValueFormatterHelper f183126a;

    public SimpleBubbleChartValueFormatter() {
        ValueFormatterHelper valueFormatterHelper = new ValueFormatterHelper();
        this.f183126a = valueFormatterHelper;
        valueFormatterHelper.m160834b();
    }

    @Override // lecho.lib.hellocharts.formatter.BubbleChartValueFormatter
    /* JADX INFO: renamed from: a */
    public int mo160829a(char[] cArr, BubbleValue bubbleValue) {
        return this.f183126a.m160838f(cArr, bubbleValue.m160935h(), bubbleValue.m160931d());
    }
}
