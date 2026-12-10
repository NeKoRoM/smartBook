package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: f */
    private static final FloatArrayList f36866f;

    /* JADX INFO: renamed from: c */
    private float[] f36867c;

    /* JADX INFO: renamed from: d */
    private int f36868d;

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        f36866f = floatArrayList;
        floatArrayList.makeImmutable();
    }

    private FloatArrayList(float[] fArr, int i3) {
        this.f36867c = fArr;
        this.f36868d = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m29688f(int i3, float f3) {
        int i4;
        m29132b();
        if (i3 < 0 || i3 > (i4 = this.f36868d)) {
            throw new IndexOutOfBoundsException(m29690j(i3));
        }
        float[] fArr = this.f36867c;
        if (i4 < fArr.length) {
            System.arraycopy(fArr, i3, fArr, i3 + 1, i4 - i3);
        } else {
            float[] fArr2 = new float[((i4 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i3);
            System.arraycopy(this.f36867c, i3, fArr2, i3 + 1, this.f36868d - i3);
            this.f36867c = fArr2;
        }
        this.f36867c[i3] = f3;
        this.f36868d++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: g */
    private void m29689g(int i3) {
        if (i3 < 0 || i3 >= this.f36868d) {
            throw new IndexOutOfBoundsException(m29690j(i3));
        }
    }

    /* JADX INFO: renamed from: j */
    private String m29690j(int i3) {
        return "Index:" + i3 + ", Size:" + this.f36868d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m29132b();
        Internal.m29747a(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i3 = floatArrayList.f36868d;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f36868d;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        float[] fArr = this.f36867c;
        if (i5 > fArr.length) {
            this.f36867c = Arrays.copyOf(fArr, i5);
        }
        System.arraycopy(floatArrayList.f36867c, 0, this.f36867c, this.f36868d, floatArrayList.f36868d);
        this.f36868d = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addFloat(float f3) {
        m29132b();
        int i3 = this.f36868d;
        float[] fArr = this.f36867c;
        if (i3 == fArr.length) {
            float[] fArr2 = new float[((i3 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i3);
            this.f36867c = fArr2;
        }
        float[] fArr3 = this.f36867c;
        int i4 = this.f36868d;
        this.f36868d = i4 + 1;
        fArr3[i4] = f3;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Float f3) {
        m29688f(i3, f3.floatValue());
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f3) {
        addFloat(f3.floatValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.f36868d != floatArrayList.f36868d) {
            return false;
        }
        float[] fArr = floatArrayList.f36867c;
        for (int i3 = 0; i3 < this.f36868d; i3++) {
            if (Float.floatToIntBits(this.f36867c[i3]) != Float.floatToIntBits(fArr[i3])) {
                return false;
            }
        }
        return true;
    }

    public float getFloat(int i3) {
        m29689g(i3);
        return this.f36867c[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Float get(int i3) {
        return Float.valueOf(getFloat(i3));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i3 = 0; i3 < this.f36868d; i3++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f36867c[i3]);
        }
        return iFloatToIntBits;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Internal.FloatList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f36868d) {
            return new FloatArrayList(Arrays.copyOf(this.f36867c, i3), this.f36868d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float remove(int i3) {
        m29132b();
        m29689g(i3);
        float[] fArr = this.f36867c;
        float f3 = fArr[i3];
        int i4 = this.f36868d;
        if (i3 < i4 - 1) {
            System.arraycopy(fArr, i3 + 1, fArr, i3, (i4 - i3) - 1);
        }
        this.f36868d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f3);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Float set(int i3, Float f3) {
        return Float.valueOf(setFloat(i3, f3.floatValue()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m29132b();
        for (int i3 = 0; i3 < this.f36868d; i3++) {
            if (obj.equals(Float.valueOf(this.f36867c[i3]))) {
                float[] fArr = this.f36867c;
                System.arraycopy(fArr, i3 + 1, fArr, i3, (this.f36868d - i3) - 1);
                this.f36868d--;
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
        float[] fArr = this.f36867c;
        System.arraycopy(fArr, i4, fArr, i3, this.f36868d - i4);
        this.f36868d -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    public float setFloat(int i3, float f3) {
        m29132b();
        m29689g(i3);
        float[] fArr = this.f36867c;
        float f4 = fArr[i3];
        fArr[i3] = f3;
        return f4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36868d;
    }
}
