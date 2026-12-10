package ru.yoomoney.sdk.kassa.payments.tokenize;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.f */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$1$2", m151441f = "TokenizeBusinessLogic.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
public final class C27743f extends SuspendLambda implements Function1<Continuation<? super AbstractC27730a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193847l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193848m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193849n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27743f(C27759v c27759v, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193848m = c27759v;
        this.f193849n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27743f(this.f193848m, this.f193849n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27743f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193847l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27763z interfaceC27763z = this.f193848m.f193886f;
            AbstractC27521c abstractC27521c = ((AbstractC27733c.b) this.f193849n.getState()).f193806a;
            this.f193847l = 1;
            obj = interfaceC27763z.mo167155a(abstractC27521c, this);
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
