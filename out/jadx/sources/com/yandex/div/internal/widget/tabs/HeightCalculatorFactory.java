package com.yandex.div.internal.widget.tabs;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public interface HeightCalculatorFactory {

    /* JADX INFO: loaded from: classes9.dex */
    public interface GetTabCountFn {
        int apply();
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface MeasureTabHeightFn {
        /* JADX INFO: renamed from: a */
        int mo124100a(ViewGroup viewGroup, int i3, int i4, int i5);
    }

    /* JADX INFO: renamed from: a */
    ViewPagerFixedSizeLayout.HeightCalculator mo122249a(ViewGroup viewGroup, MeasureTabHeightFn measureTabHeightFn, GetTabCountFn getTabCountFn);
}
