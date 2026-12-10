package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {

    /* JADX INFO: renamed from: b */
    final Publisher f172118b;

    /* JADX INFO: renamed from: c */
    final Publisher f172119c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f172120d;

    /* JADX INFO: renamed from: f */
    final int f172121f;

    /* JADX INFO: loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable, FlowableSequenceEqual.EqualCoordinatorHelper {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172122b;

        /* JADX INFO: renamed from: c */
        final BiPredicate f172123c;

        /* JADX INFO: renamed from: d */
        final FlowableSequenceEqual.EqualSubscriber f172124d;

        /* JADX INFO: renamed from: f */
        final FlowableSequenceEqual.EqualSubscriber f172125f;

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172126g = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        Object f172127h;

        /* JADX INFO: renamed from: i */
        Object f172128i;

        EqualCoordinator(SingleObserver singleObserver, int i3, BiPredicate biPredicate) {
            this.f172122b = singleObserver;
            this.f172123c = biPredicate;
            this.f172124d = new FlowableSequenceEqual.EqualSubscriber(this, i3);
            this.f172125f = new FlowableSequenceEqual.EqualSubscriber(this, i3);
        }

        /* JADX INFO: renamed from: a */
        void m149836a() {
            this.f172124d.m149833a();
            this.f172124d.m149834b();
            this.f172125f.m149833a();
            this.f172125f.m149834b();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* JADX INFO: renamed from: b */
        public void mo149829b(Throwable th) {
            if (this.f172126g.m150436a(th)) {
                mo149830c();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* JADX INFO: renamed from: c */
        public void mo149830c() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                SimpleQueue simpleQueue = this.f172124d.f172115g;
                SimpleQueue simpleQueue2 = this.f172125f.f172115g;
                if (simpleQueue != null && simpleQueue2 != null) {
                    while (true) {
                        if (mo149435d()) {
                            this.f172124d.m149834b();
                            this.f172125f.m149834b();
                            return;
                        }
                        if (this.f172126g.get() != null) {
                            m149836a();
                            this.f172122b.onError(this.f172126g.m150437b());
                            return;
                        }
                        boolean z2 = this.f172124d.f172116h;
                        Object objPoll = this.f172127h;
                        if (objPoll == null) {
                            try {
                                objPoll = simpleQueue.poll();
                                this.f172127h = objPoll;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                m149836a();
                                this.f172126g.m150436a(th);
                                this.f172122b.onError(this.f172126g.m150437b());
                                return;
                            }
                        }
                        boolean z3 = objPoll == null;
                        boolean z4 = this.f172125f.f172116h;
                        Object objPoll2 = this.f172128i;
                        if (objPoll2 == null) {
                            try {
                                objPoll2 = simpleQueue2.poll();
                                this.f172128i = objPoll2;
                            } catch (Throwable th2) {
                                Exceptions.m149474b(th2);
                                m149836a();
                                this.f172126g.m150436a(th2);
                                this.f172122b.onError(this.f172126g.m150437b());
                                return;
                            }
                        }
                        boolean z5 = objPoll2 == null;
                        if (z2 && z4 && z3 && z5) {
                            this.f172122b.onSuccess(Boolean.TRUE);
                            return;
                        }
                        if (z2 && z4 && z3 != z5) {
                            m149836a();
                            this.f172122b.onSuccess(Boolean.FALSE);
                            return;
                        }
                        if (z3 || z5) {
                            break;
                        }
                        try {
                            if (!this.f172123c.mo149476a(objPoll, objPoll2)) {
                                m149836a();
                                this.f172122b.onSuccess(Boolean.FALSE);
                                return;
                            } else {
                                this.f172127h = null;
                                this.f172128i = null;
                                this.f172124d.m149835c();
                                this.f172125f.m149835c();
                            }
                        } catch (Throwable th3) {
                            Exceptions.m149474b(th3);
                            m149836a();
                            this.f172126g.m150436a(th3);
                            this.f172122b.onError(this.f172126g.m150437b());
                            return;
                        }
                    }
                } else if (mo149435d()) {
                    this.f172124d.m149834b();
                    this.f172125f.m149834b();
                    return;
                } else if (this.f172126g.get() != null) {
                    m149836a();
                    this.f172122b.onError(this.f172126g.m150437b());
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172124d.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172124d.m149833a();
            this.f172125f.m149833a();
            if (getAndIncrement() == 0) {
                this.f172124d.m149834b();
                this.f172125f.m149834b();
            }
        }

        /* JADX INFO: renamed from: e */
        void m149837e(Publisher publisher, Publisher publisher2) {
            publisher.mo149366f(this.f172124d);
            publisher2.mo149366f(this.f172125f);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f172121f, this.f172120d);
        singleObserver.mo149442a(equalCoordinator);
        equalCoordinator.m149837e(this.f172118b, this.f172119c);
    }
}
