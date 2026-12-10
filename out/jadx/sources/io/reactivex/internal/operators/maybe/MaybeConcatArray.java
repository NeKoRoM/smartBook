package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeConcatArray<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource[] f172575c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172576b;

        /* JADX INFO: renamed from: g */
        final MaybeSource[] f172580g;

        /* JADX INFO: renamed from: h */
        int f172581h;

        /* JADX INFO: renamed from: i */
        long f172582i;

        /* JADX INFO: renamed from: c */
        final AtomicLong f172577c = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final SequentialDisposable f172579f = new SequentialDisposable();

        /* JADX INFO: renamed from: d */
        final AtomicReference f172578d = new AtomicReference(NotificationLite.COMPLETE);

        ConcatMaybeObserver(Subscriber subscriber, MaybeSource[] maybeSourceArr) {
            this.f172576b = subscriber;
            this.f172580g = maybeSourceArr;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172579f.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149895b() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f172578d;
            Subscriber subscriber = this.f172576b;
            SequentialDisposable sequentialDisposable = this.f172579f;
            while (!sequentialDisposable.mo149435d()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j3 = this.f172582i;
                        if (j3 != this.f172577c.get()) {
                            this.f172582i = j3 + 1;
                            atomicReference.lazySet(null);
                            subscriber.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!sequentialDisposable.mo149435d()) {
                        int i3 = this.f172581h;
                        MaybeSource[] maybeSourceArr = this.f172580g;
                        if (i3 == maybeSourceArr.length) {
                            subscriber.onComplete();
                            return;
                        } else {
                            this.f172581h = i3 + 1;
                            maybeSourceArr[i3].mo149385b(this);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172579f.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172578d.lazySet(NotificationLite.COMPLETE);
            m149895b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172576b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172578d.lazySet(obj);
            m149895b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172577c, j3);
                m149895b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.f172575c);
        subscriber.mo149384e(concatMaybeObserver);
        concatMaybeObserver.m149895b();
    }
}
