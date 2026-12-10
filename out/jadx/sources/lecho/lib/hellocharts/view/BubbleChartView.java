package lecho.lib.hellocharts.view;

import lecho.lib.hellocharts.listener.BubbleChartOnValueSelectListener;
import lecho.lib.hellocharts.model.BubbleChartData;
import lecho.lib.hellocharts.model.BubbleValue;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.provider.BubbleChartDataProvider;

/* JADX INFO: loaded from: classes11.dex */
public class BubbleChartView extends AbstractChartView implements BubbleChartDataProvider {

    /* JADX INFO: renamed from: l */
    protected BubbleChartData f183433l;

    /* JADX INFO: renamed from: m */
    protected BubbleChartOnValueSelectListener f183434m;

    @Override // lecho.lib.hellocharts.view.Chart
    /* JADX INFO: renamed from: b */
    public void mo161152b() {
        SelectedValue selectedValueMo161048h = this.f183427f.mo161048h();
        if (!selectedValueMo161048h.m161014e()) {
            this.f183434m.mo160882g();
        } else {
            this.f183434m.mo160878e(selectedValueMo161048h.m161011b(), (BubbleValue) this.f183433l.m160924r().get(selectedValueMo161048h.m161011b()));
        }
    }

    @Override // lecho.lib.hellocharts.provider.BubbleChartDataProvider
    public BubbleChartData getBubbleChartData() {
        return this.f183433l;
    }

    @Override // lecho.lib.hellocharts.view.AbstractChartView, lecho.lib.hellocharts.view.Chart
    public ChartData getChartData() {
        return this.f183433l;
    }

    public BubbleChartOnValueSelectListener getOnValueTouchListener() {
        return this.f183434m;
    }

    public void setBubbleChartData(BubbleChartData bubbleChartData) {
        if (bubbleChartData == null) {
            this.f183433l = BubbleChartData.m160919n();
        } else {
            this.f183433l = bubbleChartData;
        }
        super.m161150d();
    }

    public void setOnValueTouchListener(BubbleChartOnValueSelectListener bubbleChartOnValueSelectListener) {
        if (bubbleChartOnValueSelectListener != null) {
            this.f183434m = bubbleChartOnValueSelectListener;
        }
    }
}
