package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableCreate<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final FlowableOnSubscribe f171303c;

    /* JADX INFO: renamed from: d */
    final BackpressureStrategy f171304d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableCreate$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C247651 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f171305a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            f171305a = iArr;
            try {
                iArr[BackpressureStrategy.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f171305a[BackpressureStrategy.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f171305a[BackpressureStrategy.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f171305a[BackpressureStrategy.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static abstract class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171306b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f171307c = new SequentialDisposable();

        BaseEmitter(Subscriber subscriber) {
            this.f171306b = subscriber;
        }

        /* JADX INFO: renamed from: a */
        protected void m149633a() {
            if (m149635c()) {
                return;
            }
            try {
                this.f171306b.onComplete();
            } finally {
                this.f171307c.dispose();
            }
        }

        /* JADX INFO: renamed from: b */
        protected boolean m149634b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (m149635c()) {
                return false;
            }
            try {
                this.f171306b.onError(th);
                return true;
            } finally {
                this.f171307c.dispose();
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m149635c() {
            return this.f171307c.mo149435d();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f171307c.dispose();
            mo149638f();
        }

        /* JADX INFO: renamed from: d */
        public final void m149636d(Throwable th) {
            if (mo149639g(th)) {
                return;
            }
            RxJavaPlugins.m150538s(th);
        }

        /* JADX INFO: renamed from: e */
        void mo149637e() {
        }

        /* JADX INFO: renamed from: f */
        void mo149638f() {
        }

        /* JADX INFO: renamed from: g */
        public boolean mo149639g(Throwable th) {
            return m149634b(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
                mo149637e();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {

        /* JADX INFO: renamed from: d */
        final SpscLinkedArrayQueue f171308d;

        /* JADX INFO: renamed from: f */
        Throwable f171309f;

        /* JADX INFO: renamed from: g */
        volatile boolean f171310g;

        /* JADX INFO: renamed from: h */
        final AtomicInteger f171311h;

        BufferAsyncEmitter(Subscriber subscriber, int i3) {
            super(subscriber);
            this.f171308d = new SpscLinkedArrayQueue(i3);
            this.f171311h = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: e */
        void mo149637e() {
            m149640i();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: f */
        void mo149638f() {
            if (this.f171311h.getAndIncrement() == 0) {
                this.f171308d.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: g */
        public boolean mo149639g(Throwable th) {
            if (this.f171310g || m149635c()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f171309f = th;
            this.f171310g = true;
            m149640i();
            return true;
        }

        /* JADX INFO: renamed from: i */
        void m149640i() {
            if (this.f171311h.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f171306b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171308d;
            int iAddAndGet = 1;
            do {
                long j3 = get();
                long j4 = 0;
                while (j4 != j3) {
                    if (m149635c()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z2 = this.f171310g;
                    Object objPoll = spscLinkedArrayQueue.poll();
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        Throwable th = this.f171309f;
                        if (th != null) {
                            m149634b(th);
                            return;
                        } else {
                            m149633a();
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(objPoll);
                    j4++;
                }
                if (j4 == j3) {
                    if (m149635c()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z4 = this.f171310g;
                    boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                    if (z4 && zIsEmpty) {
                        Throwable th2 = this.f171309f;
                        if (th2 != null) {
                            m149634b(th2);
                            return;
                        } else {
                            m149633a();
                            return;
                        }
                    }
                }
                if (j4 != 0) {
                    BackpressureHelper.m150442e(this, j4);
                }
                iAddAndGet = this.f171311h.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        DropAsyncEmitter(Subscriber subscriber) {
            super(subscriber);
        }
    }

    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        ErrorAsyncEmitter(Subscriber subscriber) {
            super(subscriber);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {

        /* JADX INFO: renamed from: d */
        final AtomicReference f171312d;

        /* JADX INFO: renamed from: f */
        Throwable f171313f;

        /* JADX INFO: renamed from: g */
        volatile boolean f171314g;

        /* JADX INFO: renamed from: h */
        final AtomicInteger f171315h;

        LatestAsyncEmitter(Subscriber subscriber) {
            super(subscriber);
            this.f171312d = new AtomicReference();
            this.f171315h = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: e */
        void mo149637e() {
            m149641i();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: f */
        void mo149638f() {
            if (this.f171315h.getAndIncrement() == 0) {
                this.f171312d.lazySet(null);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        /* JADX INFO: renamed from: g */
        public boolean mo149639g(Throwable th) {
            if (this.f171314g || m149635c()) {
                return false;
            }
            if (th == null) {
                m149636d(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.f171313f = th;
            this.f171314g = true;
            m149641i();
            return true;
        }

        /* JADX INFO: renamed from: i */
        void m149641i() {
            if (this.f171315h.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f171306b;
            AtomicReference atomicReference = this.f171312d;
            int iAddAndGet = 1;
            do {
                long j3 = get();
                long j4 = 0;
                while (true) {
                    if (j4 == j3) {
                        break;
                    }
                    if (m149635c()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z2 = this.f171314g;
                    Object andSet = atomicReference.getAndSet(null);
                    boolean z3 = andSet == null;
                    if (z2 && z3) {
                        Throwable th = this.f171313f;
                        if (th != null) {
                            m149634b(th);
                            return;
                        } else {
                            m149633a();
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(andSet);
                    j4++;
                }
                if (j4 == j3) {
                    if (m149635c()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z4 = this.f171314g;
                    boolean z5 = atomicReference.get() == null;
                    if (z4 && z5) {
                        Throwable th2 = this.f171313f;
                        if (th2 != null) {
                            m149634b(th2);
                            return;
                        } else {
                            m149633a();
                            return;
                        }
                    }
                }
                if (j4 != 0) {
                    BackpressureHelper.m150442e(this, j4);
                }
                iAddAndGet = this.f171315h.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    static final class MissingEmitter<T> extends BaseEmitter<T> {
        MissingEmitter(Subscriber subscriber) {
            super(subscriber);
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        NoOverflowBaseAsyncEmitter(Subscriber subscriber) {
            super(subscriber);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {

        /* JADX INFO: renamed from: b */
        final BaseEmitter f171316b;

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f171316b.toString();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        BaseEmitter missingEmitter;
        int i3 = C247651.f171305a[this.f171304d.ordinal()];
        if (i3 == 1) {
            missingEmitter = new MissingEmitter(subscriber);
        } else if (i3 == 2) {
            missingEmitter = new ErrorAsyncEmitter(subscriber);
        } else if (i3 != 3) {
            missingEmitter = i3 != 4 ? new BufferAsyncEmitter(subscriber, Flowable.m149361a()) : new LatestAsyncEmitter(subscriber);
        } else {
            missingEmitter = new DropAsyncEmitter(subscriber);
        }
        subscriber.mo149384e(missingEmitter);
        try {
            this.f171303c.m149382a(missingEmitter);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            missingEmitter.m149636d(th);
        }
    }
}
