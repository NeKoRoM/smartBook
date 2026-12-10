package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* JADX INFO: renamed from: V0 */
    protected float f33182V0 = -1.0f;

    /* JADX INFO: renamed from: W0 */
    protected int f33183W0 = -1;

    /* JADX INFO: renamed from: X0 */
    protected int f33184X0 = -1;

    /* JADX INFO: renamed from: Y0 */
    protected boolean f33185Y0 = true;

    /* JADX INFO: renamed from: Z0 */
    private ConstraintAnchor f33186Z0 = this.f33038R;

    /* JADX INFO: renamed from: a1 */
    private int f33187a1 = 0;

    /* JADX INFO: renamed from: b1 */
    private int f33188b1 = 0;

    /* JADX INFO: renamed from: c1 */
    private boolean f33189c1;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.Guideline$1 */
    static /* synthetic */ class C19091 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33190a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f33190a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33190a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33190a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33190a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33190a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33190a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33190a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33190a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33190a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public Guideline() {
        this.f33049Z.clear();
        this.f33049Z.add(this.f33186Z0);
        int length = this.f33048Y.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f33048Y[i3] = this.f33186Z0;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public int m25423A1() {
        return this.f33183W0;
    }

    /* JADX INFO: renamed from: B1 */
    public int m25424B1() {
        return this.f33184X0;
    }

    /* JADX INFO: renamed from: C1 */
    public float m25425C1() {
        return this.f33182V0;
    }

    /* JADX INFO: renamed from: D1 */
    public void m25426D1(int i3) {
        this.f33186Z0.m25209t(i3);
        this.f33189c1 = true;
    }

    /* JADX INFO: renamed from: E1 */
    public void m25427E1(int i3) {
        if (i3 > -1) {
            this.f33182V0 = -1.0f;
            this.f33183W0 = i3;
            this.f33184X0 = -1;
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m25428F1(int i3) {
        if (i3 > -1) {
            this.f33182V0 = -1.0f;
            this.f33183W0 = -1;
            this.f33184X0 = i3;
        }
    }

    /* JADX INFO: renamed from: G1 */
    public void m25429G1(float f3) {
        if (f3 > -1.0f) {
            this.f33182V0 = f3;
            this.f33183W0 = -1;
            this.f33184X0 = -1;
        }
    }

    /* JADX INFO: renamed from: H1 */
    public void m25430H1(int i3) {
        if (this.f33187a1 == i3) {
            return;
        }
        this.f33187a1 = i3;
        this.f33049Z.clear();
        if (this.f33187a1 == 1) {
            this.f33186Z0 = this.f33036Q;
        } else {
            this.f33186Z0 = this.f33038R;
        }
        this.f33049Z.add(this.f33186Z0);
        int length = this.f33048Y.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.f33048Y[i4] = this.f33186Z0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) m25243N();
        if (constraintWidgetContainer == null) {
            return;
        }
        ConstraintAnchor constraintAnchorMo25306q = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo25306q2 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f33055c0;
        boolean z3 = constraintWidget != null && constraintWidget.f33053b0[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f33187a1 == 0) {
            constraintAnchorMo25306q = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.TOP);
            constraintAnchorMo25306q2 = constraintWidgetContainer.mo25306q(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f33055c0;
            z3 = constraintWidget2 != null && constraintWidget2.f33053b0[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f33189c1 && this.f33186Z0.m25203n()) {
            SolverVariable solverVariableM24431q = linearSystem.m24431q(this.f33186Z0);
            linearSystem.m24422f(solverVariableM24431q, this.f33186Z0.m25194e());
            if (this.f33183W0 != -1) {
                if (z3) {
                    linearSystem.m24424h(linearSystem.m24431q(constraintAnchorMo25306q2), solverVariableM24431q, 0, 5);
                }
            } else if (this.f33184X0 != -1 && z3) {
                SolverVariable solverVariableM24431q2 = linearSystem.m24431q(constraintAnchorMo25306q2);
                linearSystem.m24424h(solverVariableM24431q, linearSystem.m24431q(constraintAnchorMo25306q), 0, 5);
                linearSystem.m24424h(solverVariableM24431q2, solverVariableM24431q, 0, 5);
            }
            this.f33189c1 = false;
            return;
        }
        if (this.f33183W0 != -1) {
            SolverVariable solverVariableM24431q3 = linearSystem.m24431q(this.f33186Z0);
            linearSystem.m24421e(solverVariableM24431q3, linearSystem.m24431q(constraintAnchorMo25306q), this.f33183W0, 8);
            if (z3) {
                linearSystem.m24424h(linearSystem.m24431q(constraintAnchorMo25306q2), solverVariableM24431q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f33184X0 == -1) {
            if (this.f33182V0 != -1.0f) {
                linearSystem.m24420d(LinearSystem.m24411s(linearSystem, linearSystem.m24431q(this.f33186Z0), linearSystem.m24431q(constraintAnchorMo25306q2), this.f33182V0));
                return;
            }
            return;
        }
        SolverVariable solverVariableM24431q4 = linearSystem.m24431q(this.f33186Z0);
        SolverVariable solverVariableM24431q5 = linearSystem.m24431q(constraintAnchorMo25306q2);
        linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q5, -this.f33184X0, 8);
        if (z3) {
            linearSystem.m24424h(solverVariableM24431q4, linearSystem.m24431q(constraintAnchorMo25306q), 0, 5);
            linearSystem.m24424h(solverVariableM24431q5, solverVariableM24431q4, 0, 5);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: h */
    public boolean mo25181h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: n */
    public void mo25182n(ConstraintWidget constraintWidget, HashMap map) {
        super.mo25182n(constraintWidget, map);
        Guideline guideline = (Guideline) constraintWidget;
        this.f33182V0 = guideline.f33182V0;
        this.f33183W0 = guideline.f33183W0;
        this.f33184X0 = guideline.f33184X0;
        this.f33185Y0 = guideline.f33185Y0;
        m25430H1(guideline.f33187a1);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: q */
    public ConstraintAnchor mo25306q(ConstraintAnchor.Type type) {
        int i3 = C19091.f33190a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            if (this.f33187a1 == 1) {
                return this.f33186Z0;
            }
            return null;
        }
        if ((i3 == 3 || i3 == 4) && this.f33187a1 == 0) {
            return this.f33186Z0;
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: r0 */
    public boolean mo25183r0() {
        return this.f33189c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: s0 */
    public boolean mo25184s0() {
        return this.f33189c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: x1 */
    public void mo25327x1(LinearSystem linearSystem, boolean z2) {
        if (m25243N() == null) {
            return;
        }
        int iM24414A = linearSystem.m24414A(this.f33186Z0);
        if (this.f33187a1 == 1) {
            m25315t1(iM24414A);
            m25318u1(0);
            m25253S0(m25243N().m25330z());
            m25310r1(0);
            return;
        }
        m25315t1(0);
        m25318u1(iM24414A);
        m25310r1(m25243N().m25267a0());
        m25253S0(0);
    }

    /* JADX INFO: renamed from: y1 */
    public ConstraintAnchor m25431y1() {
        return this.f33186Z0;
    }

    /* JADX INFO: renamed from: z1 */
    public int m25432z1() {
        return this.f33187a1;
    }
}
