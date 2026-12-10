package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: f */
    private static final IntArrayList f36893f;

    /* JADX INFO: renamed from: c */
    private int[] f36894c;

    /* JADX INFO: renamed from: d */
    private int f36895d;

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        f36893f = intArrayList;
        intArrayList.makeImmutable();
    }

    private IntArrayList(int[] iArr, int i3) {
        this.f36894c = iArr;
        this.f36895d = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m29738f(int i3, int i4) {
        int i5;
        m29132b();
        if (i3 < 0 || i3 > (i5 = this.f36895d)) {
            throw new IndexOutOfBoundsException(m29740j(i3));
        }
        int[] iArr = this.f36894c;
        if (i5 < iArr.length) {
            System.arraycopy(iArr, i3, iArr, i3 + 1, i5 - i3);
        } else {
            int[] iArr2 = new int[((i5 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            System.arraycopy(this.f36894c, i3, iArr2, i3 + 1, this.f36895d - i3);
            this.f36894c = iArr2;
        }
        this.f36894c[i3] = i4;
        this.f36895d++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: g */
    private void m29739g(int i3) {
        if (i3 < 0 || i3 >= this.f36895d) {
            throw new IndexOutOfBoundsException(m29740j(i3));
        }
    }

    /* JADX INFO: renamed from: j */
    private String m29740j(int i3) {
        return "Index:" + i3 + ", Size:" + this.f36895d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m29132b();
        Internal.m29747a(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i3 = intArrayList.f36895d;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f36895d;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        int[] iArr = this.f36894c;
        if (i5 > iArr.length) {
            this.f36894c = Arrays.copyOf(iArr, i5);
        }
        System.arraycopy(intArrayList.f36894c, 0, this.f36894c, this.f36895d, intArrayList.f36895d);
        this.f36895d = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addInt(int i3) {
        m29132b();
        int i4 = this.f36895d;
        int[] iArr = this.f36894c;
        if (i4 == iArr.length) {
            int[] iArr2 = new int[((i4 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.f36894c = iArr2;
        }
        int[] iArr3 = this.f36894c;
        int i5 = this.f36895d;
        this.f36895d = i5 + 1;
        iArr3[i5] = i3;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Integer num) {
        m29738f(i3, num.intValue());
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.f36895d != intArrayList.f36895d) {
            return false;
        }
        int[] iArr = intArrayList.f36894c;
        for (int i3 = 0; i3 < this.f36895d; i3++) {
            if (this.f36894c[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public int getInt(int i3) {
        m29739g(i3);
        return this.f36894c[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i3) {
        return Integer.valueOf(getInt(i3));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.f36895d; i4++) {
            i3 = (i3 * 31) + this.f36894c[i4];
        }
        return i3;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Internal.IntList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f36895d) {
            return new IntArrayList(Arrays.copyOf(this.f36894c, i3), this.f36895d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i3) {
        m29132b();
        m29739g(i3);
        int[] iArr = this.f36894c;
        int i4 = iArr[i3];
        int i5 = this.f36895d;
        if (i3 < i5 - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (i5 - i3) - 1);
        }
        this.f36895d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i4);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer set(int i3, Integer num) {
        return Integer.valueOf(setInt(i3, num.intValue()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m29132b();
        for (int i3 = 0; i3 < this.f36895d; i3++) {
            if (obj.equals(Integer.valueOf(this.f36894c[i3]))) {
                int[] iArr = this.f36894c;
                System.arraycopy(iArr, i3 + 1, iArr, i3, (this.f36895d - i3) - 1);
                this.f36895d--;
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
        int[] iArr = this.f36894c;
        System.arraycopy(iArr, i4, iArr, i3, this.f36895d - i4);
        this.f36895d -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    public int setInt(int i3, int i4) {
        m29132b();
        m29739g(i3);
        int[] iArr = this.f36894c;
        int i5 = iArr[i3];
        iArr[i3] = i4;
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36895d;
    }
}
