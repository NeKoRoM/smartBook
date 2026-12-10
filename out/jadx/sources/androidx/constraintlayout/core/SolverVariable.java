package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes12.dex */
public class SolverVariable implements Comparable<SolverVariable> {

    /* JADX INFO: renamed from: t */
    private static int f31884t = 1;

    /* JADX INFO: renamed from: b */
    public boolean f31885b;

    /* JADX INFO: renamed from: c */
    private String f31886c;

    /* JADX INFO: renamed from: h */
    public float f31890h;

    /* JADX INFO: renamed from: l */
    Type f31894l;

    /* JADX INFO: renamed from: d */
    public int f31887d = -1;

    /* JADX INFO: renamed from: f */
    int f31888f = -1;

    /* JADX INFO: renamed from: g */
    public int f31889g = 0;

    /* JADX INFO: renamed from: i */
    public boolean f31891i = false;

    /* JADX INFO: renamed from: j */
    float[] f31892j = new float[9];

    /* JADX INFO: renamed from: k */
    float[] f31893k = new float[9];

    /* JADX INFO: renamed from: m */
    ArrayRow[] f31895m = new ArrayRow[16];

    /* JADX INFO: renamed from: n */
    int f31896n = 0;

    /* JADX INFO: renamed from: o */
    public int f31897o = 0;

    /* JADX INFO: renamed from: p */
    boolean f31898p = false;

    /* JADX INFO: renamed from: q */
    int f31899q = -1;

    /* JADX INFO: renamed from: r */
    float f31900r = 0.0f;

    /* JADX INFO: renamed from: s */
    HashSet f31901s = null;

    /* JADX INFO: loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f31894l = type;
    }

    /* JADX INFO: renamed from: c */
    static void m24450c() {
        f31884t++;
    }

    /* JADX INFO: renamed from: a */
    public final void m24451a(ArrayRow arrayRow) {
        int i3 = 0;
        while (true) {
            int i4 = this.f31896n;
            if (i3 >= i4) {
                ArrayRow[] arrayRowArr = this.f31895m;
                if (i4 >= arrayRowArr.length) {
                    this.f31895m = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.f31895m;
                int i5 = this.f31896n;
                arrayRowArr2[i5] = arrayRow;
                this.f31896n = i5 + 1;
                return;
            }
            if (this.f31895m[i3] == arrayRow) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(SolverVariable solverVariable) {
        return this.f31887d - solverVariable.f31887d;
    }

    /* JADX INFO: renamed from: d */
    public final void m24453d(ArrayRow arrayRow) {
        int i3 = this.f31896n;
        int i4 = 0;
        while (i4 < i3) {
            if (this.f31895m[i4] == arrayRow) {
                while (i4 < i3 - 1) {
                    ArrayRow[] arrayRowArr = this.f31895m;
                    int i5 = i4 + 1;
                    arrayRowArr[i4] = arrayRowArr[i5];
                    i4 = i5;
                }
                this.f31896n--;
                return;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24454e() {
        this.f31886c = null;
        this.f31894l = Type.UNKNOWN;
        this.f31889g = 0;
        this.f31887d = -1;
        this.f31888f = -1;
        this.f31890h = 0.0f;
        this.f31891i = false;
        this.f31898p = false;
        this.f31899q = -1;
        this.f31900r = 0.0f;
        int i3 = this.f31896n;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f31895m[i4] = null;
        }
        this.f31896n = 0;
        this.f31897o = 0;
        this.f31885b = false;
        Arrays.fill(this.f31893k, 0.0f);
    }

    /* JADX INFO: renamed from: g */
    public void m24455g(LinearSystem linearSystem, float f3) {
        this.f31890h = f3;
        this.f31891i = true;
        this.f31898p = false;
        this.f31899q = -1;
        this.f31900r = 0.0f;
        int i3 = this.f31896n;
        this.f31888f = -1;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f31895m[i4].m24377A(linearSystem, this, false);
        }
        this.f31896n = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m24456h(Type type, String str) {
        this.f31894l = type;
    }

    /* JADX INFO: renamed from: i */
    public final void m24457i(LinearSystem linearSystem, ArrayRow arrayRow) {
        int i3 = this.f31896n;
        for (int i4 = 0; i4 < i3; i4++) {
            this.f31895m[i4].mo24378B(linearSystem, arrayRow, false);
        }
        this.f31896n = 0;
    }

    public String toString() {
        if (this.f31886c != null) {
            return "" + this.f31886c;
        }
        return "" + this.f31887d;
    }
}
