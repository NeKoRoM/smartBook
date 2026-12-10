package ru.yoomoney.sdk.kassa.payments.tokenize.p471di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27730a;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27732b;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27733c;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.di.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C27737c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27733c, AbstractC27730a, AbstractC27732b>, Out<? extends AbstractC27733c, ? extends AbstractC27730a>> {

    /* JADX INFO: renamed from: g */
    public static final C27737c f193821g = new C27737c();

    public C27737c() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return Out.INSTANCE.m167262a(AbstractC27733c.a.f193805a, new C27736b(RuntimeViewModel));
    }
}
