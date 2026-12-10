package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class Barrier extends HelperWidget {

    /* JADX INFO: renamed from: X0 */
    private int f32958X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    private boolean f32959Y0 = true;

    /* JADX INFO: renamed from: Z0 */
    private int f32960Z0 = 0;

    /* JADX INFO: renamed from: a1 */
    boolean f32961a1 = false;

    /* JADX INFO: renamed from: A1 */
    public boolean m25172A1() {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        boolean z2 = true;
        while (true) {
            i3 = this.f33192W0;
            if (i6 >= i3) {
                break;
            }
            ConstraintWidget constraintWidget = this.f33191V0[i6];
            if ((this.f32959Y0 || constraintWidget.mo25181h()) && ((((i4 = this.f32958X0) == 0 || i4 == 1) && !constraintWidget.mo25183r0()) || (((i5 = this.f32958X0) == 2 || i5 == 3) && !constraintWidget.mo25184s0()))) {
                z2 = false;
            }
            i6++;
        }
        if (!z2 || i3 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < this.f33192W0; i7++) {
            ConstraintWidget constraintWidget2 = this.f33191V0[i7];
            if (this.f32959Y0 || constraintWidget2.mo25181h()) {
                if (!z3) {
                    int i8 = this.f32958X0;
                    if (i8 == 0) {
                        iMax = constraintWidget2.mo25306q(ConstraintAnchor.Type.LEFT).m25194e();
                    } else if (i8 == 1) {
                        iMax = constraintWidget2.mo25306q(ConstraintAnchor.Type.RIGHT).m25194e();
                    } else if (i8 == 2) {
                        iMax = constraintWidget2.mo25306q(ConstraintAnchor.Type.TOP).m25194e();
                    } else if (i8 == 3) {
                        iMax = constraintWidget2.mo25306q(ConstraintAnchor.Type.BOTTOM).m25194e();
                    }
                    z3 = true;
                }
                int i9 = this.f32958X0;
                if (i9 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.mo25306q(ConstraintAnchor.Type.LEFT).m25194e());
                } else if (i9 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.mo25306q(ConstraintAnchor.Type.RIGHT).m25194e());
                } else if (i9 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.mo25306q(ConstraintAnchor.Type.TOP).m25194e());
                } else if (i9 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.mo25306q(ConstraintAnchor.Type.BOTTOM).m25194e());
                }
            }
        }
        int i10 = iMax + this.f32960Z0;
        int i11 = this.f32958X0;
        if (i11 == 0 || i11 == 1) {
            m25242M0(i10, i10);
        } else {
            m25248P0(i10, i10);
        }
        this.f32961a1 = true;
        return true;
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m25173B1() {
        return this.f32959Y0;
    }

    /* JADX INFO: renamed from: C1 */
    public int m25174C1() {
        return this.f32958X0;
    }

    /* JADX INFO: renamed from: D1 */
    public int m25175D1() {
        return this.f32960Z0;
    }

    /* JADX INFO: renamed from: E1 */
    public int m25176E1() {
        int i3 = this.f32958X0;
        if (i3 == 0 || i3 == 1) {
            return 0;
        }
        return (i3 == 2 || i3 == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: F1 */
    protected void m25177F1() {
        for (int i3 = 0; i3 < this.f33192W0; i3++) {
            ConstraintWidget constraintWidget = this.f33191V0[i3];
            if (this.f32959Y0 || constraintWidget.mo25181h()) {
                int i4 = this.f32958X0;
                if (i4 == 0 || i4 == 1) {
                    constraintWidget.m25266Z0(0, true);
                } else if (i4 == 2 || i4 == 3) {
                    constraintWidget.m25266Z0(1, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G1 */
    public void m25178G1(boolean z2) {
        this.f32959Y0 = z2;
    }

    /* JADX INFO: renamed from: H1 */
    public void m25179H1(int i3) {
        this.f32958X0 = i3;
    }

    /* JADX INFO: renamed from: I1 */
    public void m25180I1(int i3) {
        this.f32960Z0 = i3;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z3;
        int i3;
        int i4;
        int i5;
        ConstraintAnchor[] constraintAnchorArr2 = this.f33048Y;
        constraintAnchorArr2[0] = this.f33036Q;
        constraintAnchorArr2[2] = this.f33038R;
        constraintAnchorArr2[1] = this.f33040S;
        constraintAnchorArr2[3] = this.f33042T;
        int i6 = 0;
        while (true) {
            constraintAnchorArr = this.f33048Y;
            if (i6 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i6];
            constraintAnchor.f32992i = linearSystem.m24431q(constraintAnchor);
            i6++;
        }
        int i7 = this.f32958X0;
        if (i7 < 0 || i7 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i7];
        if (!this.f32961a1) {
            m25172A1();
        }
        if (this.f32961a1) {
            this.f32961a1 = false;
            int i8 = this.f32958X0;
            if (i8 == 0 || i8 == 1) {
                linearSystem.m24422f(this.f33036Q.f32992i, this.f33065h0);
                linearSystem.m24422f(this.f33040S.f32992i, this.f33065h0);
                return;
            } else {
                if (i8 == 2 || i8 == 3) {
                    linearSystem.m24422f(this.f33038R.f32992i, this.f33067i0);
                    linearSystem.m24422f(this.f33042T.f32992i, this.f33067i0);
                    return;
                }
                return;
            }
        }
        int i9 = 0;
        while (true) {
            if (i9 >= this.f33192W0) {
                z3 = false;
                break;
            }
            ConstraintWidget constraintWidget = this.f33191V0[i9];
            if ((this.f32959Y0 || constraintWidget.mo25181h()) && ((((i4 = this.f32958X0) == 0 || i4 == 1) && constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f33036Q.f32989f != null && constraintWidget.f33040S.f32989f != null) || (((i5 = this.f32958X0) == 2 || i5 == 3) && constraintWidget.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f33038R.f32989f != null && constraintWidget.f33042T.f32989f != null))) {
                z3 = true;
                break;
            }
            i9++;
        }
        boolean z4 = this.f33036Q.m25201l() || this.f33040S.m25201l();
        boolean z5 = this.f33038R.m25201l() || this.f33042T.m25201l();
        int i10 = !(!z3 && (((i3 = this.f32958X0) == 0 && z4) || ((i3 == 2 && z5) || ((i3 == 1 && z4) || (i3 == 3 && z5))))) ? 4 : 5;
        for (int i11 = 0; i11 < this.f33192W0; i11++) {
            ConstraintWidget constraintWidget2 = this.f33191V0[i11];
            if (this.f32959Y0 || constraintWidget2.mo25181h()) {
                SolverVariable solverVariableM24431q = linearSystem.m24431q(constraintWidget2.f33048Y[this.f32958X0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.f33048Y;
                int i12 = this.f32958X0;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i12];
                constraintAnchor3.f32992i = solverVariableM24431q;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
                int i13 = (constraintAnchor4 == null || constraintAnchor4.f32987d != this) ? 0 : constraintAnchor3.f32990g;
                if (i12 == 0 || i12 == 2) {
                    linearSystem.m24425i(constraintAnchor2.f32992i, solverVariableM24431q, this.f32960Z0 - i13, z3);
                } else {
                    linearSystem.m24423g(constraintAnchor2.f32992i, solverVariableM24431q, this.f32960Z0 + i13, z3);
                }
                linearSystem.m24421e(constraintAnchor2.f32992i, solverVariableM24431q, this.f32960Z0 + i13, i10);
            }
        }
        int i14 = this.f32958X0;
        if (i14 == 0) {
            linearSystem.m24421e(this.f33040S.f32992i, this.f33036Q.f32992i, 0, 8);
            linearSystem.m24421e(this.f33036Q.f32992i, this.f33055c0.f33040S.f32992i, 0, 4);
            linearSystem.m24421e(this.f33036Q.f32992i, this.f33055c0.f33036Q.f32992i, 0, 0);
            return;
        }
        if (i14 == 1) {
            linearSystem.m24421e(this.f33036Q.f32992i, this.f33040S.f32992i, 0, 8);
            linearSystem.m24421e(this.f33036Q.f32992i, this.f33055c0.f33036Q.f32992i, 0, 4);
            linearSystem.m24421e(this.f33036Q.f32992i, this.f33055c0.f33040S.f32992i, 0, 0);
        } else if (i14 == 2) {
            linearSystem.m24421e(this.f33042T.f32992i, this.f33038R.f32992i, 0, 8);
            linearSystem.m24421e(this.f33038R.f32992i, this.f33055c0.f33042T.f32992i, 0, 4);
            linearSystem.m24421e(this.f33038R.f32992i, this.f33055c0.f33038R.f32992i, 0, 0);
        } else if (i14 == 3) {
            linearSystem.m24421e(this.f33038R.f32992i, this.f33042T.f32992i, 0, 8);
            linearSystem.m24421e(this.f33038R.f32992i, this.f33055c0.f33038R.f32992i, 0, 4);
            linearSystem.m24421e(this.f33038R.f32992i, this.f33055c0.f33042T.f32992i, 0, 0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: h */
    public boolean mo25181h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: n */
    public void mo25182n(ConstraintWidget constraintWidget, HashMap map) {
        super.mo25182n(constraintWidget, map);
        Barrier barrier = (Barrier) constraintWidget;
        this.f32958X0 = barrier.f32958X0;
        this.f32959Y0 = barrier.f32959Y0;
        this.f32960Z0 = barrier.f32960Z0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: r0 */
    public boolean mo25183r0() {
        return this.f32961a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: s0 */
    public boolean mo25184s0() {
        return this.f32961a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m25319v() + " {";
        for (int i3 = 0; i3 < this.f33192W0; i3++) {
            ConstraintWidget constraintWidget = this.f33191V0[i3];
            if (i3 > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.m25319v();
        }
        return str + "}";
    }
}
