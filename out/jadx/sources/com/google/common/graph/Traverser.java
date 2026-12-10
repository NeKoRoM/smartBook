package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.DoNotMock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
@Beta
@ElementTypesAreNonnullByDefault
@DoNotMock
public abstract class Traverser<N> {

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C113011 extends Traverser<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SuccessorsFunction f87604a;

        @Override // com.google.common.graph.Traverser
        /* JADX INFO: renamed from: a */
        Traversal mo81364a() {
            return Traversal.m81367b(this.f87604a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$2 */
    /* JADX INFO: loaded from: classes5.dex */
    class C113022 extends Traverser<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SuccessorsFunction f87605a;

        @Override // com.google.common.graph.Traverser
        /* JADX INFO: renamed from: a */
        Traversal mo81364a() {
            return Traversal.m81368c(this.f87605a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$3 */
    class C113033 implements Iterable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImmutableSet f87606b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Traverser f87607c;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f87607c.mo81364a().m81370a(this.f87606b.iterator());
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$4 */
    /* JADX INFO: loaded from: classes9.dex */
    class C113044 implements Iterable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImmutableSet f87608b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Traverser f87609c;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f87609c.mo81364a().m81372e(this.f87608b.iterator());
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.Traverser$5 */
    class C113055 implements Iterable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImmutableSet f87610b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Traverser f87611c;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return this.f87611c.mo81364a().m81371d(this.f87610b.iterator());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            /* JADX INFO: renamed from: b */
            void mo81366b(Deque deque, Object obj) {
                deque.addFirst(obj);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            /* JADX INFO: renamed from: b */
            void mo81366b(Deque deque, Object obj) {
                deque.addLast(obj);
            }
        };

        /* synthetic */ InsertionOrder(C113011 c113011) {
            this();
        }

        /* JADX INFO: renamed from: b */
        abstract void mo81366b(Deque deque, Object obj);
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class Traversal<N> {

        /* JADX INFO: renamed from: a */
        final SuccessorsFunction f87615a;

        Traversal(SuccessorsFunction successorsFunction) {
            this.f87615a = successorsFunction;
        }

        /* JADX INFO: renamed from: b */
        static Traversal m81367b(SuccessorsFunction successorsFunction) {
            final HashSet hashSet = new HashSet();
            return new Traversal<Object>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.1
                @Override // com.google.common.graph.Traverser.Traversal
                /* JADX INFO: renamed from: g */
                Object mo81373g(Deque deque) {
                    Iterator it = (Iterator) deque.getFirst();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Objects.requireNonNull(next);
                        if (hashSet.add(next)) {
                            return next;
                        }
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        /* JADX INFO: renamed from: c */
        static Traversal m81368c(SuccessorsFunction successorsFunction) {
            return new Traversal<Object>(successorsFunction) { // from class: com.google.common.graph.Traverser.Traversal.2
                @Override // com.google.common.graph.Traverser.Traversal
                /* JADX INFO: renamed from: g */
                Object mo81373g(Deque deque) {
                    Iterator it = (Iterator) deque.getFirst();
                    if (it.hasNext()) {
                        return Preconditions.m79303q(it.next());
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        /* JADX INFO: renamed from: f */
        private Iterator m81369f(Iterator it, final InsertionOrder insertionOrder) {
            final ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(it);
            return new AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.3
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: a */
                protected Object mo79611a() {
                    do {
                        Object objMo81373g = Traversal.this.mo81373g(arrayDeque);
                        if (objMo81373g != null) {
                            Iterator it2 = Traversal.this.f87615a.mo81254a(objMo81373g).iterator();
                            if (it2.hasNext()) {
                                insertionOrder.mo81366b(arrayDeque, it2);
                            }
                            return objMo81373g;
                        }
                    } while (!arrayDeque.isEmpty());
                    return m79612b();
                }
            };
        }

        /* JADX INFO: renamed from: a */
        final Iterator m81370a(Iterator it) {
            return m81369f(it, InsertionOrder.BACK);
        }

        /* JADX INFO: renamed from: d */
        final Iterator m81371d(Iterator it) {
            final ArrayDeque arrayDeque = new ArrayDeque();
            final ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(it);
            return new AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.4
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: a */
                protected Object mo79611a() {
                    while (true) {
                        Object objMo81373g = Traversal.this.mo81373g(arrayDeque2);
                        if (objMo81373g == null) {
                            return !arrayDeque.isEmpty() ? arrayDeque.pop() : m79612b();
                        }
                        Iterator it2 = Traversal.this.f87615a.mo81254a(objMo81373g).iterator();
                        if (!it2.hasNext()) {
                            return objMo81373g;
                        }
                        arrayDeque2.addFirst(it2);
                        arrayDeque.push(objMo81373g);
                    }
                }
            };
        }

        /* JADX INFO: renamed from: e */
        final Iterator m81372e(Iterator it) {
            return m81369f(it, InsertionOrder.FRONT);
        }

        /* JADX INFO: renamed from: g */
        abstract Object mo81373g(Deque deque);
    }

    /* JADX INFO: renamed from: a */
    abstract Traversal mo81364a();
}
