package ru.yoomoney.sdk.kassa.payments.userAuth;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.u */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$7$1", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
public final class C27853u extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194113l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194114m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f194115n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27853u(C27857y c27857y, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f194114m = c27857y;
        this.f194115n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27853u(this.f194114m, this.f194115n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27853u) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194113l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f194114m.f194121b;
            Object state = this.f194115n.getState();
            this.f194113l = 1;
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
