package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.eo */
/* JADX INFO: loaded from: classes11.dex */
public final class C4333eo {

    /* JADX INFO: renamed from: a */
    private long[] f54282a;

    /* JADX INFO: renamed from: b */
    private Object[] f54283b;

    /* JADX INFO: renamed from: c */
    private int f54284c;

    /* JADX INFO: renamed from: d */
    private int f54285d;

    public C4333eo() {
        this(10);
    }

    public C4333eo(int i3) {
        this.f54282a = new long[i3];
        this.f54283b = m47673a(i3);
    }

    /* JADX INFO: renamed from: a */
    private Object m47671a(long j3, boolean z2) {
        Object objM47676d = null;
        long j4 = Long.MAX_VALUE;
        while (this.f54285d > 0) {
            long j5 = j3 - this.f54282a[this.f54284c];
            if (j5 < 0 && (z2 || (-j5) >= j4)) {
                break;
            }
            objM47676d = m47676d();
            j4 = j5;
        }
        return objM47676d;
    }

    /* JADX INFO: renamed from: a */
    private void m47672a(long j3) {
        int i3 = this.f54285d;
        if (i3 > 0) {
            if (j3 <= this.f54282a[((this.f54284c + i3) - 1) % this.f54283b.length]) {
                m47677a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object[] m47673a(int i3) {
        return new Object[i3];
    }

    /* JADX INFO: renamed from: b */
    private void m47674b() {
        int length = this.f54283b.length;
        if (this.f54285d < length) {
            return;
        }
        int i3 = length * 2;
        long[] jArr = new long[i3];
        Object[] objArrM47673a = m47673a(i3);
        int i4 = this.f54284c;
        int i5 = length - i4;
        System.arraycopy(this.f54282a, i4, jArr, 0, i5);
        System.arraycopy(this.f54283b, this.f54284c, objArrM47673a, 0, i5);
        int i6 = this.f54284c;
        if (i6 > 0) {
            System.arraycopy(this.f54282a, 0, jArr, i5, i6);
            System.arraycopy(this.f54283b, 0, objArrM47673a, i5, this.f54284c);
        }
        this.f54282a = jArr;
        this.f54283b = objArrM47673a;
        this.f54284c = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m47675b(long j3, Object obj) {
        int i3 = this.f54284c;
        int i4 = this.f54285d;
        Object[] objArr = this.f54283b;
        int length = (i3 + i4) % objArr.length;
        this.f54282a[length] = j3;
        objArr[length] = obj;
        this.f54285d = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    private Object m47676d() {
        AbstractC4198b1.m46369b(this.f54285d > 0);
        Object[] objArr = this.f54283b;
        int i3 = this.f54284c;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f54284c = (i3 + 1) % objArr.length;
        this.f54285d--;
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m47677a() {
        this.f54284c = 0;
        this.f54285d = 0;
        Arrays.fill(this.f54283b, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m47678a(long j3, Object obj) {
        m47672a(j3);
        m47674b();
        m47675b(j3, obj);
    }

    /* JADX INFO: renamed from: b */
    public synchronized Object m47679b(long j3) {
        return m47671a(j3, false);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Object m47680c() {
        return this.f54285d == 0 ? null : m47676d();
    }

    /* JADX INFO: renamed from: c */
    public synchronized Object m47681c(long j3) {
        return m47671a(j3, true);
    }

    /* JADX INFO: renamed from: e */
    public synchronized int m47682e() {
        return this.f54285d;
    }
}
