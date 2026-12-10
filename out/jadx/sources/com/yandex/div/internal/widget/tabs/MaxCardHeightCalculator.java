package com.yandex.div.internal.widget.tabs;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import com.yandex.div.internal.Assert;

/* JADX INFO: loaded from: classes7.dex */
@MainThread
public class MaxCardHeightCalculator extends BaseCardHeightCalculator {
    public MaxCardHeightCalculator(ViewGroup viewGroup, HeightCalculatorFactory.MeasureTabHeightFn measureTabHeightFn, HeightCalculatorFactory.GetTabCountFn getTabCountFn) {
        super(viewGroup, measureTabHeightFn, getTabCountFn);
    }

    /* JADX INFO: renamed from: j */
    private boolean m124101j() {
        Assert.m123221j(this.f136118d.size() > 0);
        SparseArray sparseArray = this.f136118d;
        TabMeasurement tabMeasurement = (TabMeasurement) sparseArray.valueAt(sparseArray.size() - 1);
        return tabMeasurement.m124105a() != tabMeasurement.m124106b();
    }

    @Override // com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: c */
    public boolean mo124099c(int i3, float f3) {
        if (m123968g()) {
            return true;
        }
        return (i3 == 0 || (i3 == 1 && f3 <= 0.0f)) && m124101j();
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseCardHeightCalculator
    /* JADX INFO: renamed from: f */
    protected int mo123967f(TabMeasurement tabMeasurement, int i3, float f3) {
        if (i3 > 0) {
            return tabMeasurement.m124106b();
        }
        if (f3 < 0.01f) {
            return tabMeasurement.m124105a();
        }
        int iM124105a = tabMeasurement.m124105a();
        return Math.round(iM124105a + ((tabMeasurement.m124106b() - iM124105a) * f3));
    }
}
