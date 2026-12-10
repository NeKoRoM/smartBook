package lecho.lib.hellocharts.view;

import androidx.core.view.ViewCompat;
import lecho.lib.hellocharts.renderer.PreviewLineChartRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class PreviewLineChartView extends LineChartView {

    /* JADX INFO: renamed from: n */
    protected PreviewLineChartRenderer f183448n;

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
        return this.f183448n.m161139D();
    }

    public void setPreviewColor(int i3) {
        this.f183448n.m161140E(i3);
        ViewCompat.m27938m0(this);
    }
}
