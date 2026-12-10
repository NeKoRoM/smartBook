package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: renamed from: a.a5 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor$handleResponses$caller$1", m151441f = "OrderScreenInteractor.kt", m151442l = {165}, m151443m = "invokeSuspend")
public final class C0007a5 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f59l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0180r4 f60m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0211u5 f61n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ CoroutineDispatcher f62o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0007a5(C0180r4 c0180r4, C0211u5 c0211u5, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(1, continuation);
        this.f60m = c0180r4;
        this.f61n = c0211u5;
        this.f62o = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C0007a5(this.f60m, this.f61n, this.f62o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0007a5) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f59l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C0180r4 c0180r4 = this.f60m;
            C0211u5 c0211u5 = this.f61n;
            CoroutineDispatcher coroutineDispatcher = this.f62o;
            this.f59l = 1;
            if (c0180r4.m133a(c0211u5, coroutineDispatcher, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
