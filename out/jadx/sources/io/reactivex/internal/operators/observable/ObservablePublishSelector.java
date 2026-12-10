package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public final class ObservablePublishSelector<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173815c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class SourceObserver<T, R> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final PublishSubject f173816b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f173817c;

        SourceObserver(PublishSubject publishSubject, AtomicReference atomicReference) {
            this.f173816b = publishSubject;
            this.f173817c = atomicReference;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173817c, disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173816b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173816b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173816b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class TargetObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173818b;

        /* JADX INFO: renamed from: c */
        Disposable f173819c;

        TargetObserver(Observer observer) {
            this.f173818b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173819c, disposable)) {
                this.f173819c = disposable;
                this.f173818b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173819c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173819c.dispose();
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149487a(this);
            this.f173818b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this);
            this.f173818b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173818b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        PublishSubject publishSubjectM150610H = PublishSubject.m150610H();
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173815c.apply(publishSubjectM150610H), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(observer);
            observableSource.mo149407b(targetObserver);
            this.f173099b.mo149407b(new SourceObserver(publishSubjectM150610H, targetObserver));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
