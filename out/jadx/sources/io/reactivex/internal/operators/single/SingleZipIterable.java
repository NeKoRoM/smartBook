package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleZipIterable<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final Iterable f174812b;

    /* JADX INFO: renamed from: c */
    final Function f174813c;

    /* JADX INFO: loaded from: classes3.dex */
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
            return ObjectHelper.m149532d(SingleZipIterable.this.f174813c.apply(new Object[]{obj}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        SingleSource[] singleSourceArr = new SingleSource[8];
        try {
            int i3 = 0;
            for (SingleSource singleSource : this.f174812b) {
                if (singleSource == null) {
                    EmptyDisposable.m149501p(new NullPointerException("One of the sources is null"), singleObserver);
                    return;
                }
                if (i3 == singleSourceArr.length) {
                    singleSourceArr = (SingleSource[]) Arrays.copyOf(singleSourceArr, (i3 >> 2) + i3);
                }
                int i4 = i3 + 1;
                singleSourceArr[i3] = singleSource;
                i3 = i4;
            }
            if (i3 == 0) {
                EmptyDisposable.m149501p(new NoSuchElementException(), singleObserver);
                return;
            }
            if (i3 == 1) {
                singleSourceArr[0].mo149440b(new SingleMap.MapSingleObserver(singleObserver, new SingletonArrayFunc()));
                return;
            }
            SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(singleObserver, i3, this.f174813c);
            singleObserver.mo149442a(zipCoordinator);
            for (int i5 = 0; i5 < i3 && !zipCoordinator.mo149435d(); i5++) {
                singleSourceArr[i5].mo149440b(zipCoordinator.f174808d[i5]);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
