package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ReplaySubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: f */
    static final ReplayDisposable[] f175301f = new ReplayDisposable[0];

    /* JADX INFO: renamed from: g */
    static final ReplayDisposable[] f175302g = new ReplayDisposable[0];

    /* JADX INFO: renamed from: h */
    private static final Object[] f175303h = new Object[0];

    /* JADX INFO: renamed from: b */
    final ReplayBuffer f175304b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f175305c;

    /* JADX INFO: renamed from: d */
    boolean f175306d;

    static final class Node<T> extends AtomicReference<Node<T>> {

        /* JADX INFO: renamed from: b */
        final Object f175307b;

        Node(Object obj) {
            this.f175307b = obj;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface ReplayBuffer<T> {
        /* JADX INFO: renamed from: a */
        void mo150619a(Object obj);

        void add(Object obj);

        /* JADX INFO: renamed from: b */
        void mo150620b(ReplayDisposable replayDisposable);

        boolean compareAndSet(Object obj, Object obj2);
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f175308b;

        /* JADX INFO: renamed from: c */
        final ReplaySubject f175309c;

        /* JADX INFO: renamed from: d */
        Object f175310d;

        /* JADX INFO: renamed from: f */
        volatile boolean f175311f;

        ReplayDisposable(Observer observer, ReplaySubject replaySubject) {
            this.f175308b = observer;
            this.f175309c = replaySubject;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f175311f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f175311f) {
                return;
            }
            this.f175311f = true;
            this.f175309c.m150617H(this);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        final int f175312b;

        /* JADX INFO: renamed from: c */
        final long f175313c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f175314d;

        /* JADX INFO: renamed from: f */
        final Scheduler f175315f;

        /* JADX INFO: renamed from: g */
        int f175316g;

        /* JADX INFO: renamed from: h */
        volatile TimedNode f175317h;

        /* JADX INFO: renamed from: i */
        TimedNode f175318i;

        /* JADX INFO: renamed from: j */
        volatile boolean f175319j;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150619a(Object obj) {
            TimedNode timedNode = new TimedNode(obj, Long.MAX_VALUE);
            TimedNode timedNode2 = this.f175318i;
            this.f175318i = timedNode;
            this.f175316g++;
            timedNode2.lazySet(timedNode);
            m150623e();
            this.f175319j = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(Object obj) {
            TimedNode timedNode = new TimedNode(obj, this.f175315f.mo149431e(this.f175314d));
            TimedNode timedNode2 = this.f175318i;
            this.f175318i = timedNode;
            this.f175316g++;
            timedNode2.set(timedNode);
            m150622d();
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150620b(ReplayDisposable replayDisposable) {
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer observer = replayDisposable.f175308b;
            TimedNode<T> timedNodeM150621c = (TimedNode) replayDisposable.f175310d;
            if (timedNodeM150621c == null) {
                timedNodeM150621c = m150621c();
            }
            int iAddAndGet = 1;
            while (!replayDisposable.f175311f) {
                while (true) {
                    if (replayDisposable.f175311f) {
                        replayDisposable.f175310d = null;
                        return;
                    }
                    TimedNode<T> timedNode = timedNodeM150621c.get();
                    if (timedNode == null) {
                        break;
                    }
                    Object obj = timedNode.f175325b;
                    if (this.f175319j && timedNode.get() == null) {
                        if (NotificationLite.m150479m(obj)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.m150477j(obj));
                        }
                        replayDisposable.f175310d = null;
                        replayDisposable.f175311f = true;
                        return;
                    }
                    observer.onNext(obj);
                    timedNodeM150621c = timedNode;
                }
                if (timedNodeM150621c.get() == null) {
                    replayDisposable.f175310d = timedNodeM150621c;
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.f175310d = null;
        }

        /* JADX INFO: renamed from: c */
        TimedNode m150621c() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f175317h;
            long jMo149431e = this.f175315f.mo149431e(this.f175314d) - this.f175313c;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                TimedNode<T> timedNode4 = timedNode3;
                timedNode = timedNode2;
                timedNode2 = timedNode4;
                if (timedNode2 == null || timedNode2.f175326c > jMo149431e) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        /* JADX INFO: renamed from: d */
        void m150622d() {
            int i3 = this.f175316g;
            if (i3 > this.f175312b) {
                this.f175316g = i3 - 1;
                this.f175317h = this.f175317h.get();
            }
            long jMo149431e = this.f175315f.mo149431e(this.f175314d) - this.f175313c;
            TimedNode<T> timedNode = this.f175317h;
            while (this.f175316g > 1) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f175317h = timedNode;
                    return;
                } else if (timedNode2.f175326c > jMo149431e) {
                    this.f175317h = timedNode;
                    return;
                } else {
                    this.f175316g--;
                    timedNode = timedNode2;
                }
            }
            this.f175317h = timedNode;
        }

        /* JADX INFO: renamed from: e */
        void m150623e() {
            long jMo149431e = this.f175315f.mo149431e(this.f175314d) - this.f175313c;
            TimedNode<T> timedNode = this.f175317h;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2.get() == null) {
                    if (timedNode.f175325b == null) {
                        this.f175317h = timedNode;
                        return;
                    }
                    TimedNode timedNode3 = new TimedNode(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.f175317h = timedNode3;
                    return;
                }
                if (timedNode2.f175326c > jMo149431e) {
                    if (timedNode.f175325b == null) {
                        this.f175317h = timedNode;
                        return;
                    }
                    TimedNode timedNode4 = new TimedNode(null, 0L);
                    timedNode4.lazySet(timedNode.get());
                    this.f175317h = timedNode4;
                    return;
                }
                timedNode = timedNode2;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        final int f175320b;

        /* JADX INFO: renamed from: c */
        int f175321c;

        /* JADX INFO: renamed from: d */
        volatile Node f175322d;

        /* JADX INFO: renamed from: f */
        Node f175323f;

        /* JADX INFO: renamed from: g */
        volatile boolean f175324g;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150619a(Object obj) {
            Node node = new Node(obj);
            Node node2 = this.f175323f;
            this.f175323f = node;
            this.f175321c++;
            node2.lazySet(node);
            m150625d();
            this.f175324g = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(Object obj) {
            Node node = new Node(obj);
            Node node2 = this.f175323f;
            this.f175323f = node;
            this.f175321c++;
            node2.set(node);
            m150624c();
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150620b(ReplayDisposable replayDisposable) {
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer observer = replayDisposable.f175308b;
            Node<T> node = (Node) replayDisposable.f175310d;
            if (node == null) {
                node = this.f175322d;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.f175311f) {
                Node<T> node2 = node.get();
                if (node2 != null) {
                    Object obj = node2.f175307b;
                    if (this.f175324g && node2.get() == null) {
                        if (NotificationLite.m150479m(obj)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.m150477j(obj));
                        }
                        replayDisposable.f175310d = null;
                        replayDisposable.f175311f = true;
                        return;
                    }
                    observer.onNext(obj);
                    node = node2;
                } else if (node.get() != null) {
                    continue;
                } else {
                    replayDisposable.f175310d = node;
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.f175310d = null;
        }

        /* JADX INFO: renamed from: c */
        void m150624c() {
            int i3 = this.f175321c;
            if (i3 > this.f175320b) {
                this.f175321c = i3 - 1;
                this.f175322d = this.f175322d.get();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m150625d() {
            Node node = this.f175322d;
            if (node.f175307b != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                this.f175322d = node2;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {

        /* JADX INFO: renamed from: b */
        final Object f175325b;

        /* JADX INFO: renamed from: c */
        final long f175326c;

        TimedNode(Object obj, long j3) {
            this.f175325b = obj;
            this.f175326c = j3;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        final List f175327b;

        /* JADX INFO: renamed from: c */
        volatile boolean f175328c;

        /* JADX INFO: renamed from: d */
        volatile int f175329d;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150619a(Object obj) {
            this.f175327b.add(obj);
            m150626c();
            this.f175329d++;
            this.f175328c = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(Object obj) {
            this.f175327b.add(obj);
            this.f175329d++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150620b(ReplayDisposable replayDisposable) {
            int iIntValue;
            int i3;
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            List list = this.f175327b;
            Observer observer = replayDisposable.f175308b;
            Integer num = (Integer) replayDisposable.f175310d;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replayDisposable.f175310d = 0;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.f175311f) {
                int i4 = this.f175329d;
                while (i4 != iIntValue) {
                    if (replayDisposable.f175311f) {
                        replayDisposable.f175310d = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.f175328c && (i3 = iIntValue + 1) == i4 && i3 == (i4 = this.f175329d)) {
                        if (NotificationLite.m150479m(obj)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.m150477j(obj));
                        }
                        replayDisposable.f175310d = null;
                        replayDisposable.f175311f = true;
                        return;
                    }
                    observer.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.f175329d) {
                    replayDisposable.f175310d = Integer.valueOf(iIntValue);
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.f175310d = null;
        }

        /* JADX INFO: renamed from: c */
        public void m150626c() {
        }
    }

    /* JADX INFO: renamed from: G */
    boolean m150616G(ReplayDisposable replayDisposable) {
        ReplayDisposable[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.f175305c.get();
            if (replayDisposableArr == f175302g) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!AbstractC0565k.m3758a(this.f175305c, replayDisposableArr, replayDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: H */
    void m150617H(ReplayDisposable replayDisposable) {
        ReplayDisposable[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.f175305c.get();
            if (replayDisposableArr == f175302g || replayDisposableArr == f175301f) {
                return;
            }
            int length = replayDisposableArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (replayDisposableArr[i3] == replayDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                replayDisposableArr2 = f175301f;
            } else {
                ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i3);
                System.arraycopy(replayDisposableArr, i3 + 1, replayDisposableArr3, i3, (length - i3) - 1);
                replayDisposableArr2 = replayDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175305c, replayDisposableArr, replayDisposableArr2));
    }

    /* JADX INFO: renamed from: I */
    ReplayDisposable[] m150618I(Object obj) {
        return this.f175304b.compareAndSet(null, obj) ? (ReplayDisposable[]) this.f175305c.getAndSet(f175302g) : f175302g;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (this.f175306d) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f175306d) {
            return;
        }
        this.f175306d = true;
        Object objM150474e = NotificationLite.m150474e();
        ReplayBuffer replayBuffer = this.f175304b;
        replayBuffer.mo150619a(objM150474e);
        for (ReplayDisposable replayDisposable : m150618I(objM150474e)) {
            replayBuffer.mo150620b(replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175306d) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175306d = true;
        Object objM150476i = NotificationLite.m150476i(th);
        ReplayBuffer replayBuffer = this.f175304b;
        replayBuffer.mo150619a(objM150476i);
        for (ReplayDisposable replayDisposable : m150618I(objM150476i)) {
            replayBuffer.mo150620b(replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175306d) {
            return;
        }
        ReplayBuffer replayBuffer = this.f175304b;
        replayBuffer.add(obj);
        for (ReplayDisposable replayDisposable : (ReplayDisposable[]) this.f175305c.get()) {
            replayBuffer.mo150620b(replayDisposable);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        ReplayDisposable replayDisposable = new ReplayDisposable(observer, this);
        observer.mo104236a(replayDisposable);
        if (replayDisposable.f175311f) {
            return;
        }
        if (m150616G(replayDisposable) && replayDisposable.f175311f) {
            m150617H(replayDisposable);
        } else {
            this.f175304b.mo150620b(replayDisposable);
        }
    }
}
