package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d */
    private static final IntArrayList f93848d = new IntArrayList(new int[0], 0, false);

    /* JADX INFO: renamed from: b */
    private int[] f93849b;

    /* JADX INFO: renamed from: c */
    private int f93850c;

    IntArrayList() {
        this(new int[10], 0, true);
    }

    private IntArrayList(int[] iArr, int i3, boolean z2) {
        super(z2);
        this.f93849b = iArr;
        this.f93850c = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m88406d(int i3, int i4) {
        int i5;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i5 = this.f93850c)) {
            throw new IndexOutOfBoundsException(m88409h(i3));
        }
        int[] iArr = this.f93849b;
        if (i5 < iArr.length) {
            System.arraycopy(iArr, i3, iArr, i3 + 1, i5 - i3);
        } else {
            int[] iArr2 = new int[((i5 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            System.arraycopy(this.f93849b, i3, iArr2, i3 + 1, this.f93850c - i3);
            this.f93849b = iArr2;
        }
        this.f93849b[i3] = i4;
        this.f93850c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public static IntArrayList m88407e() {
        return f93848d;
    }

    /* JADX INFO: renamed from: f */
    private void m88408f(int i3) {
        if (i3 < 0 || i3 >= this.f93850c) {
            throw new IndexOutOfBoundsException(m88409h(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    private String m88409h(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93850c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Integer num) {
        m88406d(i3, num.intValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i3 = intArrayList.f93850c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f93850c;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        int[] iArr = this.f93849b;
        if (i5 > iArr.length) {
            this.f93849b = Arrays.copyOf(iArr, i5);
        }
        System.arraycopy(intArrayList.f93849b, 0, this.f93849b, this.f93850c, intArrayList.f93850c);
        this.f93850c = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public void addInt(int i3) {
        ensureIsMutable();
        int i4 = this.f93850c;
        int[] iArr = this.f93849b;
        if (i4 == iArr.length) {
            int[] iArr2 = new int[((i4 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.f93849b = iArr2;
        }
        int[] iArr3 = this.f93849b;
        int i5 = this.f93850c;
        this.f93850c = i5 + 1;
        iArr3[i5] = i3;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        addInt(num.intValue());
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
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.f93850c != intArrayList.f93850c) {
            return false;
        }
        int[] iArr = intArrayList.f93849b;
        for (int i3 = 0; i3 < this.f93850c; i3++) {
            if (this.f93849b[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Integer get(int i3) {
        return Integer.valueOf(getInt(i3));
    }

    @Override // com.google.protobuf.Internal.IntList
    public int getInt(int i3) {
        m88408f(i3);
        return this.f93849b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.f93850c; i4++) {
            i3 = (i3 * 31) + this.f93849b[i4];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f93849b[i3] == iIntValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i3) {
        ensureIsMutable();
        m88408f(i3);
        int[] iArr = this.f93849b;
        int i4 = iArr[i3];
        int i5 = this.f93850c;
        if (i3 < i5 - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (i5 - i3) - 1);
        }
        this.f93850c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i4);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer set(int i3, Integer num) {
        return Integer.valueOf(setInt(i3, num.intValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.f93850c) {
            return new IntArrayList(Arrays.copyOf(this.f93849b, i3), this.f93850c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        ensureIsMutable();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f93849b;
        System.arraycopy(iArr, i4, iArr, i3, this.f93850c - i4);
        this.f93850c -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int setInt(int i3, int i4) {
        ensureIsMutable();
        m88408f(i3);
        int[] iArr = this.f93849b;
        int i5 = iArr[i3];
        iArr[i3] = i4;
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93850c;
    }
}
