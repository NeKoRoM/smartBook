package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: renamed from: a.s7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C0193s7 extends AbstractC0210u4<C0032c8, Flow<? extends AbstractC0172q6>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f1042a;

    /* JADX INFO: renamed from: b */
    public final C0096j0 f1043b;

    public C0193s7(InterfaceC0208u2 sPayRepository, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f1042a = sPayRepository;
        this.f1043b = exceptionHandler;
    }
}
