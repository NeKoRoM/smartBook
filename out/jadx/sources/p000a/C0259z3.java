package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import spay.sdk.domain.model.Scenarios;

/* JADX INFO: renamed from: a.z3 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$getOrderScreenData$1", m151441f = "RedirectActivityViewModel.kt", m151442l = {329, 330}, m151443m = "invokeSuspend")
public final class C0259z3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f1331l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0038d3 f1332m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f1333n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f1334o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0259z3(C0038d3 c0038d3, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f1332m = c0038d3;
        this.f1333n = str;
        this.f1334o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0259z3(this.f1332m, this.f1333n, this.f1334o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0259z3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1331l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Scenarios scenariosMo101r = this.f1332m.f261d.mo101r();
            if (Intrinsics.m151739e(scenariosMo101r, Scenarios.ManualPayScenario.INSTANCE)) {
                C0038d3 c0038d3 = this.f1332m;
                String str = this.f1333n;
                String str2 = this.f1334o;
                this.f1331l = 1;
                if (C0038d3.m35k(c0038d3, str, str2, this) == objF) {
                    return objF;
                }
            } else if (Intrinsics.m151739e(scenariosMo101r, Scenarios.AutoPayScenario.INSTANCE)) {
                C0038d3 c0038d4 = this.f1332m;
                String str3 = this.f1333n;
                String str4 = this.f1334o;
                this.f1331l = 2;
                if (C0038d3.m33h(c0038d4, str3, str4, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
