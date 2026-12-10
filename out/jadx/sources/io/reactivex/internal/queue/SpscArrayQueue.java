package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes8.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements SimplePlainQueue<E> {

    /* JADX INFO: renamed from: h */
    private static final Integer f174818h = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: b */
    final int f174819b;

    /* JADX INFO: renamed from: c */
    final AtomicLong f174820c;

    /* JADX INFO: renamed from: d */
    long f174821d;

    /* JADX INFO: renamed from: f */
    final AtomicLong f174822f;

    /* JADX INFO: renamed from: g */
    final int f174823g;

    public SpscArrayQueue(int i3) {
        super(Pow2.m150490a(i3));
        this.f174819b = length() - 1;
        this.f174820c = new AtomicLong();
        this.f174822f = new AtomicLong();
        this.f174823g = Math.min(i3 / 4, f174818h.intValue());
    }

    /* JADX INFO: renamed from: a */
    int m150320a(long j3) {
        return this.f174819b & ((int) j3);
    }

    /* JADX INFO: renamed from: b */
    int m150321b(long j3, int i3) {
        return ((int) j3) & i3;
    }

    /* JADX INFO: renamed from: c */
    Object m150322c(int i3) {
        return get(i3);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m150323d(long j3) {
        this.f174822f.lazySet(j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    void m150324e(int i3, Object obj) {
        lazySet(i3, obj);
    }

    /* JADX INFO: renamed from: f */
    void m150325f(long j3) {
        this.f174820c.lazySet(j3);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f174820c.get() == this.f174822f.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i3 = this.f174819b;
        long j3 = this.f174820c.get();
        int iM150321b = m150321b(j3, i3);
        if (j3 >= this.f174821d) {
            long j4 = ((long) this.f174823g) + j3;
            if (m150322c(m150321b(j4, i3)) == null) {
                this.f174821d = j4;
            } else if (m150322c(iM150321b) != null) {
                return false;
            }
        }
        m150324e(iM150321b, obj);
        m150325f(j3 + 1);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
        long j3 = this.f174822f.get();
        int iM150320a = m150320a(j3);
        Object objM150322c = m150322c(iM150320a);
        if (objM150322c == null) {
            return null;
        }
        m150323d(j3 + 1);
        m150324e(iM150320a, null);
        return objM150322c;
    }
}
