package com.yandex.mobile.ads.impl;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
public final class sl0 extends tl0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sl0$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static class C22452a extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        final int[] f158391b;

        /* JADX INFO: renamed from: c */
        final int f158392c;

        /* JADX INFO: renamed from: d */
        final int f158393d;

        C22452a(int i3, int i4, int[] iArr) {
            this.f158391b = iArr;
            this.f158392c = i3;
            this.f158393d = i4;
        }

        /* JADX INFO: renamed from: b */
        final int[] m140784b() {
            return Arrays.copyOfRange(this.f158391b, this.f158392c, this.f158393d);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(@CheckForNull Object obj) {
            if (obj instanceof Integer) {
                int[] iArr = this.f158391b;
                int iIntValue = ((Integer) obj).intValue();
                int i3 = this.f158393d;
                for (int i4 = this.f158392c; i4 < i3; i4++) {
                    if (iArr[i4] == iIntValue) {
                        if (i4 != -1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C22452a)) {
                return super.equals(obj);
            }
            C22452a c22452a = (C22452a) obj;
            int i3 = this.f158393d - this.f158392c;
            if (c22452a.f158393d - c22452a.f158392c != i3) {
                return false;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                if (this.f158391b[this.f158392c + i4] != c22452a.f158391b[c22452a.f158392c + i4]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i3) {
            ud1.m141396a(i3, this.f158393d - this.f158392c);
            return Integer.valueOf(this.f158391b[this.f158392c + i3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            int i3 = 1;
            for (int i4 = this.f158392c; i4 < this.f158393d; i4++) {
                i3 = (i3 * 31) + this.f158391b[i4];
            }
            return i3;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001e  */
        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(@CheckForNull Object obj) {
            if (obj instanceof Integer) {
                int[] iArr = this.f158391b;
                int iIntValue = ((Integer) obj).intValue();
                int i3 = this.f158392c;
                int i4 = this.f158393d;
                while (i3 < i4) {
                    if (iArr[i3] != iIntValue) {
                        i3++;
                    } else if (i3 >= 0) {
                        return i3 - this.f158392c;
                    }
                }
                i3 = -1;
                if (i3 >= 0) {
                    return i3 - this.f158392c;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(@CheckForNull Object obj) {
            if (obj instanceof Integer) {
                int[] iArr = this.f158391b;
                int iIntValue = ((Integer) obj).intValue();
                int i3 = this.f158392c;
                int i4 = this.f158393d - 1;
                while (i4 >= i3) {
                    if (iArr[i4] != iIntValue) {
                        i4--;
                    } else if (i4 >= 0) {
                        return i4 - this.f158392c;
                    }
                }
                i4 = -1;
                if (i4 >= 0) {
                    return i4 - this.f158392c;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i3, Object obj) {
            Integer num = (Integer) obj;
            ud1.m141396a(i3, this.f158393d - this.f158392c);
            int[] iArr = this.f158391b;
            int i4 = this.f158392c + i3;
            int i5 = iArr[i4];
            num.getClass();
            iArr[i4] = num.intValue();
            return Integer.valueOf(i5);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f158393d - this.f158392c;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<Integer> subList(int i3, int i4) {
            ud1.m141397a(i3, i4, this.f158393d - this.f158392c);
            if (i3 == i4) {
                return Collections.emptyList();
            }
            int[] iArr = this.f158391b;
            int i5 = this.f158392c;
            return new C22452a(i3 + i5, i5 + i4, iArr);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            StringBuilder sb = new StringBuilder((this.f158393d - this.f158392c) * 5);
            sb.append('[');
            sb.append(this.f158391b[this.f158392c]);
            int i3 = this.f158392c;
            while (true) {
                i3++;
                if (i3 >= this.f158393d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f158391b[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m140780a(long j3) {
        int i3 = (int) j3;
        if (((long) i3) == j3) {
            return i3;
        }
        throw new IllegalArgumentException(fw1.m136474a("Out of range: %s", Long.valueOf(j3)));
    }

    /* JADX INFO: renamed from: a */
    public static List<Integer> m140781a(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new C22452a(0, iArr.length, iArr);
    }

    /* JADX INFO: renamed from: a */
    public static int[] m140782a(AbstractCollection abstractCollection) {
        if (abstractCollection instanceof C22452a) {
            return ((C22452a) abstractCollection).m140784b();
        }
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = array[i3];
            obj.getClass();
            iArr[i3] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m140783b(long j3) {
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j3 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j3;
    }
}
