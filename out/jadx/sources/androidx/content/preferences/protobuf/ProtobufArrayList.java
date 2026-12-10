package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes13.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: f */
    private static final ProtobufArrayList f37017f;

    /* JADX INFO: renamed from: c */
    private Object[] f37018c;

    /* JADX INFO: renamed from: d */
    private int f37019d;

    static {
        ProtobufArrayList protobufArrayList = new ProtobufArrayList(new Object[0], 0);
        f37017f = protobufArrayList;
        protobufArrayList.makeImmutable();
    }

    private ProtobufArrayList(Object[] objArr, int i3) {
        this.f37018c = objArr;
        this.f37019d = i3;
    }

    /* JADX INFO: renamed from: d */
    private static Object[] m29943d(int i3) {
        return new Object[i3];
    }

    /* JADX INFO: renamed from: e */
    public static ProtobufArrayList m29944e() {
        return f37017f;
    }

    /* JADX INFO: renamed from: f */
    private void m29945f(int i3) {
        if (i3 < 0 || i3 >= this.f37019d) {
            throw new IndexOutOfBoundsException(m29946g(i3));
        }
    }

    /* JADX INFO: renamed from: g */
    private String m29946g(int i3) {
        return "Index:" + i3 + ", Size:" + this.f37019d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Object obj) {
        int i4;
        m29132b();
        if (i3 < 0 || i3 > (i4 = this.f37019d)) {
            throw new IndexOutOfBoundsException(m29946g(i3));
        }
        Object[] objArr = this.f37018c;
        if (i4 < objArr.length) {
            System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
        } else {
            Object[] objArrM29943d = m29943d(((i4 * 3) / 2) + 1);
            System.arraycopy(this.f37018c, 0, objArrM29943d, 0, i3);
            System.arraycopy(this.f37018c, i3, objArrM29943d, i3 + 1, this.f37019d - i3);
            this.f37018c = objArrM29943d;
        }
        this.f37018c[i3] = obj;
        this.f37019d++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m29132b();
        int i3 = this.f37019d;
        Object[] objArr = this.f37018c;
        if (i3 == objArr.length) {
            this.f37018c = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f37018c;
        int i4 = this.f37019d;
        this.f37019d = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i3) {
        m29945f(i3);
        return this.f37018c[i3];
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ProtobufArrayList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f37019d) {
            return new ProtobufArrayList(Arrays.copyOf(this.f37018c, i3), this.f37019d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object remove(int i3) {
        m29132b();
        m29945f(i3);
        Object[] objArr = this.f37018c;
        Object obj = objArr[i3];
        int i4 = this.f37019d;
        if (i3 < i4 - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (i4 - i3) - 1);
        }
        this.f37019d--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object set(int i3, Object obj) {
        m29132b();
        m29945f(i3);
        Object[] objArr = this.f37018c;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37019d;
    }
}
