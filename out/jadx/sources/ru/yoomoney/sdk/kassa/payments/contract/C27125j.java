package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.C27411s;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27524f;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.j */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenContent$2$2", m151441f = "ContractBusinessLogic.kt", m151442l = {101}, m151443m = "invokeSuspend")
public final class C27125j extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192139l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192140m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192141n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC27091a f192142o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27125j(C27110e c27110e, Out.Builder builder, AbstractC27091a abstractC27091a, Continuation continuation) {
        super(1, continuation);
        this.f192140m = c27110e;
        this.f192141n = builder;
        this.f192142o = abstractC27091a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27125j(this.f192140m, this.f192141n, this.f192142o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27125j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192139l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192140m.f192101c;
            AbstractC27097c.a aVar = (AbstractC27097c.a) this.f192141n.getState();
            AbstractC27369b0 abstractC27369b0 = ((AbstractC27091a.h) this.f192142o).f192004a;
            int id = aVar.f192021g.mo166975a().getId();
            boolean z2 = aVar.f192018d;
            boolean z3 = aVar.f192019e;
            AbstractC27384j abstractC27384j = aVar.f192022h;
            AbstractC27138n0 abstractC27138n0 = aVar.f192021g;
            AbstractC27138n0.g gVar = abstractC27138n0 instanceof AbstractC27138n0.g ? (AbstractC27138n0.g) abstractC27138n0 : null;
            AbstractC27094b.c cVar = new AbstractC27094b.c(new C27524f(id, z2, z3, abstractC27384j, abstractC27369b0, gVar != null ? gVar.f192182e : false, null, abstractC27369b0 instanceof C27411s ? ((C27411s) abstractC27369b0).f192801b : null));
            this.f192139l = 1;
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
