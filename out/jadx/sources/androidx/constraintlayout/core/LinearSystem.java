package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class LinearSystem {

    /* JADX INFO: renamed from: s */
    public static boolean f31810s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f31811t = true;

    /* JADX INFO: renamed from: u */
    public static boolean f31812u = true;

    /* JADX INFO: renamed from: v */
    public static boolean f31813v = true;

    /* JADX INFO: renamed from: w */
    public static boolean f31814w;

    /* JADX INFO: renamed from: x */
    public static Metrics f31815x;

    /* JADX INFO: renamed from: y */
    public static long f31816y;

    /* JADX INFO: renamed from: z */
    public static long f31817z;

    /* JADX INFO: renamed from: e */
    private Row f31822e;

    /* JADX INFO: renamed from: o */
    final Cache f31832o;

    /* JADX INFO: renamed from: r */
    private Row f31835r;

    /* JADX INFO: renamed from: a */
    private int f31818a = 1000;

    /* JADX INFO: renamed from: b */
    public boolean f31819b = false;

    /* JADX INFO: renamed from: c */
    int f31820c = 0;

    /* JADX INFO: renamed from: d */
    private HashMap f31821d = null;

    /* JADX INFO: renamed from: f */
    private int f31823f = 32;

    /* JADX INFO: renamed from: g */
    private int f31824g = 32;

    /* JADX INFO: renamed from: i */
    public boolean f31826i = false;

    /* JADX INFO: renamed from: j */
    public boolean f31827j = false;

    /* JADX INFO: renamed from: k */
    private boolean[] f31828k = new boolean[32];

    /* JADX INFO: renamed from: l */
    int f31829l = 1;

    /* JADX INFO: renamed from: m */
    int f31830m = 0;

    /* JADX INFO: renamed from: n */
    private int f31831n = 32;

    /* JADX INFO: renamed from: p */
    private SolverVariable[] f31833p = new SolverVariable[1000];

    /* JADX INFO: renamed from: q */
    private int f31834q = 0;

    /* JADX INFO: renamed from: h */
    ArrayRow[] f31825h = new ArrayRow[32];

    /* JADX INFO: loaded from: classes12.dex */
    interface Row {
        /* JADX INFO: renamed from: a */
        SolverVariable mo24381a(LinearSystem linearSystem, boolean[] zArr);

        /* JADX INFO: renamed from: b */
        void mo24382b(Row row);

        /* JADX INFO: renamed from: c */
        void mo24383c(SolverVariable solverVariable);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    static class ValuesRow extends ArrayRow {
        ValuesRow(Cache cache) {
            this.f31804e = new SolverVariableValues(this, cache);
        }
    }

    public LinearSystem() {
        m24407F();
        Cache cache = new Cache();
        this.f31832o = cache;
        this.f31822e = new PriorityGoalRow(cache);
        if (f31814w) {
            this.f31835r = new ValuesRow(cache);
        } else {
            this.f31835r = new ArrayRow(cache);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m24405B() {
        int i3 = this.f31823f * 2;
        this.f31823f = i3;
        this.f31825h = (ArrayRow[]) Arrays.copyOf(this.f31825h, i3);
        Cache cache = this.f31832o;
        cache.f31809d = (SolverVariable[]) Arrays.copyOf(cache.f31809d, this.f31823f);
        int i4 = this.f31823f;
        this.f31828k = new boolean[i4];
        this.f31824g = i4;
        this.f31831n = i4;
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31850e++;
            metrics.f31861p = Math.max(metrics.f31861p, i4);
            Metrics metrics2 = f31815x;
            metrics2.f31870y = metrics2.f31861p;
        }
    }

    /* JADX INFO: renamed from: E */
    private int m24406E(Row row, boolean z2) {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31854i++;
        }
        for (int i3 = 0; i3 < this.f31829l; i3++) {
            this.f31828k[i3] = false;
        }
        boolean z3 = false;
        int i4 = 0;
        while (!z3) {
            Metrics metrics2 = f31815x;
            if (metrics2 != null) {
                metrics2.f31855j++;
            }
            i4++;
            if (i4 >= this.f31829l * 2) {
                return i4;
            }
            if (row.getKey() != null) {
                this.f31828k[row.getKey().f31887d] = true;
            }
            SolverVariable solverVariableMo24381a = row.mo24381a(this, this.f31828k);
            if (solverVariableMo24381a != null) {
                boolean[] zArr = this.f31828k;
                int i5 = solverVariableMo24381a.f31887d;
                if (zArr[i5]) {
                    return i4;
                }
                zArr[i5] = true;
            }
            if (solverVariableMo24381a != null) {
                float f3 = Float.MAX_VALUE;
                int i6 = -1;
                for (int i7 = 0; i7 < this.f31830m; i7++) {
                    ArrayRow arrayRow = this.f31825h[i7];
                    if (arrayRow.f31800a.f31894l != SolverVariable.Type.UNRESTRICTED && !arrayRow.f31805f && arrayRow.m24400t(solverVariableMo24381a)) {
                        float fMo24367d = arrayRow.f31804e.mo24367d(solverVariableMo24381a);
                        if (fMo24367d < 0.0f) {
                            float f4 = (-arrayRow.f31801b) / fMo24367d;
                            if (f4 < f3) {
                                i6 = i7;
                                f3 = f4;
                            }
                        }
                    }
                }
                if (i6 > -1) {
                    ArrayRow arrayRow2 = this.f31825h[i6];
                    arrayRow2.f31800a.f31888f = -1;
                    Metrics metrics3 = f31815x;
                    if (metrics3 != null) {
                        metrics3.f31856k++;
                    }
                    arrayRow2.m24402x(solverVariableMo24381a);
                    SolverVariable solverVariable = arrayRow2.f31800a;
                    solverVariable.f31888f = i6;
                    solverVariable.m24457i(this, arrayRow2);
                }
            } else {
                z3 = true;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: F */
    private void m24407F() {
        int i3 = 0;
        if (f31814w) {
            while (i3 < this.f31830m) {
                ArrayRow arrayRow = this.f31825h[i3];
                if (arrayRow != null) {
                    this.f31832o.f31806a.mo24439b(arrayRow);
                }
                this.f31825h[i3] = null;
                i3++;
            }
            return;
        }
        while (i3 < this.f31830m) {
            ArrayRow arrayRow2 = this.f31825h[i3];
            if (arrayRow2 != null) {
                this.f31832o.f31807b.mo24439b(arrayRow2);
            }
            this.f31825h[i3] = null;
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    private SolverVariable m24408a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f31832o.f31808c.mo24438a();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.m24456h(type, str);
        } else {
            solverVariable.m24454e();
            solverVariable.m24456h(type, str);
        }
        int i3 = this.f31834q;
        int i4 = this.f31818a;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            this.f31818a = i5;
            this.f31833p = (SolverVariable[]) Arrays.copyOf(this.f31833p, i5);
        }
        SolverVariable[] solverVariableArr = this.f31833p;
        int i6 = this.f31834q;
        this.f31834q = i6 + 1;
        solverVariableArr[i6] = solverVariable;
        return solverVariable;
    }

    /* JADX INFO: renamed from: l */
    private void m24409l(ArrayRow arrayRow) {
        int i3;
        if (f31812u && arrayRow.f31805f) {
            arrayRow.f31800a.m24455g(this, arrayRow.f31801b);
        } else {
            ArrayRow[] arrayRowArr = this.f31825h;
            int i4 = this.f31830m;
            arrayRowArr[i4] = arrayRow;
            SolverVariable solverVariable = arrayRow.f31800a;
            solverVariable.f31888f = i4;
            this.f31830m = i4 + 1;
            solverVariable.m24457i(this, arrayRow);
        }
        if (f31812u && this.f31819b) {
            int i5 = 0;
            while (i5 < this.f31830m) {
                if (this.f31825h[i5] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.f31825h[i5];
                if (arrayRow2 != null && arrayRow2.f31805f) {
                    arrayRow2.f31800a.m24455g(this, arrayRow2.f31801b);
                    if (f31814w) {
                        this.f31832o.f31806a.mo24439b(arrayRow2);
                    } else {
                        this.f31832o.f31807b.mo24439b(arrayRow2);
                    }
                    this.f31825h[i5] = null;
                    int i6 = i5 + 1;
                    int i7 = i6;
                    while (true) {
                        i3 = this.f31830m;
                        if (i6 >= i3) {
                            break;
                        }
                        ArrayRow[] arrayRowArr2 = this.f31825h;
                        int i8 = i6 - 1;
                        ArrayRow arrayRow3 = arrayRowArr2[i6];
                        arrayRowArr2[i8] = arrayRow3;
                        SolverVariable solverVariable2 = arrayRow3.f31800a;
                        if (solverVariable2.f31888f == i6) {
                            solverVariable2.f31888f = i8;
                        }
                        i7 = i6;
                        i6++;
                    }
                    if (i7 < i3) {
                        this.f31825h[i7] = null;
                    }
                    this.f31830m = i3 - 1;
                    i5--;
                }
                i5++;
            }
            this.f31819b = false;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m24410n() {
        for (int i3 = 0; i3 < this.f31830m; i3++) {
            ArrayRow arrayRow = this.f31825h[i3];
            arrayRow.f31800a.f31890h = arrayRow.f31801b;
        }
    }

    /* JADX INFO: renamed from: s */
    public static ArrayRow m24411s(LinearSystem linearSystem, SolverVariable solverVariable, SolverVariable solverVariable2, float f3) {
        return linearSystem.m24432r().m24390j(solverVariable, solverVariable2, f3);
    }

    /* JADX INFO: renamed from: u */
    private int m24412u(Row row) {
        for (int i3 = 0; i3 < this.f31830m; i3++) {
            ArrayRow arrayRow = this.f31825h[i3];
            if (arrayRow.f31800a.f31894l != SolverVariable.Type.UNRESTRICTED && arrayRow.f31801b < 0.0f) {
                boolean z2 = false;
                int i4 = 0;
                while (!z2) {
                    Metrics metrics = f31815x;
                    if (metrics != null) {
                        metrics.f31857l++;
                    }
                    i4++;
                    float f3 = Float.MAX_VALUE;
                    int i5 = 0;
                    int i6 = -1;
                    int i7 = -1;
                    int i8 = 0;
                    while (true) {
                        if (i5 >= this.f31830m) {
                            break;
                        }
                        ArrayRow arrayRow2 = this.f31825h[i5];
                        if (arrayRow2.f31800a.f31894l != SolverVariable.Type.UNRESTRICTED && !arrayRow2.f31805f && arrayRow2.f31801b < 0.0f) {
                            int i9 = 9;
                            if (f31813v) {
                                int iMo24372i = arrayRow2.f31804e.mo24372i();
                                int i10 = 0;
                                while (i10 < iMo24372i) {
                                    SolverVariable solverVariableMo24365b = arrayRow2.f31804e.mo24365b(i10);
                                    float fMo24367d = arrayRow2.f31804e.mo24367d(solverVariableMo24365b);
                                    if (fMo24367d > 0.0f) {
                                        int i11 = 0;
                                        while (i11 < i9) {
                                            float f4 = solverVariableMo24365b.f31892j[i11] / fMo24367d;
                                            if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                                i8 = i11;
                                                i7 = solverVariableMo24365b.f31887d;
                                                i6 = i5;
                                                f3 = f4;
                                            }
                                            i11++;
                                            i9 = 9;
                                        }
                                    }
                                    i10++;
                                    i9 = 9;
                                }
                            } else {
                                for (int i12 = 1; i12 < this.f31829l; i12++) {
                                    SolverVariable solverVariable = this.f31832o.f31809d[i12];
                                    float fMo24367d2 = arrayRow2.f31804e.mo24367d(solverVariable);
                                    if (fMo24367d2 > 0.0f) {
                                        for (int i13 = 0; i13 < 9; i13++) {
                                            float f5 = solverVariable.f31892j[i13] / fMo24367d2;
                                            if ((f5 < f3 && i13 == i8) || i13 > i8) {
                                                i8 = i13;
                                                i6 = i5;
                                                i7 = i12;
                                                f3 = f5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i5++;
                    }
                    if (i6 != -1) {
                        ArrayRow arrayRow3 = this.f31825h[i6];
                        arrayRow3.f31800a.f31888f = -1;
                        Metrics metrics2 = f31815x;
                        if (metrics2 != null) {
                            metrics2.f31856k++;
                        }
                        arrayRow3.m24402x(this.f31832o.f31809d[i7]);
                        SolverVariable solverVariable2 = arrayRow3.f31800a;
                        solverVariable2.f31888f = i6;
                        solverVariable2.m24457i(this, arrayRow3);
                    } else {
                        z2 = true;
                    }
                    if (i4 > this.f31829l / 2) {
                        z2 = true;
                    }
                }
                return i4;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public static Metrics m24413x() {
        return f31815x;
    }

    /* JADX INFO: renamed from: A */
    public int m24414A(Object obj) {
        SolverVariable solverVariableM25198i = ((ConstraintAnchor) obj).m25198i();
        if (solverVariableM25198i != null) {
            return (int) (solverVariableM25198i.f31890h + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: C */
    public void m24415C() {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31851f++;
        }
        if (this.f31822e.isEmpty()) {
            m24410n();
            return;
        }
        if (!this.f31826i && !this.f31827j) {
            m24416D(this.f31822e);
            return;
        }
        Metrics metrics2 = f31815x;
        if (metrics2 != null) {
            metrics2.f31863r++;
        }
        for (int i3 = 0; i3 < this.f31830m; i3++) {
            if (!this.f31825h[i3].f31805f) {
                m24416D(this.f31822e);
                return;
            }
        }
        Metrics metrics3 = f31815x;
        if (metrics3 != null) {
            metrics3.f31862q++;
        }
        m24410n();
    }

    /* JADX INFO: renamed from: D */
    void m24416D(Row row) {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31866u++;
            metrics.f31867v = Math.max(metrics.f31867v, this.f31829l);
            Metrics metrics2 = f31815x;
            metrics2.f31868w = Math.max(metrics2.f31868w, this.f31830m);
        }
        m24412u(row);
        m24406E(row, false);
        m24410n();
    }

    /* JADX INFO: renamed from: G */
    public void m24417G() {
        Cache cache;
        int i3 = 0;
        while (true) {
            cache = this.f31832o;
            SolverVariable[] solverVariableArr = cache.f31809d;
            if (i3 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i3];
            if (solverVariable != null) {
                solverVariable.m24454e();
            }
            i3++;
        }
        cache.f31808c.mo24440c(this.f31833p, this.f31834q);
        this.f31834q = 0;
        Arrays.fill(this.f31832o.f31809d, (Object) null);
        HashMap map = this.f31821d;
        if (map != null) {
            map.clear();
        }
        this.f31820c = 0;
        this.f31822e.clear();
        this.f31829l = 1;
        for (int i4 = 0; i4 < this.f31830m; i4++) {
            ArrayRow arrayRow = this.f31825h[i4];
            if (arrayRow != null) {
                arrayRow.f31802c = false;
            }
        }
        m24407F();
        this.f31830m = 0;
        if (f31814w) {
            this.f31835r = new ValuesRow(this.f31832o);
        } else {
            this.f31835r = new ArrayRow(this.f31832o);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24418b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f3, int i3) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable solverVariableM24431q = m24431q(constraintWidget.mo25306q(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable solverVariableM24431q2 = m24431q(constraintWidget.mo25306q(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable solverVariableM24431q3 = m24431q(constraintWidget.mo25306q(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable solverVariableM24431q4 = m24431q(constraintWidget.mo25306q(type4));
        SolverVariable solverVariableM24431q5 = m24431q(constraintWidget2.mo25306q(type));
        SolverVariable solverVariableM24431q6 = m24431q(constraintWidget2.mo25306q(type2));
        SolverVariable solverVariableM24431q7 = m24431q(constraintWidget2.mo25306q(type3));
        SolverVariable solverVariableM24431q8 = m24431q(constraintWidget2.mo25306q(type4));
        ArrayRow arrayRowM24432r = m24432r();
        double d3 = f3;
        double d4 = i3;
        arrayRowM24432r.m24397q(solverVariableM24431q2, solverVariableM24431q4, solverVariableM24431q6, solverVariableM24431q8, (float) (Math.sin(d3) * d4));
        m24420d(arrayRowM24432r);
        ArrayRow arrayRowM24432r2 = m24432r();
        arrayRowM24432r2.m24397q(solverVariableM24431q, solverVariableM24431q3, solverVariableM24431q5, solverVariableM24431q7, (float) (Math.cos(d3) * d4));
        m24420d(arrayRowM24432r2);
    }

    /* JADX INFO: renamed from: c */
    public void m24419c(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, float f3, SolverVariable solverVariable3, SolverVariable solverVariable4, int i4, int i5) {
        ArrayRow arrayRowM24432r = m24432r();
        arrayRowM24432r.m24388h(solverVariable, solverVariable2, i3, f3, solverVariable3, solverVariable4, i4);
        if (i5 != 8) {
            arrayRowM24432r.m24384d(this, i5);
        }
        m24420d(arrayRowM24432r);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX INFO: renamed from: d */
    public void m24420d(ArrayRow arrayRow) {
        SolverVariable solverVariableM24401v;
        if (arrayRow == null) {
            return;
        }
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31852g++;
            if (arrayRow.f31805f) {
                metrics.f31853h++;
            }
        }
        boolean z2 = true;
        if (this.f31830m + 1 >= this.f31831n || this.f31829l + 1 >= this.f31824g) {
            m24405B();
        }
        boolean z3 = false;
        if (!arrayRow.f31805f) {
            arrayRow.m24380D(this);
            if (arrayRow.isEmpty()) {
                return;
            }
            arrayRow.m24398r();
            if (arrayRow.m24386f(this)) {
                SolverVariable solverVariableM24430p = m24430p();
                arrayRow.f31800a = solverVariableM24430p;
                int i3 = this.f31830m;
                m24409l(arrayRow);
                if (this.f31830m == i3 + 1) {
                    this.f31835r.mo24382b(arrayRow);
                    m24406E(this.f31835r, true);
                    if (solverVariableM24430p.f31888f == -1) {
                        if (arrayRow.f31800a == solverVariableM24430p && (solverVariableM24401v = arrayRow.m24401v(solverVariableM24430p)) != null) {
                            Metrics metrics2 = f31815x;
                            if (metrics2 != null) {
                                metrics2.f31856k++;
                            }
                            arrayRow.m24402x(solverVariableM24401v);
                        }
                        if (!arrayRow.f31805f) {
                            arrayRow.f31800a.m24457i(this, arrayRow);
                        }
                        if (f31814w) {
                            this.f31832o.f31806a.mo24439b(arrayRow);
                        } else {
                            this.f31832o.f31807b.mo24439b(arrayRow);
                        }
                        this.f31830m--;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!arrayRow.m24399s()) {
                return;
            } else {
                z3 = z2;
            }
        }
        if (z3) {
            return;
        }
        m24409l(arrayRow);
    }

    /* JADX INFO: renamed from: e */
    public ArrayRow m24421e(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, int i4) {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31845J++;
        }
        if (f31811t && i4 == 8 && solverVariable2.f31891i && solverVariable.f31888f == -1) {
            solverVariable.m24455g(this, solverVariable2.f31890h + i3);
            return null;
        }
        ArrayRow arrayRowM24432r = m24432r();
        arrayRowM24432r.m24394n(solverVariable, solverVariable2, i3);
        if (i4 != 8) {
            arrayRowM24432r.m24384d(this, i4);
        }
        m24420d(arrayRowM24432r);
        return arrayRowM24432r;
    }

    /* JADX INFO: renamed from: f */
    public void m24422f(SolverVariable solverVariable, int i3) {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31845J++;
        }
        if (f31811t && solverVariable.f31888f == -1) {
            float f3 = i3;
            solverVariable.m24455g(this, f3);
            for (int i4 = 0; i4 < this.f31820c + 1; i4++) {
                SolverVariable solverVariable2 = this.f31832o.f31809d[i4];
                if (solverVariable2 != null && solverVariable2.f31898p && solverVariable2.f31899q == solverVariable.f31887d) {
                    solverVariable2.m24455g(this, solverVariable2.f31900r + f3);
                }
            }
            return;
        }
        int i5 = solverVariable.f31888f;
        if (i5 == -1) {
            ArrayRow arrayRowM24432r = m24432r();
            arrayRowM24432r.m24389i(solverVariable, i3);
            m24420d(arrayRowM24432r);
            return;
        }
        ArrayRow arrayRow = this.f31825h[i5];
        if (arrayRow.f31805f) {
            arrayRow.f31801b = i3;
            return;
        }
        if (arrayRow.f31804e.mo24372i() == 0) {
            arrayRow.f31805f = true;
            arrayRow.f31801b = i3;
        } else {
            ArrayRow arrayRowM24432r2 = m24432r();
            arrayRowM24432r2.m24393m(solverVariable, i3);
            m24420d(arrayRowM24432r2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m24423g(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, boolean z2) {
        ArrayRow arrayRowM24432r = m24432r();
        SolverVariable solverVariableM24433t = m24433t();
        solverVariableM24433t.f31889g = 0;
        arrayRowM24432r.m24395o(solverVariable, solverVariable2, solverVariableM24433t, i3);
        m24420d(arrayRowM24432r);
    }

    /* JADX INFO: renamed from: h */
    public void m24424h(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, int i4) {
        ArrayRow arrayRowM24432r = m24432r();
        SolverVariable solverVariableM24433t = m24433t();
        solverVariableM24433t.f31889g = 0;
        arrayRowM24432r.m24395o(solverVariable, solverVariable2, solverVariableM24433t, i3);
        if (i4 != 8) {
            m24428m(arrayRowM24432r, (int) (arrayRowM24432r.f31804e.mo24367d(solverVariableM24433t) * (-1.0f)), i4);
        }
        m24420d(arrayRowM24432r);
    }

    /* JADX INFO: renamed from: i */
    public void m24425i(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, boolean z2) {
        ArrayRow arrayRowM24432r = m24432r();
        SolverVariable solverVariableM24433t = m24433t();
        solverVariableM24433t.f31889g = 0;
        arrayRowM24432r.m24396p(solverVariable, solverVariable2, solverVariableM24433t, i3);
        m24420d(arrayRowM24432r);
    }

    /* JADX INFO: renamed from: j */
    public void m24426j(SolverVariable solverVariable, SolverVariable solverVariable2, int i3, int i4) {
        ArrayRow arrayRowM24432r = m24432r();
        SolverVariable solverVariableM24433t = m24433t();
        solverVariableM24433t.f31889g = 0;
        arrayRowM24432r.m24396p(solverVariable, solverVariable2, solverVariableM24433t, i3);
        if (i4 != 8) {
            m24428m(arrayRowM24432r, (int) (arrayRowM24432r.f31804e.mo24367d(solverVariableM24433t) * (-1.0f)), i4);
        }
        m24420d(arrayRowM24432r);
    }

    /* JADX INFO: renamed from: k */
    public void m24427k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f3, int i3) {
        ArrayRow arrayRowM24432r = m24432r();
        arrayRowM24432r.m24391k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f3);
        if (i3 != 8) {
            arrayRowM24432r.m24384d(this, i3);
        }
        m24420d(arrayRowM24432r);
    }

    /* JADX INFO: renamed from: m */
    void m24428m(ArrayRow arrayRow, int i3, int i4) {
        arrayRow.m24385e(m24429o(i4, null), i3);
    }

    /* JADX INFO: renamed from: o */
    public SolverVariable m24429o(int i3, String str) {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31858m++;
        }
        if (this.f31829l + 1 >= this.f31824g) {
            m24405B();
        }
        SolverVariable solverVariableM24408a = m24408a(SolverVariable.Type.ERROR, str);
        int i4 = this.f31820c + 1;
        this.f31820c = i4;
        this.f31829l++;
        solverVariableM24408a.f31887d = i4;
        solverVariableM24408a.f31889g = i3;
        this.f31832o.f31809d[i4] = solverVariableM24408a;
        this.f31822e.mo24383c(solverVariableM24408a);
        return solverVariableM24408a;
    }

    /* JADX INFO: renamed from: p */
    public SolverVariable m24430p() {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31860o++;
        }
        if (this.f31829l + 1 >= this.f31824g) {
            m24405B();
        }
        SolverVariable solverVariableM24408a = m24408a(SolverVariable.Type.SLACK, null);
        int i3 = this.f31820c + 1;
        this.f31820c = i3;
        this.f31829l++;
        solverVariableM24408a.f31887d = i3;
        this.f31832o.f31809d[i3] = solverVariableM24408a;
        return solverVariableM24408a;
    }

    /* JADX INFO: renamed from: q */
    public SolverVariable m24431q(Object obj) {
        SolverVariable solverVariableM25198i = null;
        if (obj == null) {
            return null;
        }
        if (this.f31829l + 1 >= this.f31824g) {
            m24405B();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariableM25198i = constraintAnchor.m25198i();
            if (solverVariableM25198i == null) {
                constraintAnchor.m25208s(this.f31832o);
                solverVariableM25198i = constraintAnchor.m25198i();
            }
            int i3 = solverVariableM25198i.f31887d;
            if (i3 == -1 || i3 > this.f31820c || this.f31832o.f31809d[i3] == null) {
                if (i3 != -1) {
                    solverVariableM25198i.m24454e();
                }
                int i4 = this.f31820c + 1;
                this.f31820c = i4;
                this.f31829l++;
                solverVariableM25198i.f31887d = i4;
                solverVariableM25198i.f31894l = SolverVariable.Type.UNRESTRICTED;
                this.f31832o.f31809d[i4] = solverVariableM25198i;
            }
        }
        return solverVariableM25198i;
    }

    /* JADX INFO: renamed from: r */
    public ArrayRow m24432r() {
        ArrayRow arrayRow;
        if (f31814w) {
            arrayRow = (ArrayRow) this.f31832o.f31806a.mo24438a();
            if (arrayRow == null) {
                arrayRow = new ValuesRow(this.f31832o);
                f31817z++;
            } else {
                arrayRow.m24403y();
            }
        } else {
            arrayRow = (ArrayRow) this.f31832o.f31807b.mo24438a();
            if (arrayRow == null) {
                arrayRow = new ArrayRow(this.f31832o);
                f31816y++;
            } else {
                arrayRow.m24403y();
            }
        }
        SolverVariable.m24450c();
        return arrayRow;
    }

    /* JADX INFO: renamed from: t */
    public SolverVariable m24433t() {
        Metrics metrics = f31815x;
        if (metrics != null) {
            metrics.f31859n++;
        }
        if (this.f31829l + 1 >= this.f31824g) {
            m24405B();
        }
        SolverVariable solverVariableM24408a = m24408a(SolverVariable.Type.SLACK, null);
        int i3 = this.f31820c + 1;
        this.f31820c = i3;
        this.f31829l++;
        solverVariableM24408a.f31887d = i3;
        this.f31832o.f31809d[i3] = solverVariableM24408a;
        return solverVariableM24408a;
    }

    /* JADX INFO: renamed from: v */
    public void m24434v(Metrics metrics) {
        f31815x = metrics;
    }

    /* JADX INFO: renamed from: w */
    public Cache m24435w() {
        return this.f31832o;
    }

    /* JADX INFO: renamed from: y */
    public int m24436y() {
        return this.f31830m;
    }

    /* JADX INFO: renamed from: z */
    public int m24437z() {
        return this.f31820c;
    }
}
