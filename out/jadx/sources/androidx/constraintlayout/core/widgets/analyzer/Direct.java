package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class Direct {

    /* JADX INFO: renamed from: a */
    private static BasicMeasure.Measure f33257a = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: b */
    private static int f33258b = 0;

    /* JADX INFO: renamed from: c */
    private static int f33259c = 0;

    /* JADX INFO: renamed from: a */
    private static boolean m25498a(int i3, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = constraintWidget.m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25261X = constraintWidget.m25261X();
        ConstraintWidgetContainer constraintWidgetContainer = constraintWidget.m25243N() != null ? (ConstraintWidgetContainer) constraintWidget.m25243N() : null;
        if (constraintWidgetContainer != null) {
            constraintWidgetContainer.m25225C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (constraintWidgetContainer != null) {
            constraintWidgetContainer.m25261X();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z2 = dimensionBehaviourM25225C == dimensionBehaviour5 || constraintWidget.mo25183r0() || dimensionBehaviourM25225C == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM25225C == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f33094w == 0 && constraintWidget.f33061f0 == 0.0f && constraintWidget.m25276e0(0)) || (dimensionBehaviourM25225C == dimensionBehaviour2 && constraintWidget.f33094w == 1 && constraintWidget.m25283h0(0, constraintWidget.m25267a0()));
        boolean z3 = dimensionBehaviourM25261X == dimensionBehaviour5 || constraintWidget.mo25184s0() || dimensionBehaviourM25261X == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM25261X == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f33096x == 0 && constraintWidget.f33061f0 == 0.0f && constraintWidget.m25276e0(1)) || (dimensionBehaviourM25261X == dimensionBehaviour && constraintWidget.f33096x == 1 && constraintWidget.m25283h0(1, constraintWidget.m25330z()));
        if (constraintWidget.f33061f0 <= 0.0f || !(z2 || z3)) {
            return z2 && z3;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static void m25499b(int i3, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, boolean z2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.m25290k0()) {
            return;
        }
        f33258b++;
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m25307q0()) {
            int i4 = i3 + 1;
            if (m25498a(i4, constraintWidget)) {
                ConstraintWidgetContainer.m25337b2(i4, constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q = constraintWidget.mo25306q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo25306q2 = constraintWidget.mo25306q(ConstraintAnchor.Type.RIGHT);
        int iM25194e = constraintAnchorMo25306q.m25194e();
        int iM25194e2 = constraintAnchorMo25306q2.m25194e();
        if (constraintAnchorMo25306q.m25193d() != null && constraintAnchorMo25306q.m25203n()) {
            for (ConstraintAnchor constraintAnchor5 : constraintAnchorMo25306q.m25193d()) {
                ConstraintWidget constraintWidget2 = constraintAnchor5.f32987d;
                int i5 = i3 + 1;
                boolean zM25498a = m25498a(i5, constraintWidget2);
                if (constraintWidget2.m25307q0() && zM25498a) {
                    ConstraintWidgetContainer.m25337b2(i5, constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                }
                boolean z3 = (constraintAnchor5 == constraintWidget2.f33036Q && (constraintAnchor4 = constraintWidget2.f33040S.f32989f) != null && constraintAnchor4.m25203n()) || (constraintAnchor5 == constraintWidget2.f33040S && (constraintAnchor3 = constraintWidget2.f33036Q.f32989f) != null && constraintAnchor3.m25203n());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = constraintWidget2.m25225C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25225C != dimensionBehaviour || zM25498a) {
                    if (!constraintWidget2.m25307q0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.f33036Q;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.f33040S.f32989f == null) {
                            int iM25195f = constraintAnchor6.m25195f() + iM25194e;
                            constraintWidget2.m25242M0(iM25195f, constraintWidget2.m25267a0() + iM25195f);
                            m25499b(i5, constraintWidget2, measurer, z2);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.f33040S;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f32989f == null) {
                                int iM25195f2 = iM25194e - constraintAnchor7.m25195f();
                                constraintWidget2.m25242M0(iM25195f2 - constraintWidget2.m25267a0(), iM25195f2);
                                m25499b(i5, constraintWidget2, measurer, z2);
                            } else if (z3 && !constraintWidget2.m25296m0()) {
                                m25501d(i5, measurer, constraintWidget2, z2);
                            }
                        }
                    }
                } else if (constraintWidget2.m25225C() == dimensionBehaviour && constraintWidget2.f33004A >= 0 && constraintWidget2.f33100z >= 0 && ((constraintWidget2.m25265Z() == 8 || (constraintWidget2.f33094w == 0 && constraintWidget2.m25325x() == 0.0f)) && !constraintWidget2.m25296m0() && !constraintWidget2.m25304p0() && z3 && !constraintWidget2.m25296m0())) {
                    m25502e(i5, constraintWidget, measurer, constraintWidget2, z2);
                }
            }
        }
        if (constraintWidget instanceof Guideline) {
            return;
        }
        if (constraintAnchorMo25306q2.m25193d() != null && constraintAnchorMo25306q2.m25203n()) {
            for (ConstraintAnchor constraintAnchor8 : constraintAnchorMo25306q2.m25193d()) {
                ConstraintWidget constraintWidget3 = constraintAnchor8.f32987d;
                int i6 = i3 + 1;
                boolean zM25498a2 = m25498a(i6, constraintWidget3);
                if (constraintWidget3.m25307q0() && zM25498a2) {
                    ConstraintWidgetContainer.m25337b2(i6, constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                }
                boolean z4 = (constraintAnchor8 == constraintWidget3.f33036Q && (constraintAnchor2 = constraintWidget3.f33040S.f32989f) != null && constraintAnchor2.m25203n()) || (constraintAnchor8 == constraintWidget3.f33040S && (constraintAnchor = constraintWidget3.f33036Q.f32989f) != null && constraintAnchor.m25203n());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C2 = constraintWidget3.m25225C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25225C2 != dimensionBehaviour2 || zM25498a2) {
                    if (!constraintWidget3.m25307q0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.f33036Q;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.f33040S.f32989f == null) {
                            int iM25195f3 = constraintAnchor9.m25195f() + iM25194e2;
                            constraintWidget3.m25242M0(iM25195f3, constraintWidget3.m25267a0() + iM25195f3);
                            m25499b(i6, constraintWidget3, measurer, z2);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.f33040S;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f32989f == null) {
                                int iM25195f4 = iM25194e2 - constraintAnchor10.m25195f();
                                constraintWidget3.m25242M0(iM25195f4 - constraintWidget3.m25267a0(), iM25195f4);
                                m25499b(i6, constraintWidget3, measurer, z2);
                            } else if (z4 && !constraintWidget3.m25296m0()) {
                                m25501d(i6, measurer, constraintWidget3, z2);
                            }
                        }
                    }
                } else if (constraintWidget3.m25225C() == dimensionBehaviour2 && constraintWidget3.f33004A >= 0 && constraintWidget3.f33100z >= 0 && (constraintWidget3.m25265Z() == 8 || (constraintWidget3.f33094w == 0 && constraintWidget3.m25325x() == 0.0f))) {
                    if (!constraintWidget3.m25296m0() && !constraintWidget3.m25304p0() && z4 && !constraintWidget3.m25296m0()) {
                        m25502e(i6, constraintWidget, measurer, constraintWidget3, z2);
                    }
                }
            }
        }
        constraintWidget.m25317u0();
    }

    /* JADX INFO: renamed from: c */
    private static void m25500c(int i3, Barrier barrier, BasicMeasure.Measurer measurer, int i4, boolean z2) {
        if (barrier.m25172A1()) {
            if (i4 == 0) {
                m25499b(i3 + 1, barrier, measurer, z2);
            } else {
                m25506i(i3 + 1, barrier, measurer);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m25501d(int i3, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget, boolean z2) {
        float fM25221A = constraintWidget.m25221A();
        int iM25194e = constraintWidget.f33036Q.f32989f.m25194e();
        int iM25194e2 = constraintWidget.f33040S.f32989f.m25194e();
        int iM25195f = constraintWidget.f33036Q.m25195f() + iM25194e;
        int iM25195f2 = iM25194e2 - constraintWidget.f33040S.m25195f();
        if (iM25194e == iM25194e2) {
            fM25221A = 0.5f;
        } else {
            iM25194e = iM25195f;
            iM25194e2 = iM25195f2;
        }
        int iM25267a0 = constraintWidget.m25267a0();
        int i4 = (iM25194e2 - iM25194e) - iM25267a0;
        if (iM25194e > iM25194e2) {
            i4 = (iM25194e - iM25194e2) - iM25267a0;
        }
        int i5 = ((int) (i4 > 0 ? (fM25221A * i4) + 0.5f : fM25221A * i4)) + iM25194e;
        int i6 = i5 + iM25267a0;
        if (iM25194e > iM25194e2) {
            i6 = i5 - iM25267a0;
        }
        constraintWidget.m25242M0(i5, i6);
        m25499b(i3 + 1, constraintWidget, measurer, z2);
    }

    /* JADX INFO: renamed from: e */
    private static void m25502e(int i3, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2, boolean z2) {
        float fM25221A = constraintWidget2.m25221A();
        int iM25194e = constraintWidget2.f33036Q.f32989f.m25194e() + constraintWidget2.f33036Q.m25195f();
        int iM25194e2 = constraintWidget2.f33040S.f32989f.m25194e() - constraintWidget2.f33040S.m25195f();
        if (iM25194e2 >= iM25194e) {
            int iM25267a0 = constraintWidget2.m25267a0();
            if (constraintWidget2.m25265Z() != 8) {
                int i4 = constraintWidget2.f33094w;
                if (i4 == 2) {
                    iM25267a0 = (int) (constraintWidget2.m25221A() * 0.5f * (constraintWidget instanceof ConstraintWidgetContainer ? constraintWidget.m25267a0() : constraintWidget.m25243N().m25267a0()));
                } else if (i4 == 0) {
                    iM25267a0 = iM25194e2 - iM25194e;
                }
                iM25267a0 = Math.max(constraintWidget2.f33100z, iM25267a0);
                int i5 = constraintWidget2.f33004A;
                if (i5 > 0) {
                    iM25267a0 = Math.min(i5, iM25267a0);
                }
            }
            int i6 = iM25194e + ((int) ((fM25221A * ((iM25194e2 - iM25194e) - iM25267a0)) + 0.5f));
            constraintWidget2.m25242M0(i6, iM25267a0 + i6);
            m25499b(i3 + 1, constraintWidget2, measurer, z2);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m25503f(int i3, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget) {
        float fM25257V = constraintWidget.m25257V();
        int iM25194e = constraintWidget.f33038R.f32989f.m25194e();
        int iM25194e2 = constraintWidget.f33042T.f32989f.m25194e();
        int iM25195f = constraintWidget.f33038R.m25195f() + iM25194e;
        int iM25195f2 = iM25194e2 - constraintWidget.f33042T.m25195f();
        if (iM25194e == iM25194e2) {
            fM25257V = 0.5f;
        } else {
            iM25194e = iM25195f;
            iM25194e2 = iM25195f2;
        }
        int iM25330z = constraintWidget.m25330z();
        int i4 = (iM25194e2 - iM25194e) - iM25330z;
        if (iM25194e > iM25194e2) {
            i4 = (iM25194e - iM25194e2) - iM25330z;
        }
        int i5 = (int) (i4 > 0 ? (fM25257V * i4) + 0.5f : fM25257V * i4);
        int i6 = iM25194e + i5;
        int i7 = i6 + iM25330z;
        if (iM25194e > iM25194e2) {
            i6 = iM25194e - i5;
            i7 = i6 - iM25330z;
        }
        constraintWidget.m25248P0(i6, i7);
        m25506i(i3 + 1, constraintWidget, measurer);
    }

    /* JADX INFO: renamed from: g */
    private static void m25504g(int i3, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2) {
        float fM25257V = constraintWidget2.m25257V();
        int iM25194e = constraintWidget2.f33038R.f32989f.m25194e() + constraintWidget2.f33038R.m25195f();
        int iM25194e2 = constraintWidget2.f33042T.f32989f.m25194e() - constraintWidget2.f33042T.m25195f();
        if (iM25194e2 >= iM25194e) {
            int iM25330z = constraintWidget2.m25330z();
            if (constraintWidget2.m25265Z() != 8) {
                int i4 = constraintWidget2.f33096x;
                if (i4 == 2) {
                    iM25330z = (int) (fM25257V * 0.5f * (constraintWidget instanceof ConstraintWidgetContainer ? constraintWidget.m25330z() : constraintWidget.m25243N().m25330z()));
                } else if (i4 == 0) {
                    iM25330z = iM25194e2 - iM25194e;
                }
                iM25330z = Math.max(constraintWidget2.f33008C, iM25330z);
                int i5 = constraintWidget2.f33010D;
                if (i5 > 0) {
                    iM25330z = Math.min(i5, iM25330z);
                }
            }
            int i6 = iM25194e + ((int) ((fM25257V * ((iM25194e2 - iM25194e) - iM25330z)) + 0.5f));
            constraintWidget2.m25248P0(i6, iM25330z + i6);
            m25506i(i3 + 1, constraintWidget2, measurer);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m25505h(ConstraintWidgetContainer constraintWidgetContainer, BasicMeasure.Measurer measurer) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = constraintWidgetContainer.m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25261X = constraintWidgetContainer.m25261X();
        f33258b = 0;
        f33259c = 0;
        constraintWidgetContainer.m25222A0();
        ArrayList arrayListM25465z1 = constraintWidgetContainer.m25465z1();
        int size = arrayListM25465z1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintWidget) arrayListM25465z1.get(i3)).m25222A0();
        }
        boolean zM25357Y1 = constraintWidgetContainer.m25357Y1();
        if (dimensionBehaviourM25225C == ConstraintWidget.DimensionBehaviour.FIXED) {
            constraintWidgetContainer.m25242M0(0, constraintWidgetContainer.m25267a0());
        } else {
            constraintWidgetContainer.m25244N0(0);
        }
        boolean z2 = false;
        boolean z3 = false;
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i4);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                if (guideline.m25432z1() == 1) {
                    if (guideline.m25423A1() != -1) {
                        guideline.m25426D1(guideline.m25423A1());
                    } else if (guideline.m25424B1() != -1 && constraintWidgetContainer.mo25183r0()) {
                        guideline.m25426D1(constraintWidgetContainer.m25267a0() - guideline.m25424B1());
                    } else if (constraintWidgetContainer.mo25183r0()) {
                        guideline.m25426D1((int) ((guideline.m25425C1() * constraintWidgetContainer.m25267a0()) + 0.5f));
                    }
                    z2 = true;
                }
            } else if ((constraintWidget instanceof Barrier) && ((Barrier) constraintWidget).m25176E1() == 0) {
                z3 = true;
            }
        }
        if (z2) {
            for (int i5 = 0; i5 < size; i5++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM25465z1.get(i5);
                if (constraintWidget2 instanceof Guideline) {
                    Guideline guideline2 = (Guideline) constraintWidget2;
                    if (guideline2.m25432z1() == 1) {
                        m25499b(0, guideline2, measurer, zM25357Y1);
                    }
                }
            }
        }
        m25499b(0, constraintWidgetContainer, measurer, zM25357Y1);
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListM25465z1.get(i6);
                if (constraintWidget3 instanceof Barrier) {
                    Barrier barrier = (Barrier) constraintWidget3;
                    if (barrier.m25176E1() == 0) {
                        m25500c(0, barrier, measurer, 0, zM25357Y1);
                    }
                }
            }
        }
        if (dimensionBehaviourM25261X == ConstraintWidget.DimensionBehaviour.FIXED) {
            constraintWidgetContainer.m25248P0(0, constraintWidgetContainer.m25330z());
        } else {
            constraintWidgetContainer.m25246O0(0);
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i7 = 0; i7 < size; i7++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) arrayListM25465z1.get(i7);
            if (constraintWidget4 instanceof Guideline) {
                Guideline guideline3 = (Guideline) constraintWidget4;
                if (guideline3.m25432z1() == 0) {
                    if (guideline3.m25423A1() != -1) {
                        guideline3.m25426D1(guideline3.m25423A1());
                    } else if (guideline3.m25424B1() != -1 && constraintWidgetContainer.mo25184s0()) {
                        guideline3.m25426D1(constraintWidgetContainer.m25330z() - guideline3.m25424B1());
                    } else if (constraintWidgetContainer.mo25184s0()) {
                        guideline3.m25426D1((int) ((guideline3.m25425C1() * constraintWidgetContainer.m25330z()) + 0.5f));
                    }
                    z4 = true;
                }
            } else if ((constraintWidget4 instanceof Barrier) && ((Barrier) constraintWidget4).m25176E1() == 1) {
                z5 = true;
            }
        }
        if (z4) {
            for (int i8 = 0; i8 < size; i8++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayListM25465z1.get(i8);
                if (constraintWidget5 instanceof Guideline) {
                    Guideline guideline4 = (Guideline) constraintWidget5;
                    if (guideline4.m25432z1() == 0) {
                        m25506i(1, guideline4, measurer);
                    }
                }
            }
        }
        m25506i(0, constraintWidgetContainer, measurer);
        if (z5) {
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayListM25465z1.get(i9);
                if (constraintWidget6 instanceof Barrier) {
                    Barrier barrier2 = (Barrier) constraintWidget6;
                    if (barrier2.m25176E1() == 1) {
                        m25500c(0, barrier2, measurer, 1, zM25357Y1);
                    }
                }
            }
        }
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) arrayListM25465z1.get(i10);
            if (constraintWidget7.m25307q0() && m25498a(0, constraintWidget7)) {
                ConstraintWidgetContainer.m25337b2(0, constraintWidget7, measurer, f33257a, BasicMeasure.Measure.f33211k);
                if (!(constraintWidget7 instanceof Guideline)) {
                    m25499b(0, constraintWidget7, measurer, zM25357Y1);
                    m25506i(0, constraintWidget7, measurer);
                } else if (((Guideline) constraintWidget7).m25432z1() == 0) {
                    m25506i(0, constraintWidget7, measurer);
                } else {
                    m25499b(0, constraintWidget7, measurer, zM25357Y1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m25506i(int i3, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.m25314t0()) {
            return;
        }
        f33259c++;
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m25307q0()) {
            int i4 = i3 + 1;
            if (m25498a(i4, constraintWidget)) {
                ConstraintWidgetContainer.m25337b2(i4, constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
            }
        }
        ConstraintAnchor constraintAnchorMo25306q = constraintWidget.mo25306q(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorMo25306q2 = constraintWidget.mo25306q(ConstraintAnchor.Type.BOTTOM);
        int iM25194e = constraintAnchorMo25306q.m25194e();
        int iM25194e2 = constraintAnchorMo25306q2.m25194e();
        if (constraintAnchorMo25306q.m25193d() != null && constraintAnchorMo25306q.m25203n()) {
            for (ConstraintAnchor constraintAnchor5 : constraintAnchorMo25306q.m25193d()) {
                ConstraintWidget constraintWidget2 = constraintAnchor5.f32987d;
                int i5 = i3 + 1;
                boolean zM25498a = m25498a(i5, constraintWidget2);
                if (constraintWidget2.m25307q0() && zM25498a) {
                    ConstraintWidgetContainer.m25337b2(i5, constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                }
                boolean z2 = (constraintAnchor5 == constraintWidget2.f33038R && (constraintAnchor4 = constraintWidget2.f33042T.f32989f) != null && constraintAnchor4.m25203n()) || (constraintAnchor5 == constraintWidget2.f33042T && (constraintAnchor3 = constraintWidget2.f33038R.f32989f) != null && constraintAnchor3.m25203n());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25261X = constraintWidget2.m25261X();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25261X != dimensionBehaviour || zM25498a) {
                    if (!constraintWidget2.m25307q0()) {
                        ConstraintAnchor constraintAnchor6 = constraintWidget2.f33038R;
                        if (constraintAnchor5 == constraintAnchor6 && constraintWidget2.f33042T.f32989f == null) {
                            int iM25195f = constraintAnchor6.m25195f() + iM25194e;
                            constraintWidget2.m25248P0(iM25195f, constraintWidget2.m25330z() + iM25195f);
                            m25506i(i5, constraintWidget2, measurer);
                        } else {
                            ConstraintAnchor constraintAnchor7 = constraintWidget2.f33042T;
                            if (constraintAnchor5 == constraintAnchor7 && constraintAnchor6.f32989f == null) {
                                int iM25195f2 = iM25194e - constraintAnchor7.m25195f();
                                constraintWidget2.m25248P0(iM25195f2 - constraintWidget2.m25330z(), iM25195f2);
                                m25506i(i5, constraintWidget2, measurer);
                            } else if (z2 && !constraintWidget2.m25301o0()) {
                                m25503f(i5, measurer, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.m25261X() == dimensionBehaviour && constraintWidget2.f33010D >= 0 && constraintWidget2.f33008C >= 0 && (constraintWidget2.m25265Z() == 8 || (constraintWidget2.f33096x == 0 && constraintWidget2.m25325x() == 0.0f))) {
                    if (!constraintWidget2.m25301o0() && !constraintWidget2.m25304p0() && z2 && !constraintWidget2.m25301o0()) {
                        m25504g(i5, constraintWidget, measurer, constraintWidget2);
                    }
                }
            }
        }
        if (constraintWidget instanceof Guideline) {
            return;
        }
        if (constraintAnchorMo25306q2.m25193d() != null && constraintAnchorMo25306q2.m25203n()) {
            for (ConstraintAnchor constraintAnchor8 : constraintAnchorMo25306q2.m25193d()) {
                ConstraintWidget constraintWidget3 = constraintAnchor8.f32987d;
                int i6 = i3 + 1;
                boolean zM25498a2 = m25498a(i6, constraintWidget3);
                if (constraintWidget3.m25307q0() && zM25498a2) {
                    ConstraintWidgetContainer.m25337b2(i6, constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                }
                boolean z3 = (constraintAnchor8 == constraintWidget3.f33038R && (constraintAnchor2 = constraintWidget3.f33042T.f32989f) != null && constraintAnchor2.m25203n()) || (constraintAnchor8 == constraintWidget3.f33042T && (constraintAnchor = constraintWidget3.f33038R.f32989f) != null && constraintAnchor.m25203n());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25261X2 = constraintWidget3.m25261X();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25261X2 != dimensionBehaviour2 || zM25498a2) {
                    if (!constraintWidget3.m25307q0()) {
                        ConstraintAnchor constraintAnchor9 = constraintWidget3.f33038R;
                        if (constraintAnchor8 == constraintAnchor9 && constraintWidget3.f33042T.f32989f == null) {
                            int iM25195f3 = constraintAnchor9.m25195f() + iM25194e2;
                            constraintWidget3.m25248P0(iM25195f3, constraintWidget3.m25330z() + iM25195f3);
                            m25506i(i6, constraintWidget3, measurer);
                        } else {
                            ConstraintAnchor constraintAnchor10 = constraintWidget3.f33042T;
                            if (constraintAnchor8 == constraintAnchor10 && constraintAnchor9.f32989f == null) {
                                int iM25195f4 = iM25194e2 - constraintAnchor10.m25195f();
                                constraintWidget3.m25248P0(iM25195f4 - constraintWidget3.m25330z(), iM25195f4);
                                m25506i(i6, constraintWidget3, measurer);
                            } else if (z3 && !constraintWidget3.m25301o0()) {
                                m25503f(i6, measurer, constraintWidget3);
                            }
                        }
                    }
                } else if (constraintWidget3.m25261X() == dimensionBehaviour2 && constraintWidget3.f33010D >= 0 && constraintWidget3.f33008C >= 0 && (constraintWidget3.m25265Z() == 8 || (constraintWidget3.f33096x == 0 && constraintWidget3.m25325x() == 0.0f))) {
                    if (!constraintWidget3.m25301o0() && !constraintWidget3.m25304p0() && z3 && !constraintWidget3.m25301o0()) {
                        m25504g(i6, constraintWidget, measurer, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorMo25306q3 = constraintWidget.mo25306q(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorMo25306q3.m25193d() != null && constraintAnchorMo25306q3.m25203n()) {
            int iM25194e3 = constraintAnchorMo25306q3.m25194e();
            for (ConstraintAnchor constraintAnchor11 : constraintAnchorMo25306q3.m25193d()) {
                ConstraintWidget constraintWidget4 = constraintAnchor11.f32987d;
                int i7 = i3 + 1;
                boolean zM25498a3 = m25498a(i7, constraintWidget4);
                if (constraintWidget4.m25307q0() && zM25498a3) {
                    ConstraintWidgetContainer.m25337b2(i7, constraintWidget4, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                }
                if (constraintWidget4.m25261X() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zM25498a3) {
                    if (!constraintWidget4.m25307q0() && constraintAnchor11 == constraintWidget4.f33044U) {
                        constraintWidget4.m25240L0(constraintAnchor11.m25195f() + iM25194e3);
                        m25506i(i7, constraintWidget4, measurer);
                    }
                }
            }
        }
        constraintWidget.m25320v0();
    }
}
