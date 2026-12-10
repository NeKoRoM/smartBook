package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {

    /* JADX INFO: renamed from: g */
    static final BufferSupplier f173884g = new UnBoundedFactory();

    /* JADX INFO: renamed from: b */
    final ObservableSource f173885b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f173886c;

    /* JADX INFO: renamed from: d */
    final BufferSupplier f173887d;

    /* JADX INFO: renamed from: f */
    final ObservableSource f173888f;

    /* JADX INFO: loaded from: classes5.dex */
    static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        Node f173889b;

        /* JADX INFO: renamed from: c */
        int f173890c;

        BoundedReplayBuffer() {
            Node node = new Node(null);
            this.f173889b = node;
            set(node);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public final void mo150153a(Object obj) {
            m150155c(new Node(mo150158f(NotificationLite.m150481p(obj))));
            mo150164n();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public final void mo150154b() {
            m150155c(new Node(mo150158f(NotificationLite.m150474e())));
            mo150165o();
        }

        /* JADX INFO: renamed from: c */
        final void m150155c(Node node) {
            this.f173889b.set(node);
            this.f173889b = node;
            this.f173890c++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public final void mo150156d(Throwable th) {
            m150155c(new Node(mo150158f(NotificationLite.m150476i(th))));
            mo150165o();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: e */
        public final void mo150157e(InnerDisposable innerDisposable) {
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                Node nodeMo150159g = (Node) innerDisposable.m150167a();
                if (nodeMo150159g == null) {
                    nodeMo150159g = mo150159g();
                    innerDisposable.f173894d = nodeMo150159g;
                }
                while (true) {
                    if (innerDisposable.mo149435d()) {
                        innerDisposable.f173894d = null;
                        return;
                    }
                    Node node = nodeMo150159g.get();
                    if (node != null) {
                        if (NotificationLite.m150470a(mo150160i(node.f173898b), innerDisposable.f173893c)) {
                            innerDisposable.f173894d = null;
                            return;
                        }
                        nodeMo150159g = node;
                    }
                }
                innerDisposable.f173894d = nodeMo150159g;
                iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* JADX INFO: renamed from: f */
        Object mo150158f(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: g */
        Node mo150159g() {
            return get();
        }

        /* JADX INFO: renamed from: i */
        Object mo150160i(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: j */
        final void m150161j() {
            Node node = get().get();
            this.f173890c--;
            m150162k(node);
        }

        /* JADX INFO: renamed from: k */
        final void m150162k(Node node) {
            set(node);
        }

        /* JADX INFO: renamed from: m */
        final void m150163m() {
            Node node = get();
            if (node.f173898b != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        /* JADX INFO: renamed from: n */
        abstract void mo150164n();

        /* JADX INFO: renamed from: o */
        void mo150165o() {
            m150163m();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface BufferSupplier<T> {
        ReplayBuffer call();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class DisposeConsumer<R> implements Consumer<Disposable> {

        /* JADX INFO: renamed from: b */
        private final ObserverResourceWrapper f173891b;

        DisposeConsumer(ObserverResourceWrapper observerResourceWrapper) {
            this.f173891b = observerResourceWrapper;
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Disposable disposable) {
            this.f173891b.m150252b(disposable);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class InnerDisposable<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final ReplayObserver f173892b;

        /* JADX INFO: renamed from: c */
        final Observer f173893c;

        /* JADX INFO: renamed from: d */
        Object f173894d;

        /* JADX INFO: renamed from: f */
        volatile boolean f173895f;

        InnerDisposable(ReplayObserver replayObserver, Observer observer) {
            this.f173892b = replayObserver;
            this.f173893c = observer;
        }

        /* JADX INFO: renamed from: a */
        Object m150167a() {
            return this.f173894d;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173895f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173895f) {
                return;
            }
            this.f173895f = true;
            this.f173892b.m150169c(this);
            this.f173894d = null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class MulticastReplay<R, U> extends Observable<R> {

        /* JADX INFO: renamed from: b */
        private final Callable f173896b;

        /* JADX INFO: renamed from: c */
        private final Function f173897c;

        @Override // io.reactivex.Observable
        /* JADX INFO: renamed from: z */
        protected void mo149426z(Observer observer) {
            try {
                ConnectableObservable connectableObservable = (ConnectableObservable) ObjectHelper.m149532d(this.f173896b.call(), "The connectableFactory returned a null ConnectableObservable");
                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173897c.apply(connectableObservable), "The selector returned a null ObservableSource");
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(observer);
                observableSource.mo149407b(observerResourceWrapper);
                connectableObservable.mo150128G(new DisposeConsumer(observerResourceWrapper));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149500n(th, observer);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Node extends AtomicReference<Node> {

        /* JADX INFO: renamed from: b */
        final Object f173898b;

        Node(Object obj) {
            this.f173898b = obj;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Replay<T> extends ConnectableObservable<T> {

        /* JADX INFO: renamed from: b */
        private final ConnectableObservable f173899b;

        /* JADX INFO: renamed from: c */
        private final Observable f173900c;

        @Override // io.reactivex.observables.ConnectableObservable
        /* JADX INFO: renamed from: G */
        public void mo150128G(Consumer consumer) {
            this.f173899b.mo150128G(consumer);
        }

        @Override // io.reactivex.Observable
        /* JADX INFO: renamed from: z */
        protected void mo149426z(Observer observer) {
            this.f173900c.mo149407b(observer);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    interface ReplayBuffer<T> {
        /* JADX INFO: renamed from: a */
        void mo150153a(Object obj);

        /* JADX INFO: renamed from: b */
        void mo150154b();

        /* JADX INFO: renamed from: d */
        void mo150156d(Throwable th);

        /* JADX INFO: renamed from: e */
        void mo150157e(InnerDisposable innerDisposable);
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class ReplayBufferSupplier<T> implements BufferSupplier<T> {

        /* JADX INFO: renamed from: a */
        private final int f173901a;

        ReplayBufferSupplier(int i3) {
            this.f173901a = i3;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer call() {
            return new SizeBoundReplayBuffer(this.f173901a);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: g */
        static final InnerDisposable[] f173902g = new InnerDisposable[0];

        /* JADX INFO: renamed from: h */
        static final InnerDisposable[] f173903h = new InnerDisposable[0];

        /* JADX INFO: renamed from: b */
        final ReplayBuffer f173904b;

        /* JADX INFO: renamed from: c */
        boolean f173905c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f173906d = new AtomicReference(f173902g);

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f173907f = new AtomicBoolean();

        ReplayObserver(ReplayBuffer replayBuffer) {
            this.f173904b = replayBuffer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                m150170e();
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m150168b(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f173906d.get();
                if (innerDisposableArr == f173903h) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!AbstractC0565k.m3758a(this.f173906d, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* JADX INFO: renamed from: c */
        void m150169c(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f173906d.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerDisposableArr[i3].equals(innerDisposable)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = f173902g;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i3);
                    System.arraycopy(innerDisposableArr, i3 + 1, innerDisposableArr3, i3, (length - i3) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f173906d, innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173906d.get() == f173903h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173906d.set(f173903h);
            DisposableHelper.m149487a(this);
        }

        /* JADX INFO: renamed from: e */
        void m150170e() {
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f173906d.get()) {
                this.f173904b.mo150157e(innerDisposable);
            }
        }

        /* JADX INFO: renamed from: f */
        void m150171f() {
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f173906d.getAndSet(f173903h)) {
                this.f173904b.mo150157e(innerDisposable);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173905c) {
                return;
            }
            this.f173905c = true;
            this.f173904b.mo150154b();
            m150171f();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173905c) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173905c = true;
            this.f173904b.mo150156d(th);
            m150171f();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173905c) {
                return;
            }
            this.f173904b.mo150153a(obj);
            m150170e();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ReplaySource<T> implements ObservableSource<T> {

        /* JADX INFO: renamed from: b */
        private final AtomicReference f173908b;

        /* JADX INFO: renamed from: c */
        private final BufferSupplier f173909c;

        ReplaySource(AtomicReference atomicReference, BufferSupplier bufferSupplier) {
            this.f173908b = atomicReference;
            this.f173909c = bufferSupplier;
        }

        @Override // io.reactivex.ObservableSource
        /* JADX INFO: renamed from: b */
        public void mo149407b(Observer observer) {
            ReplayObserver replayObserver;
            while (true) {
                replayObserver = (ReplayObserver) this.f173908b.get();
                if (replayObserver != null) {
                    break;
                }
                ReplayObserver replayObserver2 = new ReplayObserver(this.f173909c.call());
                if (AbstractC0565k.m3758a(this.f173908b, null, replayObserver2)) {
                    replayObserver = replayObserver2;
                    break;
                }
            }
            InnerDisposable innerDisposable = new InnerDisposable(replayObserver, observer);
            observer.mo104236a(innerDisposable);
            replayObserver.m150168b(innerDisposable);
            if (innerDisposable.mo149435d()) {
                replayObserver.m150169c(innerDisposable);
            } else {
                replayObserver.f173904b.mo150157e(innerDisposable);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ScheduledReplaySupplier<T> implements BufferSupplier<T> {

        /* JADX INFO: renamed from: a */
        private final int f173910a;

        /* JADX INFO: renamed from: b */
        private final long f173911b;

        /* JADX INFO: renamed from: c */
        private final TimeUnit f173912c;

        /* JADX INFO: renamed from: d */
        private final Scheduler f173913d;

        ScheduledReplaySupplier(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f173910a = i3;
            this.f173911b = j3;
            this.f173912c = timeUnit;
            this.f173913d = scheduler;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer call() {
            return new SizeAndTimeBoundReplayBuffer(this.f173910a, this.f173911b, this.f173912c, this.f173913d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* JADX INFO: renamed from: d */
        final Scheduler f173914d;

        /* JADX INFO: renamed from: f */
        final long f173915f;

        /* JADX INFO: renamed from: g */
        final TimeUnit f173916g;

        /* JADX INFO: renamed from: h */
        final int f173917h;

        SizeAndTimeBoundReplayBuffer(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f173914d = scheduler;
            this.f173917h = i3;
            this.f173915f = j3;
            this.f173916g = timeUnit;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: f */
        Object mo150158f(Object obj) {
            return new Timed(obj, this.f173914d.mo149431e(this.f173916g), this.f173916g);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: g */
        Node mo150159g() {
            Node node;
            long jMo149431e = this.f173914d.mo149431e(this.f173916g) - this.f173915f;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Timed timed = (Timed) node2.f173898b;
                if (NotificationLite.m150479m(timed.m150596b()) || NotificationLite.m150480n(timed.m150596b()) || timed.m150595a() > jMo149431e) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: i */
        Object mo150160i(Object obj) {
            return ((Timed) obj).m150596b();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: n */
        void mo150164n() {
            Node node;
            long jMo149431e = this.f173914d.mo149431e(this.f173916g) - this.f173915f;
            Node node2 = get();
            Node node3 = node2.get();
            int i3 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                int i4 = this.f173890c;
                if (i4 > this.f173917h && i4 > 1) {
                    i3++;
                    this.f173890c = i4 - 1;
                    node3 = node2.get();
                } else {
                    if (((Timed) node2.f173898b).m150595a() > jMo149431e) {
                        break;
                    }
                    i3++;
                    this.f173890c--;
                    node3 = node2.get();
                }
            }
            if (i3 != 0) {
                m150162k(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: o */
        void mo150165o() {
            Node node;
            long jMo149431e = this.f173914d.mo149431e(this.f173916g) - this.f173915f;
            Node node2 = get();
            Node node3 = node2.get();
            int i3 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.f173890c <= 1 || ((Timed) node2.f173898b).m150595a() > jMo149431e) {
                    break;
                }
                i3++;
                this.f173890c--;
                node3 = node2.get();
            }
            if (i3 != 0) {
                m150162k(node);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* JADX INFO: renamed from: d */
        final int f173918d;

        SizeBoundReplayBuffer(int i3) {
            this.f173918d = i3;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: n */
        void mo150164n() {
            if (this.f173890c > this.f173918d) {
                m150161j();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class UnBoundedFactory implements BufferSupplier<Object> {
        UnBoundedFactory() {
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        volatile int f173919b;

        UnboundedReplayBuffer(int i3) {
            super(i3);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo150153a(Object obj) {
            add(NotificationLite.m150481p(obj));
            this.f173919b++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo150154b() {
            add(NotificationLite.m150474e());
            this.f173919b++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public void mo150156d(Throwable th) {
            add(NotificationLite.m150476i(th));
            this.f173919b++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* JADX INFO: renamed from: e */
        public void mo150157e(InnerDisposable innerDisposable) {
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer observer = innerDisposable.f173893c;
            int iAddAndGet = 1;
            while (!innerDisposable.mo149435d()) {
                int i3 = this.f173919b;
                Integer num = (Integer) innerDisposable.m150167a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i3) {
                    if (NotificationLite.m150470a(get(iIntValue), observer) || innerDisposable.mo149435d()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                innerDisposable.f173894d = Integer.valueOf(iIntValue);
                iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    private ObservableReplay(ObservableSource observableSource, ObservableSource observableSource2, AtomicReference atomicReference, BufferSupplier bufferSupplier) {
        this.f173888f = observableSource;
        this.f173885b = observableSource2;
        this.f173886c = atomicReference;
        this.f173887d = bufferSupplier;
    }

    /* JADX INFO: renamed from: H */
    public static ConnectableObservable m150148H(ObservableSource observableSource, int i3) {
        return i3 == Integer.MAX_VALUE ? m150152L(observableSource) : m150151K(observableSource, new ReplayBufferSupplier(i3));
    }

    /* JADX INFO: renamed from: I */
    public static ConnectableObservable m150149I(ObservableSource observableSource, long j3, TimeUnit timeUnit, Scheduler scheduler) {
        return m150150J(observableSource, j3, timeUnit, scheduler, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: J */
    public static ConnectableObservable m150150J(ObservableSource observableSource, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3) {
        return m150151K(observableSource, new ScheduledReplaySupplier(i3, j3, timeUnit, scheduler));
    }

    /* JADX INFO: renamed from: K */
    static ConnectableObservable m150151K(ObservableSource observableSource, BufferSupplier bufferSupplier) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m150536q(new ObservableReplay(new ReplaySource(atomicReference, bufferSupplier), observableSource, atomicReference, bufferSupplier));
    }

    /* JADX INFO: renamed from: L */
    public static ConnectableObservable m150152L(ObservableSource observableSource) {
        return m150151K(observableSource, f173884g);
    }

    @Override // io.reactivex.observables.ConnectableObservable
    /* JADX INFO: renamed from: G */
    public void mo150128G(Consumer consumer) {
        ReplayObserver replayObserver;
        while (true) {
            replayObserver = (ReplayObserver) this.f173886c.get();
            if (replayObserver != null && !replayObserver.mo149435d()) {
                break;
            }
            ReplayObserver replayObserver2 = new ReplayObserver(this.f173887d.call());
            if (AbstractC0565k.m3758a(this.f173886c, replayObserver, replayObserver2)) {
                replayObserver = replayObserver2;
                break;
            }
        }
        boolean z2 = !replayObserver.f173907f.get() && replayObserver.f173907f.compareAndSet(false, true);
        try {
            consumer.accept(replayObserver);
            if (z2) {
                this.f173885b.mo149407b(replayObserver);
            }
        } catch (Throwable th) {
            if (z2) {
                replayObserver.f173907f.compareAndSet(true, false);
            }
            Exceptions.m149474b(th);
            throw ExceptionHelper.m150459e(th);
        }
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* JADX INFO: renamed from: c */
    public void mo149504c(Disposable disposable) {
        AbstractC0565k.m3758a(this.f173886c, (ReplayObserver) disposable, null);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173888f.mo149407b(observer);
    }
}
