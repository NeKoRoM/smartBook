package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27522d;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.m */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenContent$3$2", m151441f = "ContractBusinessLogic.kt", m151442l = {107}, m151443m = "invokeSuspend")
public final class C27134m extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192159l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192160m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192161n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC27091a f192162o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27134m(C27110e c27110e, Out.Builder builder, AbstractC27091a abstractC27091a, Continuation continuation) {
        super(1, continuation);
        this.f192160m = c27110e;
        this.f192161n = builder;
        this.f192162o = abstractC27091a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27134m(this.f192160m, this.f192161n, this.f192162o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27134m) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192159l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192160m.f192101c;
            AbstractC27097c.a aVar = (AbstractC27097c.a) this.f192161n.getState();
            AbstractC27091a.j jVar = (AbstractC27091a.j) this.f192162o;
            C27421y c27421y = jVar.f192006a;
            if (c27421y == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str = jVar.f192007b;
            int id = aVar.f192021g.mo166975a().getId();
            boolean z2 = aVar.f192018d;
            AbstractC27138n0 abstractC27138n0 = aVar.f192021g;
            AbstractC27138n0.g gVar = abstractC27138n0 instanceof AbstractC27138n0.g ? (AbstractC27138n0.g) abstractC27138n0 : null;
            AbstractC27094b.c cVar = new AbstractC27094b.c(new C27522d(id, z2, c27421y, gVar != null ? gVar.f192182e : false, aVar.f192022h, str));
            this.f192159l = 1;
            if (function2.invoke(cVar, this) == objF) {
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
