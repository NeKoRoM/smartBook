package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Longs {

    /* JADX INFO: loaded from: classes7.dex */
    static final class AsciiDigits {

        /* JADX INFO: renamed from: a */
        private static final byte[] f88111a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i3 = 0; i3 < 10; i3++) {
                bArr[i3 + 48] = (byte) i3;
            }
            for (int i4 = 0; i4 < 26; i4++) {
                byte b3 = (byte) (i4 + 10);
                bArr[i4 + 65] = b3;
                bArr[i4 + 97] = b3;
            }
            f88111a = bArr;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(long[] jArr, long[] jArr2) {
            int iMin = Math.min(jArr.length, jArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81730c = Longs.m81730c(jArr[i3], jArr2[i3]);
                if (iM81730c != 0) {
                    return iM81730c;
                }
            }
            return jArr.length - jArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @GwtCompatible
    private static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final long[] f88114b;

        /* JADX INFO: renamed from: c */
        final int f88115c;

        /* JADX INFO: renamed from: d */
        final int f88116d;

        LongArrayAsList(long[] jArr, int i3, int i4) {
            this.f88114b = jArr;
            this.f88115c = i3;
            this.f88116d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long get(int i3) {
            Preconditions.m79301o(i3, size());
            return Long.valueOf(this.f88114b[this.f88115c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long set(int i3, Long l2) {
            Preconditions.m79301o(i3, size());
            long[] jArr = this.f88114b;
            int i4 = this.f88115c;
            long j3 = jArr[i4 + i3];
            jArr[i4 + i3] = ((Long) Preconditions.m79303q(l2)).longValue();
            return Long.valueOf(j3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Long) && Longs.m81733f(this.f88114b, ((Long) obj).longValue(), this.f88115c, this.f88116d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LongArrayAsList)) {
                return super.equals(obj);
            }
            LongArrayAsList longArrayAsList = (LongArrayAsList) obj;
            int size = size();
            if (longArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88114b[this.f88115c + i3] != longArrayAsList.f88114b[longArrayAsList.f88115c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81732e = 1;
            for (int i3 = this.f88115c; i3 < this.f88116d; i3++) {
                iM81732e = (iM81732e * 31) + Longs.m81732e(this.f88114b[i3]);
            }
            return iM81732e;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81733f;
            if (!(obj instanceof Long) || (iM81733f = Longs.m81733f(this.f88114b, ((Long) obj).longValue(), this.f88115c, this.f88116d)) < 0) {
                return -1;
            }
            return iM81733f - this.f88115c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81734g;
            if (!(obj instanceof Long) || (iM81734g = Longs.m81734g(this.f88114b, ((Long) obj).longValue(), this.f88115c, this.f88116d)) < 0) {
                return -1;
            }
            return iM81734g - this.f88115c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88116d - this.f88115c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            long[] jArr = this.f88114b;
            int i5 = this.f88115c;
            return new LongArrayAsList(jArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 10);
            sb.append('[');
            sb.append(this.f88114b[this.f88115c]);
            int i3 = this.f88115c;
            while (true) {
                i3++;
                if (i3 >= this.f88116d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f88114b[i3]);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class LongConverter extends Converter<String, Long> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final LongConverter f88117c = new LongConverter();

        private LongConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String mo79180d(Long l2) {
            return l2.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Long mo79181e(String str) {
            return Long.decode(str);
        }

        public String toString() {
            return "Longs.stringConverter()";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81730c(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 > j4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static long m81731d(byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10) {
        return ((((long) b4) & 255) << 48) | ((((long) b3) & 255) << 56) | ((((long) b5) & 255) << 40) | ((((long) b6) & 255) << 32) | ((((long) b7) & 255) << 24) | ((((long) b8) & 255) << 16) | ((((long) b9) & 255) << 8) | (((long) b10) & 255);
    }

    /* JADX INFO: renamed from: e */
    public static int m81732e(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m81733f(long[] jArr, long j3, int i3, int i4) {
        while (i3 < i4) {
            if (jArr[i3] == j3) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m81734g(long[] jArr, long j3, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (jArr[i5] == j3) {
                return i5;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static long m81735h(long... jArr) {
        Preconditions.m79290d(jArr.length > 0);
        long j3 = jArr[0];
        for (int i3 = 1; i3 < jArr.length; i3++) {
            long j4 = jArr[i3];
            if (j4 > j3) {
                j3 = j4;
            }
        }
        return j3;
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m81736i(long j3) {
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3--) {
            bArr[i3] = (byte) (255 & j3);
            j3 >>= 8;
        }
        return bArr;
    }
}
