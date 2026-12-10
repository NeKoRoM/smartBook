package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    private static final ProtobufArrayList f93929d = new ProtobufArrayList(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    private Object[] f93930b;

    /* JADX INFO: renamed from: c */
    private int f93931c;

    private ProtobufArrayList(Object[] objArr, int i3, boolean z2) {
        super(z2);
        this.f93930b = objArr;
        this.f93931c = i3;
    }

    /* JADX INFO: renamed from: a */
    private static Object[] m88558a(int i3) {
        return new Object[i3];
    }

    /* JADX INFO: renamed from: b */
    public static ProtobufArrayList m88559b() {
        return f93929d;
    }

    /* JADX INFO: renamed from: d */
    private void m88560d(int i3) {
        if (i3 < 0 || i3 >= this.f93931c) {
            throw new IndexOutOfBoundsException(m88561e(i3));
        }
    }

    /* JADX INFO: renamed from: e */
    private String m88561e(int i3) {
        return "Index:" + i3 + ", Size:" + this.f93931c;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i3, Object obj) {
        int i4;
        ensureIsMutable();
        if (i3 < 0 || i3 > (i4 = this.f93931c)) {
            throw new IndexOutOfBoundsException(m88561e(i3));
        }
        Object[] objArr = this.f93930b;
        if (i4 < objArr.length) {
            System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
        } else {
            Object[] objArrM88558a = m88558a(((i4 * 3) / 2) + 1);
            System.arraycopy(this.f93930b, 0, objArrM88558a, 0, i3);
            System.arraycopy(this.f93930b, i3, objArrM88558a, i3 + 1, this.f93931c - i3);
            this.f93930b = objArrM88558a;
        }
        this.f93930b[i3] = obj;
        this.f93931c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ensureIsMutable();
        int i3 = this.f93931c;
        Object[] objArr = this.f93930b;
        if (i3 == objArr.length) {
            this.f93930b = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f93930b;
        int i4 = this.f93931c;
        this.f93931c = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public ProtobufArrayList mutableCopyWithCapacity(int i3) {
        if (i3 >= this.f93931c) {
            return new ProtobufArrayList(Arrays.copyOf(this.f93930b, i3), this.f93931c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i3) {
        m88560d(i3);
        return this.f93930b[i3];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object remove(int i3) {
        ensureIsMutable();
        m88560d(i3);
        Object[] objArr = this.f93930b;
        Object obj = objArr[i3];
        int i4 = this.f93931c;
        if (i3 < i4 - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (i4 - i3) - 1);
        }
        this.f93931c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object set(int i3, Object obj) {
        ensureIsMutable();
        m88560d(i3);
        Object[] objArr = this.f93930b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f93931c;
    }
}
