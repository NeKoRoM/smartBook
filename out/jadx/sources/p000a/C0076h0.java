package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: a.h0 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$applyPaymentInInstallmentsClicked$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C0076h0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0235x f452l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076h0(C0235x c0235x, Continuation continuation) {
        super(2, continuation);
        this.f452l = c0235x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0076h0(this.f452l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0076h0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        AbstractC0058f2.m52i(this.f452l, EnumC0095j.f547w);
        C0235x c0235x = this.f452l;
        c0235x.f1236h.f676d = true;
        c0235x.f1242n.setValue(new C0002a0(C0235x.c.b.f1252a));
        return Unit.f175455a;
    }
}
