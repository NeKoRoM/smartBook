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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.b */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenInitialization$1$1", m151441f = "UnbindBusinessLogic.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER}, m151443m = "invokeSuspend")
public final class C27789b extends SuspendLambda implements Function1<Continuation<? super AbstractC27810q>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193932l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193933m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193934n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27789b(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193933m = c27809p;
        this.f193934n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27789b(this.f193933m, this.f193934n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27789b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193932l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193933m.f193974b;
            Object state = this.f193934n.getState();
            this.f193932l = 1;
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
