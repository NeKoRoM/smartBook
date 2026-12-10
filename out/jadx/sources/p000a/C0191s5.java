package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: a.s5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0191s5 extends AbstractC0120l4<C0041d6> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f1038a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f1039b;

    /* JADX INFO: renamed from: c */
    public final C0127m1 f1040c;

    /* JADX INFO: renamed from: d */
    public final C0096j0 f1041d;

    public C0191s5(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, C0127m1 bnplHandler, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f1038a = sPayRepository;
        this.f1039b = sPayStorage;
        this.f1040c = bnplHandler;
        this.f1041d = exceptionHandler;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0091i5(this, (C0041d6) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
