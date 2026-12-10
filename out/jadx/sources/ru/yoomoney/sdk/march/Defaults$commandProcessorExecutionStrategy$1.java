package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
/* synthetic */ class Defaults$commandProcessorExecutionStrategy$1 extends FunctionReferenceImpl implements Function5<ReceiveChannel<? extends Command<?, Object>>, SendChannel<Object>, SendChannel<? super Throwable>, Function2<? super Command<?, Object>, ? super Continuation<Object>, ? extends Object>, Continuation<? super Unit>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b */
    public static final Defaults$commandProcessorExecutionStrategy$1 f194236b = new Defaults$commandProcessorExecutionStrategy$1();

    Defaults$commandProcessorExecutionStrategy$1() {
        super(5, StrategiesKt.class, "CommandProcessorExecutionStrategyV1", "CommandProcessorExecutionStrategyV1(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Object mo15299w(ReceiveChannel receiveChannel, SendChannel sendChannel, SendChannel sendChannel2, Function2 function2, Continuation continuation) {
        return StrategiesKt.m167274d(receiveChannel, sendChannel, sendChannel2, function2, continuation);
    }
}
