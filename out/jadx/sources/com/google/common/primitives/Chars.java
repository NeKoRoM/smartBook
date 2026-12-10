package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Chars {

    /* JADX INFO: loaded from: classes2.dex */
    @GwtCompatible
    private static class CharArrayAsList extends AbstractList<Character> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final char[] f88072b;

        /* JADX INFO: renamed from: c */
        final int f88073c;

        /* JADX INFO: renamed from: d */
        final int f88074d;

        CharArrayAsList(char[] cArr, int i3, int i4) {
            this.f88072b = cArr;
            this.f88073c = i3;
            this.f88074d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character get(int i3) {
            Preconditions.m79301o(i3, size());
            return Character.valueOf(this.f88072b[this.f88073c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Character set(int i3, Character ch) {
            Preconditions.m79301o(i3, size());
            char[] cArr = this.f88072b;
            int i4 = this.f88073c;
            char c3 = cArr[i4 + i3];
            cArr[i4 + i3] = ((Character) Preconditions.m79303q(ch)).charValue();
            return Character.valueOf(c3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Character) && Chars.m81646h(this.f88072b, ((Character) obj).charValue(), this.f88073c, this.f88074d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CharArrayAsList)) {
                return super.equals(obj);
            }
            CharArrayAsList charArrayAsList = (CharArrayAsList) obj;
            int size = size();
            if (charArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88072b[this.f88073c + i3] != charArrayAsList.f88072b[charArrayAsList.f88073c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81645g = 1;
            for (int i3 = this.f88073c; i3 < this.f88074d; i3++) {
                iM81645g = (iM81645g * 31) + Chars.m81645g(this.f88072b[i3]);
            }
            return iM81645g;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81646h;
            if (!(obj instanceof Character) || (iM81646h = Chars.m81646h(this.f88072b, ((Character) obj).charValue(), this.f88073c, this.f88074d)) < 0) {
                return -1;
            }
            return iM81646h - this.f88073c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81647i;
            if (!(obj instanceof Character) || (iM81647i = Chars.m81647i(this.f88072b, ((Character) obj).charValue(), this.f88073c, this.f88074d)) < 0) {
                return -1;
            }
            return iM81647i - this.f88073c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88074d - this.f88073c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            char[] cArr = this.f88072b;
            int i5 = this.f88073c;
            return new CharArrayAsList(cArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 3);
            sb.append('[');
            sb.append(this.f88072b[this.f88073c]);
            int i3 = this.f88073c;
            while (true) {
                i3++;
                if (i3 >= this.f88074d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f88072b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private enum LexicographicalComparator implements Comparator<char[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(char[] cArr, char[] cArr2) {
            int iMin = Math.min(cArr.length, cArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81642d = Chars.m81642d(cArr[i3], cArr2[i3]);
                if (iM81642d != 0) {
                    return iM81642d;
                }
            }
            return cArr.length - cArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Chars.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static char m81641c(long j3) {
        char c3 = (char) j3;
        Preconditions.m79295i(((long) c3) == j3, "Out of range: %s", j3);
        return c3;
    }

    /* JADX INFO: renamed from: d */
    public static int m81642d(char c3, char c4) {
        return c3 - c4;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81643e(char[] cArr, char c3) {
        for (char c4 : cArr) {
            if (c4 == c3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static char m81644f(byte b3, byte b4) {
        return (char) ((b3 << 8) | (b4 & 255));
    }

    /* JADX INFO: renamed from: g */
    public static int m81645g(char c3) {
        return c3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static int m81646h(char[] cArr, char c3, int i3, int i4) {
        while (i3 < i4) {
            if (cArr[i3] == c3) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static int m81647i(char[] cArr, char c3, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (cArr[i5] == c3) {
                return i5;
            }
        }
        return -1;
    }
}
