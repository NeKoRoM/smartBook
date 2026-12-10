package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes13.dex */
final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: f */
    private static final BooleanArrayList f36618f;

    /* JADX INFO: renamed from: c */
    private boolean[] f36619c;

    /* JADX INFO: renamed from: d */
    private int f36620d;

    static {
        BooleanArrayList booleanArrayList = new BooleanArrayList(new boolean[0], 0);
        f36618f = booleanArrayList;
        booleanArrayList.makeImmutable();
    }

    private BooleanArrayList(boolean[] zArr, int i3) {
        this.f36619c = zArr;
        this.f36620d = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m29325f(int i3, boolean z2) {
        int i4;
        m29132b();
        if (i3 < 0 || i3 > (i4 = this.f36620d)) {
            throw new IndexOutOfBoundsException(m29327j(i3));
        }
        boolean[] zArr = this.f36619c;
        if (i4 < zArr.length) {
            System.arraycopy(zArr, i3, zArr, i3 + 1, i4 - i3);
        } else {
            boolean[] zArr2 = new boolean[((i4 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i3);
            System.arraycopy(this.f36619c, i3, zArr2, i3 + 1, this.f36620d - i3);
            this.f36619c = zArr2;
        }
        this.f36619c[i3] = z2;
        this.f36620d++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: g */
    private void m29326g(int i3) {
        if (i3 < 0 || i3 >= this.f36620d) {
            throw new IndexOutOfBoundsException(m29327j(i3));
        }
    }

    /* JADX INFO: renamed from: j */
    private String m29327j(int i3) {
        return "Index:" + i3 + ", Size:" + this.f36620d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m29132b();
        Internal.m29747a(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i3 = booleanArrayList.f36620d;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f36620d;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        boolean[] zArr = this.f36619c;
        if (i5 > zArr.length) {
            this.f36619c = Arrays.copyOf(zArr, i5);
        }
        System.arraycopy(booleanArrayList.f36619c, 0, this.f36619c, this.f36620d, booleanArrayList.f36620d);
        this.f36620d = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addBoolean(boolean z2) {
        m29132b();
        int i3 = this.f36620d;
        boolean[] zArr = this.f36619c;
        if (i3 == zArr.length) {
            boolean[] zArr2 = new boolean[((i3 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i3);
            this.f36619c = zArr2;
        }
        boolean[] zArr3 = this.f36619c;
        int i4 = this.f36620d;
        this.f36620d = i4 + 1;
        zArr3[i4] = z2;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Boolean bool) {
        m29325f(i3, bool.booleanValue());
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.f36620d != booleanArrayList.f36620d) {
            return false;
        }
        boolean[] zArr = booleanArrayList.f36619c;
        for (int i3 = 0; i3 < this.f36620d; i3++) {
            if (this.f36619c[i3] != zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public boolean getBoolean(int i3) {
        m29326g(i3);
        return this.f36619c[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i3) {
        return Boolean.valueOf(getBoolean(i3));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM29749c = 1;
        for (int i3 = 0; i3 < this.f36620d; i3++) {
            iM29749c = (iM29749c * 31) + Internal.m29749c(this.f36619c[i3]);
        }
        return iM29749c;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Internal.BooleanList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f36620d) {
            return new BooleanArrayList(Arrays.copyOf(this.f36619c, i3), this.f36620d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i3) {
        m29132b();
        m29326g(i3);
        boolean[] zArr = this.f36619c;
        boolean z2 = zArr[i3];
        int i4 = this.f36620d;
        if (i3 < i4 - 1) {
            System.arraycopy(zArr, i3 + 1, zArr, i3, (i4 - i3) - 1);
        }
        this.f36620d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i3, Boolean bool) {
        return Boolean.valueOf(setBoolean(i3, bool.booleanValue()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m29132b();
        for (int i3 = 0; i3 < this.f36620d; i3++) {
            if (obj.equals(Boolean.valueOf(this.f36619c[i3]))) {
                boolean[] zArr = this.f36619c;
                System.arraycopy(zArr, i3 + 1, zArr, i3, (this.f36620d - i3) - 1);
                this.f36620d--;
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
        boolean[] zArr = this.f36619c;
        System.arraycopy(zArr, i4, zArr, i3, this.f36620d - i4);
        this.f36620d -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    public boolean setBoolean(int i3, boolean z2) {
        m29132b();
        m29326g(i3);
        boolean[] zArr = this.f36619c;
        boolean z3 = zArr[i3];
        zArr[i3] = z2;
        return z3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36620d;
    }
}
