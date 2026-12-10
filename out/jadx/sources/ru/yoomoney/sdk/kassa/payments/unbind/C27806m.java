package ru.yoomoney.sdk.kassa.payments.unbind;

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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.m */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenUnbinding$1$1", m151441f = "UnbindBusinessLogic.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
public final class C27806m extends SuspendLambda implements Function1<Continuation<? super AbstractC27810q>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193967l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193968m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193969n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27806m(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193968m = c27809p;
        this.f193969n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27806m(this.f193968m, this.f193969n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27806m) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193967l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193968m.f193974b;
            Object state = this.f193969n.getState();
            this.f193967l = 1;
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
