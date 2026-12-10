package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class BasicMeasure {

    /* JADX INFO: renamed from: a */
    private final ArrayList f33208a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private Measure f33209b = new Measure();

    /* JADX INFO: renamed from: c */
    private ConstraintWidgetContainer f33210c;

    /* JADX INFO: loaded from: classes9.dex */
    public static class Measure {

        /* JADX INFO: renamed from: k */
        public static int f33211k = 0;

        /* JADX INFO: renamed from: l */
        public static int f33212l = 1;

        /* JADX INFO: renamed from: m */
        public static int f33213m = 2;

        /* JADX INFO: renamed from: a */
        public ConstraintWidget.DimensionBehaviour f33214a;

        /* JADX INFO: renamed from: b */
        public ConstraintWidget.DimensionBehaviour f33215b;

        /* JADX INFO: renamed from: c */
        public int f33216c;

        /* JADX INFO: renamed from: d */
        public int f33217d;

        /* JADX INFO: renamed from: e */
        public int f33218e;

        /* JADX INFO: renamed from: f */
        public int f33219f;

        /* JADX INFO: renamed from: g */
        public int f33220g;

        /* JADX INFO: renamed from: h */
        public boolean f33221h;

        /* JADX INFO: renamed from: i */
        public boolean f33222i;

        /* JADX INFO: renamed from: j */
        public int f33223j;
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface Measurer {
        /* JADX INFO: renamed from: a */
        void mo24114a();

        /* JADX INFO: renamed from: b */
        void mo24115b(ConstraintWidget constraintWidget, Measure measure);
    }

    public BasicMeasure(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f33210c = constraintWidgetContainer;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25466a(Measurer measurer, ConstraintWidget constraintWidget, int i3) {
        this.f33209b.f33214a = constraintWidget.m25225C();
        this.f33209b.f33215b = constraintWidget.m25261X();
        this.f33209b.f33216c = constraintWidget.m25267a0();
        this.f33209b.f33217d = constraintWidget.m25330z();
        Measure measure = this.f33209b;
        measure.f33222i = false;
        measure.f33223j = i3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f33214a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = dimensionBehaviour == dimensionBehaviour2;
        boolean z3 = measure.f33215b == dimensionBehaviour2;
        boolean z4 = z2 && constraintWidget.f33061f0 > 0.0f;
        boolean z5 = z3 && constraintWidget.f33061f0 > 0.0f;
        if (z4 && constraintWidget.f33098y[0] == 4) {
            measure.f33214a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z5 && constraintWidget.f33098y[1] == 4) {
            measure.f33215b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        measurer.mo24115b(constraintWidget, measure);
        constraintWidget.m25310r1(this.f33209b.f33218e);
        constraintWidget.m25253S0(this.f33209b.f33219f);
        constraintWidget.m25252R0(this.f33209b.f33221h);
        constraintWidget.m25232H0(this.f33209b.f33220g);
        Measure measure2 = this.f33209b;
        measure2.f33223j = Measure.f33211k;
        return measure2.f33222i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private void m25467b(ConstraintWidgetContainer constraintWidgetContainer) {
        boolean z2;
        HorizontalWidgetRun horizontalWidgetRun;
        VerticalWidgetRun verticalWidgetRun;
        int size = constraintWidgetContainer.f33207V0.size();
        boolean zM25360c2 = constraintWidgetContainer.m25360c2(64);
        Measurer measurerM25350R1 = constraintWidgetContainer.m25350R1();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.f33207V0.get(i3);
            if (!(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier) && !constraintWidget.m25304p0() && (!zM25360c2 || (horizontalWidgetRun = constraintWidget.f33058e) == null || (verticalWidgetRun = constraintWidget.f33060f) == null || !horizontalWidgetRun.f33291e.f33244j || !verticalWidgetRun.f33291e.f33244j)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = constraintWidget.m25322w(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w2 = constraintWidget.m25322w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z3 = dimensionBehaviourM25322w == dimensionBehaviour && constraintWidget.f33094w != 1 && dimensionBehaviourM25322w2 == dimensionBehaviour && constraintWidget.f33096x != 1;
                if (!z3 && constraintWidgetContainer.m25360c2(1) && !(constraintWidget instanceof VirtualLayout)) {
                    if (dimensionBehaviourM25322w == dimensionBehaviour && constraintWidget.f33094w == 0 && dimensionBehaviourM25322w2 != dimensionBehaviour && !constraintWidget.m25296m0()) {
                        z3 = true;
                    }
                    if (dimensionBehaviourM25322w2 == dimensionBehaviour && constraintWidget.f33096x == 0 && dimensionBehaviourM25322w != dimensionBehaviour && !constraintWidget.m25296m0()) {
                        z3 = true;
                    }
                    z2 = (!(dimensionBehaviourM25322w == dimensionBehaviour || dimensionBehaviourM25322w2 == dimensionBehaviour) || constraintWidget.f33061f0 <= 0.0f) ? z3 : true;
                }
                if (!z2) {
                    m25466a(measurerM25350R1, constraintWidget, Measure.f33211k);
                    Metrics metrics = constraintWidgetContainer.f33114b1;
                    if (metrics != null) {
                        metrics.f31847b++;
                    }
                }
            }
        }
        measurerM25350R1.mo24114a();
    }

    /* JADX INFO: renamed from: c */
    private void m25468c(ConstraintWidgetContainer constraintWidgetContainer, String str, int i3, int i4, int i5) {
        long jNanoTime = constraintWidgetContainer.f33114b1 != null ? System.nanoTime() : 0L;
        int iM25239L = constraintWidgetContainer.m25239L();
        int iM25237K = constraintWidgetContainer.m25237K();
        constraintWidgetContainer.m25284h1(0);
        constraintWidgetContainer.m25282g1(0);
        constraintWidgetContainer.m25310r1(i4);
        constraintWidgetContainer.m25253S0(i5);
        constraintWidgetContainer.m25284h1(iM25239L);
        constraintWidgetContainer.m25282g1(iM25237K);
        this.f33210c.m25363g2(i3);
        this.f33210c.mo25339A1();
        if (constraintWidgetContainer.f33114b1 != null) {
            long jNanoTime2 = System.nanoTime();
            Metrics metrics = constraintWidgetContainer.f33114b1;
            metrics.f31842G++;
            metrics.f31846a += jNanoTime2 - jNanoTime;
        }
    }

    /* JADX INFO: renamed from: d */
    public long m25469d(ConstraintWidgetContainer constraintWidgetContainer, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        boolean zM25348P1;
        int i12;
        long j3;
        int i13;
        boolean z2;
        boolean z3;
        boolean z4;
        Metrics metrics;
        BasicMeasure basicMeasure = this;
        Measurer measurerM25350R1 = constraintWidgetContainer.m25350R1();
        int size = constraintWidgetContainer.f33207V0.size();
        int iM25267a0 = constraintWidgetContainer.m25267a0();
        int iM25330z = constraintWidgetContainer.m25330z();
        boolean zM25439b = Optimizer.m25439b(i3, 128);
        boolean z5 = zM25439b || Optimizer.m25439b(i3, 64);
        if (z5) {
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.f33207V0.get(i14);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = constraintWidget.m25225C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z6 = (dimensionBehaviourM25225C == dimensionBehaviour) && (constraintWidget.m25261X() == dimensionBehaviour) && constraintWidget.m25325x() > 0.0f;
                if ((constraintWidget.m25296m0() && z6) || ((constraintWidget.m25301o0() && z6) || (constraintWidget instanceof VirtualLayout) || constraintWidget.m25296m0() || constraintWidget.m25301o0())) {
                    z5 = false;
                    break;
                }
            }
        }
        if (z5 && (metrics = LinearSystem.f31815x) != null) {
            metrics.f31849d++;
        }
        boolean z7 = z5 & ((i6 == 1073741824 && i8 == 1073741824) || zM25439b);
        if (z7) {
            int iMin = Math.min(constraintWidgetContainer.m25235J(), i7);
            int iMin2 = Math.min(constraintWidgetContainer.m25233I(), i9);
            if (i6 == 1073741824 && constraintWidgetContainer.m25267a0() != iMin) {
                constraintWidgetContainer.m25310r1(iMin);
                constraintWidgetContainer.m25354V1();
            }
            if (i8 == 1073741824 && constraintWidgetContainer.m25330z() != iMin2) {
                constraintWidgetContainer.m25253S0(iMin2);
                constraintWidgetContainer.m25354V1();
            }
            if (i6 == 1073741824 && i8 == 1073741824) {
                zM25348P1 = constraintWidgetContainer.m25346N1(zM25439b);
                i12 = 2;
            } else {
                boolean zM25347O1 = constraintWidgetContainer.m25347O1(zM25439b);
                if (i6 == 1073741824) {
                    zM25347O1 &= constraintWidgetContainer.m25348P1(zM25439b, 0);
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                if (i8 == 1073741824) {
                    zM25348P1 = constraintWidgetContainer.m25348P1(zM25439b, 1) & zM25347O1;
                    i12++;
                } else {
                    zM25348P1 = zM25347O1;
                }
            }
            if (zM25348P1) {
                constraintWidgetContainer.mo25324w1(i6 == 1073741824, i8 == 1073741824);
            }
        } else {
            zM25348P1 = false;
            i12 = 0;
        }
        long jNanoTime = 0;
        if (!zM25348P1 || i12 != 2) {
            int iM25351S1 = constraintWidgetContainer.m25351S1();
            if (size > 0) {
                m25467b(constraintWidgetContainer);
            }
            jNanoTime = constraintWidgetContainer.f33114b1 != null ? System.nanoTime() : 0L;
            m25470e(constraintWidgetContainer);
            int size2 = basicMeasure.f33208a.size();
            if (size > 0) {
                m25468c(constraintWidgetContainer, "First pass", 0, iM25267a0, iM25330z);
            }
            if (size2 > 0) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C2 = constraintWidgetContainer.m25225C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z8 = dimensionBehaviourM25225C2 == dimensionBehaviour2;
                boolean z9 = constraintWidgetContainer.m25261X() == dimensionBehaviour2;
                int iMax = Math.max(constraintWidgetContainer.m25267a0(), basicMeasure.f33210c.m25239L());
                int iMax2 = Math.max(constraintWidgetContainer.m25330z(), basicMeasure.f33210c.m25237K());
                int i15 = 0;
                boolean zM25451M1 = false;
                while (i15 < size2) {
                    ConstraintWidget constraintWidget2 = (ConstraintWidget) basicMeasure.f33208a.get(i15);
                    long j4 = jNanoTime;
                    if (constraintWidget2 instanceof VirtualLayout) {
                        int iM25267a1 = constraintWidget2.m25267a0();
                        int iM25330z2 = constraintWidget2.m25330z();
                        boolean zM25466a = zM25451M1 | basicMeasure.m25466a(measurerM25350R1, constraintWidget2, Measure.f33212l);
                        Metrics metrics2 = constraintWidgetContainer.f33114b1;
                        if (metrics2 != null) {
                            metrics2.f31848c++;
                        }
                        int iM25267a2 = constraintWidget2.m25267a0();
                        int iM25330z3 = constraintWidget2.m25330z();
                        if (iM25267a2 != iM25267a1) {
                            constraintWidget2.m25310r1(iM25267a2);
                            if (z8 && constraintWidget2.m25247P() > iMax) {
                                iMax = Math.max(iMax, constraintWidget2.m25247P() + constraintWidget2.mo25306q(ConstraintAnchor.Type.RIGHT).m25195f());
                            }
                            z4 = true;
                        } else {
                            z4 = zM25466a;
                        }
                        if (iM25330z3 != iM25330z2) {
                            constraintWidget2.m25253S0(iM25330z3);
                            if (z9 && constraintWidget2.m25313t() > iMax2) {
                                iMax2 = Math.max(iMax2, constraintWidget2.m25313t() + constraintWidget2.mo25306q(ConstraintAnchor.Type.BOTTOM).m25195f());
                            }
                            z4 = true;
                        }
                        zM25451M1 = z4 | ((VirtualLayout) constraintWidget2).m25451M1();
                    }
                    i15++;
                    iM25351S1 = iM25351S1;
                    jNanoTime = j4;
                    iM25267a0 = iM25267a0;
                    iM25330z = iM25330z;
                }
                j3 = jNanoTime;
                int i16 = iM25267a0;
                int i17 = iM25330z;
                int i18 = iM25351S1;
                int i19 = 2;
                int i20 = 0;
                while (i20 < i19) {
                    int i21 = 0;
                    while (i21 < size2) {
                        ConstraintWidget constraintWidget3 = (ConstraintWidget) basicMeasure.f33208a.get(i21);
                        if (((constraintWidget3 instanceof Helper) && !(constraintWidget3 instanceof VirtualLayout)) || (constraintWidget3 instanceof Guideline) || constraintWidget3.m25265Z() == 8 || ((z7 && constraintWidget3.f33058e.f33291e.f33244j && constraintWidget3.f33060f.f33291e.f33244j) || (constraintWidget3 instanceof VirtualLayout))) {
                            z2 = z7;
                        } else {
                            int iM25267a3 = constraintWidget3.m25267a0();
                            int iM25330z4 = constraintWidget3.m25330z();
                            int iM25309r = constraintWidget3.m25309r();
                            int i22 = Measure.f33212l;
                            if (i20 == 1) {
                                i22 = Measure.f33213m;
                            }
                            boolean zM25466a2 = zM25451M1 | basicMeasure.m25466a(measurerM25350R1, constraintWidget3, i22);
                            Metrics metrics3 = constraintWidgetContainer.f33114b1;
                            z2 = z7;
                            if (metrics3 != null) {
                                metrics3.f31848c++;
                            }
                            int iM25267a4 = constraintWidget3.m25267a0();
                            int iM25330z5 = constraintWidget3.m25330z();
                            if (iM25267a4 != iM25267a3) {
                                constraintWidget3.m25310r1(iM25267a4);
                                if (z8 && constraintWidget3.m25247P() > iMax) {
                                    iMax = Math.max(iMax, constraintWidget3.m25247P() + constraintWidget3.mo25306q(ConstraintAnchor.Type.RIGHT).m25195f());
                                }
                                z3 = true;
                            } else {
                                z3 = zM25466a2;
                            }
                            if (iM25330z5 != iM25330z4) {
                                constraintWidget3.m25253S0(iM25330z5);
                                if (z9 && constraintWidget3.m25313t() > iMax2) {
                                    iMax2 = Math.max(iMax2, constraintWidget3.m25313t() + constraintWidget3.mo25306q(ConstraintAnchor.Type.BOTTOM).m25195f());
                                }
                                z3 = true;
                            }
                            zM25451M1 = (!constraintWidget3.m25273d0() || iM25309r == constraintWidget3.m25309r()) ? z3 : true;
                        }
                        i21++;
                        basicMeasure = this;
                        z7 = z2;
                    }
                    boolean z10 = z7;
                    if (!zM25451M1) {
                        break;
                    }
                    i20++;
                    m25468c(constraintWidgetContainer, "intermediate pass", i20, i16, i17);
                    i19 = 2;
                    zM25451M1 = false;
                    basicMeasure = this;
                    z7 = z10;
                }
                i13 = i18;
            } else {
                j3 = jNanoTime;
                i13 = iM25351S1;
            }
            constraintWidgetContainer.m25362f2(i13);
            jNanoTime = j3;
        }
        return constraintWidgetContainer.f33114b1 != null ? System.nanoTime() - jNanoTime : jNanoTime;
    }

    /* JADX INFO: renamed from: e */
    public void m25470e(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f33208a.clear();
        int size = constraintWidgetContainer.f33207V0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.f33207V0.get(i3);
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = constraintWidget.m25225C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviourM25225C == dimensionBehaviour || constraintWidget.m25261X() == dimensionBehaviour) {
                this.f33208a.add(constraintWidget);
            }
        }
        constraintWidgetContainer.m25354V1();
    }
}
