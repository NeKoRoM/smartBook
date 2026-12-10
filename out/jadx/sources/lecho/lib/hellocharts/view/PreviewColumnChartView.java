package lecho.lib.hellocharts.view;

import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.renderer.PreviewColumnChartRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class PreviewColumnChartView extends ColumnChartView {

    /* JADX INFO: renamed from: n */
    protected PreviewColumnChartRenderer f183447n;

    @Override // lecho.lib.hellocharts.view.AbstractChartView, android.view.View
    public boolean canScrollHorizontally(int i3) {
        int iComputeHorizontalScrollOffset = computeHorizontalScrollOffset();
        int iComputeHorizontalScrollRange = computeHorizontalScrollRange() - computeHorizontalScrollExtent();
        if (iComputeHorizontalScrollRange == 0) {
            return false;
        }
        if (i3 < 0) {
            return iComputeHorizontalScrollOffset > 0;
        }
        return iComputeHorizontalScrollOffset < iComputeHorizontalScrollRange - 1;
    }

    public int getPreviewColor() {
        return this.f183447n.m161137G();
    }

    public void setPreviewColor(int i3) {
        this.f183447n.m161138H(i3);
        ViewCompat.m27938m0(this);
    }
}
