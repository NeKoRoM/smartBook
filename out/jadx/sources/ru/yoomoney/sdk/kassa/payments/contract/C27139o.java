package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.o */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenContent$5$1", m151441f = "ContractBusinessLogic.kt", m151442l = {123, 125, 127}, m151443m = "invokeSuspend")
public final class C27139o extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192186l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192187m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27139o(C27110e c27110e, Continuation continuation) {
        super(1, continuation);
        this.f192187m = c27110e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27139o(this.f192187m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27139o) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192186l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return AbstractC27091a.g.f192003a;
        }
        ResultKt.m150695b(obj);
        InterfaceC27285c interfaceC27285c = this.f192187m.f192105h;
        this.f192186l = 1;
        if (interfaceC27285c.mo167022a(this) == objF) {
            return objF;
        }
        if (this.f192187m.f192103f.getPaymentMethodTypes().size() == 1) {
            Function2 function2 = this.f192187m.f192101c;
            AbstractC27094b.a aVar = AbstractC27094b.a.f192010a;
            this.f192186l = 2;
            if (function2.invoke(aVar, this) == objF) {
                return objF;
            }
        } else {
            Function2 function3 = this.f192187m.f192101c;
            AbstractC27094b.b bVar = AbstractC27094b.b.f192011a;
            this.f192186l = 3;
            if (function3.invoke(bVar, this) == objF) {
                return objF;
            }
        }
        return AbstractC27091a.g.f192003a;
    }
}
