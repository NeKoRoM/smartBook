package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class ObjectBuffer {

    /* JADX INFO: renamed from: a */
    private LinkedNode f71557a;

    /* JADX INFO: renamed from: b */
    private LinkedNode f71558b;

    /* JADX INFO: renamed from: c */
    private int f71559c;

    /* JADX INFO: renamed from: d */
    private Object[] f71560d;

    /* JADX INFO: renamed from: a */
    protected final void m65606a(Object obj, int i3, Object[] objArr, int i4) {
        int i5 = 0;
        for (LinkedNode linkedNodeM65601b = this.f71557a; linkedNodeM65601b != null; linkedNodeM65601b = linkedNodeM65601b.m65601b()) {
            Object[] objArr2 = (Object[]) linkedNodeM65601b.m65602c();
            int length = objArr2.length;
            System.arraycopy(objArr2, 0, obj, i5, length);
            i5 += length;
        }
        System.arraycopy(objArr, 0, obj, i5, i4);
        int i6 = i5 + i4;
        if (i6 == i3) {
            return;
        }
        throw new IllegalStateException("Should have gotten " + i3 + " entries, got " + i6);
    }

    /* JADX INFO: renamed from: b */
    protected void m65607b() {
        LinkedNode linkedNode = this.f71558b;
        if (linkedNode != null) {
            this.f71560d = (Object[]) linkedNode.m65602c();
        }
        this.f71558b = null;
        this.f71557a = null;
        this.f71559c = 0;
    }

    /* JADX INFO: renamed from: c */
    public Object[] m65608c(Object[] objArr) {
        LinkedNode linkedNode = new LinkedNode(objArr, null);
        if (this.f71557a == null) {
            this.f71558b = linkedNode;
            this.f71557a = linkedNode;
        } else {
            this.f71558b.m65600a(linkedNode);
            this.f71558b = linkedNode;
        }
        int length = objArr.length;
        this.f71559c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    /* JADX INFO: renamed from: d */
    public int m65609d() {
        return this.f71559c;
    }

    /* JADX INFO: renamed from: e */
    public void m65610e(Object[] objArr, int i3, List list) {
        int i4;
        LinkedNode linkedNodeM65601b = this.f71557a;
        while (true) {
            i4 = 0;
            if (linkedNodeM65601b == null) {
                break;
            }
            Object[] objArr2 = (Object[]) linkedNodeM65601b.m65602c();
            int length = objArr2.length;
            while (i4 < length) {
                list.add(objArr2[i4]);
                i4++;
            }
            linkedNodeM65601b = linkedNodeM65601b.m65601b();
        }
        while (i4 < i3) {
            list.add(objArr[i4]);
            i4++;
        }
        m65607b();
    }

    /* JADX INFO: renamed from: f */
    public Object[] m65611f(Object[] objArr, int i3) {
        int i4 = this.f71559c + i3;
        Object[] objArr2 = new Object[i4];
        m65606a(objArr2, i4, objArr, i3);
        m65607b();
        return objArr2;
    }

    /* JADX INFO: renamed from: g */
    public Object[] m65612g(Object[] objArr, int i3, Class cls) {
        int i4 = this.f71559c + i3;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) cls, i4);
        m65606a(objArr2, i4, objArr, i3);
        m65607b();
        return objArr2;
    }

    /* JADX INFO: renamed from: h */
    public int m65613h() {
        Object[] objArr = this.f71560d;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* JADX INFO: renamed from: i */
    public Object[] m65614i() {
        m65607b();
        Object[] objArr = this.f71560d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f71560d = objArr2;
        return objArr2;
    }

    /* JADX INFO: renamed from: j */
    public Object[] m65615j(Object[] objArr, int i3) {
        m65607b();
        Object[] objArr2 = this.f71560d;
        if (objArr2 == null || objArr2.length < i3) {
            this.f71560d = new Object[Math.max(12, i3)];
        }
        System.arraycopy(objArr, 0, this.f71560d, 0, i3);
        return this.f71560d;
    }
}
