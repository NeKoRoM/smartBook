package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d */
    private static final BooleanArrayList f93689d = new BooleanArrayList(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b */
    private boolean[] f93690b;

    /* JADX INFO: renamed from: c */
    private int f93691c;

    BooleanArrayList() {
        this(new boolean[10], 0, true);
    }

    private BooleanArrayList(boolean[] zArr, int i3, boolean z2) {
        super(z2);
        this.f93690b = zArr;
        this.f93691c = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m88199d(int i3, boolean z2) {
        int i4;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i4 = this.f93691c)) {
            throw new IndexOutOfBoundsException(m88202h(i3));
        }
        boolean[] zArr = this.f93690b;
        if (i4 < zArr.length) {
            System.arraycopy(zArr, i3, zArr, i3 + 1, i4 - i3);
        } else {
            boolean[] zArr2 = new boolean[((i4 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i3);
            System.arraycopy(this.f93690b, i3, zArr2, i3 + 1, this.f93691c - i3);
            this.f93690b = zArr2;
        }
        this.f93690b[i3] = z2;
        this.f93691c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public static BooleanArrayList m88200e() {
        return f93689d;
    }

    /* JADX INFO: renamed from: f */
    private void m88201f(int i3) {
        if (i3 < 0 || i3 >= this.f93691c) {
            throw new IndexOutOfBoundsException(m88202h(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    private String m88202h(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93691c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Boolean bool) {
        m88199d(i3, bool.booleanValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i3 = booleanArrayList.f93691c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f93691c;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        boolean[] zArr = this.f93690b;
        if (i5 > zArr.length) {
            this.f93690b = Arrays.copyOf(zArr, i5);
        }
        System.arraycopy(booleanArrayList.f93690b, 0, this.f93690b, this.f93691c, booleanArrayList.f93691c);
        this.f93691c = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public void addBoolean(boolean z2) {
        ensureIsMutable();
        int i3 = this.f93691c;
        boolean[] zArr = this.f93690b;
        if (i3 == zArr.length) {
            boolean[] zArr2 = new boolean[((i3 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i3);
            this.f93690b = zArr2;
        }
        boolean[] zArr3 = this.f93690b;
        int i4 = this.f93691c;
        this.f93691c = i4 + 1;
        zArr3[i4] = z2;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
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
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.f93691c != booleanArrayList.f93691c) {
            return false;
        }
        boolean[] zArr = booleanArrayList.f93690b;
        for (int i3 = 0; i3 < this.f93691c; i3++) {
            if (this.f93690b[i3] != zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i3) {
        return Boolean.valueOf(getBoolean(i3));
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean getBoolean(int i3) {
        m88201f(i3);
        return this.f93690b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i3 = 0; i3 < this.f93691c; i3++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.f93690b[i3]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f93690b[i3] == zBooleanValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i3) {
        ensureIsMutable();
        m88201f(i3);
        boolean[] zArr = this.f93690b;
        boolean z2 = zArr[i3];
        int i4 = this.f93691c;
        if (i3 < i4 - 1) {
            System.arraycopy(zArr, i3 + 1, zArr, i3, (i4 - i3) - 1);
        }
        this.f93691c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i3, Boolean bool) {
        return Boolean.valueOf(setBoolean(i3, bool.booleanValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
    public Internal.ProtobufList<Boolean> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.f93691c) {
            return new BooleanArrayList(Arrays.copyOf(this.f93690b, i3), this.f93691c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        ensureIsMutable();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f93690b;
        System.arraycopy(zArr, i4, zArr, i3, this.f93691c - i4);
        this.f93691c -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean setBoolean(int i3, boolean z2) {
        ensureIsMutable();
        m88201f(i3);
        boolean[] zArr = this.f93690b;
        boolean z3 = zArr[i3];
        zArr[i3] = z2;
        return z3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93691c;
    }
}
