package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeZipArray<T, R> extends Maybe<R> {

    /* JADX INFO: renamed from: b */
    final MaybeSource[] f172872b;

    /* JADX INFO: renamed from: c */
    final Function f172873c;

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
            return ObjectHelper.m149532d(MaybeZipArray.this.f172873c.apply(new Object[]{obj}), "The zipper returned a null value");
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172875b;

        /* JADX INFO: renamed from: c */
        final Function f172876c;

        /* JADX INFO: renamed from: d */
        final ZipMaybeObserver[] f172877d;

        /* JADX INFO: renamed from: f */
        final Object[] f172878f;

        ZipCoordinator(MaybeObserver maybeObserver, int i3, Function function) {
            super(i3);
            this.f172875b = maybeObserver;
            this.f172876c = function;
            ZipMaybeObserver[] zipMaybeObserverArr = new ZipMaybeObserver[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                zipMaybeObserverArr[i4] = new ZipMaybeObserver(this, i4);
            }
            this.f172877d = zipMaybeObserverArr;
            this.f172878f = new Object[i3];
        }

        /* JADX INFO: renamed from: a */
        void m149931a(int i3) {
            ZipMaybeObserver[] zipMaybeObserverArr = this.f172877d;
            int length = zipMaybeObserverArr.length;
            for (int i4 = 0; i4 < i3; i4++) {
                zipMaybeObserverArr[i4].m149935b();
            }
            while (true) {
                i3++;
                if (i3 >= length) {
                    return;
                } else {
                    zipMaybeObserverArr[i3].m149935b();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149932b(int i3) {
            if (getAndSet(0) > 0) {
                m149931a(i3);
                this.f172875b.onComplete();
            }
        }

        /* JADX INFO: renamed from: c */
        void m149933c(Throwable th, int i3) {
            if (getAndSet(0) <= 0) {
                RxJavaPlugins.m150538s(th);
            } else {
                m149931a(i3);
                this.f172875b.onError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() <= 0;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver zipMaybeObserver : this.f172877d) {
                    zipMaybeObserver.m149935b();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m149934e(Object obj, int i3) {
            this.f172878f[i3] = obj;
            if (decrementAndGet() == 0) {
                try {
                    this.f172875b.onSuccess(ObjectHelper.m149532d(this.f172876c.apply(this.f172878f), "The zipper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172875b.onError(th);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final ZipCoordinator f172879b;

        /* JADX INFO: renamed from: c */
        final int f172880c;

        ZipMaybeObserver(ZipCoordinator zipCoordinator, int i3) {
            this.f172879b = zipCoordinator;
            this.f172880c = i3;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m149935b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172879b.m149932b(this.f172880c);
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172879b.m149933c(th, this.f172880c);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172879b.m149934e(obj, this.f172880c);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        MaybeSource[] maybeSourceArr = this.f172872b;
        int length = maybeSourceArr.length;
        if (length == 1) {
            maybeSourceArr[0].mo149385b(new MaybeMap.MapMaybeObserver(maybeObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(maybeObserver, length, this.f172873c);
        maybeObserver.mo149387a(zipCoordinator);
        for (int i3 = 0; i3 < length && !zipCoordinator.mo149435d(); i3++) {
            MaybeSource maybeSource = maybeSourceArr[i3];
            if (maybeSource == null) {
                zipCoordinator.m149933c(new NullPointerException("One of the sources is null"), i3);
                return;
            }
            maybeSource.mo149385b(zipCoordinator.f172877d[i3]);
        }
    }
}
