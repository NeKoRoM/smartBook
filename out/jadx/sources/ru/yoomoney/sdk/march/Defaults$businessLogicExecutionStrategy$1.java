package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
/* synthetic */ class Defaults$businessLogicExecutionStrategy$1 extends FunctionReferenceImpl implements Function5<ReceiveChannel<Object>, SendChannel<? super Triple<Object, ? extends Command<?, Object>, Object>>, Object, Function2<Object, Object, ? extends Triple<Object, ? extends Command<?, Object>, Object>>, Continuation<? super Unit>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b */
    public static final Defaults$businessLogicExecutionStrategy$1 f194234b = new Defaults$businessLogicExecutionStrategy$1();

    Defaults$businessLogicExecutionStrategy$1() {
        super(5, StrategiesKt.class, "BusinessLogicExecutionStrategyV1", "BusinessLogicExecutionStrategyV1(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final Object mo15299w(ReceiveChannel receiveChannel, SendChannel sendChannel, Object obj, Function2 function2, Continuation continuation) {
        return StrategiesKt.m167271a(receiveChannel, sendChannel, obj, function2, continuation);
    }
}
