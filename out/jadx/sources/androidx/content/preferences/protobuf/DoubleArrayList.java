package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: f */
    private static final DoubleArrayList f36725f;

    /* JADX INFO: renamed from: c */
    private double[] f36726c;

    /* JADX INFO: renamed from: d */
    private int f36727d;

    static {
        DoubleArrayList doubleArrayList = new DoubleArrayList(new double[0], 0);
        f36725f = doubleArrayList;
        doubleArrayList.makeImmutable();
    }

    private DoubleArrayList(double[] dArr, int i3) {
        this.f36726c = dArr;
        this.f36727d = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m29605f(int i3, double d3) {
        int i4;
        m29132b();
        if (i3 < 0 || i3 > (i4 = this.f36727d)) {
            throw new IndexOutOfBoundsException(m29607j(i3));
        }
        double[] dArr = this.f36726c;
        if (i4 < dArr.length) {
            System.arraycopy(dArr, i3, dArr, i3 + 1, i4 - i3);
        } else {
            double[] dArr2 = new double[((i4 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i3);
            System.arraycopy(this.f36726c, i3, dArr2, i3 + 1, this.f36727d - i3);
            this.f36726c = dArr2;
        }
        this.f36726c[i3] = d3;
        this.f36727d++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: g */
    private void m29606g(int i3) {
        if (i3 < 0 || i3 >= this.f36727d) {
            throw new IndexOutOfBoundsException(m29607j(i3));
        }
    }

    /* JADX INFO: renamed from: j */
    private String m29607j(int i3) {
        return "Index:" + i3 + ", Size:" + this.f36727d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m29132b();
        Internal.m29747a(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i3 = doubleArrayList.f36727d;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f36727d;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        double[] dArr = this.f36726c;
        if (i5 > dArr.length) {
            this.f36726c = Arrays.copyOf(dArr, i5);
        }
        System.arraycopy(doubleArrayList.f36726c, 0, this.f36726c, this.f36727d, doubleArrayList.f36727d);
        this.f36727d = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addDouble(double d3) {
        m29132b();
        int i3 = this.f36727d;
        double[] dArr = this.f36726c;
        if (i3 == dArr.length) {
            double[] dArr2 = new double[((i3 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i3);
            this.f36726c = dArr2;
        }
        double[] dArr3 = this.f36726c;
        int i4 = this.f36727d;
        this.f36727d = i4 + 1;
        dArr3[i4] = d3;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Double d3) {
        m29605f(i3, d3.doubleValue());
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d3) {
        addDouble(d3.doubleValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleArrayList)) {
            return super.equals(obj);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) obj;
        if (this.f36727d != doubleArrayList.f36727d) {
            return false;
        }
        double[] dArr = doubleArrayList.f36726c;
        for (int i3 = 0; i3 < this.f36727d; i3++) {
            if (Double.doubleToLongBits(this.f36726c[i3]) != Double.doubleToLongBits(dArr[i3])) {
                return false;
            }
        }
        return true;
    }

    public double getDouble(int i3) {
        m29606g(i3);
        return this.f36726c[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Double get(int i3) {
        return Double.valueOf(getDouble(i3));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM29752f = 1;
        for (int i3 = 0; i3 < this.f36727d; i3++) {
            iM29752f = (iM29752f * 31) + Internal.m29752f(Double.doubleToLongBits(this.f36726c[i3]));
        }
        return iM29752f;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Internal.DoubleList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f36727d) {
            return new DoubleArrayList(Arrays.copyOf(this.f36726c, i3), this.f36727d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double remove(int i3) {
        m29132b();
        m29606g(i3);
        double[] dArr = this.f36726c;
        double d3 = dArr[i3];
        int i4 = this.f36727d;
        if (i3 < i4 - 1) {
            System.arraycopy(dArr, i3 + 1, dArr, i3, (i4 - i3) - 1);
        }
        this.f36727d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d3);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Double set(int i3, Double d3) {
        return Double.valueOf(setDouble(i3, d3.doubleValue()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m29132b();
        for (int i3 = 0; i3 < this.f36727d; i3++) {
            if (obj.equals(Double.valueOf(this.f36726c[i3]))) {
                double[] dArr = this.f36726c;
                System.arraycopy(dArr, i3 + 1, dArr, i3, (this.f36727d - i3) - 1);
                this.f36727d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        m29132b();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f36726c;
        System.arraycopy(dArr, i4, dArr, i3, this.f36727d - i4);
        this.f36727d -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    public double setDouble(int i3, double d3) {
        m29132b();
        m29606g(i3);
        double[] dArr = this.f36726c;
        double d4 = dArr[i3];
        dArr[i3] = d3;
        return d4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36727d;
    }
}
