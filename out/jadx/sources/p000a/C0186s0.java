package p000a;

import androidx.p504lifecycle.ViewModelKt;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: a.s0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C0186s0 extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final MutableStateFlow f1000h;

    /* JADX INFO: renamed from: i */
    public final StateFlow f1001i;

    /* JADX INFO: renamed from: j */
    public final MutableStateFlow f1002j;

    /* JADX INFO: renamed from: k */
    public final StateFlow f1003k;

    /* JADX INFO: renamed from: l */
    public final StateFlow f1004l;

    /* JADX INFO: renamed from: m */
    public final MutableStateFlow f1005m;

    /* JADX INFO: renamed from: n */
    public final StateFlow f1006n;

    /* JADX INFO: renamed from: a.s0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a implements AbstractC0058f2.a {

        /* JADX INFO: renamed from: a */
        public final String f1007a;

        public a(String str) {
            this.f1007a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f1007a, ((a) obj).f1007a);
        }

        public final int hashCode() {
            String str = this.f1007a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("AgreementArgs(url="), this.f1007a, ')');
        }
    }

    /* JADX INFO: renamed from: a.s0$b */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.AgreementBottomSheetViewModel$agreementTitle$1", m151441f = "AgreementBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function3<Map<String, ? extends String>, String, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Map f1008l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ String f1009m;

        public b(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            b bVar = new b((Continuation) obj3);
            bVar.f1008l = (Map) obj;
            bVar.f1009m = (String) obj2;
            return bVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            Map map = this.f1008l;
            String str = this.f1009m;
            if (str == null || map == null) {
                return null;
            }
            return (String) map.get(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0186s0(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract) {
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        StateFlow stateFlowMo96m = sPayDataContract.mo96m();
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f1000h = mutableStateFlowM159308a;
        StateFlow stateFlowM159099c = FlowKt.m159099c(mutableStateFlowM159308a);
        this.f1001i = stateFlowM159099c;
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(null);
        this.f1002j = mutableStateFlowM159308a2;
        this.f1003k = FlowKt.m159099c(mutableStateFlowM159308a2);
        this.f1004l = FlowKt.m159094Z(FlowKt.m159111l(stateFlowMo96m, stateFlowM159099c, new b(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(SharingStarted.INSTANCE, 0L, 0L, 3, null), null);
        MutableStateFlow mutableStateFlowM159308a3 = StateFlowKt.m159308a(null);
        this.f1005m = mutableStateFlowM159308a3;
        this.f1006n = FlowKt.m159099c(mutableStateFlowM159308a3);
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: g */
    public final void mo53g(AbstractC0058f2.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f1000h.setValue(((a) aVar).f1007a);
    }
}
