package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableMergeWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final CompletableSource f173738c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173739b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f173740c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f173741d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173742f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        volatile boolean f173743g;

        /* JADX INFO: renamed from: h */
        volatile boolean f173744h;

        /* JADX INFO: loaded from: classes2.dex */
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final MergeWithObserver f173745b;

            OtherObserver(MergeWithObserver mergeWithObserver) {
                this.f173745b = mergeWithObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173745b.m150110b();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f173745b.m150111c(th);
            }
        }

        MergeWithObserver(Observer observer) {
            this.f173739b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173740c, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150110b() {
            this.f173744h = true;
            if (this.f173743g) {
                HalfSerializer.m150460a(this.f173739b, this, this.f173742f);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150111c(Throwable th) {
            DisposableHelper.m149487a(this.f173740c);
            HalfSerializer.m150462c(this.f173739b, th, this, this.f173742f);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173740c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f173740c);
            DisposableHelper.m149487a(this.f173741d);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173743g = true;
            if (this.f173744h) {
                HalfSerializer.m150460a(this.f173739b, this, this.f173742f);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f173741d);
            HalfSerializer.m150462c(this.f173739b, th, this, this.f173742f);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            HalfSerializer.m150464e(this.f173739b, obj, this, this.f173742f);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo104236a(mergeWithObserver);
        this.f173099b.mo149407b(mergeWithObserver);
        this.f173738c.mo149356b(mergeWithObserver.f173741d);
    }
}
