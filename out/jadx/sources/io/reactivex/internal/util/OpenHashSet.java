package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes14.dex */
public final class OpenHashSet<T> {

    /* JADX INFO: renamed from: a */
    final float f175063a;

    /* JADX INFO: renamed from: b */
    int f175064b;

    /* JADX INFO: renamed from: c */
    int f175065c;

    /* JADX INFO: renamed from: d */
    int f175066d;

    /* JADX INFO: renamed from: e */
    Object[] f175067e;

    public OpenHashSet() {
        this(16, 0.75f);
    }

    public OpenHashSet(int i3, float f3) {
        this.f175063a = f3;
        int iM150490a = Pow2.m150490a(i3);
        this.f175064b = iM150490a - 1;
        this.f175066d = (int) (f3 * iM150490a);
        this.f175067e = new Object[iM150490a];
    }

    /* JADX INFO: renamed from: c */
    static int m150483c(int i3) {
        int i4 = i3 * (-1640531527);
        return i4 ^ (i4 >>> 16);
    }

    /* JADX INFO: renamed from: a */
    public boolean m150484a(Object obj) {
        Object obj2;
        Object[] objArr = this.f175067e;
        int i3 = this.f175064b;
        int iM150483c = m150483c(obj.hashCode()) & i3;
        Object obj3 = objArr[iM150483c];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return false;
            }
            do {
                iM150483c = (iM150483c + 1) & i3;
                obj2 = objArr[iM150483c];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return false;
        }
        objArr[iM150483c] = obj;
        int i4 = this.f175065c + 1;
        this.f175065c = i4;
        if (i4 >= this.f175066d) {
            m150486d();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public Object[] m150485b() {
        return this.f175067e;
    }

    /* JADX INFO: renamed from: d */
    void m150486d() {
        Object obj;
        Object[] objArr = this.f175067e;
        int length = objArr.length;
        int i3 = length << 1;
        int i4 = i3 - 1;
        Object[] objArr2 = new Object[i3];
        int i5 = this.f175065c;
        while (true) {
            int i6 = i5 - 1;
            if (i5 == 0) {
                this.f175064b = i4;
                this.f175066d = (int) (i3 * this.f175063a);
                this.f175067e = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iM150483c = m150483c(obj.hashCode()) & i4;
            if (objArr2[iM150483c] != null) {
                do {
                    iM150483c = (iM150483c + 1) & i4;
                } while (objArr2[iM150483c] != null);
            }
            objArr2[iM150483c] = objArr[length];
            i5 = i6;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m150487e(Object obj) {
        Object obj2;
        Object[] objArr = this.f175067e;
        int i3 = this.f175064b;
        int iM150483c = m150483c(obj.hashCode()) & i3;
        Object obj3 = objArr[iM150483c];
        if (obj3 == null) {
            return false;
        }
        if (obj3.equals(obj)) {
            return m150488f(iM150483c, objArr, i3);
        }
        do {
            iM150483c = (iM150483c + 1) & i3;
            obj2 = objArr[iM150483c];
            if (obj2 == null) {
                return false;
            }
        } while (!obj2.equals(obj));
        return m150488f(iM150483c, objArr, i3);
    }

    /* JADX INFO: renamed from: f */
    boolean m150488f(int i3, Object[] objArr, int i4) {
        int i5;
        Object obj;
        this.f175065c--;
        while (true) {
            int i6 = i3 + 1;
            while (true) {
                i5 = i6 & i4;
                obj = objArr[i5];
                if (obj != null) {
                    int iM150483c = m150483c(obj.hashCode()) & i4;
                    if (i3 > i5) {
                        if (i3 >= iM150483c && iM150483c > i5) {
                            break;
                        }
                        i6 = i5 + 1;
                    } else {
                        if (i3 >= iM150483c || iM150483c > i5) {
                            break;
                        }
                        i6 = i5 + 1;
                    }
                } else {
                    objArr[i3] = null;
                    return true;
                }
            }
            objArr[i3] = obj;
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m150489g() {
        return this.f175065c;
    }
}
