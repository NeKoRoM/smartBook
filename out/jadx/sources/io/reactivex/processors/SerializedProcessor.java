package io.reactivex.processors;

import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
final class SerializedProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: c */
    final FlowableProcessor f175220c;

    /* JADX INFO: renamed from: d */
    boolean f175221d;

    /* JADX INFO: renamed from: f */
    AppendOnlyLinkedArrayList f175222f;

    /* JADX INFO: renamed from: g */
    volatile boolean f175223g;

    SerializedProcessor(FlowableProcessor flowableProcessor) {
        this.f175220c = flowableProcessor;
    }

    /* JADX INFO: renamed from: A */
    void m150579A() {
        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                try {
                    appendOnlyLinkedArrayList = this.f175222f;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f175221d = false;
                        return;
                    }
                    this.f175222f = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            appendOnlyLinkedArrayList.m150429b(this.f175220c);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        boolean z2 = true;
        if (!this.f175223g) {
            synchronized (this) {
                try {
                    if (!this.f175223g) {
                        if (this.f175221d) {
                            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175222f;
                            if (appendOnlyLinkedArrayList == null) {
                                appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                                this.f175222f = appendOnlyLinkedArrayList;
                            }
                            appendOnlyLinkedArrayList.m150430c(NotificationLite.m150482q(subscription));
                            return;
                        }
                        this.f175221d = true;
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            subscription.cancel();
        } else {
            this.f175220c.mo149384e(subscription);
            m150579A();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175223g) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175223g) {
                    return;
                }
                this.f175223g = true;
                if (!this.f175221d) {
                    this.f175221d = true;
                    this.f175220c.onComplete();
                    return;
                }
                AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175222f;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                    this.f175222f = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.m150430c(NotificationLite.m150474e());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f175223g) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z2 = true;
                if (!this.f175223g) {
                    this.f175223g = true;
                    if (this.f175221d) {
                        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175222f;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                            this.f175222f = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m150432e(NotificationLite.m150476i(th));
                        return;
                    }
                    this.f175221d = true;
                    z2 = false;
                }
                if (z2) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f175220c.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f175223g) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175223g) {
                    return;
                }
                if (!this.f175221d) {
                    this.f175221d = true;
                    this.f175220c.onNext(obj);
                    m150579A();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175222f;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175222f = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150481p(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f175220c.mo149366f(subscriber);
    }
}
