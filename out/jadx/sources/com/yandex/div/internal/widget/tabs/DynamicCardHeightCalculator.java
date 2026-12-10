package com.yandex.div.internal.widget.tabs;

import android.view.ViewGroup;
import androidx.annotation.MainThread;

/* JADX INFO: loaded from: classes13.dex */
@MainThread
public class DynamicCardHeightCalculator extends BaseCardHeightCalculator {
    public DynamicCardHeightCalculator(ViewGroup viewGroup, HeightCalculatorFactory.MeasureTabHeightFn measureTabHeightFn, HeightCalculatorFactory.GetTabCountFn getTabCountFn) {
        super(viewGroup, measureTabHeightFn, getTabCountFn);
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseCardHeightCalculator, com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: a */
    public int mo123964a(int i3, int i4) {
        mo123965b();
        return super.mo123964a(i3, i4);
    }

    @Override // com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: c */
    public boolean mo124099c(int i3, float f3) {
        return true;
    }

    @Override // com.yandex.div.internal.widget.tabs.BaseCardHeightCalculator
    /* JADX INFO: renamed from: f */
    protected int mo123967f(TabMeasurement tabMeasurement, int i3, float f3) {
        if (f3 < 0.01f) {
            return tabMeasurement.m124107c(i3);
        }
        int iM124107c = tabMeasurement.m124107c(i3);
        return Math.round(iM124107c + ((tabMeasurement.m124107c(i3 + 1) - iM124107c) * f3));
    }
}
