package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Booleans {

    /* JADX INFO: loaded from: classes10.dex */
    @GwtCompatible
    private static class BooleanArrayAsList extends AbstractList<Boolean> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final boolean[] f88059b;

        /* JADX INFO: renamed from: c */
        final int f88060c;

        /* JADX INFO: renamed from: d */
        final int f88061d;

        BooleanArrayAsList(boolean[] zArr, int i3, int i4) {
            this.f88059b = zArr;
            this.f88060c = i3;
            this.f88061d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get(int i3) {
            Preconditions.m79301o(i3, size());
            return Boolean.valueOf(this.f88059b[this.f88060c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean set(int i3, Boolean bool) {
            Preconditions.m79301o(i3, size());
            boolean[] zArr = this.f88059b;
            int i4 = this.f88060c;
            boolean z2 = zArr[i4 + i3];
            zArr[i4 + i3] = ((Boolean) Preconditions.m79303q(bool)).booleanValue();
            return Boolean.valueOf(z2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Boolean) && Booleans.m81623f(this.f88059b, ((Boolean) obj).booleanValue(), this.f88060c, this.f88061d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BooleanArrayAsList)) {
                return super.equals(obj);
            }
            BooleanArrayAsList booleanArrayAsList = (BooleanArrayAsList) obj;
            int size = size();
            if (booleanArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88059b[this.f88060c + i3] != booleanArrayAsList.f88059b[booleanArrayAsList.f88060c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81622e = 1;
            for (int i3 = this.f88060c; i3 < this.f88061d; i3++) {
                iM81622e = (iM81622e * 31) + Booleans.m81622e(this.f88059b[i3]);
            }
            return iM81622e;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81623f;
            if (!(obj instanceof Boolean) || (iM81623f = Booleans.m81623f(this.f88059b, ((Boolean) obj).booleanValue(), this.f88060c, this.f88061d)) < 0) {
                return -1;
            }
            return iM81623f - this.f88060c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81624g;
            if (!(obj instanceof Boolean) || (iM81624g = Booleans.m81624g(this.f88059b, ((Boolean) obj).booleanValue(), this.f88060c, this.f88061d)) < 0) {
                return -1;
            }
            return iM81624g - this.f88060c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88061d - this.f88060c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            boolean[] zArr = this.f88059b;
            int i5 = this.f88060c;
            return new BooleanArrayAsList(zArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 7);
            sb.append(this.f88059b[this.f88060c] ? "[true" : "[false");
            int i3 = this.f88060c;
            while (true) {
                i3++;
                if (i3 >= this.f88061d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(this.f88059b[i3] ? ", true" : ", false");
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private enum BooleanComparator implements Comparator<Boolean> {
        TRUE_FIRST(1, "Booleans.trueFirst()"),
        FALSE_FIRST(-1, "Booleans.falseFirst()");


        /* JADX INFO: renamed from: b */
        private final int f88065b;

        /* JADX INFO: renamed from: c */
        private final String f88066c;

        BooleanComparator(int i3, String str) {
            this.f88065b = i3;
            this.f88066c = str;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(Boolean bool, Boolean bool2) {
            return (bool2.booleanValue() ? this.f88065b : 0) - (bool.booleanValue() ? this.f88065b : 0);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f88066c;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum LexicographicalComparator implements Comparator<boolean[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(boolean[] zArr, boolean[] zArr2) {
            int iMin = Math.min(zArr.length, zArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81620c = Booleans.m81620c(zArr[i3], zArr2[i3]);
                if (iM81620c != 0) {
                    return iM81620c;
                }
            }
            return zArr.length - zArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Booleans.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81620c(boolean z2, boolean z3) {
        if (z2 == z3) {
            return 0;
        }
        return z2 ? 1 : -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81621d(boolean[] zArr, boolean z2) {
        for (boolean z3 : zArr) {
            if (z3 == z2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static int m81622e(boolean z2) {
        return z2 ? 1231 : 1237;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m81623f(boolean[] zArr, boolean z2, int i3, int i4) {
        while (i3 < i4) {
            if (zArr[i3] == z2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m81624g(boolean[] zArr, boolean z2, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (zArr[i5] == z2) {
                return i5;
            }
        }
        return -1;
    }
}
