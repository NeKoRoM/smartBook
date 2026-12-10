package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {

    /* JADX INFO: renamed from: l */
    private static float f31788l = 0.001f;

    /* JADX INFO: renamed from: b */
    private final ArrayRow f31790b;

    /* JADX INFO: renamed from: c */
    protected final Cache f31791c;

    /* JADX INFO: renamed from: a */
    int f31789a = 0;

    /* JADX INFO: renamed from: d */
    private int f31792d = 8;

    /* JADX INFO: renamed from: e */
    private SolverVariable f31793e = null;

    /* JADX INFO: renamed from: f */
    private int[] f31794f = new int[8];

    /* JADX INFO: renamed from: g */
    private int[] f31795g = new int[8];

    /* JADX INFO: renamed from: h */
    private float[] f31796h = new float[8];

    /* JADX INFO: renamed from: i */
    private int f31797i = -1;

    /* JADX INFO: renamed from: j */
    private int f31798j = -1;

    /* JADX INFO: renamed from: k */
    private boolean f31799k = false;

    ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        this.f31790b = arrayRow;
        this.f31791c = cache;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: a */
    public boolean mo24364a(SolverVariable solverVariable) {
        int i3 = this.f31797i;
        if (i3 == -1) {
            return false;
        }
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            if (this.f31794f[i3] == solverVariable.f31887d) {
                return true;
            }
            i3 = this.f31795g[i3];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: b */
    public SolverVariable mo24365b(int i3) {
        int i4 = this.f31797i;
        for (int i5 = 0; i4 != -1 && i5 < this.f31789a; i5++) {
            if (i5 == i3) {
                return this.f31791c.f31809d[this.f31794f[i4]];
            }
            i4 = this.f31795g[i4];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: c */
    public final void mo24366c(SolverVariable solverVariable, float f3) {
        if (f3 == 0.0f) {
            mo24371h(solverVariable, true);
            return;
        }
        int i3 = this.f31797i;
        if (i3 == -1) {
            this.f31797i = 0;
            this.f31796h[0] = f3;
            this.f31794f[0] = solverVariable.f31887d;
            this.f31795g[0] = -1;
            solverVariable.f31897o++;
            solverVariable.m24451a(this.f31790b);
            this.f31789a++;
            if (this.f31799k) {
                return;
            }
            int i4 = this.f31798j + 1;
            this.f31798j = i4;
            int[] iArr = this.f31794f;
            if (i4 >= iArr.length) {
                this.f31799k = true;
                this.f31798j = iArr.length - 1;
                return;
            }
            return;
        }
        int i5 = -1;
        for (int i6 = 0; i3 != -1 && i6 < this.f31789a; i6++) {
            int i7 = this.f31794f[i3];
            int i8 = solverVariable.f31887d;
            if (i7 == i8) {
                this.f31796h[i3] = f3;
                return;
            }
            if (i7 < i8) {
                i5 = i3;
            }
            i3 = this.f31795g[i3];
        }
        int length = this.f31798j;
        int i9 = length + 1;
        if (this.f31799k) {
            int[] iArr2 = this.f31794f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i9;
        }
        int[] iArr3 = this.f31794f;
        if (length >= iArr3.length && this.f31789a < iArr3.length) {
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.f31794f;
                if (i10 >= iArr4.length) {
                    break;
                }
                if (iArr4[i10] == -1) {
                    length = i10;
                    break;
                }
                i10++;
            }
        }
        int[] iArr5 = this.f31794f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i11 = this.f31792d * 2;
            this.f31792d = i11;
            this.f31799k = false;
            this.f31798j = length - 1;
            this.f31796h = Arrays.copyOf(this.f31796h, i11);
            this.f31794f = Arrays.copyOf(this.f31794f, this.f31792d);
            this.f31795g = Arrays.copyOf(this.f31795g, this.f31792d);
        }
        this.f31794f[length] = solverVariable.f31887d;
        this.f31796h[length] = f3;
        if (i5 != -1) {
            int[] iArr6 = this.f31795g;
            iArr6[length] = iArr6[i5];
            iArr6[i5] = length;
        } else {
            this.f31795g[length] = this.f31797i;
            this.f31797i = length;
        }
        solverVariable.f31897o++;
        solverVariable.m24451a(this.f31790b);
        int i12 = this.f31789a + 1;
        this.f31789a = i12;
        if (!this.f31799k) {
            this.f31798j++;
        }
        int[] iArr7 = this.f31794f;
        if (i12 >= iArr7.length) {
            this.f31799k = true;
        }
        if (this.f31798j >= iArr7.length) {
            this.f31799k = true;
            this.f31798j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void clear() {
        int i3 = this.f31797i;
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            SolverVariable solverVariable = this.f31791c.f31809d[this.f31794f[i3]];
            if (solverVariable != null) {
                solverVariable.m24453d(this.f31790b);
            }
            i3 = this.f31795g[i3];
        }
        this.f31797i = -1;
        this.f31798j = -1;
        this.f31799k = false;
        this.f31789a = 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: d */
    public final float mo24367d(SolverVariable solverVariable) {
        int i3 = this.f31797i;
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            if (this.f31794f[i3] == solverVariable.f31887d) {
                return this.f31796h[i3];
            }
            i3 = this.f31795g[i3];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: e */
    public void mo24368e(float f3) {
        int i3 = this.f31797i;
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            float[] fArr = this.f31796h;
            fArr[i3] = fArr[i3] / f3;
            i3 = this.f31795g[i3];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: f */
    public void mo24369f(SolverVariable solverVariable, float f3, boolean z2) {
        float f4 = f31788l;
        if (f3 <= (-f4) || f3 >= f4) {
            int i3 = this.f31797i;
            if (i3 == -1) {
                this.f31797i = 0;
                this.f31796h[0] = f3;
                this.f31794f[0] = solverVariable.f31887d;
                this.f31795g[0] = -1;
                solverVariable.f31897o++;
                solverVariable.m24451a(this.f31790b);
                this.f31789a++;
                if (this.f31799k) {
                    return;
                }
                int i4 = this.f31798j + 1;
                this.f31798j = i4;
                int[] iArr = this.f31794f;
                if (i4 >= iArr.length) {
                    this.f31799k = true;
                    this.f31798j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i5 = -1;
            for (int i6 = 0; i3 != -1 && i6 < this.f31789a; i6++) {
                int i7 = this.f31794f[i3];
                int i8 = solverVariable.f31887d;
                if (i7 == i8) {
                    float[] fArr = this.f31796h;
                    float f5 = fArr[i3] + f3;
                    float f6 = f31788l;
                    if (f5 > (-f6) && f5 < f6) {
                        f5 = 0.0f;
                    }
                    fArr[i3] = f5;
                    if (f5 == 0.0f) {
                        if (i3 == this.f31797i) {
                            this.f31797i = this.f31795g[i3];
                        } else {
                            int[] iArr2 = this.f31795g;
                            iArr2[i5] = iArr2[i3];
                        }
                        if (z2) {
                            solverVariable.m24453d(this.f31790b);
                        }
                        if (this.f31799k) {
                            this.f31798j = i3;
                        }
                        solverVariable.f31897o--;
                        this.f31789a--;
                        return;
                    }
                    return;
                }
                if (i7 < i8) {
                    i5 = i3;
                }
                i3 = this.f31795g[i3];
            }
            int length = this.f31798j;
            int i9 = length + 1;
            if (this.f31799k) {
                int[] iArr3 = this.f31794f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i9;
            }
            int[] iArr4 = this.f31794f;
            if (length >= iArr4.length && this.f31789a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.f31794f;
                    if (i10 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i10] == -1) {
                        length = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr6 = this.f31794f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i11 = this.f31792d * 2;
                this.f31792d = i11;
                this.f31799k = false;
                this.f31798j = length - 1;
                this.f31796h = Arrays.copyOf(this.f31796h, i11);
                this.f31794f = Arrays.copyOf(this.f31794f, this.f31792d);
                this.f31795g = Arrays.copyOf(this.f31795g, this.f31792d);
            }
            this.f31794f[length] = solverVariable.f31887d;
            this.f31796h[length] = f3;
            if (i5 != -1) {
                int[] iArr7 = this.f31795g;
                iArr7[length] = iArr7[i5];
                iArr7[i5] = length;
            } else {
                this.f31795g[length] = this.f31797i;
                this.f31797i = length;
            }
            solverVariable.f31897o++;
            solverVariable.m24451a(this.f31790b);
            this.f31789a++;
            if (!this.f31799k) {
                this.f31798j++;
            }
            int i12 = this.f31798j;
            int[] iArr8 = this.f31794f;
            if (i12 >= iArr8.length) {
                this.f31799k = true;
                this.f31798j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: g */
    public void mo24370g() {
        int i3 = this.f31797i;
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            float[] fArr = this.f31796h;
            fArr[i3] = fArr[i3] * (-1.0f);
            i3 = this.f31795g[i3];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: h */
    public final float mo24371h(SolverVariable solverVariable, boolean z2) {
        if (this.f31793e == solverVariable) {
            this.f31793e = null;
        }
        int i3 = this.f31797i;
        if (i3 == -1) {
            return 0.0f;
        }
        int i4 = 0;
        int i5 = -1;
        while (i3 != -1 && i4 < this.f31789a) {
            if (this.f31794f[i3] == solverVariable.f31887d) {
                if (i3 == this.f31797i) {
                    this.f31797i = this.f31795g[i3];
                } else {
                    int[] iArr = this.f31795g;
                    iArr[i5] = iArr[i3];
                }
                if (z2) {
                    solverVariable.m24453d(this.f31790b);
                }
                solverVariable.f31897o--;
                this.f31789a--;
                this.f31794f[i3] = -1;
                if (this.f31799k) {
                    this.f31798j = i3;
                }
                return this.f31796h[i3];
            }
            i4++;
            i5 = i3;
            i3 = this.f31795g[i3];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: i */
    public int mo24372i() {
        return this.f31789a;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: j */
    public float mo24373j(ArrayRow arrayRow, boolean z2) {
        float fMo24367d = mo24367d(arrayRow.f31800a);
        mo24371h(arrayRow.f31800a, z2);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f31804e;
        int iMo24372i = arrayRowVariables.mo24372i();
        for (int i3 = 0; i3 < iMo24372i; i3++) {
            SolverVariable solverVariableMo24365b = arrayRowVariables.mo24365b(i3);
            mo24369f(solverVariableMo24365b, arrayRowVariables.mo24367d(solverVariableMo24365b) * fMo24367d, z2);
        }
        return fMo24367d;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: k */
    public float mo24374k(int i3) {
        int i4 = this.f31797i;
        for (int i5 = 0; i4 != -1 && i5 < this.f31789a; i5++) {
            if (i5 == i3) {
                return this.f31796h[i4];
            }
            i4 = this.f31795g[i4];
        }
        return 0.0f;
    }

    public String toString() {
        int i3 = this.f31797i;
        String str = "";
        for (int i4 = 0; i3 != -1 && i4 < this.f31789a; i4++) {
            str = ((str + " -> ") + this.f31796h[i3] + " : ") + this.f31791c.f31809d[this.f31794f[i3]];
            i3 = this.f31795g[i3];
        }
        return str;
    }
}
