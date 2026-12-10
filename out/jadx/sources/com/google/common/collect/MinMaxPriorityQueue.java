package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {

    /* JADX INFO: renamed from: b */
    private final Heap f87056b;

    /* JADX INFO: renamed from: c */
    private final Heap f87057c;

    /* JADX INFO: renamed from: d */
    final int f87058d;

    /* JADX INFO: renamed from: f */
    private Object[] f87059f;

    /* JADX INFO: renamed from: g */
    private int f87060g;

    /* JADX INFO: renamed from: h */
    private int f87061h;

    /* JADX INFO: loaded from: classes7.dex */
    @Beta
    public static final class Builder<B> {
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class Heap {

        /* JADX INFO: renamed from: a */
        final Ordering f87062a;

        /* JADX INFO: renamed from: b */
        Heap f87063b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MinMaxPriorityQueue f87064c;

        /* JADX INFO: renamed from: j */
        private int m80766j(int i3) {
            return m80768l(m80768l(i3));
        }

        /* JADX INFO: renamed from: k */
        private int m80767k(int i3) {
            return (i3 * 2) + 1;
        }

        /* JADX INFO: renamed from: l */
        private int m80768l(int i3) {
            return (i3 - 1) / 2;
        }

        /* JADX INFO: renamed from: m */
        private int m80769m(int i3) {
            return (i3 * 2) + 2;
        }

        /* JADX INFO: renamed from: a */
        void m80770a(int i3, Object obj) {
            Heap heap;
            int iM80774e = m80774e(i3, obj);
            if (iM80774e == i3) {
                iM80774e = i3;
                heap = this;
            } else {
                heap = this.f87063b;
            }
            heap.m80771b(iM80774e, obj);
        }

        /* JADX INFO: renamed from: b */
        int m80771b(int i3, Object obj) {
            while (i3 > 2) {
                int iM80766j = m80766j(i3);
                Object objM80764g = this.f87064c.m80764g(iM80766j);
                if (this.f87062a.compare(objM80764g, obj) <= 0) {
                    break;
                }
                this.f87064c.f87059f[i3] = objM80764g;
                i3 = iM80766j;
            }
            this.f87064c.f87059f[i3] = obj;
            return i3;
        }

        /* JADX INFO: renamed from: c */
        int m80772c(int i3, int i4) {
            return this.f87062a.compare(this.f87064c.m80764g(i3), this.f87064c.m80764g(i4));
        }

        /* JADX INFO: renamed from: d */
        int m80773d(int i3, Object obj) {
            int iM80777h = m80777h(i3);
            if (iM80777h <= 0 || this.f87062a.compare(this.f87064c.m80764g(iM80777h), obj) >= 0) {
                return m80774e(i3, obj);
            }
            this.f87064c.f87059f[i3] = this.f87064c.m80764g(iM80777h);
            this.f87064c.f87059f[iM80777h] = obj;
            return iM80777h;
        }

        /* JADX INFO: renamed from: e */
        int m80774e(int i3, Object obj) {
            int iM80769m;
            if (i3 == 0) {
                this.f87064c.f87059f[0] = obj;
                return 0;
            }
            int iM80768l = m80768l(i3);
            Object objM80764g = this.f87064c.m80764g(iM80768l);
            if (iM80768l != 0 && (iM80769m = m80769m(m80768l(iM80768l))) != iM80768l && m80767k(iM80769m) >= this.f87064c.f87060g) {
                Object objM80764g2 = this.f87064c.m80764g(iM80769m);
                if (this.f87062a.compare(objM80764g2, objM80764g) < 0) {
                    iM80768l = iM80769m;
                    objM80764g = objM80764g2;
                }
            }
            if (this.f87062a.compare(objM80764g, obj) >= 0) {
                this.f87064c.f87059f[i3] = obj;
                return i3;
            }
            this.f87064c.f87059f[i3] = objM80764g;
            this.f87064c.f87059f[iM80768l] = obj;
            return iM80768l;
        }

        /* JADX INFO: renamed from: f */
        int m80775f(int i3) {
            while (true) {
                int iM80778i = m80778i(i3);
                if (iM80778i <= 0) {
                    return i3;
                }
                this.f87064c.f87059f[i3] = this.f87064c.m80764g(iM80778i);
                i3 = iM80778i;
            }
        }

        /* JADX INFO: renamed from: g */
        int m80776g(int i3, int i4) {
            if (i3 >= this.f87064c.f87060g) {
                return -1;
            }
            Preconditions.m79309w(i3 > 0);
            int iMin = Math.min(i3, this.f87064c.f87060g - i4) + i4;
            for (int i5 = i3 + 1; i5 < iMin; i5++) {
                if (m80772c(i5, i3) < 0) {
                    i3 = i5;
                }
            }
            return i3;
        }

        /* JADX INFO: renamed from: h */
        int m80777h(int i3) {
            return m80776g(m80767k(i3), 2);
        }

        /* JADX INFO: renamed from: i */
        int m80778i(int i3) {
            int iM80767k = m80767k(i3);
            if (iM80767k < 0) {
                return -1;
            }
            return m80776g(m80767k(iM80767k), 4);
        }

        /* JADX INFO: renamed from: n */
        int m80779n(Object obj) {
            int iM80769m;
            int iM80768l = m80768l(this.f87064c.f87060g);
            if (iM80768l != 0 && (iM80769m = m80769m(m80768l(iM80768l))) != iM80768l && m80767k(iM80769m) >= this.f87064c.f87060g) {
                Object objM80764g = this.f87064c.m80764g(iM80769m);
                if (this.f87062a.compare(objM80764g, obj) < 0) {
                    this.f87064c.f87059f[iM80769m] = obj;
                    this.f87064c.f87059f[this.f87064c.f87060g] = objM80764g;
                    return iM80769m;
                }
            }
            return this.f87064c.f87060g;
        }

        /* JADX INFO: renamed from: o */
        MoveDesc m80780o(int i3, int i4, Object obj) {
            int iM80773d = m80773d(i4, obj);
            if (iM80773d == i4) {
                return null;
            }
            Object objM80764g = iM80773d < i3 ? this.f87064c.m80764g(i3) : this.f87064c.m80764g(m80768l(i3));
            if (this.f87063b.m80771b(iM80773d, obj) < i3) {
                return new MoveDesc(obj, objM80764g);
            }
            return null;
        }
    }

    static class MoveDesc<E> {

        /* JADX INFO: renamed from: a */
        final Object f87065a;

        /* JADX INFO: renamed from: b */
        final Object f87066b;

        MoveDesc(Object obj, Object obj2) {
            this.f87065a = obj;
            this.f87066b = obj2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class QueueIterator implements Iterator<E> {

        /* JADX INFO: renamed from: b */
        private int f87067b;

        /* JADX INFO: renamed from: c */
        private int f87068c;

        /* JADX INFO: renamed from: d */
        private int f87069d;

        /* JADX INFO: renamed from: f */
        private Queue f87070f;

        /* JADX INFO: renamed from: g */
        private List f87071g;

        /* JADX INFO: renamed from: h */
        private Object f87072h;

        /* JADX INFO: renamed from: i */
        private boolean f87073i;

        private QueueIterator() {
            this.f87067b = -1;
            this.f87068c = -1;
            this.f87069d = MinMaxPriorityQueue.this.f87061h;
        }

        /* JADX INFO: renamed from: a */
        private void m80781a() {
            if (MinMaxPriorityQueue.this.f87061h != this.f87069d) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b */
        private boolean m80782b(Iterable iterable, Object obj) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (it.next() == obj) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        private void m80783c(int i3) {
            if (this.f87068c < i3) {
                if (this.f87071g != null) {
                    while (i3 < MinMaxPriorityQueue.this.size() && m80782b(this.f87071g, MinMaxPriorityQueue.this.m80764g(i3))) {
                        i3++;
                    }
                }
                this.f87068c = i3;
            }
        }

        /* JADX INFO: renamed from: d */
        private boolean m80784d(Object obj) {
            for (int i3 = 0; i3 < MinMaxPriorityQueue.this.f87060g; i3++) {
                if (MinMaxPriorityQueue.this.f87059f[i3] == obj) {
                    MinMaxPriorityQueue.this.m80765o(i3);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m80781a();
            m80783c(this.f87067b + 1);
            if (this.f87068c < MinMaxPriorityQueue.this.size()) {
                return true;
            }
            Queue queue = this.f87070f;
            return (queue == null || queue.isEmpty()) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            m80781a();
            m80783c(this.f87067b + 1);
            if (this.f87068c < MinMaxPriorityQueue.this.size()) {
                int i3 = this.f87068c;
                this.f87067b = i3;
                this.f87073i = true;
                return MinMaxPriorityQueue.this.m80764g(i3);
            }
            if (this.f87070f != null) {
                this.f87067b = MinMaxPriorityQueue.this.size();
                Object objPoll = this.f87070f.poll();
                this.f87072h = objPoll;
                if (objPoll != null) {
                    this.f87073i = true;
                    return objPoll;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m79771e(this.f87073i);
            m80781a();
            this.f87073i = false;
            this.f87069d++;
            if (this.f87067b >= MinMaxPriorityQueue.this.size()) {
                Object obj = this.f87072h;
                Objects.requireNonNull(obj);
                Preconditions.m79309w(m80784d(obj));
                this.f87072h = null;
                return;
            }
            MoveDesc moveDescM80765o = MinMaxPriorityQueue.this.m80765o(this.f87067b);
            if (moveDescM80765o != null) {
                if (this.f87070f == null || this.f87071g == null) {
                    this.f87070f = new ArrayDeque();
                    this.f87071g = new ArrayList(3);
                }
                if (!m80782b(this.f87071g, moveDescM80765o.f87065a)) {
                    this.f87070f.add(moveDescM80765o.f87065a);
                }
                if (!m80782b(this.f87070f, moveDescM80765o.f87066b)) {
                    this.f87071g.add(moveDescM80765o.f87066b);
                }
            }
            this.f87067b--;
            this.f87068c--;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m80756e() {
        int length = this.f87059f.length;
        return m80757f(length < 64 ? (length + 1) * 2 : IntMath.m81576c(length / 2, 3), this.f87058d);
    }

    /* JADX INFO: renamed from: f */
    private static int m80757f(int i3, int i4) {
        return Math.min(i3 - 1, i4) + 1;
    }

    /* JADX INFO: renamed from: h */
    private MoveDesc m80758h(int i3, Object obj) {
        Heap heapM80761l = m80761l(i3);
        int iM80775f = heapM80761l.m80775f(i3);
        int iM80771b = heapM80761l.m80771b(iM80775f, obj);
        if (iM80771b == iM80775f) {
            return heapM80761l.m80780o(i3, iM80775f, obj);
        }
        if (iM80771b < i3) {
            return new MoveDesc(obj, m80764g(i3));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private int m80759j() {
        int i3 = this.f87060g;
        if (i3 != 1) {
            return (i3 == 2 || this.f87057c.m80772c(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private void m80760k() {
        if (this.f87060g > this.f87059f.length) {
            Object[] objArr = new Object[m80756e()];
            Object[] objArr2 = this.f87059f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f87059f = objArr;
        }
    }

    /* JADX INFO: renamed from: l */
    private Heap m80761l(int i3) {
        return m80762m(i3) ? this.f87056b : this.f87057c;
    }

    /* JADX INFO: renamed from: m */
    static boolean m80762m(int i3) {
        int i4 = ~(~(i3 + 1));
        Preconditions.m79310x(i4 > 0, "negative index");
        return (1431655765 & i4) > (i4 & (-1431655766));
    }

    /* JADX INFO: renamed from: n */
    private Object m80763n(int i3) {
        Object objM80764g = m80764g(i3);
        m80765o(i3);
        return objM80764g;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(Object obj) {
        offer(obj);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        Iterator<E> it = collection.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            offer(it.next());
            z2 = true;
        }
        return z2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i3 = 0; i3 < this.f87060g; i3++) {
            this.f87059f[i3] = null;
        }
        this.f87060g = 0;
    }

    /* JADX INFO: renamed from: g */
    Object m80764g(int i3) {
        Object obj = this.f87059f[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new QueueIterator();
    }

    /* JADX INFO: renamed from: o */
    MoveDesc m80765o(int i3) {
        Preconditions.m79306t(i3, this.f87060g);
        this.f87061h++;
        int i4 = this.f87060g - 1;
        this.f87060g = i4;
        if (i4 == i3) {
            this.f87059f[i4] = null;
            return null;
        }
        Object objM80764g = m80764g(i4);
        int iM80779n = m80761l(this.f87060g).m80779n(objM80764g);
        if (iM80779n == i3) {
            this.f87059f[this.f87060g] = null;
            return null;
        }
        Object objM80764g2 = m80764g(this.f87060g);
        this.f87059f[this.f87060g] = null;
        MoveDesc moveDescM80758h = m80758h(i3, objM80764g2);
        if (iM80779n < i3) {
            return moveDescM80758h == null ? new MoveDesc(objM80764g, objM80764g2) : new MoveDesc(objM80764g, moveDescM80758h.f87066b);
        }
        return moveDescM80758h;
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        Preconditions.m79303q(obj);
        this.f87061h++;
        int i3 = this.f87060g;
        this.f87060g = i3 + 1;
        m80760k();
        m80761l(i3).m80770a(i3, obj);
        return this.f87060g <= this.f87058d || pollLast() != obj;
    }

    @Override // java.util.Queue
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return m80764g(0);
    }

    @Override // java.util.Queue
    public Object poll() {
        if (isEmpty()) {
            return null;
        }
        return m80763n(0);
    }

    public Object pollLast() {
        if (isEmpty()) {
            return null;
        }
        return m80763n(m80759j());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f87060g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        int i3 = this.f87060g;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f87059f, 0, objArr, 0, i3);
        return objArr;
    }
}
