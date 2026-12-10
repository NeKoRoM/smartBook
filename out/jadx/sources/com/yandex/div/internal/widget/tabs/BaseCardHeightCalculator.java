package com.yandex.div.internal.widget.tabs;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import com.yandex.div.internal.Log;

/* JADX INFO: loaded from: classes13.dex */
@MainThread
public abstract class BaseCardHeightCalculator implements ViewPagerFixedSizeLayout.HeightCalculator {

    /* JADX INFO: renamed from: a */
    private final ViewGroup f136115a;

    /* JADX INFO: renamed from: b */
    private final HeightCalculatorFactory.MeasureTabHeightFn f136116b;

    /* JADX INFO: renamed from: c */
    private final HeightCalculatorFactory.GetTabCountFn f136117c;

    /* JADX INFO: renamed from: e */
    private Bundle f136119e;

    /* JADX INFO: renamed from: d */
    protected final SparseArray f136118d = new SparseArray();

    /* JADX INFO: renamed from: f */
    private int f136120f = 0;

    /* JADX INFO: renamed from: g */
    private float f136121g = 0.0f;

    protected BaseCardHeightCalculator(ViewGroup viewGroup, HeightCalculatorFactory.MeasureTabHeightFn measureTabHeightFn, HeightCalculatorFactory.GetTabCountFn getTabCountFn) {
        this.f136115a = viewGroup;
        this.f136116b = measureTabHeightFn;
        this.f136117c = getTabCountFn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ int m123962h(int i3, int i4, int i5) {
        return this.f136116b.mo124100a(this.f136115a, i3, i4, i5);
    }

    /* JADX INFO: renamed from: i */
    private static int m123963i(int i3, int i4, float f3) {
        Log.m123252a("[Y:BaseCardHeightCalculator]", "New optimal height for tab " + i4 + " with position offset " + f3 + " is " + i3);
        return i3;
    }

    @Override // com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: a */
    public int mo123964a(int i3, final int i4) {
        TabMeasurement tabMeasurement = (TabMeasurement) this.f136118d.get(i3);
        if (tabMeasurement == null) {
            int iApply = this.f136117c.apply();
            if (iApply == 0) {
                return 0;
            }
            final int size = View.MeasureSpec.getSize(i3);
            TabMeasurement tabMeasurement2 = new TabMeasurement(iApply, new TabMeasurement.TabMeasurementFunction() { // from class: com.yandex.div.internal.widget.tabs.a
                @Override // com.yandex.div.internal.widget.tabs.TabMeasurement.TabMeasurementFunction
                /* JADX INFO: renamed from: a */
                public final int mo124110a(int i5) {
                    return this.f136287a.m123962h(size, i4, i5);
                }
            });
            Bundle bundle = this.f136119e;
            if (bundle != null) {
                tabMeasurement2.m124109e(bundle, i3);
                tabMeasurement2.m124108d(this.f136119e, i3);
                if (this.f136119e.isEmpty()) {
                    this.f136119e = null;
                }
            }
            this.f136118d.put(i3, tabMeasurement2);
            tabMeasurement = tabMeasurement2;
        }
        return m123963i(mo123967f(tabMeasurement, this.f136120f, this.f136121g), this.f136120f, this.f136121g);
    }

    @Override // com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: b */
    public void mo123965b() {
        Log.m123252a("[Y:BaseCardHeightCalculator]", "reseting layout...");
        this.f136119e = null;
        this.f136118d.clear();
    }

    @Override // com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout.HeightCalculator
    /* JADX INFO: renamed from: d */
    public void mo123966d(int i3, float f3) {
        Log.m123252a("[Y:BaseCardHeightCalculator]", "request layout for tab " + i3 + " with position offset " + f3);
        this.f136120f = i3;
        this.f136121g = f3;
    }

    /* JADX INFO: renamed from: f */
    protected abstract int mo123967f(TabMeasurement tabMeasurement, int i3, float f3);

    /* JADX INFO: renamed from: g */
    protected boolean m123968g() {
        return this.f136118d.size() == 0;
    }
}
