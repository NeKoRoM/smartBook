package lecho.lib.hellocharts.view;

import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.ChartData;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.renderer.ChartRenderer;

/* JADX INFO: loaded from: classes6.dex */
public interface Chart {
    /* JADX INFO: renamed from: a */
    void mo161148a();

    /* JADX INFO: renamed from: b */
    void mo161152b();

    /* JADX INFO: renamed from: c */
    void mo161149c(float f3);

    ChartComputator getChartComputator();

    ChartData getChartData();

    ChartRenderer getChartRenderer();

    void setCurrentViewport(Viewport viewport);
}
