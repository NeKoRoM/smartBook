package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class Grouping {
    /* JADX INFO: renamed from: a */
    public static WidgetGroup m25507a(ConstraintWidget constraintWidget, int i3, ArrayList arrayList, WidgetGroup widgetGroup) {
        int iM25437z1;
        int i4 = i3 == 0 ? constraintWidget.f33041S0 : constraintWidget.f33043T0;
        if (i4 != -1 && (widgetGroup == null || i4 != widgetGroup.m25524c())) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                WidgetGroup widgetGroup2 = (WidgetGroup) arrayList.get(i5);
                if (widgetGroup2.m25524c() == i4) {
                    if (widgetGroup != null) {
                        widgetGroup.m25527g(i3, widgetGroup2);
                        arrayList.remove(widgetGroup);
                    }
                    widgetGroup = widgetGroup2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return widgetGroup;
        }
        if (widgetGroup == null) {
            if ((constraintWidget instanceof HelperWidget) && (iM25437z1 = ((HelperWidget) constraintWidget).m25437z1(i3)) != -1) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    WidgetGroup widgetGroup3 = (WidgetGroup) arrayList.get(i6);
                    if (widgetGroup3.m25524c() == iM25437z1) {
                        widgetGroup = widgetGroup3;
                        break;
                    }
                }
            }
            if (widgetGroup == null) {
                widgetGroup = new WidgetGroup(i3);
            }
            arrayList.add(widgetGroup);
        }
        if (widgetGroup.m25522a(constraintWidget)) {
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                guideline.m25431y1().m25192c(guideline.m25432z1() == 0 ? 1 : 0, arrayList, widgetGroup);
            }
            if (i3 == 0) {
                constraintWidget.f33041S0 = widgetGroup.m25524c();
                constraintWidget.f33036Q.m25192c(i3, arrayList, widgetGroup);
                constraintWidget.f33040S.m25192c(i3, arrayList, widgetGroup);
            } else {
                constraintWidget.f33043T0 = widgetGroup.m25524c();
                constraintWidget.f33038R.m25192c(i3, arrayList, widgetGroup);
                constraintWidget.f33044U.m25192c(i3, arrayList, widgetGroup);
                constraintWidget.f33042T.m25192c(i3, arrayList, widgetGroup);
            }
            constraintWidget.f33047X.m25192c(i3, arrayList, widgetGroup);
        }
        return widgetGroup;
    }

    /* JADX INFO: renamed from: b */
    private static WidgetGroup m25508b(ArrayList arrayList, int i3) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            WidgetGroup widgetGroup = (WidgetGroup) arrayList.get(i4);
            if (i3 == widgetGroup.m25524c()) {
                return widgetGroup;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0353  */
    /* JADX INFO: renamed from: c */
    public static boolean m25509c(ConstraintWidgetContainer constraintWidgetContainer, BasicMeasure.Measurer measurer) {
        WidgetGroup widgetGroup;
        WidgetGroup widgetGroup2;
        ArrayList arrayListM25465z1 = constraintWidgetContainer.m25465z1();
        int size = arrayListM25465z1.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i4);
            if (!m25510d(constraintWidgetContainer.m25225C(), constraintWidgetContainer.m25261X(), constraintWidget.m25225C(), constraintWidget.m25261X()) || (constraintWidget instanceof Flow)) {
                return false;
            }
        }
        Metrics metrics = constraintWidgetContainer.f33114b1;
        if (metrics != null) {
            metrics.f31841F++;
        }
        int i5 = 0;
        ArrayList arrayList = null;
        ArrayList<HelperWidget> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<HelperWidget> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i5 < size) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM25465z1.get(i5);
            if (!m25510d(constraintWidgetContainer.m25225C(), constraintWidgetContainer.m25261X(), constraintWidget2.m25225C(), constraintWidget2.m25261X())) {
                ConstraintWidgetContainer.m25337b2(i3, constraintWidget2, measurer, constraintWidgetContainer.f33108A1, BasicMeasure.Measure.f33211k);
            }
            boolean z2 = constraintWidget2 instanceof Guideline;
            if (z2) {
                Guideline guideline = (Guideline) constraintWidget2;
                if (guideline.m25432z1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(guideline);
                }
                if (guideline.m25432z1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(guideline);
                }
            }
            if (constraintWidget2 instanceof HelperWidget) {
                if (constraintWidget2 instanceof Barrier) {
                    Barrier barrier = (Barrier) constraintWidget2;
                    if (barrier.m25176E1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(barrier);
                    }
                    if (barrier.m25176E1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(barrier);
                    }
                } else {
                    HelperWidget helperWidget = (HelperWidget) constraintWidget2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(helperWidget);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(helperWidget);
                }
            }
            if (constraintWidget2.f33036Q.f32989f == null && constraintWidget2.f33040S.f32989f == null && !z2 && !(constraintWidget2 instanceof Barrier)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(constraintWidget2);
            }
            if (constraintWidget2.f33038R.f32989f == null && constraintWidget2.f33042T.f32989f == null && constraintWidget2.f33044U.f32989f == null && !z2 && !(constraintWidget2 instanceof Barrier)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(constraintWidget2);
            }
            i5++;
            i3 = 0;
        }
        ArrayList<WidgetGroup> arrayList7 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m25507a((Guideline) it.next(), 0, arrayList7, null);
            }
        }
        int i6 = 0;
        WidgetGroup widgetGroup3 = null;
        if (arrayList2 != null) {
            for (HelperWidget helperWidget2 : arrayList2) {
                WidgetGroup widgetGroupM25507a = m25507a(helperWidget2, i6, arrayList7, widgetGroup3);
                helperWidget2.m25436y1(arrayList7, i6, widgetGroupM25507a);
                widgetGroupM25507a.m25523b(arrayList7);
                i6 = 0;
                widgetGroup3 = null;
            }
        }
        ConstraintAnchor constraintAnchorMo25306q = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.LEFT);
        if (constraintAnchorMo25306q.m25193d() != null) {
            Iterator it2 = constraintAnchorMo25306q.m25193d().iterator();
            while (it2.hasNext()) {
                m25507a(((ConstraintAnchor) it2.next()).f32987d, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q2 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.RIGHT);
        if (constraintAnchorMo25306q2.m25193d() != null) {
            Iterator it3 = constraintAnchorMo25306q2.m25193d().iterator();
            while (it3.hasNext()) {
                m25507a(((ConstraintAnchor) it3.next()).f32987d, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q3 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorMo25306q3.m25193d() != null) {
            Iterator it4 = constraintAnchorMo25306q3.m25193d().iterator();
            while (it4.hasNext()) {
                m25507a(((ConstraintAnchor) it4.next()).f32987d, 0, arrayList7, null);
            }
        }
        WidgetGroup widgetGroup4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                m25507a((ConstraintWidget) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                m25507a((Guideline) it6.next(), 1, arrayList7, null);
            }
        }
        int i7 = 1;
        if (arrayList4 != null) {
            for (HelperWidget helperWidget3 : arrayList4) {
                WidgetGroup widgetGroupM25507a2 = m25507a(helperWidget3, i7, arrayList7, widgetGroup4);
                helperWidget3.m25436y1(arrayList7, i7, widgetGroupM25507a2);
                widgetGroupM25507a2.m25523b(arrayList7);
                i7 = 1;
                widgetGroup4 = null;
            }
        }
        ConstraintAnchor constraintAnchorMo25306q4 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.TOP);
        if (constraintAnchorMo25306q4.m25193d() != null) {
            Iterator it7 = constraintAnchorMo25306q4.m25193d().iterator();
            while (it7.hasNext()) {
                m25507a(((ConstraintAnchor) it7.next()).f32987d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q5 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorMo25306q5.m25193d() != null) {
            Iterator it8 = constraintAnchorMo25306q5.m25193d().iterator();
            while (it8.hasNext()) {
                m25507a(((ConstraintAnchor) it8.next()).f32987d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q6 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.BOTTOM);
        if (constraintAnchorMo25306q6.m25193d() != null) {
            Iterator it9 = constraintAnchorMo25306q6.m25193d().iterator();
            while (it9.hasNext()) {
                m25507a(((ConstraintAnchor) it9.next()).f32987d, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q7 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorMo25306q7.m25193d() != null) {
            Iterator it10 = constraintAnchorMo25306q7.m25193d().iterator();
            while (it10.hasNext()) {
                m25507a(((ConstraintAnchor) it10.next()).f32987d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                m25507a((ConstraintWidget) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListM25465z1.get(i8);
            if (constraintWidget3.m25323w0()) {
                WidgetGroup widgetGroupM25508b = m25508b(arrayList7, constraintWidget3.f33041S0);
                WidgetGroup widgetGroupM25508b2 = m25508b(arrayList7, constraintWidget3.f33043T0);
                if (widgetGroupM25508b != null && widgetGroupM25508b2 != null) {
                    widgetGroupM25508b.m25527g(0, widgetGroupM25508b2);
                    widgetGroupM25508b2.m25529i(2);
                    arrayList7.remove(widgetGroupM25508b);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (constraintWidgetContainer.m25225C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            widgetGroup = null;
            int i9 = 0;
            for (WidgetGroup widgetGroup5 : arrayList7) {
                if (widgetGroup5.m25525d() != 1) {
                    widgetGroup5.m25528h(false);
                    int iM25526f = widgetGroup5.m25526f(constraintWidgetContainer.m25352T1(), 0);
                    if (iM25526f > i9) {
                        widgetGroup = widgetGroup5;
                        i9 = iM25526f;
                    }
                }
            }
            if (widgetGroup != null) {
                constraintWidgetContainer.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidgetContainer.m25310r1(i9);
                widgetGroup.m25528h(true);
            } else {
                widgetGroup = null;
            }
        } else {
            widgetGroup = null;
        }
        if (constraintWidgetContainer.m25261X() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            WidgetGroup widgetGroup6 = null;
            int i10 = 0;
            for (WidgetGroup widgetGroup7 : arrayList7) {
                if (widgetGroup7.m25525d() != 0) {
                    widgetGroup7.m25528h(false);
                    int iM25526f2 = widgetGroup7.m25526f(constraintWidgetContainer.m25352T1(), 1);
                    if (iM25526f2 > i10) {
                        widgetGroup6 = widgetGroup7;
                        i10 = iM25526f2;
                    }
                }
            }
            if (widgetGroup6 != null) {
                constraintWidgetContainer.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidgetContainer.m25253S0(i10);
                widgetGroup6.m25528h(true);
                widgetGroup2 = widgetGroup6;
            }
            return widgetGroup == null || widgetGroup2 != null;
        }
        widgetGroup2 = null;
        if (widgetGroup == null) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25510d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}
