package ru.yoomoney.sdk.auth.phone.countries;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ru.yoomoney.sdk.auth.phone.countries.impl.PhoneCountriesCommandProcessor;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.countries.b */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class C26709b extends FunctionReferenceImpl implements Function2<Command<?, ? extends PhoneCountries.Action>, Continuation<? super PhoneCountries.Action>, Object>, SuspendFunction {
    public C26709b(PhoneCountriesCommandProcessor phoneCountriesCommandProcessor) {
        super(2, phoneCountriesCommandProcessor, PhoneCountriesCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneCountriesCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
    }
}
