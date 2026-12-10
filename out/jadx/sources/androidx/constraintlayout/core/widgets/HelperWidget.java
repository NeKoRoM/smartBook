package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class HelperWidget extends ConstraintWidget implements Helper {

    /* JADX INFO: renamed from: V0 */
    public ConstraintWidget[] f33191V0 = new ConstraintWidget[4];

    /* JADX INFO: renamed from: W0 */
    public int f33192W0 = 0;

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: a */
    public void mo25433a(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i3 = this.f33192W0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f33191V0;
        if (i3 > constraintWidgetArr.length) {
            this.f33191V0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f33191V0;
        int i4 = this.f33192W0;
        constraintWidgetArr2[i4] = constraintWidget;
        this.f33192W0 = i4 + 1;
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: b */
    public void mo25434b() {
        this.f33192W0 = 0;
        Arrays.fill(this.f33191V0, (Object) null);
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: c */
    public void mo25435c(ConstraintWidgetContainer constraintWidgetContainer) {
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: n */
    public void mo25182n(ConstraintWidget constraintWidget, HashMap map) {
        super.mo25182n(constraintWidget, map);
        HelperWidget helperWidget = (HelperWidget) constraintWidget;
        this.f33192W0 = 0;
        int i3 = helperWidget.f33192W0;
        for (int i4 = 0; i4 < i3; i4++) {
            mo25433a((ConstraintWidget) map.get(helperWidget.f33191V0[i4]));
        }
    }

    /* JADX INFO: renamed from: y1 */
    public void m25436y1(ArrayList arrayList, int i3, WidgetGroup widgetGroup) {
        for (int i4 = 0; i4 < this.f33192W0; i4++) {
            widgetGroup.m25522a(this.f33191V0[i4]);
        }
        for (int i5 = 0; i5 < this.f33192W0; i5++) {
            Grouping.m25507a(this.f33191V0[i5], i3, arrayList, widgetGroup);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public int m25437z1(int i3) {
        int i4;
        int i5;
        for (int i6 = 0; i6 < this.f33192W0; i6++) {
            ConstraintWidget constraintWidget = this.f33191V0[i6];
            if (i3 == 0 && (i5 = constraintWidget.f33041S0) != -1) {
                return i5;
            }
            if (i3 == 1 && (i4 = constraintWidget.f33043T0) != -1) {
                return i4;
            }
        }
        return -1;
    }
}
