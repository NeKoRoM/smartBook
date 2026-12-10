package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Publisher[] f171227c;

    /* JADX INFO: renamed from: d */
    final boolean f171228d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: k */
        final Subscriber f171229k;

        /* JADX INFO: renamed from: l */
        final Publisher[] f171230l;

        /* JADX INFO: renamed from: m */
        final boolean f171231m;

        /* JADX INFO: renamed from: n */
        final AtomicInteger f171232n;

        /* JADX INFO: renamed from: o */
        int f171233o;

        /* JADX INFO: renamed from: p */
        List f171234p;

        /* JADX INFO: renamed from: q */
        long f171235q;

        ConcatArraySubscriber(Publisher[] publisherArr, boolean z2, Subscriber subscriber) {
            super(false);
            this.f171229k = subscriber;
            this.f171230l = publisherArr;
            this.f171231m = z2;
            this.f171232n = new AtomicInteger();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171232n.getAndIncrement() == 0) {
                Publisher[] publisherArr = this.f171230l;
                int length = publisherArr.length;
                int i3 = this.f171233o;
                while (i3 != length) {
                    Publisher publisher = publisherArr[i3];
                    if (publisher == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (!this.f171231m) {
                            this.f171229k.onError(nullPointerException);
                            return;
                        }
                        List arrayList = this.f171234p;
                        if (arrayList == null) {
                            arrayList = new ArrayList((length - i3) + 1);
                            this.f171234p = arrayList;
                        }
                        arrayList.add(nullPointerException);
                        i3++;
                    } else {
                        long j3 = this.f171235q;
                        if (j3 != 0) {
                            this.f171235q = 0L;
                            m150417i(j3);
                        }
                        publisher.mo149366f(this);
                        i3++;
                        this.f171233o = i3;
                        if (this.f171232n.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List list = this.f171234p;
                if (list == null) {
                    this.f171229k.onComplete();
                } else if (list.size() == 1) {
                    this.f171229k.onError((Throwable) list.get(0));
                } else {
                    this.f171229k.onError(new CompositeException(list));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171231m) {
                this.f171229k.onError(th);
                return;
            }
            List arrayList = this.f171234p;
            if (arrayList == null) {
                arrayList = new ArrayList((this.f171230l.length - this.f171233o) + 1);
                this.f171234p = arrayList;
            }
            arrayList.add(th);
            onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171235q++;
            this.f171229k.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.f171227c, this.f171228d, subscriber);
        subscriber.mo149384e(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }
}
