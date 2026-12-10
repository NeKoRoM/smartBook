package ru.yoomoney.sdk.kassa.payments.userAuth;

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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.s */
/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$6$1", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "invokeSuspend")
public final class C27851s extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194109l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194110m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f194111n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27851s(C27857y c27857y, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f194110m = c27857y;
        this.f194111n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27851s(this.f194110m, this.f194111n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27851s) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194109l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f194110m.f194121b;
            Object state = this.f194111n.getState();
            this.f194109l = 1;
            obj = function2.invoke(state, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
