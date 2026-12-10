package p000a;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: a.s2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0188s2 extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final MutableStateFlow f1023h;

    /* JADX INFO: renamed from: i */
    public final StateFlow f1024i;

    /* JADX INFO: renamed from: j */
    public final MutableStateFlow f1025j;

    /* JADX INFO: renamed from: k */
    public final StateFlow f1026k;

    /* JADX INFO: renamed from: a.s2$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a implements AbstractC0058f2.a {

        /* JADX INFO: renamed from: a */
        public final String f1027a;

        public a(String str) {
            this.f1027a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f1027a, ((a) obj).f1027a);
        }

        public final int hashCode() {
            String str = this.f1027a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("LoadingArgs(title="), this.f1027a, ')');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0188s2(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract) {
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f1023h = mutableStateFlowM159308a;
        this.f1024i = FlowKt.m159099c(mutableStateFlowM159308a);
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(Boolean.TRUE);
        this.f1025j = mutableStateFlowM159308a2;
        this.f1026k = FlowKt.m159099c(mutableStateFlowM159308a2);
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: g */
    public final void mo53g(AbstractC0058f2.a aVar) {
        if (aVar == null) {
            return;
        }
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        if (aVar2 != null) {
            this.f1023h.setValue(aVar2.f1027a);
        }
    }
}
