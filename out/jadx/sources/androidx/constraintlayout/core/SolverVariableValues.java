package androidx.constraintlayout.core;

import com.json.C14170v8;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {

    /* JADX INFO: renamed from: n */
    private static float f31908n = 0.001f;

    /* JADX INFO: renamed from: a */
    private final int f31909a = -1;

    /* JADX INFO: renamed from: b */
    private int f31910b = 16;

    /* JADX INFO: renamed from: c */
    private int f31911c = 16;

    /* JADX INFO: renamed from: d */
    int[] f31912d = new int[16];

    /* JADX INFO: renamed from: e */
    int[] f31913e = new int[16];

    /* JADX INFO: renamed from: f */
    int[] f31914f = new int[16];

    /* JADX INFO: renamed from: g */
    float[] f31915g = new float[16];

    /* JADX INFO: renamed from: h */
    int[] f31916h = new int[16];

    /* JADX INFO: renamed from: i */
    int[] f31917i = new int[16];

    /* JADX INFO: renamed from: j */
    int f31918j = 0;

    /* JADX INFO: renamed from: k */
    int f31919k = -1;

    /* JADX INFO: renamed from: l */
    private final ArrayRow f31920l;

    /* JADX INFO: renamed from: m */
    protected final Cache f31921m;

    SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        this.f31920l = arrayRow;
        this.f31921m = cache;
        clear();
    }

    /* JADX INFO: renamed from: l */
    private void m24459l(SolverVariable solverVariable, int i3) {
        int[] iArr;
        int i4 = solverVariable.f31887d % this.f31911c;
        int[] iArr2 = this.f31912d;
        int i5 = iArr2[i4];
        if (i5 == -1) {
            iArr2[i4] = i3;
        } else {
            while (true) {
                iArr = this.f31913e;
                int i6 = iArr[i5];
                if (i6 == -1) {
                    break;
                } else {
                    i5 = i6;
                }
            }
            iArr[i5] = i3;
        }
        this.f31913e[i3] = -1;
    }

    /* JADX INFO: renamed from: m */
    private void m24460m(int i3, SolverVariable solverVariable, float f3) {
        this.f31914f[i3] = solverVariable.f31887d;
        this.f31915g[i3] = f3;
        this.f31916h[i3] = -1;
        this.f31917i[i3] = -1;
        solverVariable.m24451a(this.f31920l);
        solverVariable.f31897o++;
        this.f31918j++;
    }

    /* JADX INFO: renamed from: n */
    private int m24461n() {
        for (int i3 = 0; i3 < this.f31910b; i3++) {
            if (this.f31914f[i3] == -1) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    private void m24462o() {
        int i3 = this.f31910b * 2;
        this.f31914f = Arrays.copyOf(this.f31914f, i3);
        this.f31915g = Arrays.copyOf(this.f31915g, i3);
        this.f31916h = Arrays.copyOf(this.f31916h, i3);
        this.f31917i = Arrays.copyOf(this.f31917i, i3);
        this.f31913e = Arrays.copyOf(this.f31913e, i3);
        for (int i4 = this.f31910b; i4 < i3; i4++) {
            this.f31914f[i4] = -1;
            this.f31913e[i4] = -1;
        }
        this.f31910b = i3;
    }

    /* JADX INFO: renamed from: q */
    private void m24463q(int i3, SolverVariable solverVariable, float f3) {
        int iM24461n = m24461n();
        m24460m(iM24461n, solverVariable, f3);
        if (i3 != -1) {
            this.f31916h[iM24461n] = i3;
            int[] iArr = this.f31917i;
            iArr[iM24461n] = iArr[i3];
            iArr[i3] = iM24461n;
        } else {
            this.f31916h[iM24461n] = -1;
            if (this.f31918j > 0) {
                this.f31917i[iM24461n] = this.f31919k;
                this.f31919k = iM24461n;
            } else {
                this.f31917i[iM24461n] = -1;
            }
        }
        int i4 = this.f31917i[iM24461n];
        if (i4 != -1) {
            this.f31916h[i4] = iM24461n;
        }
        m24459l(solverVariable, iM24461n);
    }

    /* JADX INFO: renamed from: r */
    private void m24464r(SolverVariable solverVariable) {
        int[] iArr;
        int i3;
        int i4 = solverVariable.f31887d;
        int i5 = i4 % this.f31911c;
        int[] iArr2 = this.f31912d;
        int i6 = iArr2[i5];
        if (i6 == -1) {
            return;
        }
        if (this.f31914f[i6] == i4) {
            int[] iArr3 = this.f31913e;
            iArr2[i5] = iArr3[i6];
            iArr3[i6] = -1;
            return;
        }
        while (true) {
            iArr = this.f31913e;
            i3 = iArr[i6];
            if (i3 == -1 || this.f31914f[i3] == i4) {
                break;
            } else {
                i6 = i3;
            }
        }
        if (i3 == -1 || this.f31914f[i3] != i4) {
            return;
        }
        iArr[i6] = iArr[i3];
        iArr[i3] = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: a */
    public boolean mo24364a(SolverVariable solverVariable) {
        return m24465p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: b */
    public SolverVariable mo24365b(int i3) {
        int i4 = this.f31918j;
        if (i4 == 0) {
            return null;
        }
        int i5 = this.f31919k;
        for (int i6 = 0; i6 < i4; i6++) {
            if (i6 == i3 && i5 != -1) {
                return this.f31921m.f31809d[this.f31914f[i5]];
            }
            i5 = this.f31917i[i5];
            if (i5 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: c */
    public void mo24366c(SolverVariable solverVariable, float f3) {
        float f4 = f31908n;
        if (f3 > (-f4) && f3 < f4) {
            mo24371h(solverVariable, true);
            return;
        }
        if (this.f31918j == 0) {
            m24460m(0, solverVariable, f3);
            m24459l(solverVariable, 0);
            this.f31919k = 0;
            return;
        }
        int iM24465p = m24465p(solverVariable);
        if (iM24465p != -1) {
            this.f31915g[iM24465p] = f3;
            return;
        }
        if (this.f31918j + 1 >= this.f31910b) {
            m24462o();
        }
        int i3 = this.f31918j;
        int i4 = this.f31919k;
        int i5 = -1;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = this.f31914f[i4];
            int i8 = solverVariable.f31887d;
            if (i7 == i8) {
                this.f31915g[i4] = f3;
                return;
            }
            if (i7 < i8) {
                i5 = i4;
            }
            i4 = this.f31917i[i4];
            if (i4 == -1) {
                break;
            }
        }
        m24463q(i5, solverVariable, f3);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int i3 = this.f31918j;
        for (int i4 = 0; i4 < i3; i4++) {
            SolverVariable solverVariableMo24365b = mo24365b(i4);
            if (solverVariableMo24365b != null) {
                solverVariableMo24365b.m24453d(this.f31920l);
            }
        }
        for (int i5 = 0; i5 < this.f31910b; i5++) {
            this.f31914f[i5] = -1;
            this.f31913e[i5] = -1;
        }
        for (int i6 = 0; i6 < this.f31911c; i6++) {
            this.f31912d[i6] = -1;
        }
        this.f31918j = 0;
        this.f31919k = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: d */
    public float mo24367d(SolverVariable solverVariable) {
        int iM24465p = m24465p(solverVariable);
        if (iM24465p != -1) {
            return this.f31915g[iM24465p];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: e */
    public void mo24368e(float f3) {
        int i3 = this.f31918j;
        int i4 = this.f31919k;
        for (int i5 = 0; i5 < i3; i5++) {
            float[] fArr = this.f31915g;
            fArr[i4] = fArr[i4] / f3;
            i4 = this.f31917i[i4];
            if (i4 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: f */
    public void mo24369f(SolverVariable solverVariable, float f3, boolean z2) {
        float f4 = f31908n;
        if (f3 <= (-f4) || f3 >= f4) {
            int iM24465p = m24465p(solverVariable);
            if (iM24465p == -1) {
                mo24366c(solverVariable, f3);
                return;
            }
            float[] fArr = this.f31915g;
            float f5 = fArr[iM24465p] + f3;
            fArr[iM24465p] = f5;
            float f6 = f31908n;
            if (f5 <= (-f6) || f5 >= f6) {
                return;
            }
            fArr[iM24465p] = 0.0f;
            mo24371h(solverVariable, z2);
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: g */
    public void mo24370g() {
        int i3 = this.f31918j;
        int i4 = this.f31919k;
        for (int i5 = 0; i5 < i3; i5++) {
            float[] fArr = this.f31915g;
            fArr[i4] = fArr[i4] * (-1.0f);
            i4 = this.f31917i[i4];
            if (i4 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: h */
    public float mo24371h(SolverVariable solverVariable, boolean z2) {
        int iM24465p = m24465p(solverVariable);
        if (iM24465p == -1) {
            return 0.0f;
        }
        m24464r(solverVariable);
        float f3 = this.f31915g[iM24465p];
        if (this.f31919k == iM24465p) {
            this.f31919k = this.f31917i[iM24465p];
        }
        this.f31914f[iM24465p] = -1;
        int[] iArr = this.f31916h;
        int i3 = iArr[iM24465p];
        if (i3 != -1) {
            int[] iArr2 = this.f31917i;
            iArr2[i3] = iArr2[iM24465p];
        }
        int i4 = this.f31917i[iM24465p];
        if (i4 != -1) {
            iArr[i4] = iArr[iM24465p];
        }
        this.f31918j--;
        solverVariable.f31897o--;
        if (z2) {
            solverVariable.m24453d(this.f31920l);
        }
        return f3;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: i */
    public int mo24372i() {
        return this.f31918j;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: j */
    public float mo24373j(ArrayRow arrayRow, boolean z2) {
        float fMo24367d = mo24367d(arrayRow.f31800a);
        mo24371h(arrayRow.f31800a, z2);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.f31804e;
        int iMo24372i = solverVariableValues.mo24372i();
        int i3 = 0;
        int i4 = 0;
        while (i3 < iMo24372i) {
            int i5 = solverVariableValues.f31914f[i4];
            if (i5 != -1) {
                mo24369f(this.f31921m.f31809d[i5], solverVariableValues.f31915g[i4] * fMo24367d, z2);
                i3++;
            }
            i4++;
        }
        return fMo24367d;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: k */
    public float mo24374k(int i3) {
        int i4 = this.f31918j;
        int i5 = this.f31919k;
        for (int i6 = 0; i6 < i4; i6++) {
            if (i6 == i3) {
                return this.f31915g[i5];
            }
            i5 = this.f31917i[i5];
            if (i5 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: p */
    public int m24465p(SolverVariable solverVariable) {
        if (this.f31918j != 0 && solverVariable != null) {
            int i3 = solverVariable.f31887d;
            int i4 = this.f31912d[i3 % this.f31911c];
            if (i4 == -1) {
                return -1;
            }
            if (this.f31914f[i4] == i3) {
                return i4;
            }
            do {
                i4 = this.f31913e[i4];
                if (i4 == -1) {
                    break;
                }
            } while (this.f31914f[i4] != i3);
            if (i4 != -1 && this.f31914f[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i3 = this.f31918j;
        for (int i4 = 0; i4 < i3; i4++) {
            SolverVariable solverVariableMo24365b = mo24365b(i4);
            if (solverVariableMo24365b != null) {
                String str2 = str + solverVariableMo24365b + " = " + mo24374k(i4) + " ";
                int iM24465p = m24465p(solverVariableMo24365b);
                String str3 = str2 + "[p: ";
                String str4 = (this.f31916h[iM24465p] != -1 ? str3 + this.f31921m.f31809d[this.f31914f[this.f31916h[iM24465p]]] : str3 + "none") + ", n: ";
                str = (this.f31917i[iM24465p] != -1 ? str4 + this.f31921m.f31809d[this.f31914f[this.f31917i[iM24465p]]] : str4 + "none") + C14170v8.i.f104248e;
            }
        }
        return str + " }";
    }
}
