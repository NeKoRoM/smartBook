package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.applovin.impl.tb */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC5126tb {

    /* JADX INFO: renamed from: com.applovin.impl.tb$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static class a extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a */
        final int[] f59233a;

        /* JADX INFO: renamed from: b */
        final int f59234b;

        /* JADX INFO: renamed from: c */
        final int f59235c;

        a(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        a(int[] iArr, int i3, int i4) {
            this.f59233a = iArr;
            this.f59234b = i3;
            this.f59235c = i4;
        }

        /* JADX INFO: renamed from: a */
        int[] m52622a() {
            return Arrays.copyOfRange(this.f59233a, this.f59234b, this.f59235c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && AbstractC5126tb.m52620c(this.f59233a, ((Integer) obj).intValue(), this.f59234b, this.f59235c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f59233a[this.f59234b + i3] != aVar.f59233a[aVar.f59234b + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i3) {
            Preconditions.checkElementIndex(i3, size());
            return Integer.valueOf(this.f59233a[this.f59234b + i3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM52613a = 1;
            for (int i3 = this.f59234b; i3 < this.f59235c; i3++) {
                iM52613a = (iM52613a * 31) + AbstractC5126tb.m52613a(this.f59233a[i3]);
            }
            return iM52613a;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM52620c;
            if (!(obj instanceof Integer) || (iM52620c = AbstractC5126tb.m52620c(this.f59233a, ((Integer) obj).intValue(), this.f59234b, this.f59235c)) < 0) {
                return -1;
            }
            return iM52620c - this.f59234b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM52621d;
            if (!(obj instanceof Integer) || (iM52621d = AbstractC5126tb.m52621d(this.f59233a, ((Integer) obj).intValue(), this.f59234b, this.f59235c)) < 0) {
                return -1;
            }
            return iM52621d - this.f59234b;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer set(int i3, Integer num) {
            Preconditions.checkElementIndex(i3, size());
            int[] iArr = this.f59233a;
            int i4 = this.f59234b + i3;
            int i5 = iArr[i4];
            iArr[i4] = ((Integer) Preconditions.checkNotNull(num)).intValue();
            return Integer.valueOf(i5);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f59235c - this.f59234b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.checkPositionIndexes(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            int[] iArr = this.f59233a;
            int i5 = this.f59234b;
            return new a(iArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f59233a[this.f59234b]);
            int i3 = this.f59234b;
            while (true) {
                i3++;
                if (i3 >= this.f59235c) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f59233a[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m52613a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static int m52614a(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        return i3 > i4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m52615a(long j3) {
        int i3 = (int) j3;
        Preconditions.checkArgument(((long) i3) == j3, "Out of range: %s", j3);
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static List m52617a(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new a(iArr);
    }

    /* JADX INFO: renamed from: a */
    public static int[] m52618a(Collection collection) {
        if (collection instanceof a) {
            return ((a) collection).m52622a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = ((Number) Preconditions.checkNotNull(array[i3])).intValue();
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static int m52620c(int[] iArr, int i3, int i4, int i5) {
        while (i4 < i5) {
            if (iArr[i4] == i3) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m52621d(int[] iArr, int i3, int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            if (iArr[i6] == i3) {
                return i6;
            }
        }
        return -1;
    }
}
