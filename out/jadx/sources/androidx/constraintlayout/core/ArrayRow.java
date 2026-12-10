package androidx.constraintlayout.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class ArrayRow implements LinearSystem.Row {

    /* JADX INFO: renamed from: e */
    public ArrayRowVariables f31804e;

    /* JADX INFO: renamed from: a */
    SolverVariable f31800a = null;

    /* JADX INFO: renamed from: b */
    float f31801b = 0.0f;

    /* JADX INFO: renamed from: c */
    boolean f31802c = false;

    /* JADX INFO: renamed from: d */
    ArrayList f31803d = new ArrayList();

    /* JADX INFO: renamed from: f */
    boolean f31805f = false;

    /* JADX INFO: loaded from: classes6.dex */
    public interface ArrayRowVariables {
        /* JADX INFO: renamed from: a */
        boolean mo24364a(SolverVariable solverVariable);

        /* JADX INFO: renamed from: b */
        SolverVariable mo24365b(int i3);

        /* JADX INFO: renamed from: c */
        void mo24366c(SolverVariable solverVariable, float f3);

        void clear();

        /* JADX INFO: renamed from: d */
        float mo24367d(SolverVariable solverVariable);

        /* JADX INFO: renamed from: e */
        void mo24368e(float f3);

        /* JADX INFO: renamed from: f */
        void mo24369f(SolverVariable solverVariable, float f3, boolean z2);

        /* JADX INFO: renamed from: g */
        void mo24370g();

        /* JADX INFO: renamed from: h */
        float mo24371h(SolverVariable solverVariable, boolean z2);

        /* JADX INFO: renamed from: i */
        int mo24372i();

        /* JADX INFO: renamed from: j */
        float mo24373j(ArrayRow arrayRow, boolean z2);

        /* JADX INFO: renamed from: k */
        float mo24374k(int i3);
    }

    public ArrayRow() {
    }

    public ArrayRow(Cache cache) {
        this.f31804e = new ArrayLinkedVariables(this, cache);
    }

    /* JADX INFO: renamed from: u */
    private boolean m24375u(SolverVariable solverVariable, LinearSystem linearSystem) {
        return solverVariable.f31897o <= 1;
    }

    /* JADX INFO: renamed from: w */
    private SolverVariable m24376w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iMo24372i = this.f31804e.mo24372i();
        SolverVariable solverVariable2 = null;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < iMo24372i; i3++) {
            float fMo24374k = this.f31804e.mo24374k(i3);
            if (fMo24374k < 0.0f) {
                SolverVariable solverVariableMo24365b = this.f31804e.mo24365b(i3);
                if ((zArr == null || !zArr[solverVariableMo24365b.f31887d]) && solverVariableMo24365b != solverVariable && (((type = solverVariableMo24365b.f31894l) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fMo24374k < f3)) {
                    f3 = fMo24374k;
                    solverVariable2 = solverVariableMo24365b;
                }
            }
        }
        return solverVariable2;
    }

    /* JADX INFO: renamed from: A */
    public void m24377A(LinearSystem linearSystem, SolverVariable solverVariable, boolean z2) {
        if (solverVariable == null || !solverVariable.f31891i) {
            return;
        }
        this.f31801b += solverVariable.f31890h * this.f31804e.mo24367d(solverVariable);
        this.f31804e.mo24371h(solverVariable, z2);
        if (z2) {
            solverVariable.m24453d(this);
        }
        if (LinearSystem.f31812u && this.f31804e.mo24372i() == 0) {
            this.f31805f = true;
            linearSystem.f31819b = true;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo24378B(LinearSystem linearSystem, ArrayRow arrayRow, boolean z2) {
        this.f31801b += arrayRow.f31801b * this.f31804e.mo24373j(arrayRow, z2);
        if (z2) {
            arrayRow.f31800a.m24453d(this);
        }
        if (LinearSystem.f31812u && this.f31800a != null && this.f31804e.mo24372i() == 0) {
            this.f31805f = true;
            linearSystem.f31819b = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m24379C(LinearSystem linearSystem, SolverVariable solverVariable, boolean z2) {
        if (solverVariable == null || !solverVariable.f31898p) {
            return;
        }
        float fMo24367d = this.f31804e.mo24367d(solverVariable);
        this.f31801b += solverVariable.f31900r * fMo24367d;
        this.f31804e.mo24371h(solverVariable, z2);
        if (z2) {
            solverVariable.m24453d(this);
        }
        this.f31804e.mo24369f(linearSystem.f31832o.f31809d[solverVariable.f31899q], fMo24367d, z2);
        if (LinearSystem.f31812u && this.f31804e.mo24372i() == 0) {
            this.f31805f = true;
            linearSystem.f31819b = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m24380D(LinearSystem linearSystem) {
        if (linearSystem.f31825h.length == 0) {
            return;
        }
        boolean z2 = false;
        while (!z2) {
            int iMo24372i = this.f31804e.mo24372i();
            for (int i3 = 0; i3 < iMo24372i; i3++) {
                SolverVariable solverVariableMo24365b = this.f31804e.mo24365b(i3);
                if (solverVariableMo24365b.f31888f != -1 || solverVariableMo24365b.f31891i || solverVariableMo24365b.f31898p) {
                    this.f31803d.add(solverVariableMo24365b);
                }
            }
            int size = this.f31803d.size();
            if (size > 0) {
                for (int i4 = 0; i4 < size; i4++) {
                    SolverVariable solverVariable = (SolverVariable) this.f31803d.get(i4);
                    if (solverVariable.f31891i) {
                        m24377A(linearSystem, solverVariable, true);
                    } else if (solverVariable.f31898p) {
                        m24379C(linearSystem, solverVariable, true);
                    } else {
                        mo24378B(linearSystem, linearSystem.f31825h[solverVariable.f31888f], true);
                    }
                }
                this.f31803d.clear();
            } else {
                z2 = true;
            }
        }
        if (LinearSystem.f31812u && this.f31800a != null && this.f31804e.mo24372i() == 0) {
            this.f31805f = true;
            linearSystem.f31819b = true;
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: a */
    public SolverVariable mo24381a(LinearSystem linearSystem, boolean[] zArr) {
        return m24376w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: b */
    public void mo24382b(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.f31800a = null;
            this.f31804e.clear();
            for (int i3 = 0; i3 < arrayRow.f31804e.mo24372i(); i3++) {
                this.f31804e.mo24369f(arrayRow.f31804e.mo24365b(i3), arrayRow.f31804e.mo24374k(i3), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: c */
    public void mo24383c(SolverVariable solverVariable) {
        int i3 = solverVariable.f31889g;
        float f3 = 1.0f;
        if (i3 != 1) {
            if (i3 == 2) {
                f3 = 1000.0f;
            } else if (i3 == 3) {
                f3 = 1000000.0f;
            } else if (i3 == 4) {
                f3 = 1.0E9f;
            } else if (i3 == 5) {
                f3 = 1.0E12f;
            }
        }
        this.f31804e.mo24366c(solverVariable, f3);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f31804e.clear();
        this.f31800a = null;
        this.f31801b = 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public ArrayRow m24384d(LinearSystem linearSystem, int i3) {
        this.f31804e.mo24366c(linearSystem.m24429o(i3, "ep"), 1.0f);
        this.f31804e.mo24366c(linearSystem.m24429o(i3, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: e */
    ArrayRow m24385e(SolverVariable solverVariable, int i3) {
        this.f31804e.mo24366c(solverVariable, i3);
        return this;
    }

    /* JADX INFO: renamed from: f */
    boolean m24386f(LinearSystem linearSystem) {
        boolean z2;
        SolverVariable solverVariableM24387g = m24387g(linearSystem);
        if (solverVariableM24387g == null) {
            z2 = true;
        } else {
            m24402x(solverVariableM24387g);
            z2 = false;
        }
        if (this.f31804e.mo24372i() == 0) {
            this.f31805f = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: g */
    SolverVariable m24387g(LinearSystem linearSystem) {
        int iMo24372i = this.f31804e.mo24372i();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        boolean z2 = false;
        boolean z3 = false;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i3 = 0; i3 < iMo24372i; i3++) {
            float fMo24374k = this.f31804e.mo24374k(i3);
            SolverVariable solverVariableMo24365b = this.f31804e.mo24365b(i3);
            if (solverVariableMo24365b.f31894l == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f3 > fMo24374k) {
                    boolean zM24375u = m24375u(solverVariableMo24365b, linearSystem);
                    z2 = zM24375u;
                    f3 = fMo24374k;
                    solverVariable = solverVariableMo24365b;
                } else if (!z2 && m24375u(solverVariableMo24365b, linearSystem)) {
                    f3 = fMo24374k;
                    solverVariable = solverVariableMo24365b;
                    z2 = true;
                }
            } else if (solverVariable == null && fMo24374k < 0.0f) {
                if (solverVariable2 == null || f4 > fMo24374k) {
                    boolean zM24375u2 = m24375u(solverVariableMo24365b, linearSystem);
                    z3 = zM24375u2;
                    f4 = fMo24374k;
                    solverVariable2 = solverVariableMo24365b;
                } else if (!z3 && m24375u(solverVariableMo24365b, linearSystem)) {
                    f4 = fMo24374k;
                    solverVariable2 = solverVariableMo24365b;
                    z3 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getKey() {
        return this.f31800a;
    }

    /* JADX INFO: renamed from: h */
    ArrayRow m24388h(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, float f3, SolverVariable solverVariable3, SolverVariable solverVariable4, int i4) {
        if (solverVariable2 == solverVariable3) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable4, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -2.0f);
            return this;
        }
        if (f3 == 0.5f) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31804e.mo24366c(solverVariable3, -1.0f);
            this.f31804e.mo24366c(solverVariable4, 1.0f);
            if (i3 > 0 || i4 > 0) {
                this.f31801b = (-i3) + i4;
            }
        } else if (f3 <= 0.0f) {
            this.f31804e.mo24366c(solverVariable, -1.0f);
            this.f31804e.mo24366c(solverVariable2, 1.0f);
            this.f31801b = i3;
        } else if (f3 >= 1.0f) {
            this.f31804e.mo24366c(solverVariable4, -1.0f);
            this.f31804e.mo24366c(solverVariable3, 1.0f);
            this.f31801b = -i4;
        } else {
            float f4 = 1.0f - f3;
            this.f31804e.mo24366c(solverVariable, f4 * 1.0f);
            this.f31804e.mo24366c(solverVariable2, f4 * (-1.0f));
            this.f31804e.mo24366c(solverVariable3, (-1.0f) * f3);
            this.f31804e.mo24366c(solverVariable4, 1.0f * f3);
            if (i3 > 0 || i4 > 0) {
                this.f31801b = ((-i3) * f4) + (i4 * f3);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    ArrayRow m24389i(SolverVariable solverVariable, int i3) {
        this.f31800a = solverVariable;
        float f3 = i3;
        solverVariable.f31890h = f3;
        this.f31801b = f3;
        this.f31805f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.f31800a == null && this.f31801b == 0.0f && this.f31804e.mo24372i() == 0;
    }

    /* JADX INFO: renamed from: j */
    ArrayRow m24390j(SolverVariable solverVariable, SolverVariable solverVariable2, float f3) {
        this.f31804e.mo24366c(solverVariable, -1.0f);
        this.f31804e.mo24366c(solverVariable2, f3);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public ArrayRow m24391k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f3) {
        this.f31804e.mo24366c(solverVariable, -1.0f);
        this.f31804e.mo24366c(solverVariable2, 1.0f);
        this.f31804e.mo24366c(solverVariable3, f3);
        this.f31804e.mo24366c(solverVariable4, -f3);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public ArrayRow m24392l(float f3, float f4, float f5, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f31801b = 0.0f;
        if (f4 == 0.0f || f3 == f5) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31804e.mo24366c(solverVariable4, 1.0f);
            this.f31804e.mo24366c(solverVariable3, -1.0f);
        } else if (f3 == 0.0f) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
        } else if (f5 == 0.0f) {
            this.f31804e.mo24366c(solverVariable3, 1.0f);
            this.f31804e.mo24366c(solverVariable4, -1.0f);
        } else {
            float f6 = (f3 / f4) / (f5 / f4);
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31804e.mo24366c(solverVariable4, f6);
            this.f31804e.mo24366c(solverVariable3, -f6);
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public ArrayRow m24393m(SolverVariable solverVariable, int i3) {
        if (i3 < 0) {
            this.f31801b = i3 * (-1);
            this.f31804e.mo24366c(solverVariable, 1.0f);
        } else {
            this.f31801b = i3;
            this.f31804e.mo24366c(solverVariable, -1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public ArrayRow m24394n(SolverVariable solverVariable, SolverVariable solverVariable2, int i3) {
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z2 = true;
            }
            this.f31801b = i3;
        }
        if (z2) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
        } else {
            this.f31804e.mo24366c(solverVariable, -1.0f);
            this.f31804e.mo24366c(solverVariable2, 1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public ArrayRow m24395o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i3) {
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z2 = true;
            }
            this.f31801b = i3;
        }
        if (z2) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31804e.mo24366c(solverVariable3, -1.0f);
        } else {
            this.f31804e.mo24366c(solverVariable, -1.0f);
            this.f31804e.mo24366c(solverVariable2, 1.0f);
            this.f31804e.mo24366c(solverVariable3, 1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public ArrayRow m24396p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i3) {
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z2 = true;
            }
            this.f31801b = i3;
        }
        if (z2) {
            this.f31804e.mo24366c(solverVariable, 1.0f);
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31804e.mo24366c(solverVariable3, 1.0f);
        } else {
            this.f31804e.mo24366c(solverVariable, -1.0f);
            this.f31804e.mo24366c(solverVariable2, 1.0f);
            this.f31804e.mo24366c(solverVariable3, -1.0f);
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public ArrayRow m24397q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f3) {
        this.f31804e.mo24366c(solverVariable3, 0.5f);
        this.f31804e.mo24366c(solverVariable4, 0.5f);
        this.f31804e.mo24366c(solverVariable, -0.5f);
        this.f31804e.mo24366c(solverVariable2, -0.5f);
        this.f31801b = -f3;
        return this;
    }

    /* JADX INFO: renamed from: r */
    void m24398r() {
        float f3 = this.f31801b;
        if (f3 < 0.0f) {
            this.f31801b = f3 * (-1.0f);
            this.f31804e.mo24370g();
        }
    }

    /* JADX INFO: renamed from: s */
    boolean m24399s() {
        SolverVariable solverVariable = this.f31800a;
        return solverVariable != null && (solverVariable.f31894l == SolverVariable.Type.UNRESTRICTED || this.f31801b >= 0.0f);
    }

    /* JADX INFO: renamed from: t */
    boolean m24400t(SolverVariable solverVariable) {
        return this.f31804e.mo24364a(solverVariable);
    }

    public String toString() {
        return m24404z();
    }

    /* JADX INFO: renamed from: v */
    public SolverVariable m24401v(SolverVariable solverVariable) {
        return m24376w(null, solverVariable);
    }

    /* JADX INFO: renamed from: x */
    void m24402x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f31800a;
        if (solverVariable2 != null) {
            this.f31804e.mo24366c(solverVariable2, -1.0f);
            this.f31800a.f31888f = -1;
            this.f31800a = null;
        }
        float fMo24371h = this.f31804e.mo24371h(solverVariable, true) * (-1.0f);
        this.f31800a = solverVariable;
        if (fMo24371h == 1.0f) {
            return;
        }
        this.f31801b /= fMo24371h;
        this.f31804e.mo24368e(fMo24371h);
    }

    /* JADX INFO: renamed from: y */
    public void m24403y() {
        this.f31800a = null;
        this.f31804e.clear();
        this.f31801b = 0.0f;
        this.f31805f = false;
    }

    /* JADX INFO: renamed from: z */
    String m24404z() {
        boolean z2;
        String str = (this.f31800a == null ? "0" : "" + this.f31800a) + " = ";
        if (this.f31801b != 0.0f) {
            str = str + this.f31801b;
            z2 = true;
        } else {
            z2 = false;
        }
        int iMo24372i = this.f31804e.mo24372i();
        for (int i3 = 0; i3 < iMo24372i; i3++) {
            SolverVariable solverVariableMo24365b = this.f31804e.mo24365b(i3);
            if (solverVariableMo24365b != null) {
                float fMo24374k = this.f31804e.mo24374k(i3);
                if (fMo24374k != 0.0f) {
                    String string = solverVariableMo24365b.toString();
                    if (z2) {
                        if (fMo24374k > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fMo24374k *= -1.0f;
                        }
                    } else if (fMo24374k < 0.0f) {
                        str = str + "- ";
                        fMo24374k *= -1.0f;
                    }
                    str = fMo24374k == 1.0f ? str + string : str + fMo24374k + " " + string;
                    z2 = true;
                }
            }
        }
        if (z2) {
            return str;
        }
        return str + "0.0";
    }
}
