package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f173693c;

    /* JADX INFO: renamed from: d */
    final Function f173694d;

    /* JADX INFO: renamed from: f */
    final Function f173695f;

    /* JADX INFO: renamed from: g */
    final BiFunction f173696g;

    /* JADX INFO: loaded from: classes13.dex */
    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, ObservableGroupJoin.JoinSupport {

        /* JADX INFO: renamed from: p */
        static final Integer f173697p = 1;

        /* JADX INFO: renamed from: q */
        static final Integer f173698q = 2;

        /* JADX INFO: renamed from: r */
        static final Integer f173699r = 3;

        /* JADX INFO: renamed from: s */
        static final Integer f173700s = 4;

        /* JADX INFO: renamed from: b */
        final Observer f173701b;

        /* JADX INFO: renamed from: i */
        final Function f173707i;

        /* JADX INFO: renamed from: j */
        final Function f173708j;

        /* JADX INFO: renamed from: k */
        final BiFunction f173709k;

        /* JADX INFO: renamed from: m */
        int f173711m;

        /* JADX INFO: renamed from: n */
        int f173712n;

        /* JADX INFO: renamed from: o */
        volatile boolean f173713o;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f173703d = new CompositeDisposable();

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f173702c = new SpscLinkedArrayQueue(Observable.m149400g());

        /* JADX INFO: renamed from: f */
        final Map f173704f = new LinkedHashMap();

        /* JADX INFO: renamed from: g */
        final Map f173705g = new LinkedHashMap();

        /* JADX INFO: renamed from: h */
        final AtomicReference f173706h = new AtomicReference();

        /* JADX INFO: renamed from: l */
        final AtomicInteger f173710l = new AtomicInteger(2);

        JoinDisposable(Observer observer, Function function, Function function2, BiFunction biFunction) {
            this.f173701b = observer;
            this.f173707i = function;
            this.f173708j = function2;
            this.f173709k = biFunction;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: a */
        public void mo150083a(Throwable th) {
            if (ExceptionHelper.m150455a(this.f173706h, th)) {
                m150107i();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: b */
        public void mo150084b(Throwable th) {
            if (!ExceptionHelper.m150455a(this.f173706h, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173710l.decrementAndGet();
                m150107i();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: c */
        public void mo150085c(boolean z2, Object obj) {
            synchronized (this) {
                try {
                    this.f173702c.m150343p(z2 ? f173697p : f173698q, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m150107i();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173713o;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173713o) {
                return;
            }
            this.f173713o = true;
            m150106g();
            if (getAndIncrement() == 0) {
                this.f173702c.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: e */
        public void mo150086e(boolean z2, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                try {
                    this.f173702c.m150343p(z2 ? f173699r : f173700s, leftRightEndObserver);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m150107i();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: f */
        public void mo150087f(ObservableGroupJoin.LeftRightObserver leftRightObserver) {
            this.f173703d.mo149457b(leftRightObserver);
            this.f173710l.decrementAndGet();
            m150107i();
        }

        /* JADX INFO: renamed from: g */
        void m150106g() {
            this.f173703d.dispose();
        }

        /* JADX INFO: renamed from: i */
        void m150107i() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f173702c;
            Observer observer = this.f173701b;
            int iAddAndGet = 1;
            while (!this.f173713o) {
                if (((Throwable) this.f173706h.get()) != null) {
                    spscLinkedArrayQueue.clear();
                    m150106g();
                    m150108j(observer);
                    return;
                }
                boolean z2 = this.f173710l.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z3 = num == null;
                if (z2 && z3) {
                    this.f173704f.clear();
                    this.f173705g.clear();
                    this.f173703d.dispose();
                    observer.onComplete();
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == f173697p) {
                        int i3 = this.f173711m;
                        this.f173711m = i3 + 1;
                        this.f173704f.put(Integer.valueOf(i3), objPoll);
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173707i.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i3);
                            this.f173703d.mo149458c(leftRightEndObserver);
                            observableSource.mo149407b(leftRightEndObserver);
                            if (((Throwable) this.f173706h.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m150106g();
                                m150108j(observer);
                                return;
                            } else {
                                Iterator it = this.f173705g.values().iterator();
                                while (it.hasNext()) {
                                    try {
                                        observer.onNext(ObjectHelper.m149532d(this.f173709k.apply(objPoll, it.next()), "The resultSelector returned a null value"));
                                    } catch (Throwable th) {
                                        m150109k(th, observer, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            m150109k(th2, observer, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f173698q) {
                        int i4 = this.f173712n;
                        this.f173712n = i4 + 1;
                        this.f173705g.put(Integer.valueOf(i4), objPoll);
                        try {
                            ObservableSource observableSource2 = (ObservableSource) ObjectHelper.m149532d(this.f173708j.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i4);
                            this.f173703d.mo149458c(leftRightEndObserver2);
                            observableSource2.mo149407b(leftRightEndObserver2);
                            if (((Throwable) this.f173706h.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m150106g();
                                m150108j(observer);
                                return;
                            } else {
                                Iterator it2 = this.f173704f.values().iterator();
                                while (it2.hasNext()) {
                                    try {
                                        observer.onNext(ObjectHelper.m149532d(this.f173709k.apply(it2.next(), objPoll), "The resultSelector returned a null value"));
                                    } catch (Throwable th3) {
                                        m150109k(th3, observer, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            m150109k(th4, observer, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f173699r) {
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) objPoll;
                        this.f173704f.remove(Integer.valueOf(leftRightEndObserver3.f173640d));
                        this.f173703d.mo149456a(leftRightEndObserver3);
                    } else {
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver4 = (ObservableGroupJoin.LeftRightEndObserver) objPoll;
                        this.f173705g.remove(Integer.valueOf(leftRightEndObserver4.f173640d));
                        this.f173703d.mo149456a(leftRightEndObserver4);
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: j */
        void m150108j(Observer observer) {
            Throwable thM150456b = ExceptionHelper.m150456b(this.f173706h);
            this.f173704f.clear();
            this.f173705g.clear();
            observer.onError(thM150456b);
        }

        /* JADX INFO: renamed from: k */
        void m150109k(Throwable th, Observer observer, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            Exceptions.m149474b(th);
            ExceptionHelper.m150455a(this.f173706h, th);
            spscLinkedArrayQueue.clear();
            m150106g();
            m150108j(observer);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        JoinDisposable joinDisposable = new JoinDisposable(observer, this.f173694d, this.f173695f, this.f173696g);
        observer.mo104236a(joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.f173703d.mo149458c(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.f173703d.mo149458c(leftRightObserver2);
        this.f173099b.mo149407b(leftRightObserver);
        this.f173693c.mo149407b(leftRightObserver2);
    }
}
