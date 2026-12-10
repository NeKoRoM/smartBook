package com.bytedance.adsdk.p085Sg;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class YFl<E> implements Collection<E>, Set<E> {
    private static Object[] DSW;
    private static int qsH;

    /* JADX INFO: renamed from: vc */
    private static int f63033vc;

    /* JADX INFO: renamed from: wN */
    private static Object[] f63034wN;
    private int[] NjR;

    /* JADX INFO: renamed from: Sg */
    int f63035Sg;
    Object[] YFl;

    /* JADX INFO: renamed from: nc */
    private AbstractC5677EH<E, E> f63036nc;

    /* JADX INFO: renamed from: tN */
    private static final int[] f63032tN = new int[0];
    private static final Object[] AlY = new Object[0];

    public YFl() {
        this(0);
    }

    public YFl(int i3) {
        if (i3 == 0) {
            this.NjR = f63032tN;
            this.YFl = AlY;
        } else {
            AlY(i3);
        }
        this.f63035Sg = 0;
    }

    private void AlY(int i3) {
        if (i3 == 8) {
            synchronized (YFl.class) {
                Object[] objArr = DSW;
                if (objArr != null) {
                    this.YFl = objArr;
                    DSW = (Object[]) objArr[0];
                    this.NjR = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    qsH--;
                    return;
                }
            }
        } else if (i3 == 4) {
            synchronized (YFl.class) {
                Object[] objArr2 = f63034wN;
                if (objArr2 != null) {
                    this.YFl = objArr2;
                    f63034wN = (Object[]) objArr2[0];
                    this.NjR = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f63033vc--;
                    return;
                }
            }
        }
        this.NjR = new int[i3];
        this.YFl = new Object[i3];
    }

    /* JADX INFO: renamed from: Sg */
    private AbstractC5677EH<E, E> m56203Sg() {
        if (this.f63036nc == null) {
            this.f63036nc = new AbstractC5677EH<E, E>() { // from class: com.bytedance.adsdk.Sg.YFl.1
                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                /* JADX INFO: renamed from: Sg */
                protected Map<E, E> mo56161Sg() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                protected int YFl() {
                    return YFl.this.f63035Sg;
                }

                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                protected int YFl(Object obj) {
                    return YFl.this.YFl(obj);
                }

                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                protected Object YFl(int i3, int i4) {
                    return YFl.this.YFl[i3];
                }

                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                protected void YFl(int i3) {
                    YFl.this.m56205tN(i3);
                }

                @Override // com.bytedance.adsdk.p085Sg.AbstractC5677EH
                /* JADX INFO: renamed from: tN */
                protected void mo56163tN() {
                    YFl.this.clear();
                }
            };
        }
        return this.f63036nc;
    }

    private int YFl() {
        int i3 = this.f63035Sg;
        if (i3 == 0) {
            return -1;
        }
        int iYFl = C5693Sg.YFl(this.NjR, i3, 0);
        if (iYFl < 0 || this.YFl[iYFl] == null) {
            return iYFl;
        }
        int i4 = iYFl + 1;
        while (i4 < i3 && this.NjR[i4] == 0) {
            if (this.YFl[i4] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iYFl - 1; i5 >= 0 && this.NjR[i5] == 0; i5--) {
            if (this.YFl[i5] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    private int YFl(Object obj, int i3) {
        int i4 = this.f63035Sg;
        if (i4 == 0) {
            return -1;
        }
        int iYFl = C5693Sg.YFl(this.NjR, i4, i3);
        if (iYFl < 0 || obj.equals(this.YFl[iYFl])) {
            return iYFl;
        }
        int i5 = iYFl + 1;
        while (i5 < i4 && this.NjR[i5] == i3) {
            if (obj.equals(this.YFl[i5])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iYFl - 1; i6 >= 0 && this.NjR[i6] == i3; i6--) {
            if (obj.equals(this.YFl[i6])) {
                return i6;
            }
        }
        return ~i5;
    }

    private static void YFl(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (YFl.class) {
                try {
                    if (qsH < 10) {
                        objArr[0] = DSW;
                        objArr[1] = iArr;
                        for (int i4 = i3 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        DSW = objArr;
                        qsH++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (YFl.class) {
                try {
                    if (f63033vc < 10) {
                        objArr[0] = f63034wN;
                        objArr[1] = iArr;
                        for (int i5 = i3 - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f63034wN = objArr;
                        f63033vc++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public E m56204Sg(int i3) {
        return (E) this.YFl[i3];
    }

    public int YFl(Object obj) {
        return obj == null ? YFl() : YFl(obj, obj.hashCode());
    }

    public void YFl(int i3) {
        int[] iArr = this.NjR;
        if (iArr.length < i3) {
            Object[] objArr = this.YFl;
            AlY(i3);
            int i4 = this.f63035Sg;
            if (i4 > 0) {
                System.arraycopy(iArr, 0, this.NjR, 0, i4);
                System.arraycopy(objArr, 0, this.YFl, 0, this.f63035Sg);
            }
            YFl(iArr, objArr, this.f63035Sg);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e3) {
        int i3;
        int iYFl;
        if (e3 == null) {
            iYFl = YFl();
            i3 = 0;
        } else {
            int iHashCode = e3.hashCode();
            i3 = iHashCode;
            iYFl = YFl(e3, iHashCode);
        }
        if (iYFl >= 0) {
            return false;
        }
        int i4 = ~iYFl;
        int i5 = this.f63035Sg;
        int[] iArr = this.NjR;
        if (i5 >= iArr.length) {
            int i6 = 8;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.YFl;
            AlY(i6);
            int[] iArr2 = this.NjR;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.YFl, 0, objArr.length);
            }
            YFl(iArr, objArr, this.f63035Sg);
        }
        int i7 = this.f63035Sg;
        if (i4 < i7) {
            int[] iArr3 = this.NjR;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.YFl;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f63035Sg - i4);
        }
        this.NjR[i4] = i3;
        this.YFl[i4] = e3;
        this.f63035Sg++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        YFl(this.f63035Sg + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i3 = this.f63035Sg;
        if (i3 != 0) {
            YFl(this.NjR, this.YFl, i3);
            this.NjR = f63032tN;
            this.YFl = AlY;
            this.f63035Sg = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return YFl(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f63035Sg; i3++) {
                try {
                    if (!set.contains(m56204Sg(i3))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.NjR;
        int i3 = this.f63035Sg;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f63035Sg <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return m56203Sg().AlY().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iYFl = YFl(obj);
        if (iYFl < 0) {
            return false;
        }
        m56205tN(iYFl);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z2 = false;
        for (int i3 = this.f63035Sg - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.YFl[i3])) {
                m56205tN(i3);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f63035Sg;
    }

    /* JADX INFO: renamed from: tN */
    public E m56205tN(int i3) {
        Object[] objArr = this.YFl;
        E e3 = (E) objArr[i3];
        int i4 = this.f63035Sg;
        if (i4 <= 1) {
            YFl(this.NjR, objArr, i4);
            this.NjR = f63032tN;
            this.YFl = AlY;
            this.f63035Sg = 0;
        } else {
            int[] iArr = this.NjR;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                int i5 = i4 - 1;
                this.f63035Sg = i5;
                if (i3 < i5) {
                    int i6 = i3 + 1;
                    System.arraycopy(iArr, i6, iArr, i3, i5 - i3);
                    Object[] objArr2 = this.YFl;
                    System.arraycopy(objArr2, i6, objArr2, i3, this.f63035Sg - i3);
                }
                this.YFl[this.f63035Sg] = null;
            } else {
                AlY(i4 > 8 ? i4 + (i4 >> 1) : 8);
                this.f63035Sg--;
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.NjR, 0, i3);
                    System.arraycopy(objArr, 0, this.YFl, 0, i3);
                }
                int i7 = this.f63035Sg;
                if (i3 < i7) {
                    int i8 = i3 + 1;
                    System.arraycopy(iArr, i8, this.NjR, i3, i7 - i3);
                    System.arraycopy(objArr, i8, this.YFl, i3, this.f63035Sg - i3);
                }
            }
        }
        return e3;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i3 = this.f63035Sg;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.YFl, 0, objArr, 0, i3);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f63035Sg) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f63035Sg));
        }
        System.arraycopy(this.YFl, 0, tArr, 0, this.f63035Sg);
        int length = tArr.length;
        int i3 = this.f63035Sg;
        if (length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.f63035Sg * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f63035Sg; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            E eM56204Sg = m56204Sg(i3);
            if (eM56204Sg != this) {
                sb.append(eM56204Sg);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
