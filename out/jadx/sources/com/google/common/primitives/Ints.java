package com.google.common.primitives;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Ints extends IntsMethodsForWeb {

    /* JADX INFO: loaded from: classes10.dex */
    @GwtCompatible
    private static class IntArrayAsList extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final int[] f88105b;

        /* JADX INFO: renamed from: c */
        final int f88106c;

        /* JADX INFO: renamed from: d */
        final int f88107d;

        IntArrayAsList(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        IntArrayAsList(int[] iArr, int i3, int i4) {
            this.f88105b = iArr;
            this.f88106c = i3;
            this.f88107d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(int i3) {
            Preconditions.m79301o(i3, size());
            return Integer.valueOf(this.f88105b[this.f88106c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer set(int i3, Integer num) {
            Preconditions.m79301o(i3, size());
            int[] iArr = this.f88105b;
            int i4 = this.f88106c;
            int i5 = iArr[i4 + i3];
            iArr[i4 + i3] = ((Integer) Preconditions.m79303q(num)).intValue();
            return Integer.valueOf(i5);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && Ints.m81716j(this.f88105b, ((Integer) obj).intValue(), this.f88106c, this.f88107d) != -1;
        }

        /* JADX INFO: renamed from: d */
        int[] m81723d() {
            return Arrays.copyOfRange(this.f88105b, this.f88106c, this.f88107d);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IntArrayAsList)) {
                return super.equals(obj);
            }
            IntArrayAsList intArrayAsList = (IntArrayAsList) obj;
            int size = size();
            if (intArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88105b[this.f88106c + i3] != intArrayAsList.f88105b[intArrayAsList.f88106c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81714h = 1;
            for (int i3 = this.f88106c; i3 < this.f88107d; i3++) {
                iM81714h = (iM81714h * 31) + Ints.m81714h(this.f88105b[i3]);
            }
            return iM81714h;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81716j;
            if (!(obj instanceof Integer) || (iM81716j = Ints.m81716j(this.f88105b, ((Integer) obj).intValue(), this.f88106c, this.f88107d)) < 0) {
                return -1;
            }
            return iM81716j - this.f88106c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81717k;
            if (!(obj instanceof Integer) || (iM81717k = Ints.m81717k(this.f88105b, ((Integer) obj).intValue(), this.f88106c, this.f88107d)) < 0) {
                return -1;
            }
            return iM81717k - this.f88106c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88107d - this.f88106c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            int[] iArr = this.f88105b;
            int i5 = this.f88106c;
            return new IntArrayAsList(iArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f88105b[this.f88106c]);
            int i3 = this.f88106c;
            while (true) {
                i3++;
                if (i3 >= this.f88107d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f88105b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class IntConverter extends Converter<String, Integer> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final IntConverter f88108c = new IntConverter();

        private IntConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(Integer num) {
            return num.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer mo79181e(String str) {
            return Integer.decode(str);
        }

        public String toString() {
            return "Ints.stringConverter()";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            int iMin = Math.min(iArr.length, iArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81711e = Ints.m81711e(iArr[i3], iArr2[i3]);
                if (iM81711e != 0) {
                    return iM81711e;
                }
            }
            return iArr.length - iArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Ints.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m81709c(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new IntArrayAsList(iArr);
    }

    /* JADX INFO: renamed from: d */
    public static int m81710d(long j3) {
        int i3 = (int) j3;
        Preconditions.m79295i(((long) i3) == j3, "Out of range: %s", j3);
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static int m81711e(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        return i3 > i4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m81712f(int i3, int i4, int i5) {
        Preconditions.m79294h(i4 <= i5, "min (%s) must be less than or equal to max (%s)", i4, i5);
        return Math.min(Math.max(i3, i4), i5);
    }

    /* JADX INFO: renamed from: g */
    public static int m81713g(byte b3, byte b4, byte b5, byte b6) {
        return (b3 << Ascii.CAN) | ((b4 & 255) << 16) | ((b5 & 255) << 8) | (b6 & 255);
    }

    /* JADX INFO: renamed from: h */
    public static int m81714h(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static int m81715i(int[] iArr, int i3) {
        return m81716j(iArr, i3, 0, iArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static int m81716j(int[] iArr, int i3, int i4, int i5) {
        while (i4 < i5) {
            if (iArr[i4] == i3) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m81717k(int[] iArr, int i3, int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            if (iArr[i6] == i3) {
                return i6;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public static int m81718l(int... iArr) {
        Preconditions.m79290d(iArr.length > 0);
        int i3 = iArr[0];
        for (int i4 = 1; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 < i3) {
                i3 = i5;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: m */
    public static int m81719m(long j3) {
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j3 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j3;
    }

    /* JADX INFO: renamed from: n */
    public static int[] m81720n(Collection collection) {
        if (collection instanceof IntArrayAsList) {
            return ((IntArrayAsList) collection).m81723d();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = ((Number) Preconditions.m79303q(array[i3])).intValue();
        }
        return iArr;
    }
}
