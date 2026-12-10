package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: renamed from: a.p1 */
/* JADX INFO: loaded from: classes10.dex */
public final class C0157p1 extends AbstractC0210u4<C0257z1, Flow<? extends AbstractC0172q6>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f863a;

    /* JADX INFO: renamed from: b */
    public final C0096j0 f864b;

    public C0157p1(InterfaceC0208u2 sPayRepository, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f863a = sPayRepository;
        this.f864b = exceptionHandler;
    }
}
