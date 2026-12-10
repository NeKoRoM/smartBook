package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class SerializedSubscriber<T> implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: b */
    final Subscriber f175360b;

    /* JADX INFO: renamed from: c */
    final boolean f175361c;

    /* JADX INFO: renamed from: d */
    Subscription f175362d;

    /* JADX INFO: renamed from: f */
    boolean f175363f;

    /* JADX INFO: renamed from: g */
    AppendOnlyLinkedArrayList f175364g;

    /* JADX INFO: renamed from: h */
    volatile boolean f175365h;

    public SerializedSubscriber(Subscriber subscriber) {
        this(subscriber, false);
    }

    public SerializedSubscriber(Subscriber subscriber, boolean z2) {
        this.f175360b = subscriber;
        this.f175361c = z2;
    }

    /* JADX INFO: renamed from: a */
    void m150648a() {
        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
        do {
            synchronized (this) {
                try {
                    appendOnlyLinkedArrayList = this.f175364g;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f175363f = false;
                        return;
                    }
                    this.f175364g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!appendOnlyLinkedArrayList.m150429b(this.f175360b));
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f175362d.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f175362d, subscription)) {
            this.f175362d = subscription;
            this.f175360b.mo149384e(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175365h) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175365h) {
                    return;
                }
                if (!this.f175363f) {
                    this.f175365h = true;
                    this.f175363f = true;
                    this.f175360b.onComplete();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175364g;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175364g = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150474e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f175365h) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z2 = true;
                if (!this.f175365h) {
                    if (this.f175363f) {
                        this.f175365h = true;
                        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175364g;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                            this.f175364g = appendOnlyLinkedArrayList;
                        }
                        Object objM150476i = NotificationLite.m150476i(th);
                        if (this.f175361c) {
                            appendOnlyLinkedArrayList.m150430c(objM150476i);
                        } else {
                            appendOnlyLinkedArrayList.m150432e(objM150476i);
                        }
                        return;
                    }
                    this.f175365h = true;
                    this.f175363f = true;
                    z2 = false;
                }
                if (z2) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f175360b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f175365h) {
            return;
        }
        if (obj == null) {
            this.f175362d.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f175365h) {
                    return;
                }
                if (!this.f175363f) {
                    this.f175363f = true;
                    this.f175360b.onNext(obj);
                    m150648a();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175364g;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175364g = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150481p(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        this.f175362d.request(j3);
    }
}
