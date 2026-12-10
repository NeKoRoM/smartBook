package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;

/* JADX INFO: loaded from: classes9.dex */
public class Optimizer {

    /* JADX INFO: renamed from: a */
    static boolean[] f33193a = new boolean[3];

    /* JADX INFO: renamed from: a */
    static void m25438a(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        constraintWidget.f33088t = -1;
        constraintWidget.f33090u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidgetContainer.f33053b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f33053b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i3 = constraintWidget.f33036Q.f32990g;
            int iM25267a0 = constraintWidgetContainer.m25267a0() - constraintWidget.f33040S.f32990g;
            ConstraintAnchor constraintAnchor = constraintWidget.f33036Q;
            constraintAnchor.f32992i = linearSystem.m24431q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.f33040S;
            constraintAnchor2.f32992i = linearSystem.m24431q(constraintAnchor2);
            linearSystem.m24422f(constraintWidget.f33036Q.f32992i, i3);
            linearSystem.m24422f(constraintWidget.f33040S.f32992i, iM25267a0);
            constraintWidget.f33088t = 2;
            constraintWidget.m25258V0(i3, iM25267a0);
        }
        if (constraintWidgetContainer.f33053b0[1] == dimensionBehaviour2 || constraintWidget.f33053b0[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i4 = constraintWidget.f33038R.f32990g;
        int iM25330z = constraintWidgetContainer.m25330z() - constraintWidget.f33042T.f32990g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.f33038R;
        constraintAnchor3.f32992i = linearSystem.m24431q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.f33042T;
        constraintAnchor4.f32992i = linearSystem.m24431q(constraintAnchor4);
        linearSystem.m24422f(constraintWidget.f33038R.f32992i, i4);
        linearSystem.m24422f(constraintWidget.f33042T.f32992i, iM25330z);
        if (constraintWidget.f33077n0 > 0 || constraintWidget.m25265Z() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.f33044U;
            constraintAnchor5.f32992i = linearSystem.m24431q(constraintAnchor5);
            linearSystem.m24422f(constraintWidget.f33044U.f32992i, constraintWidget.f33077n0 + i4);
        }
        constraintWidget.f33090u = 2;
        constraintWidget.m25297m1(i4, iM25330z);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m25439b(int i3, int i4) {
        return (i3 & i4) == i4;
    }
}
