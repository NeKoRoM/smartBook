package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: a.n8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0144n8 extends AbstractC0120l4<C0203t7> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f821a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f822b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0087i1 f823c;

    /* JADX INFO: renamed from: d */
    public final C0096j0 f824d;

    public C0144n8(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, InterfaceC0087i1 sPayDataContract, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f821a = sPayRepository;
        this.f822b = sPayStorage;
        this.f823c = sPayDataContract;
        this.f824d = exceptionHandler;
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0043d8(this, (C0203t7) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
