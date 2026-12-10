package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.n */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleError$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {PsExtractor.VIDEO_STREAM_MASK}, m151443m = "invokeSuspend")
public final class C27479n extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193014l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f193015m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193016n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27479n(C27446b1 c27446b1, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193015m = c27446b1;
        this.f193016n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27479n(this.f193015m, this.f193016n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27479n) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193014l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193015m.f192912b;
            Object state = this.f193016n.getState();
            this.f193014l = 1;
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
