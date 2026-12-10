package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class TimedValueQueue<V> {

    /* JADX INFO: renamed from: a */
    private long[] f39935a;

    /* JADX INFO: renamed from: b */
    private Object[] f39936b;

    /* JADX INFO: renamed from: c */
    private int f39937c;

    /* JADX INFO: renamed from: d */
    private int f39938d;

    public TimedValueQueue() {
        this(10);
    }

    public TimedValueQueue(int i3) {
        this.f39935a = new long[i3];
        this.f39936b = m32893f(i3);
    }

    /* JADX INFO: renamed from: b */
    private void m32890b(long j3, Object obj) {
        int i3 = this.f39937c;
        int i4 = this.f39938d;
        Object[] objArr = this.f39936b;
        int length = (i3 + i4) % objArr.length;
        this.f39935a[length] = j3;
        objArr[length] = obj;
        this.f39938d = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    private void m32891d(long j3) {
        int i3 = this.f39938d;
        if (i3 > 0) {
            if (j3 <= this.f39935a[((this.f39937c + i3) - 1) % this.f39936b.length]) {
                m32897c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m32892e() {
        int length = this.f39936b.length;
        if (this.f39938d < length) {
            return;
        }
        int i3 = length * 2;
        long[] jArr = new long[i3];
        Object[] objArrM32893f = m32893f(i3);
        int i4 = this.f39937c;
        int i5 = length - i4;
        System.arraycopy(this.f39935a, i4, jArr, 0, i5);
        System.arraycopy(this.f39936b, this.f39937c, objArrM32893f, 0, i5);
        int i6 = this.f39937c;
        if (i6 > 0) {
            System.arraycopy(this.f39935a, 0, jArr, i5, i6);
            System.arraycopy(this.f39936b, 0, objArrM32893f, i5, this.f39937c);
        }
        this.f39935a = jArr;
        this.f39936b = objArrM32893f;
        this.f39937c = 0;
    }

    /* JADX INFO: renamed from: f */
    private static Object[] m32893f(int i3) {
        return new Object[i3];
    }

    /* JADX INFO: renamed from: h */
    private Object m32894h(long j3, boolean z2) {
        Object objM32895k = null;
        long j4 = Long.MAX_VALUE;
        while (this.f39938d > 0) {
            long j5 = j3 - this.f39935a[this.f39937c];
            if (j5 < 0 && (z2 || (-j5) >= j4)) {
                break;
            }
            objM32895k = m32895k();
            j4 = j5;
        }
        return objM32895k;
    }

    /* JADX INFO: renamed from: k */
    private Object m32895k() {
        Assertions.m32646g(this.f39938d > 0);
        Object[] objArr = this.f39936b;
        int i3 = this.f39937c;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.f39937c = (i3 + 1) % objArr.length;
        this.f39938d--;
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m32896a(long j3, Object obj) {
        m32891d(j3);
        m32892e();
        m32890b(j3, obj);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m32897c() {
        this.f39937c = 0;
        this.f39938d = 0;
        Arrays.fill(this.f39936b, (Object) null);
    }

    /* JADX INFO: renamed from: g */
    public synchronized Object m32898g(long j3) {
        return m32894h(j3, false);
    }

    /* JADX INFO: renamed from: i */
    public synchronized Object m32899i() {
        return this.f39938d == 0 ? null : m32895k();
    }

    /* JADX INFO: renamed from: j */
    public synchronized Object m32900j(long j3) {
        return m32894h(j3, true);
    }

    /* JADX INFO: renamed from: l */
    public synchronized int m32901l() {
        return this.f39938d;
    }
}
