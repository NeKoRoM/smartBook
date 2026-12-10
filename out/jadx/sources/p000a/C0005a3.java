package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: a.a3 */
/* JADX INFO: loaded from: classes8.dex */
public final class C0005a3 extends AbstractC0120l4<C0119l3> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f53a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f54b;

    /* JADX INFO: renamed from: c */
    public final C0096j0 f55c;

    public C0005a3(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f53a = sPayRepository;
        this.f54b = sPayStorage;
        this.f55c = exceptionHandler;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0178r2(z2, this, (C0119l3) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
