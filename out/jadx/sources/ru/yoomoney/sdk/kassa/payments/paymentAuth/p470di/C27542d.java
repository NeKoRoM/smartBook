package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27565i;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27568j;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27571k;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C27542d extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27571k, AbstractC27565i, AbstractC27568j>, Out<? extends AbstractC27571k, ? extends AbstractC27565i>> {

    /* JADX INFO: renamed from: g */
    public static final C27542d f193244g = new C27542d();

    public C27542d() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return Out.INSTANCE.m167262a(AbstractC27571k.d.f193327a, new C27541c(RuntimeViewModel));
    }
}
