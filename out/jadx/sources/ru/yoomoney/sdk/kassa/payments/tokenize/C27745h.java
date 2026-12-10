package ru.yoomoney.sdk.kassa.payments.tokenize;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.h */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$2$1", m151441f = "TokenizeBusinessLogic.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "invokeSuspend")
public final class C27745h extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193851l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193852m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27730a f193853n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Out.Builder f193854o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27745h(C27759v c27759v, AbstractC27730a abstractC27730a, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193852m = c27759v;
        this.f193853n = abstractC27730a;
        this.f193854o = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27745h(this.f193852m, this.f193853n, this.f193854o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27745h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193851l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193852m.f193884c;
            AbstractC27732b.b bVar = new AbstractC27732b.b(((AbstractC27730a.b) this.f193853n).f193785a, ((AbstractC27733c.b) this.f193854o.getState()).f193806a.mo167078c());
            this.f193851l = 1;
            if (function2.invoke(bVar, this) == objF) {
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
