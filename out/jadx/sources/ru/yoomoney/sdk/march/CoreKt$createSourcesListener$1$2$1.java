package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "INPUT", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1$2$1", m151441f = "Core.kt", m151442l = {128, 128}, m151443m = "invokeSuspend")
final class CoreKt$createSourcesListener$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f194210l;

    /* JADX INFO: renamed from: m */
    int f194211m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SendChannel f194212n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Effect.Input.Fun f194213o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreKt$createSourcesListener$1$2$1(SendChannel sendChannel, Effect.Input.Fun fun, Continuation continuation) {
        super(2, continuation);
        this.f194212n = sendChannel;
        this.f194213o = fun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreKt$createSourcesListener$1$2$1(this.f194212n, this.f194213o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CoreKt$createSourcesListener$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SendChannel sendChannel;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194211m;
        if (i3 != 0) {
            if (i3 == 1) {
                sendChannel = (SendChannel) this.f194210l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        sendChannel = this.f194212n;
        Function1 func = this.f194213o.getFunc();
        this.f194210l = sendChannel;
        this.f194211m = 1;
        obj = func.invoke(this);
        if (obj == objF) {
            return objF;
        }
        this.f194210l = null;
        this.f194211m = 2;
        if (sendChannel.mo147631H(obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
