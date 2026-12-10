package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class MaybeZipIterable<T, R> extends Maybe<R> {

    /* JADX INFO: renamed from: b */
    final Iterable f172881b;

    /* JADX INFO: renamed from: c */
    final Function f172882c;

    /* JADX INFO: loaded from: classes8.dex */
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
            return ObjectHelper.m149532d(MaybeZipIterable.this.f172882c.apply(new Object[]{obj}), "The zipper returned a null value");
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        MaybeSource[] maybeSourceArr = new MaybeSource[8];
        try {
            int i3 = 0;
            for (MaybeSource maybeSource : this.f172881b) {
                if (maybeSource == null) {
                    EmptyDisposable.m149499i(new NullPointerException("One of the sources is null"), maybeObserver);
                    return;
                }
                if (i3 == maybeSourceArr.length) {
                    maybeSourceArr = (MaybeSource[]) Arrays.copyOf(maybeSourceArr, (i3 >> 2) + i3);
                }
                int i4 = i3 + 1;
                maybeSourceArr[i3] = maybeSource;
                i3 = i4;
            }
            if (i3 == 0) {
                EmptyDisposable.m149496b(maybeObserver);
                return;
            }
            if (i3 == 1) {
                maybeSourceArr[0].mo149385b(new MaybeMap.MapMaybeObserver(maybeObserver, new SingletonArrayFunc()));
                return;
            }
            MaybeZipArray.ZipCoordinator zipCoordinator = new MaybeZipArray.ZipCoordinator(maybeObserver, i3, this.f172882c);
            maybeObserver.mo149387a(zipCoordinator);
            for (int i5 = 0; i5 < i3 && !zipCoordinator.mo149435d(); i5++) {
                maybeSourceArr[i5].mo149385b(zipCoordinator.f172877d[i5]);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149499i(th, maybeObserver);
        }
    }
}
