package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: a.x6 */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetIpAddressUseCase$invoke$2", m151441f = "GetIpAddressUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C0242x6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0252y6 f1285l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0242x6(C0252y6 c0252y6, Continuation continuation) {
        super(2, continuation);
        this.f1285l = c0252y6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0242x6(this.f1285l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0242x6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        return this.f1285l.f1314a.mo70b();
    }
}
