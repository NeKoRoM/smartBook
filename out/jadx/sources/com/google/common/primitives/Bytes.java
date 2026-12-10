package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Bytes {

    /* JADX INFO: loaded from: classes7.dex */
    @GwtCompatible
    private static class ByteArrayAsList extends AbstractList<Byte> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final byte[] f88069b;

        /* JADX INFO: renamed from: c */
        final int f88070c;

        /* JADX INFO: renamed from: d */
        final int f88071d;

        ByteArrayAsList(byte[] bArr, int i3, int i4) {
            this.f88069b = bArr;
            this.f88070c = i3;
            this.f88071d = i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte get(int i3) {
            Preconditions.m79301o(i3, size());
            return Byte.valueOf(this.f88069b[this.f88070c + i3]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte set(int i3, Byte b3) {
            Preconditions.m79301o(i3, size());
            byte[] bArr = this.f88069b;
            int i4 = this.f88070c;
            byte b4 = bArr[i4 + i3];
            bArr[i4 + i3] = ((Byte) Preconditions.m79303q(b3)).byteValue();
            return Byte.valueOf(b4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Byte) && Bytes.m81634d(this.f88069b, ((Byte) obj).byteValue(), this.f88070c, this.f88071d) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteArrayAsList)) {
                return super.equals(obj);
            }
            ByteArrayAsList byteArrayAsList = (ByteArrayAsList) obj;
            int size = size();
            if (byteArrayAsList.size() != size) {
                return false;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f88069b[this.f88070c + i3] != byteArrayAsList.f88069b[byteArrayAsList.f88070c + i3]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM81633c = 1;
            for (int i3 = this.f88070c; i3 < this.f88071d; i3++) {
                iM81633c = (iM81633c * 31) + Bytes.m81633c(this.f88069b[i3]);
            }
            return iM81633c;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM81634d;
            if (!(obj instanceof Byte) || (iM81634d = Bytes.m81634d(this.f88069b, ((Byte) obj).byteValue(), this.f88070c, this.f88071d)) < 0) {
                return -1;
            }
            return iM81634d - this.f88070c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM81636f;
            if (!(obj instanceof Byte) || (iM81636f = Bytes.m81636f(this.f88069b, ((Byte) obj).byteValue(), this.f88070c, this.f88071d)) < 0) {
                return -1;
            }
            return iM81636f - this.f88070c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88071d - this.f88070c;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            if (i3 == i4) {
                return Collections.emptyList();
            }
            byte[] bArr = this.f88069b;
            int i5 = this.f88070c;
            return new ByteArrayAsList(bArr, i3 + i5, i5 + i4);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append((int) this.f88069b[this.f88070c]);
            int i3 = this.f88070c;
            while (true) {
                i3++;
                if (i3 >= this.f88071d) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append((int) this.f88069b[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81633c(byte b3) {
        return b3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m81634d(byte[] bArr, byte b3, int i3, int i4) {
        while (i3 < i4) {
            if (bArr[i3] == b3) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static int m81635e(byte[] bArr, byte[] bArr2) {
        Preconditions.m79304r(bArr, "array");
        Preconditions.m79304r(bArr2, "target");
        if (bArr2.length == 0) {
            return 0;
        }
        for (int i3 = 0; i3 < (bArr.length - bArr2.length) + 1; i3++) {
            for (int i4 = 0; i4 < bArr2.length; i4++) {
                if (bArr[i3 + i4] != bArr2[i4]) {
                }
            }
            return i3;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m81636f(byte[] bArr, byte b3, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            if (bArr[i5] == b3) {
                return i5;
            }
        }
        return -1;
    }
}
