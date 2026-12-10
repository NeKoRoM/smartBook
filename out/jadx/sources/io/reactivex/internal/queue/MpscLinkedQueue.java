package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class MpscLinkedQueue<T> implements SimplePlainQueue<T> {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f174815b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    private final AtomicReference f174816c = new AtomicReference();

    /* JADX INFO: loaded from: classes9.dex */
    static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {

        /* JADX INFO: renamed from: b */
        private Object f174817b;

        LinkedQueueNode() {
        }

        LinkedQueueNode(Object obj) {
            m150319e(obj);
        }

        /* JADX INFO: renamed from: a */
        public Object m150315a() {
            Object objM150316b = m150316b();
            m150319e(null);
            return objM150316b;
        }

        /* JADX INFO: renamed from: b */
        public Object m150316b() {
            return this.f174817b;
        }

        /* JADX INFO: renamed from: c */
        public LinkedQueueNode m150317c() {
            return get();
        }

        /* JADX INFO: renamed from: d */
        public void m150318d(LinkedQueueNode linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        /* JADX INFO: renamed from: e */
        public void m150319e(Object obj) {
            this.f174817b = obj;
        }
    }

    public MpscLinkedQueue() {
        LinkedQueueNode linkedQueueNode = new LinkedQueueNode();
        m150313d(linkedQueueNode);
        m150314e(linkedQueueNode);
    }

    /* JADX INFO: renamed from: a */
    LinkedQueueNode m150310a() {
        return (LinkedQueueNode) this.f174816c.get();
    }

    /* JADX INFO: renamed from: b */
    LinkedQueueNode m150311b() {
        return (LinkedQueueNode) this.f174816c.get();
    }

    /* JADX INFO: renamed from: c */
    LinkedQueueNode m150312c() {
        return (LinkedQueueNode) this.f174815b.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    /* JADX INFO: renamed from: d */
    void m150313d(LinkedQueueNode linkedQueueNode) {
        this.f174816c.lazySet(linkedQueueNode);
    }

    /* JADX INFO: renamed from: e */
    LinkedQueueNode m150314e(LinkedQueueNode linkedQueueNode) {
        return (LinkedQueueNode) this.f174815b.getAndSet(linkedQueueNode);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return m150311b() == m150312c();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        LinkedQueueNode linkedQueueNode = new LinkedQueueNode(obj);
        m150314e(linkedQueueNode).m150318d(linkedQueueNode);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
        LinkedQueueNode linkedQueueNodeM150317c;
        LinkedQueueNode linkedQueueNodeM150310a = m150310a();
        LinkedQueueNode linkedQueueNodeM150317c2 = linkedQueueNodeM150310a.m150317c();
        if (linkedQueueNodeM150317c2 != null) {
            Object objM150315a = linkedQueueNodeM150317c2.m150315a();
            m150313d(linkedQueueNodeM150317c2);
            return objM150315a;
        }
        if (linkedQueueNodeM150310a == m150312c()) {
            return null;
        }
        do {
            linkedQueueNodeM150317c = linkedQueueNodeM150310a.m150317c();
        } while (linkedQueueNodeM150317c == null);
        Object objM150315a2 = linkedQueueNodeM150317c.m150315a();
        m150313d(linkedQueueNodeM150317c);
        return objM150315a2;
    }
}
