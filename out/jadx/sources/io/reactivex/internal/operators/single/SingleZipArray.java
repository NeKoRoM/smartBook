package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class SingleZipArray<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource[] f174803b;

    /* JADX INFO: renamed from: c */
    final Function f174804c;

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
            return ObjectHelper.m149532d(SingleZipArray.this.f174804c.apply(new Object[]{obj}), "The zipper returned a null value");
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174806b;

        /* JADX INFO: renamed from: c */
        final Function f174807c;

        /* JADX INFO: renamed from: d */
        final ZipSingleObserver[] f174808d;

        /* JADX INFO: renamed from: f */
        final Object[] f174809f;

        ZipCoordinator(SingleObserver singleObserver, int i3, Function function) {
            super(i3);
            this.f174806b = singleObserver;
            this.f174807c = function;
            ZipSingleObserver[] zipSingleObserverArr = new ZipSingleObserver[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                zipSingleObserverArr[i4] = new ZipSingleObserver(this, i4);
            }
            this.f174808d = zipSingleObserverArr;
            this.f174809f = new Object[i3];
        }

        /* JADX INFO: renamed from: a */
        void m150306a(int i3) {
            ZipSingleObserver[] zipSingleObserverArr = this.f174808d;
            int length = zipSingleObserverArr.length;
            for (int i4 = 0; i4 < i3; i4++) {
                zipSingleObserverArr[i4].m150309b();
            }
            while (true) {
                i3++;
                if (i3 >= length) {
                    return;
                } else {
                    zipSingleObserverArr[i3].m150309b();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m150307b(Throwable th, int i3) {
            if (getAndSet(0) <= 0) {
                RxJavaPlugins.m150538s(th);
            } else {
                m150306a(i3);
                this.f174806b.onError(th);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150308c(Object obj, int i3) {
            this.f174809f[i3] = obj;
            if (decrementAndGet() == 0) {
                try {
                    this.f174806b.onSuccess(ObjectHelper.m149532d(this.f174807c.apply(this.f174809f), "The zipper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f174806b.onError(th);
                }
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
                for (ZipSingleObserver zipSingleObserver : this.f174808d) {
                    zipSingleObserver.m150309b();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ZipSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final ZipCoordinator f174810b;

        /* JADX INFO: renamed from: c */
        final int f174811c;

        ZipSingleObserver(ZipCoordinator zipCoordinator, int i3) {
            this.f174810b = zipCoordinator;
            this.f174811c = i3;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150309b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174810b.m150307b(th, this.f174811c);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174810b.m150308c(obj, this.f174811c);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        SingleSource[] singleSourceArr = this.f174803b;
        int length = singleSourceArr.length;
        if (length == 1) {
            singleSourceArr[0].mo149440b(new SingleMap.MapSingleObserver(singleObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(singleObserver, length, this.f174804c);
        singleObserver.mo149442a(zipCoordinator);
        for (int i3 = 0; i3 < length && !zipCoordinator.mo149435d(); i3++) {
            SingleSource singleSource = singleSourceArr[i3];
            if (singleSource == null) {
                zipCoordinator.m150307b(new NullPointerException("One of the sources is null"), i3);
                return;
            }
            singleSource.mo149440b(zipCoordinator.f174808d[i3]);
        }
    }
}
