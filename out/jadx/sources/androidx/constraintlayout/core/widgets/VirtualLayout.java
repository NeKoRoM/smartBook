package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualLayout extends HelperWidget {

    /* JADX INFO: renamed from: X0 */
    private int f33194X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    private int f33195Y0 = 0;

    /* JADX INFO: renamed from: Z0 */
    private int f33196Z0 = 0;

    /* JADX INFO: renamed from: a1 */
    private int f33197a1 = 0;

    /* JADX INFO: renamed from: b1 */
    private int f33198b1 = 0;

    /* JADX INFO: renamed from: c1 */
    private int f33199c1 = 0;

    /* JADX INFO: renamed from: d1 */
    private int f33200d1 = 0;

    /* JADX INFO: renamed from: e1 */
    private int f33201e1 = 0;

    /* JADX INFO: renamed from: f1 */
    private boolean f33202f1 = false;

    /* JADX INFO: renamed from: g1 */
    private int f33203g1 = 0;

    /* JADX INFO: renamed from: h1 */
    private int f33204h1 = 0;

    /* JADX INFO: renamed from: i1 */
    protected BasicMeasure.Measure f33205i1 = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: j1 */
    BasicMeasure.Measurer f33206j1 = null;

    /* JADX INFO: renamed from: A1 */
    public void m25440A1(boolean z2) {
        int i3 = this.f33198b1;
        if (i3 > 0 || this.f33199c1 > 0) {
            if (z2) {
                this.f33200d1 = this.f33199c1;
                this.f33201e1 = i3;
            } else {
                this.f33200d1 = i3;
                this.f33201e1 = this.f33199c1;
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void m25441B1() {
        for (int i3 = 0; i3 < this.f33192W0; i3++) {
            ConstraintWidget constraintWidget = this.f33191V0[i3];
            if (constraintWidget != null) {
                constraintWidget.m25270b1(true);
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    public boolean m25442C1(HashSet hashSet) {
        for (int i3 = 0; i3 < this.f33192W0; i3++) {
            if (hashSet.contains(this.f33191V0[i3])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D1 */
    public int m25443D1() {
        return this.f33204h1;
    }

    /* JADX INFO: renamed from: E1 */
    public int m25444E1() {
        return this.f33203g1;
    }

    /* JADX INFO: renamed from: F1 */
    public int m25445F1() {
        return this.f33195Y0;
    }

    /* JADX INFO: renamed from: G1 */
    public int m25446G1() {
        return this.f33200d1;
    }

    /* JADX INFO: renamed from: H1 */
    public int m25447H1() {
        return this.f33201e1;
    }

    /* JADX INFO: renamed from: I1 */
    public int m25448I1() {
        return this.f33194X0;
    }

    /* JADX INFO: renamed from: J1 */
    public void mo25164J1(int i3, int i4, int i5, int i6) {
    }

    /* JADX INFO: renamed from: K1 */
    protected void m25449K1(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i3, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i4) {
        while (this.f33206j1 == null && m25243N() != null) {
            this.f33206j1 = ((ConstraintWidgetContainer) m25243N()).m25350R1();
        }
        BasicMeasure.Measure measure = this.f33205i1;
        measure.f33214a = dimensionBehaviour;
        measure.f33215b = dimensionBehaviour2;
        measure.f33216c = i3;
        measure.f33217d = i4;
        this.f33206j1.mo24115b(constraintWidget, measure);
        constraintWidget.m25310r1(this.f33205i1.f33218e);
        constraintWidget.m25253S0(this.f33205i1.f33219f);
        constraintWidget.m25252R0(this.f33205i1.f33221h);
        constraintWidget.m25232H0(this.f33205i1.f33220g);
    }

    /* JADX INFO: renamed from: L1 */
    protected boolean m25450L1() {
        ConstraintWidget constraintWidget = this.f33055c0;
        BasicMeasure.Measurer measurerM25350R1 = constraintWidget != null ? ((ConstraintWidgetContainer) constraintWidget).m25350R1() : null;
        if (measurerM25350R1 == null) {
            return false;
        }
        for (int i3 = 0; i3 < this.f33192W0; i3++) {
            ConstraintWidget constraintWidget2 = this.f33191V0[i3];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof Guideline)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = constraintWidget2.m25322w(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w2 = constraintWidget2.m25322w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25322w != dimensionBehaviour || constraintWidget2.f33094w == 1 || dimensionBehaviourM25322w2 != dimensionBehaviour || constraintWidget2.f33096x == 1) {
                    if (dimensionBehaviourM25322w == dimensionBehaviour) {
                        dimensionBehaviourM25322w = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviourM25322w2 == dimensionBehaviour) {
                        dimensionBehaviourM25322w2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    BasicMeasure.Measure measure = this.f33205i1;
                    measure.f33214a = dimensionBehaviourM25322w;
                    measure.f33215b = dimensionBehaviourM25322w2;
                    measure.f33216c = constraintWidget2.m25267a0();
                    this.f33205i1.f33217d = constraintWidget2.m25330z();
                    measurerM25350R1.mo24115b(constraintWidget2, this.f33205i1);
                    constraintWidget2.m25310r1(this.f33205i1.f33218e);
                    constraintWidget2.m25253S0(this.f33205i1.f33219f);
                    constraintWidget2.m25232H0(this.f33205i1.f33220g);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: M1 */
    public boolean m25451M1() {
        return this.f33202f1;
    }

    /* JADX INFO: renamed from: N1 */
    protected void m25452N1(boolean z2) {
        this.f33202f1 = z2;
    }

    /* JADX INFO: renamed from: O1 */
    public void m25453O1(int i3, int i4) {
        this.f33203g1 = i3;
        this.f33204h1 = i4;
    }

    /* JADX INFO: renamed from: P1 */
    public void m25454P1(int i3) {
        this.f33196Z0 = i3;
        this.f33194X0 = i3;
        this.f33197a1 = i3;
        this.f33195Y0 = i3;
        this.f33198b1 = i3;
        this.f33199c1 = i3;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m25455Q1(int i3) {
        this.f33195Y0 = i3;
    }

    /* JADX INFO: renamed from: R1 */
    public void m25456R1(int i3) {
        this.f33199c1 = i3;
    }

    /* JADX INFO: renamed from: S1 */
    public void m25457S1(int i3) {
        this.f33196Z0 = i3;
        this.f33200d1 = i3;
    }

    /* JADX INFO: renamed from: T1 */
    public void m25458T1(int i3) {
        this.f33197a1 = i3;
        this.f33201e1 = i3;
    }

    /* JADX INFO: renamed from: U1 */
    public void m25459U1(int i3) {
        this.f33198b1 = i3;
        this.f33200d1 = i3;
        this.f33201e1 = i3;
    }

    /* JADX INFO: renamed from: V1 */
    public void m25460V1(int i3) {
        this.f33194X0 = i3;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: c */
    public void mo25435c(ConstraintWidgetContainer constraintWidgetContainer) {
        m25441B1();
    }
}
