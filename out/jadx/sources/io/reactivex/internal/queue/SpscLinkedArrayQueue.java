package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {

    /* JADX INFO: renamed from: k */
    static final int f174824k = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: l */
    private static final Object f174825l = new Object();

    /* JADX INFO: renamed from: c */
    int f174827c;

    /* JADX INFO: renamed from: d */
    long f174828d;

    /* JADX INFO: renamed from: f */
    final int f174829f;

    /* JADX INFO: renamed from: g */
    AtomicReferenceArray f174830g;

    /* JADX INFO: renamed from: h */
    final int f174831h;

    /* JADX INFO: renamed from: i */
    AtomicReferenceArray f174832i;

    /* JADX INFO: renamed from: b */
    final AtomicLong f174826b = new AtomicLong();

    /* JADX INFO: renamed from: j */
    final AtomicLong f174833j = new AtomicLong();

    public SpscLinkedArrayQueue(int i3) {
        int iM150490a = Pow2.m150490a(Math.max(8, i3));
        int i4 = iM150490a - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iM150490a + 1);
        this.f174830g = atomicReferenceArray;
        this.f174829f = i4;
        m150326a(iM150490a);
        this.f174832i = atomicReferenceArray;
        this.f174831h = i4;
        this.f174828d = iM150490a - 2;
        m150341v(0L);
    }

    /* JADX INFO: renamed from: a */
    private void m150326a(int i3) {
        this.f174827c = Math.min(i3 / 4, f174824k);
    }

    /* JADX INFO: renamed from: b */
    private static int m150327b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    private static int m150328c(long j3, int i3) {
        return m150327b(((int) j3) & i3);
    }

    /* JADX INFO: renamed from: d */
    private long m150329d() {
        return this.f174833j.get();
    }

    /* JADX INFO: renamed from: e */
    private long m150330e() {
        return this.f174826b.get();
    }

    /* JADX INFO: renamed from: f */
    private long m150331f() {
        return this.f174833j.get();
    }

    /* JADX INFO: renamed from: h */
    private static Object m150332h(AtomicReferenceArray atomicReferenceArray, int i3) {
        return atomicReferenceArray.get(i3);
    }

    /* JADX INFO: renamed from: i */
    private AtomicReferenceArray m150333i(AtomicReferenceArray atomicReferenceArray, int i3) {
        int iM150327b = m150327b(i3);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) m150332h(atomicReferenceArray, iM150327b);
        m150339t(atomicReferenceArray, iM150327b, null);
        return atomicReferenceArray2;
    }

    /* JADX INFO: renamed from: l */
    private long m150334l() {
        return this.f174826b.get();
    }

    /* JADX INFO: renamed from: n */
    private Object m150335n(AtomicReferenceArray atomicReferenceArray, long j3, int i3) {
        this.f174832i = atomicReferenceArray;
        return m150332h(atomicReferenceArray, m150328c(j3, i3));
    }

    /* JADX INFO: renamed from: o */
    private Object m150336o(AtomicReferenceArray atomicReferenceArray, long j3, int i3) {
        this.f174832i = atomicReferenceArray;
        int iM150328c = m150328c(j3, i3);
        Object objM150332h = m150332h(atomicReferenceArray, iM150328c);
        if (objM150332h != null) {
            m150339t(atomicReferenceArray, iM150328c, null);
            m150338s(j3 + 1);
        }
        return objM150332h;
    }

    /* JADX INFO: renamed from: q */
    private void m150337q(AtomicReferenceArray atomicReferenceArray, long j3, int i3, Object obj, long j4) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f174830g = atomicReferenceArray2;
        this.f174828d = (j4 + j3) - 1;
        m150339t(atomicReferenceArray2, i3, obj);
        m150340u(atomicReferenceArray, atomicReferenceArray2);
        m150339t(atomicReferenceArray, i3, f174825l);
        m150341v(j3 + 1);
    }

    /* JADX INFO: renamed from: s */
    private void m150338s(long j3) {
        this.f174833j.lazySet(j3);
    }

    /* JADX INFO: renamed from: t */
    private static void m150339t(AtomicReferenceArray atomicReferenceArray, int i3, Object obj) {
        atomicReferenceArray.lazySet(i3, obj);
    }

    /* JADX INFO: renamed from: u */
    private void m150340u(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        m150339t(atomicReferenceArray, m150327b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* JADX INFO: renamed from: v */
    private void m150341v(long j3) {
        this.f174826b.lazySet(j3);
    }

    /* JADX INFO: renamed from: w */
    private boolean m150342w(AtomicReferenceArray atomicReferenceArray, Object obj, long j3, int i3) {
        m150339t(atomicReferenceArray, i3, obj);
        m150341v(j3 + 1);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return m150334l() == m150331f();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f174830g;
        long jM150330e = m150330e();
        int i3 = this.f174829f;
        int iM150328c = m150328c(jM150330e, i3);
        if (jM150330e < this.f174828d) {
            return m150342w(atomicReferenceArray, obj, jM150330e, iM150328c);
        }
        long j3 = ((long) this.f174827c) + jM150330e;
        if (m150332h(atomicReferenceArray, m150328c(j3, i3)) == null) {
            this.f174828d = j3 - 1;
            return m150342w(atomicReferenceArray, obj, jM150330e, iM150328c);
        }
        if (m150332h(atomicReferenceArray, m150328c(1 + jM150330e, i3)) == null) {
            return m150342w(atomicReferenceArray, obj, jM150330e, iM150328c);
        }
        m150337q(atomicReferenceArray, jM150330e, iM150328c, obj, i3);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public boolean m150343p(Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f174830g;
        long jM150334l = m150334l();
        int i3 = this.f174829f;
        long j3 = 2 + jM150334l;
        if (m150332h(atomicReferenceArray, m150328c(j3, i3)) == null) {
            int iM150328c = m150328c(jM150334l, i3);
            m150339t(atomicReferenceArray, iM150328c + 1, obj2);
            m150339t(atomicReferenceArray, iM150328c, obj);
            m150341v(j3);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f174830g = atomicReferenceArray2;
        int iM150328c2 = m150328c(jM150334l, i3);
        m150339t(atomicReferenceArray2, iM150328c2 + 1, obj2);
        m150339t(atomicReferenceArray2, iM150328c2, obj);
        m150340u(atomicReferenceArray, atomicReferenceArray2);
        m150339t(atomicReferenceArray, iM150328c2, f174825l);
        m150341v(j3);
        return true;
    }

    public Object peek() {
        AtomicReferenceArray atomicReferenceArray = this.f174832i;
        long jM150329d = m150329d();
        int i3 = this.f174831h;
        Object objM150332h = m150332h(atomicReferenceArray, m150328c(jM150329d, i3));
        return objM150332h == f174825l ? m150335n(m150333i(atomicReferenceArray, i3 + 1), jM150329d, i3) : objM150332h;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f174832i;
        long jM150329d = m150329d();
        int i3 = this.f174831h;
        int iM150328c = m150328c(jM150329d, i3);
        Object objM150332h = m150332h(atomicReferenceArray, iM150328c);
        boolean z2 = objM150332h == f174825l;
        if (objM150332h == null || z2) {
            if (z2) {
                return m150336o(m150333i(atomicReferenceArray, i3 + 1), jM150329d, i3);
            }
            return null;
        }
        m150339t(atomicReferenceArray, iM150328c, null);
        m150338s(jM150329d + 1);
        return objM150332h;
    }

    /* JADX INFO: renamed from: r */
    public int m150344r() {
        long jM150331f = m150331f();
        while (true) {
            long jM150334l = m150334l();
            long jM150331f2 = m150331f();
            if (jM150331f == jM150331f2) {
                return (int) (jM150334l - jM150331f2);
            }
            jM150331f = jM150331f2;
        }
    }
}
