package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: a.z5 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.CheckDeviceUseCase$invoke$2", m151441f = "CheckDeviceUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C0261z5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0008a6 f1336l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0261z5(C0008a6 c0008a6, Continuation continuation) {
        super(2, continuation);
        this.f1336l = c0008a6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0261z5(this.f1336l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0261z5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        C0124l8 c0124l8Mo68a = this.f1336l.f63a.mo68a();
        this.f1336l.f64b.mo31a(c0124l8Mo68a.f669a ? AbstractC0172q6.b.f945a : new AbstractC0172q6.c(c0124l8Mo68a.f670b));
        return Unit.f175455a;
    }
}
