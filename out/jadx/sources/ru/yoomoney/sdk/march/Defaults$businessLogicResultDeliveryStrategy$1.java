package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
/* synthetic */ class Defaults$businessLogicResultDeliveryStrategy$1 extends FunctionReferenceImpl implements Function6<CoroutineDispatcher, ReceiveChannel<? extends Triple<Object, ? extends Command<?, Object>, Object>>, Function1<Object, ? extends Unit>, SendChannel<Object>, SendChannel<? super Command<?, Object>>, Continuation<? super Unit>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b */
    public static final Defaults$businessLogicResultDeliveryStrategy$1 f194235b = new Defaults$businessLogicResultDeliveryStrategy$1();

    Defaults$businessLogicResultDeliveryStrategy$1() {
        super(6, StrategiesKt.class, "BusinessLogicResultDeliveryStrategyV1", "BusinessLogicResultDeliveryStrategyV1(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function6
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Object invoke(CoroutineDispatcher coroutineDispatcher, ReceiveChannel receiveChannel, Function1 function1, SendChannel sendChannel, SendChannel sendChannel2, Continuation continuation) {
        return StrategiesKt.m167273c(coroutineDispatcher, receiveChannel, function1, sendChannel, sendChannel2, continuation);
    }
}
