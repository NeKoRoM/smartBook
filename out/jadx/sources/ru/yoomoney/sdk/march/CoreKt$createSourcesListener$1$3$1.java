package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "INPUT", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1$3$1", m151441f = "Core.kt", m151442l = {153}, m151443m = "invokeSuspend")
final class CoreKt$createSourcesListener$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f194214l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Effect.Input.Sub f194215m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SendChannel f194216n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreKt$createSourcesListener$1$3$1(Effect.Input.Sub sub, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.f194215m = sub;
        this.f194216n = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreKt$createSourcesListener$1$3$1(this.f194215m, this.f194216n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CoreKt$createSourcesListener$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194214l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow flow = this.f194215m.getFlow();
            final SendChannel sendChannel = this.f194216n;
            FlowCollector flowCollector = new FlowCollector() { // from class: ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1$3$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objMo147631H = sendChannel.mo147631H(obj2, continuation);
                    return objMo147631H == IntrinsicsKt.m151432f() ? objMo147631H : Unit.f175455a;
                }
            };
            this.f194214l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
