package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d */
    private static final LongArrayList f93876d = new LongArrayList(new long[0], 0, false);

    /* JADX INFO: renamed from: b */
    private long[] f93877b;

    /* JADX INFO: renamed from: c */
    private int f93878c;

    LongArrayList() {
        this(new long[10], 0, true);
    }

    private LongArrayList(long[] jArr, int i3, boolean z2) {
        super(z2);
        this.f93877b = jArr;
        this.f93878c = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m88443d(int i3, long j3) {
        int i4;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i4 = this.f93878c)) {
            throw new IndexOutOfBoundsException(m88446h(i3));
        }
        long[] jArr = this.f93877b;
        if (i4 < jArr.length) {
            System.arraycopy(jArr, i3, jArr, i3 + 1, i4 - i3);
        } else {
            long[] jArr2 = new long[((i4 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i3);
            System.arraycopy(this.f93877b, i3, jArr2, i3 + 1, this.f93878c - i3);
            this.f93877b = jArr2;
        }
        this.f93877b[i3] = j3;
        this.f93878c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public static LongArrayList m88444e() {
        return f93876d;
    }

    /* JADX INFO: renamed from: f */
    private void m88445f(int i3) {
        if (i3 < 0 || i3 >= this.f93878c) {
            throw new IndexOutOfBoundsException(m88446h(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    private String m88446h(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93878c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Long l2) {
        m88443d(i3, l2.longValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i3 = longArrayList.f93878c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f93878c;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        long[] jArr = this.f93877b;
        if (i5 > jArr.length) {
            this.f93877b = Arrays.copyOf(jArr, i5);
        }
        System.arraycopy(longArrayList.f93877b, 0, this.f93877b, this.f93878c, longArrayList.f93878c);
        this.f93878c = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public void addLong(long j3) {
        ensureIsMutable();
        int i3 = this.f93878c;
        long[] jArr = this.f93877b;
        if (i3 == jArr.length) {
            long[] jArr2 = new long[((i3 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i3);
            this.f93877b = jArr2;
        }
        long[] jArr3 = this.f93877b;
        int i4 = this.f93878c;
        this.f93878c = i4 + 1;
        jArr3[i4] = j3;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l2) {
        addLong(l2.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.f93878c != longArrayList.f93878c) {
            return false;
        }
        long[] jArr = longArrayList.f93877b;
        for (int i3 = 0; i3 < this.f93878c; i3++) {
            if (this.f93877b[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long get(int i3) {
        return Long.valueOf(getLong(i3));
    }

    @Override // com.google.protobuf.Internal.LongList
    public long getLong(int i3) {
        m88445f(i3);
        return this.f93877b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i3 = 0; i3 < this.f93878c; i3++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.f93877b[i3]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f93877b[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Long remove(int i3) {
        ensureIsMutable();
        m88445f(i3);
        long[] jArr = this.f93877b;
        long j3 = jArr[i3];
        int i4 = this.f93878c;
        if (i3 < i4 - 1) {
            System.arraycopy(jArr, i3 + 1, jArr, i3, (i4 - i3) - 1);
        }
        this.f93878c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j3);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long set(int i3, Long l2) {
        return Long.valueOf(setLong(i3, l2.longValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.f93878c) {
            return new LongArrayList(Arrays.copyOf(this.f93877b, i3), this.f93878c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        ensureIsMutable();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f93877b;
        System.arraycopy(jArr, i4, jArr, i3, this.f93878c - i4);
        this.f93878c -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long setLong(int i3, long j3) {
        ensureIsMutable();
        m88445f(i3);
        long[] jArr = this.f93877b;
        long j4 = jArr[i3];
        jArr[i3] = j3;
        return j4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93878c;
    }
}
