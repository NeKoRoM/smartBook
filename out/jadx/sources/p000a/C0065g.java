package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C0065g extends AbstractC0079h3 {

    /* JADX INFO: renamed from: i */
    public final StateFlow f411i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0065g(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0112k6 clearSdkUtil) {
        super(dynatraceUtil, sPayDataContract, clearSdkUtil);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(clearSdkUtil, "clearSdkUtil");
        this.f411i = FlowKt.m159099c(StateFlowKt.m159308a(new C0002a0(Boolean.FALSE)));
    }
}
