package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class WidgetContainer extends ConstraintWidget {

    /* JADX INFO: renamed from: V0 */
    public ArrayList f33207V0;

    public WidgetContainer() {
        this.f33207V0 = new ArrayList();
    }

    public WidgetContainer(int i3, int i4) {
        super(i3, i4);
        this.f33207V0 = new ArrayList();
    }

    /* JADX INFO: renamed from: A1 */
    public void mo25339A1() {
        ArrayList arrayList = this.f33207V0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f33207V0.get(i3);
            if (constraintWidget instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget).mo25339A1();
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: B0 */
    public void mo25224B0(Cache cache) {
        super.mo25224B0(cache);
        int size = this.f33207V0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintWidget) this.f33207V0.get(i3)).mo25224B0(cache);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void m25461B1(ConstraintWidget constraintWidget) {
        this.f33207V0.remove(constraintWidget);
        constraintWidget.mo25326x0();
    }

    /* JADX INFO: renamed from: C1 */
    public void m25462C1() {
        this.f33207V0.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m25463a(ConstraintWidget constraintWidget) {
        this.f33207V0.add(constraintWidget);
        if (constraintWidget.m25243N() != null) {
            ((WidgetContainer) constraintWidget.m25243N()).m25461B1(constraintWidget);
        }
        constraintWidget.m25288j1(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: x0 */
    public void mo25326x0() {
        this.f33207V0.clear();
        super.mo25326x0();
    }

    /* JADX INFO: renamed from: y1 */
    public void m25464y1(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget constraintWidget : constraintWidgetArr) {
            m25463a(constraintWidget);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public ArrayList m25465z1() {
        return this.f33207V0;
    }
}
