package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d */
    private static final FloatArrayList f93835d = new FloatArrayList(new float[0], 0, false);

    /* JADX INFO: renamed from: b */
    private float[] f93836b;

    /* JADX INFO: renamed from: c */
    private int f93837c;

    FloatArrayList() {
        this(new float[10], 0, true);
    }

    private FloatArrayList(float[] fArr, int i3, boolean z2) {
        super(z2);
        this.f93836b = fArr;
        this.f93837c = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m88391d(int i3, float f3) {
        int i4;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i4 = this.f93837c)) {
            throw new IndexOutOfBoundsException(m88394h(i3));
        }
        float[] fArr = this.f93836b;
        if (i4 < fArr.length) {
            System.arraycopy(fArr, i3, fArr, i3 + 1, i4 - i3);
        } else {
            float[] fArr2 = new float[((i4 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i3);
            System.arraycopy(this.f93836b, i3, fArr2, i3 + 1, this.f93837c - i3);
            this.f93836b = fArr2;
        }
        this.f93836b[i3] = f3;
        this.f93837c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public static FloatArrayList m88392e() {
        return f93835d;
    }

    /* JADX INFO: renamed from: f */
    private void m88393f(int i3) {
        if (i3 < 0 || i3 >= this.f93837c) {
            throw new IndexOutOfBoundsException(m88394h(i3));
        }
    }

    /* JADX INFO: renamed from: h */
    private String m88394h(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93837c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Float f3) {
        m88391d(i3, f3.floatValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i3 = floatArrayList.f93837c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f93837c;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        float[] fArr = this.f93836b;
        if (i5 > fArr.length) {
            this.f93836b = Arrays.copyOf(fArr, i5);
        }
        System.arraycopy(floatArrayList.f93836b, 0, this.f93836b, this.f93837c, floatArrayList.f93837c);
        this.f93837c = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public void addFloat(float f3) {
        ensureIsMutable();
        int i3 = this.f93837c;
        float[] fArr = this.f93836b;
        if (i3 == fArr.length) {
            float[] fArr2 = new float[((i3 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i3);
            this.f93836b = fArr2;
        }
        float[] fArr3 = this.f93836b;
        int i4 = this.f93837c;
        this.f93837c = i4 + 1;
        fArr3[i4] = f3;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f3) {
        addFloat(f3.floatValue());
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
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.f93837c != floatArrayList.f93837c) {
            return false;
        }
        float[] fArr = floatArrayList.f93836b;
        for (int i3 = 0; i3 < this.f93837c; i3++) {
            if (Float.floatToIntBits(this.f93836b[i3]) != Float.floatToIntBits(fArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Float get(int i3) {
        return Float.valueOf(getFloat(i3));
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float getFloat(int i3) {
        m88393f(i3);
        return this.f93836b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i3 = 0; i3 < this.f93837c; i3++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f93836b[i3]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f93836b[i3] == fFloatValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float remove(int i3) {
        ensureIsMutable();
        m88393f(i3);
        float[] fArr = this.f93836b;
        float f3 = fArr[i3];
        int i4 = this.f93837c;
        if (i3 < i4 - 1) {
            System.arraycopy(fArr, i3 + 1, fArr, i3, (i4 - i3) - 1);
        }
        this.f93837c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f3);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float set(int i3, Float f3) {
        return Float.valueOf(setFloat(i3, f3.floatValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i3) {
        if (i3 >= this.f93837c) {
            return new FloatArrayList(Arrays.copyOf(this.f93836b, i3), this.f93837c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i3, int i4) {
        ensureIsMutable();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f93836b;
        System.arraycopy(fArr, i4, fArr, i3, this.f93837c - i4);
        this.f93837c -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float setFloat(int i3, float f3) {
        ensureIsMutable();
        m88393f(i3);
        float[] fArr = this.f93836b;
        float f4 = fArr[i3];
        fArr[i3] = f3;
        return f4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93837c;
    }
}
