package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: a.t0 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$declinePaymentInInstallmentsClicked$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C0196t0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0235x f1044l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0196t0(C0235x c0235x, Continuation continuation) {
        super(2, continuation);
        this.f1044l = c0235x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0196t0(this.f1044l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0196t0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        AbstractC0058f2.m52i(this.f1044l, EnumC0095j.f548x);
        C0235x c0235x = this.f1044l;
        c0235x.f1236h.f676d = false;
        c0235x.f1242n.setValue(new C0002a0(C0235x.c.b.f1252a));
        return Unit.f175455a;
    }
}
