package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d */
    private static final DoubleArrayList f93787d = new DoubleArrayList(new double[0], 0, false);

    /* JADX INFO: renamed from: b */
    private double[] f93788b;

    /* JADX INFO: renamed from: c */
    private int f93789c;

    DoubleArrayList() {
        this(new double[10], 0, true);
    }

    private DoubleArrayList(double[] dArr, int i3, boolean z2) {
        super(z2);
        this.f93788b = dArr;
        this.f93789c = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m88300d(int i3, double d3) {
        int i4;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i4 = this.f93789c)) {
            throw new IndexOutOfBoundsException(m88303h(i3));
        }
        double[] dArr = this.f93788b;
        if (i4 < dArr.length) {
            System.arraycopy(dArr, i3, dArr, i3 + 1, i4 - i3);
        } else {
            double[] dArr2 = new double[((i4 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i3);
            System.arraycopy(this.f93788b, i3, dArr2, i3 + 1, this.f93789c - i3);
            this.f93788b = dArr2;
        }
        this.f93788b[i3] = d3;
        this.f93789c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public static DoubleArrayList m88301e() {
        return f93787d;
    }

    /* JADX INFO: renamed from: f */
    private void m88302f(int i3) {
        if (i3 < 0 || i3 >= this.f93789c) {
            throw new IndexOutOfBoundsException(m88303h(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    private String m88303h(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93789c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Double d3) {
        m88300d(i3, d3.doubleValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i3 = doubleArrayList.f93789c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f93789c;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        double[] dArr = this.f93788b;
        if (i5 > dArr.length) {
            this.f93788b = Arrays.copyOf(dArr, i5);
        }
        System.arraycopy(doubleArrayList.f93788b, 0, this.f93788b, this.f93789c, doubleArrayList.f93789c);
        this.f93789c = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public void addDouble(double d3) {
        ensureIsMutable();
        int i3 = this.f93789c;
        double[] dArr = this.f93788b;
        if (i3 == dArr.length) {
            double[] dArr2 = new double[((i3 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i3);
            this.f93788b = dArr2;
        }
        double[] dArr3 = this.f93788b;
        int i4 = this.f93789c;
        this.f93789c = i4 + 1;
        dArr3[i4] = d3;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d3) {
        addDouble(d3.doubleValue());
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
        if (!(obj instanceof DoubleArrayList)) {
            return super.equals(obj);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) obj;
        if (this.f93789c != doubleArrayList.f93789c) {
            return false;
        }
        double[] dArr = doubleArrayList.f93788b;
        for (int i3 = 0; i3 < this.f93789c; i3++) {
            if (Double.doubleToLongBits(this.f93788b[i3]) != Double.doubleToLongBits(dArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Double get(int i3) {
        return Double.valueOf(getDouble(i3));
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double getDouble(int i3) {
        m88302f(i3);
        return this.f93788b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i3 = 0; i3 < this.f93789c; i3++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(Double.doubleToLongBits(this.f93788b[i3]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f93788b[i3] == dDoubleValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Double remove(int i3) {
        ensureIsMutable();
        m88302f(i3);
        double[] dArr = this.f93788b;
        double d3 = dArr[i3];
        int i4 = this.f93789c;
        if (i3 < i4 - 1) {
            System.arraycopy(dArr, i3 + 1, dArr, i3, (i4 - i3) - 1);
        }
        this.f93789c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d3);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Double set(int i3, Double d3) {
        return Double.valueOf(setDouble(i3, d3.doubleValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
    public Internal.ProtobufList<Double> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.f93789c) {
            return new DoubleArrayList(Arrays.copyOf(this.f93788b, i3), this.f93789c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        ensureIsMutable();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f93788b;
        System.arraycopy(dArr, i4, dArr, i3, this.f93789c - i4);
        this.f93789c -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double setDouble(int i3, double d3) {
        ensureIsMutable();
        m88302f(i3);
        double[] dArr = this.f93788b;
        double d4 = dArr[i3];
        dArr[i3] = d3;
        return d4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93789c;
    }
}
