package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableWithLatestFromMany<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final ObservableSource[] f174359c;

    /* JADX INFO: renamed from: d */
    final Iterable f174360d;

    /* JADX INFO: renamed from: f */
    final Function f174361f;

    /* JADX INFO: loaded from: classes14.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return ObjectHelper.m149532d(ObservableWithLatestFromMany.this.f174361f.apply(new Object[]{obj}), "The combiner returned a null value");
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174363b;

        /* JADX INFO: renamed from: c */
        final Function f174364c;

        /* JADX INFO: renamed from: d */
        final WithLatestInnerObserver[] f174365d;

        /* JADX INFO: renamed from: f */
        final AtomicReferenceArray f174366f;

        /* JADX INFO: renamed from: g */
        final AtomicReference f174367g;

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f174368h;

        /* JADX INFO: renamed from: i */
        volatile boolean f174369i;

        WithLatestFromObserver(Observer observer, Function function, int i3) {
            this.f174363b = observer;
            this.f174364c = function;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                withLatestInnerObserverArr[i4] = new WithLatestInnerObserver(this, i4);
            }
            this.f174365d = withLatestInnerObserverArr;
            this.f174366f = new AtomicReferenceArray(i3);
            this.f174367g = new AtomicReference();
            this.f174368h = new AtomicThrowable();
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174367g, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150238b(int i3) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.f174365d;
            for (int i4 = 0; i4 < withLatestInnerObserverArr.length; i4++) {
                if (i4 != i3) {
                    withLatestInnerObserverArr[i4].m150243b();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m150239c(int i3, boolean z2) {
            if (z2) {
                return;
            }
            this.f174369i = true;
            m150238b(i3);
            HalfSerializer.m150460a(this.f174363b, this, this.f174368h);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f174367g.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174367g);
            for (WithLatestInnerObserver withLatestInnerObserver : this.f174365d) {
                withLatestInnerObserver.m150243b();
            }
        }

        /* JADX INFO: renamed from: e */
        void m150240e(int i3, Throwable th) {
            this.f174369i = true;
            DisposableHelper.m149487a(this.f174367g);
            m150238b(i3);
            HalfSerializer.m150462c(this.f174363b, th, this, this.f174368h);
        }

        /* JADX INFO: renamed from: f */
        void m150241f(int i3, Object obj) {
            this.f174366f.set(i3, obj);
        }

        /* JADX INFO: renamed from: g */
        void m150242g(ObservableSource[] observableSourceArr, int i3) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.f174365d;
            AtomicReference atomicReference = this.f174367g;
            for (int i4 = 0; i4 < i3 && !DisposableHelper.m149488b((Disposable) atomicReference.get()) && !this.f174369i; i4++) {
                observableSourceArr[i4].mo149407b(withLatestInnerObserverArr[i4]);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174369i) {
                return;
            }
            this.f174369i = true;
            m150238b(-1);
            HalfSerializer.m150460a(this.f174363b, this, this.f174368h);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174369i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174369i = true;
            m150238b(-1);
            HalfSerializer.m150462c(this.f174363b, th, this, this.f174368h);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174369i) {
                return;
            }
            AtomicReferenceArray atomicReferenceArray = this.f174366f;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i3 = 0;
            objArr[0] = obj;
            while (i3 < length) {
                Object obj2 = atomicReferenceArray.get(i3);
                if (obj2 == null) {
                    return;
                }
                i3++;
                objArr[i3] = obj2;
            }
            try {
                HalfSerializer.m150464e(this.f174363b, ObjectHelper.m149532d(this.f174364c.apply(objArr), "combiner returned a null value"), this, this.f174368h);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                dispose();
                onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class WithLatestInnerObserver extends AtomicReference<Disposable> implements Observer<Object> {

        /* JADX INFO: renamed from: b */
        final WithLatestFromObserver f174370b;

        /* JADX INFO: renamed from: c */
        final int f174371c;

        /* JADX INFO: renamed from: d */
        boolean f174372d;

        WithLatestInnerObserver(WithLatestFromObserver withLatestFromObserver, int i3) {
            this.f174370b = withLatestFromObserver;
            this.f174371c = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150243b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174370b.m150239c(this.f174371c, this.f174372d);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174370b.m150240e(this.f174371c, th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (!this.f174372d) {
                this.f174372d = true;
            }
            this.f174370b.m150241f(this.f174371c, obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        int length;
        ObservableSource[] observableSourceArr = this.f174359c;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            try {
                length = 0;
                for (ObservableSource observableSource : this.f174360d) {
                    if (length == observableSourceArr.length) {
                        observableSourceArr = (ObservableSource[]) Arrays.copyOf(observableSourceArr, (length >> 1) + length);
                    }
                    int i3 = length + 1;
                    observableSourceArr[length] = observableSource;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149500n(th, observer);
                return;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            new ObservableMap(this.f173099b, new SingletonArrayFunc()).mo149426z(observer);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(observer, this.f174361f, length);
        observer.mo104236a(withLatestFromObserver);
        withLatestFromObserver.m150242g(observableSourceArr, length);
        this.f173099b.mo149407b(withLatestFromObserver);
    }
}
