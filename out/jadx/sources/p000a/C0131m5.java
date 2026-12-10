package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: a.m5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0131m5 implements InterfaceC0029c5 {

    /* JADX INFO: renamed from: a */
    public final MutableStateFlow f721a;

    /* JADX INFO: renamed from: b */
    public final StateFlow f722b;

    public C0131m5() {
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(new C0002a0(AbstractC0172q6.e.f948a));
        this.f721a = mutableStateFlowM159308a;
        this.f722b = FlowKt.m159099c(mutableStateFlowM159308a);
    }

    @Override // p000a.InterfaceC0029c5
    /* JADX INFO: renamed from: a */
    public final StateFlow mo30a() {
        return this.f722b;
    }

    @Override // p000a.InterfaceC0029c5
    /* JADX INFO: renamed from: a */
    public final void mo31a(AbstractC0172q6 income) {
        Intrinsics.m151744j(income, "income");
        this.f721a.setValue(new C0002a0(income));
    }
}
