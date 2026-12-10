package ru.yoomoney.sdk.auth.waitConfirm;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ru.yoomoney.sdk.auth.waitConfirm.impl.WaitConfirmationCommandProcessor;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.waitConfirm.a */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class C26878a extends FunctionReferenceImpl implements Function2<Command<?, ? extends WaitConfirmation.Action>, Continuation<? super WaitConfirmation.Action>, Object>, SuspendFunction {
    public C26878a(WaitConfirmationCommandProcessor waitConfirmationCommandProcessor) {
        super(2, waitConfirmationCommandProcessor, WaitConfirmationCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaitConfirmationCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
    }
}
