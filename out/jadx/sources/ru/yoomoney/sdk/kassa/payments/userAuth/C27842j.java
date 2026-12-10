package ru.yoomoney.sdk.kassa.payments.userAuth;

import com.json.C13864o6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.j */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$2$1", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {59, C13864o6.f102389f}, m151443m = "invokeSuspend")
public final class C27842j extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194090l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194091m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27824c f194092n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Out.Builder f194093o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27842j(C27857y c27857y, AbstractC27824c abstractC27824c, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f194091m = c27857y;
        this.f194092n = abstractC27824c;
        this.f194093o = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27842j(this.f194091m, this.f194092n, this.f194093o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27842j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194090l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        }
        ResultKt.m150695b(obj);
        C27857y c27857y = this.f194091m;
        AbstractC27824c.d dVar = (AbstractC27824c.d) this.f194092n;
        this.f194090l = 1;
        if (C27857y.m167187b(c27857y, dVar, this) == objF) {
            return objF;
        }
        Function2 function2 = this.f194091m.f194121b;
        Object state = this.f194093o.getState();
        this.f194090l = 2;
        obj = function2.invoke(state, this);
        return obj == objF ? objF : obj;
    }
}
