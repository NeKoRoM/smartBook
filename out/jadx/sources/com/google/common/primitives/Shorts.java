package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Shorts extends ShortsMethodsForWeb {

    /* JADX INFO: loaded from: classes12.dex */
    private enum LexicographicalComparator implements Comparator<short[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(short[] sArr, short[] sArr2) {
            int iMin = Math.min(sArr.length, sArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81747c = Shorts.m81747c(sArr[i3], sArr2[i3]);
                if (iM81747c != 0) {
                    return iM81747c;
                }
            }
            return sArr.length - sArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Shorts.lexicographicalComparator()";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @GwtCompatible
    private static class ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final short[] f88122b;

        /* JADX INFO: renamed from: c */
        final int f88123c;

        /* JADX INFO: renamed from: d */
        final int f88124d;

        ShortArrayAsList(short[] sArr, int i3, int i4) {
            this.f88122b = sArr;
            this.f88123c = i3;
            this.f88124d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Short get(int i3) {
            Preconditions.m79301o(i3, size());
            return Short.valueOf(this.f88122b[this.f88123c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Short set(int i3, Short sh) {
            Preconditions.m79301o(i3, size());
            short[] sArr = this.f88122b;
            int i4 = this.f88123c;
            short s2 = sArr[i4 + i3];
            sArr[i4 + i3] = ((Short) Preconditions.m79303q(sh)).shortValue();
            return Short.valueOf(s2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Short) && Shorts.m81749e(this.f88122b, ((Short) obj).shortValue(), this.f88123c, this.f88124d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShortArrayAsList)) {
                return super.equals(obj);
            }
            ShortArrayAsList shortArrayAsList = (ShortArrayAsList) obj;
            int size = size();
            if (shortArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88122b[this.f88123c + i3] != shortArrayAsList.f88122b[shortArrayAsList.f88123c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81748d = 1;
            for (int i3 = this.f88123c; i3 < this.f88124d; i3++) {
                iM81748d = (iM81748d * 31) + Shorts.m81748d(this.f88122b[i3]);
            }
            return iM81748d;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81749e;
            if (!(obj instanceof Short) || (iM81749e = Shorts.m81749e(this.f88122b, ((Short) obj).shortValue(), this.f88123c, this.f88124d)) < 0) {
                return -1;
            }
            return iM81749e - this.f88123c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81750f;
            if (!(obj instanceof Short) || (iM81750f = Shorts.m81750f(this.f88122b, ((Short) obj).shortValue(), this.f88123c, this.f88124d)) < 0) {
                return -1;
            }
            return iM81750f - this.f88123c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88124d - this.f88123c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            short[] sArr = this.f88122b;
            int i5 = this.f88123c;
            return new ShortArrayAsList(sArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 6);
            sb.append('[');
            sb.append((int) this.f88122b[this.f88123c]);
            int i3 = this.f88123c;
            while (true) {
                i3++;
                if (i3 >= this.f88124d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append((int) this.f88122b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ShortConverter extends Converter<String, Short> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final ShortConverter f88125c = new ShortConverter();

        private ShortConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(Short sh) {
            return sh.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Short mo79181e(String str) {
            return Short.decode(str);
        }

        public String toString() {
            return "Shorts.stringConverter()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81747c(short s2, short s3) {
        return s2 - s3;
    }

    /* JADX INFO: renamed from: d */
    public static int m81748d(short s2) {
        return s2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static int m81749e(short[] sArr, short s2, int i3, int i4) {
        while (i3 < i4) {
            if (sArr[i3] == s2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m81750f(short[] sArr, short s2, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (sArr[i5] == s2) {
                return i5;
            }
        }
        return -1;
    }
}
