package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class PriorityGoalRow extends ArrayRow {

    /* JADX INFO: renamed from: g */
    private int f31874g;

    /* JADX INFO: renamed from: h */
    private SolverVariable[] f31875h;

    /* JADX INFO: renamed from: i */
    private SolverVariable[] f31876i;

    /* JADX INFO: renamed from: j */
    private int f31877j;

    /* JADX INFO: renamed from: k */
    GoalVariableAccessor f31878k;

    /* JADX INFO: renamed from: l */
    Cache f31879l;

    /* JADX INFO: loaded from: classes13.dex */
    class GoalVariableAccessor {

        /* JADX INFO: renamed from: a */
        SolverVariable f31881a;

        /* JADX INFO: renamed from: b */
        PriorityGoalRow f31882b;

        GoalVariableAccessor(PriorityGoalRow priorityGoalRow) {
            this.f31882b = priorityGoalRow;
        }

        /* JADX INFO: renamed from: a */
        public boolean m24445a(SolverVariable solverVariable, float f3) {
            boolean z2 = true;
            if (!this.f31881a.f31885b) {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f4 = solverVariable.f31893k[i3];
                    if (f4 != 0.0f) {
                        float f5 = f4 * f3;
                        if (Math.abs(f5) < 1.0E-4f) {
                            f5 = 0.0f;
                        }
                        this.f31881a.f31893k[i3] = f5;
                    } else {
                        this.f31881a.f31893k[i3] = 0.0f;
                    }
                }
                return true;
            }
            for (int i4 = 0; i4 < 9; i4++) {
                float[] fArr = this.f31881a.f31893k;
                float f6 = fArr[i4] + (solverVariable.f31893k[i4] * f3);
                fArr[i4] = f6;
                if (Math.abs(f6) < 1.0E-4f) {
                    this.f31881a.f31893k[i4] = 0.0f;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                PriorityGoalRow.this.m24443G(this.f31881a);
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m24446b(SolverVariable solverVariable) {
            this.f31881a = solverVariable;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m24447c() {
            for (int i3 = 8; i3 >= 0; i3--) {
                float f3 = this.f31881a.f31893k[i3];
                if (f3 > 0.0f) {
                    return false;
                }
                if (f3 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m24448d(SolverVariable solverVariable) {
            for (int i3 = 8; i3 >= 0; i3--) {
                float f3 = solverVariable.f31893k[i3];
                float f4 = this.f31881a.f31893k[i3];
                if (f4 != f3) {
                    return f4 < f3;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m24449e() {
            Arrays.fill(this.f31881a.f31893k, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f31881a != null) {
                for (int i3 = 0; i3 < 9; i3++) {
                    str = str + this.f31881a.f31893k[i3] + " ";
                }
            }
            return str + "] " + this.f31881a;
        }
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        this.f31874g = 128;
        this.f31875h = new SolverVariable[128];
        this.f31876i = new SolverVariable[128];
        this.f31877j = 0;
        this.f31878k = new GoalVariableAccessor(this);
        this.f31879l = cache;
    }

    /* JADX INFO: renamed from: F */
    private void m24442F(SolverVariable solverVariable) {
        int i3;
        int i4 = this.f31877j + 1;
        SolverVariable[] solverVariableArr = this.f31875h;
        if (i4 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f31875h = solverVariableArr2;
            this.f31876i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f31875h;
        int i5 = this.f31877j;
        solverVariableArr3[i5] = solverVariable;
        int i6 = i5 + 1;
        this.f31877j = i6;
        if (i6 > 1 && solverVariableArr3[i5].f31887d > solverVariable.f31887d) {
            int i7 = 0;
            while (true) {
                i3 = this.f31877j;
                if (i7 >= i3) {
                    break;
                }
                this.f31876i[i7] = this.f31875h[i7];
                i7++;
            }
            Arrays.sort(this.f31876i, 0, i3, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.core.PriorityGoalRow.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.f31887d - solverVariable3.f31887d;
                }
            });
            for (int i8 = 0; i8 < this.f31877j; i8++) {
                this.f31875h[i8] = this.f31876i[i8];
            }
        }
        solverVariable.f31885b = true;
        solverVariable.m24451a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m24443G(SolverVariable solverVariable) {
        int i3 = 0;
        while (i3 < this.f31877j) {
            if (this.f31875h[i3] == solverVariable) {
                while (true) {
                    int i4 = this.f31877j;
                    if (i3 >= i4 - 1) {
                        this.f31877j = i4 - 1;
                        solverVariable.f31885b = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f31875h;
                        int i5 = i3 + 1;
                        solverVariableArr[i3] = solverVariableArr[i5];
                        i3 = i5;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    /* JADX INFO: renamed from: B */
    public void mo24378B(LinearSystem linearSystem, ArrayRow arrayRow, boolean z2) {
        SolverVariable solverVariable = arrayRow.f31800a;
        if (solverVariable == null) {
            return;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f31804e;
        int iMo24372i = arrayRowVariables.mo24372i();
        for (int i3 = 0; i3 < iMo24372i; i3++) {
            SolverVariable solverVariableMo24365b = arrayRowVariables.mo24365b(i3);
            float fMo24374k = arrayRowVariables.mo24374k(i3);
            this.f31878k.m24446b(solverVariableMo24365b);
            if (this.f31878k.m24445a(solverVariable, fMo24374k)) {
                m24442F(solverVariableMo24365b);
            }
            this.f31801b += arrayRow.f31801b * fMo24374k;
        }
        m24443G(solverVariable);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: a */
    public SolverVariable mo24381a(LinearSystem linearSystem, boolean[] zArr) {
        int i3 = -1;
        for (int i4 = 0; i4 < this.f31877j; i4++) {
            SolverVariable solverVariable = this.f31875h[i4];
            if (!zArr[solverVariable.f31887d]) {
                this.f31878k.m24446b(solverVariable);
                if (i3 == -1) {
                    if (this.f31878k.m24447c()) {
                        i3 = i4;
                    }
                } else if (this.f31878k.m24448d(this.f31875h[i3])) {
                    i3 = i4;
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        return this.f31875h[i3];
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: c */
    public void mo24383c(SolverVariable solverVariable) {
        this.f31878k.m24446b(solverVariable);
        this.f31878k.m24449e();
        solverVariable.f31893k[solverVariable.f31889g] = 1.0f;
        m24442F(solverVariable);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f31877j = 0;
        this.f31801b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.f31877j == 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.f31801b + ") : ";
        for (int i3 = 0; i3 < this.f31877j; i3++) {
            this.f31878k.m24446b(this.f31875h[i3]);
            str = str + this.f31878k + " ";
        }
        return str;
    }
}
