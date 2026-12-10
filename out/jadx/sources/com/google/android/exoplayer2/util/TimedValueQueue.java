package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class TimedValueQueue<V> {

    /* JADX INFO: renamed from: a */
    private long[] f80609a;

    /* JADX INFO: renamed from: b */
    private Object[] f80610b;

    /* JADX INFO: renamed from: c */
    private int f80611c;

    /* JADX INFO: renamed from: d */
    private int f80612d;

    public TimedValueQueue() {
        this(10);
    }

    public TimedValueQueue(int i3) {
        this.f80609a = new long[i3];
        this.f80610b = m73928f(i3);
    }

    /* JADX INFO: renamed from: b */
    private void m73925b(long j3, Object obj) {
        int i3 = this.f80611c;
        int i4 = this.f80612d;
        Object[] objArr = this.f80610b;
        int length = (i3 + i4) % objArr.length;
        this.f80609a[length] = j3;
        objArr[length] = obj;
        this.f80612d = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    private void m73926d(long j3) {
        int i3 = this.f80612d;
        if (i3 > 0) {
            if (j3 <= this.f80609a[((this.f80611c + i3) - 1) % this.f80610b.length]) {
                m73932c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m73927e() {
        int length = this.f80610b.length;
        if (this.f80612d < length) {
            return;
        }
        int i3 = length * 2;
        long[] jArr = new long[i3];
        Object[] objArrM73928f = m73928f(i3);
        int i4 = this.f80611c;
        int i5 = length - i4;
        System.arraycopy(this.f80609a, i4, jArr, 0, i5);
        System.arraycopy(this.f80610b, this.f80611c, objArrM73928f, 0, i5);
        int i6 = this.f80611c;
        if (i6 > 0) {
            System.arraycopy(this.f80609a, 0, jArr, i5, i6);
            System.arraycopy(this.f80610b, 0, objArrM73928f, i5, this.f80611c);
        }
        this.f80609a = jArr;
        this.f80610b = objArrM73928f;
        this.f80611c = 0;
    }

    /* JADX INFO: renamed from: f */
    private static Object[] m73928f(int i3) {
        return new Object[i3];
    }

    /* JADX INFO: renamed from: h */
    private Object m73929h(long j3, boolean z2) {
        Object objM73930k = null;
        long j4 = Long.MAX_VALUE;
        while (this.f80612d > 0) {
            long j5 = j3 - this.f80609a[this.f80611c];
            if (j5 < 0 && (z2 || (-j5) >= j4)) {
                break;
            }
            objM73930k = m73930k();
            j4 = j5;
        }
        return objM73930k;
    }

    /* JADX INFO: renamed from: k */
    private Object m73930k() {
        Assertions.m73588g(this.f80612d > 0);
        Object[] objArr = this.f80610b;
        int i3 = this.f80611c;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f80611c = (i3 + 1) % objArr.length;
        this.f80612d--;
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m73931a(long j3, Object obj) {
        m73926d(j3);
        m73927e();
        m73925b(j3, obj);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m73932c() {
        this.f80611c = 0;
        this.f80612d = 0;
        Arrays.fill(this.f80610b, (Object) null);
    }

    /* JADX INFO: renamed from: g */
    public synchronized Object m73933g(long j3) {
        return m73929h(j3, false);
    }

    /* JADX INFO: renamed from: i */
    public synchronized Object m73934i() {
        return this.f80612d == 0 ? null : m73930k();
    }

    /* JADX INFO: renamed from: j */
    public synchronized Object m73935j(long j3) {
        return m73929h(j3, true);
    }

    /* JADX INFO: renamed from: l */
    public synchronized int m73936l() {
        return this.f80612d;
    }
}
