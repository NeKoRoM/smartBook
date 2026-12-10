package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: f */
    private static final LongArrayList f36954f;

    /* JADX INFO: renamed from: c */
    private long[] f36955c;

    /* JADX INFO: renamed from: d */
    private int f36956d;

    static {
        LongArrayList longArrayList = new LongArrayList(new long[0], 0);
        f36954f = longArrayList;
        longArrayList.makeImmutable();
    }

    private LongArrayList(long[] jArr, int i3) {
        this.f36955c = jArr;
        this.f36956d = i3;
    }

    /* JADX INFO: renamed from: f */
    private void m29821f(int i3, long j3) {
        int i4;
        m29132b();
        if (i3 < 0 || i3 > (i4 = this.f36956d)) {
            throw new IndexOutOfBoundsException(m29823j(i3));
        }
        long[] jArr = this.f36955c;
        if (i4 < jArr.length) {
            System.arraycopy(jArr, i3, jArr, i3 + 1, i4 - i3);
        } else {
            long[] jArr2 = new long[((i4 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i3);
            System.arraycopy(this.f36955c, i3, jArr2, i3 + 1, this.f36956d - i3);
            this.f36955c = jArr2;
        }
        this.f36955c[i3] = j3;
        this.f36956d++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: g */
    private void m29822g(int i3) {
        if (i3 < 0 || i3 >= this.f36956d) {
            throw new IndexOutOfBoundsException(m29823j(i3));
        }
    }

    /* JADX INFO: renamed from: j */
    private String m29823j(int i3) {
        return "Index:" + i3 + ", Size:" + this.f36956d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m29132b();
        Internal.m29747a(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i3 = longArrayList.f36956d;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f36956d;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        long[] jArr = this.f36955c;
        if (i5 > jArr.length) {
            this.f36955c = Arrays.copyOf(jArr, i5);
        }
        System.arraycopy(longArrayList.f36955c, 0, this.f36955c, this.f36956d, longArrayList.f36956d);
        this.f36956d = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    public void addLong(long j3) {
        m29132b();
        int i3 = this.f36956d;
        long[] jArr = this.f36955c;
        if (i3 == jArr.length) {
            long[] jArr2 = new long[((i3 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i3);
            this.f36955c = jArr2;
        }
        long[] jArr3 = this.f36955c;
        int i4 = this.f36956d;
        this.f36956d = i4 + 1;
        jArr3[i4] = j3;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(int i3, Long l2) {
        m29821f(i3, l2.longValue());
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l2) {
        addLong(l2.longValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.f36956d != longArrayList.f36956d) {
            return false;
        }
        long[] jArr = longArrayList.f36955c;
        for (int i3 = 0; i3 < this.f36956d; i3++) {
            if (this.f36955c[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public long getLong(int i3) {
        m29822g(i3);
        return this.f36955c[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Long get(int i3) {
        return Long.valueOf(getLong(i3));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM29752f = 1;
        for (int i3 = 0; i3 < this.f36956d; i3++) {
            iM29752f = (iM29752f * 31) + Internal.m29752f(this.f36955c[i3]);
        }
        return iM29752f;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Internal.LongList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f36956d) {
            return new LongArrayList(Arrays.copyOf(this.f36955c, i3), this.f36956d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long remove(int i3) {
        m29132b();
        m29822g(i3);
        long[] jArr = this.f36955c;
        long j3 = jArr[i3];
        int i4 = this.f36956d;
        if (i3 < i4 - 1) {
            System.arraycopy(jArr, i3 + 1, jArr, i3, (i4 - i3) - 1);
        }
        this.f36956d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j3);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Long set(int i3, Long l2) {
        return Long.valueOf(setLong(i3, l2.longValue()));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m29132b();
        for (int i3 = 0; i3 < this.f36956d; i3++) {
            if (obj.equals(Long.valueOf(this.f36955c[i3]))) {
                long[] jArr = this.f36955c;
                System.arraycopy(jArr, i3 + 1, jArr, i3, (this.f36956d - i3) - 1);
                this.f36956d--;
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
        long[] jArr = this.f36955c;
        System.arraycopy(jArr, i4, jArr, i3, this.f36956d - i4);
        this.f36956d -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    public long setLong(int i3, long j3) {
        m29132b();
        m29822g(i3);
        long[] jArr = this.f36955c;
        long j4 = jArr[i3];
        jArr[i3] = j3;
        return j4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36956d;
    }
}
