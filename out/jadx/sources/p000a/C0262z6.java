package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: a.z6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0262z6 extends AbstractC0120l4<C0103j7> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f1337a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f1338b;

    /* JADX INFO: renamed from: c */
    public final C0127m1 f1339c;

    /* JADX INFO: renamed from: d */
    public final C0096j0 f1340d;

    public C0262z6(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, C0127m1 bnplHandler, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f1337a = sPayRepository;
        this.f1338b = sPayStorage;
        this.f1339c = bnplHandler;
        this.f1340d = exceptionHandler;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0152o6(this, (C0103j7) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
