package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: renamed from: a.w8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0234w8 extends AbstractC0210u4<C0045e, Flow<? extends AbstractC0172q6>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f1234a;

    /* JADX INFO: renamed from: b */
    public final C0096j0 f1235b;

    public C0234w8(InterfaceC0208u2 sPayRepository, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f1234a = sPayRepository;
        this.f1235b = exceptionHandler;
    }
}
