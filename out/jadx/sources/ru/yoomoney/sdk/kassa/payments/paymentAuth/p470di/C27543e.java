package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27565i;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27568j;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27571k;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27574l;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27608x0;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27576l1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27582n1;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C27543e extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27571k, AbstractC27565i, AbstractC27568j>, Function2<? super AbstractC27571k, ? super AbstractC27565i, ? extends Out<? extends AbstractC27571k, ? extends AbstractC27565i>>> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC27313f0 f193245g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC27582n1 f193246h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC27576l1 f193247i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27543e(InterfaceC27313f0 interfaceC27313f0, InterfaceC27576l1 interfaceC27576l1, InterfaceC27582n1 interfaceC27582n1) {
        super(1);
        this.f193245g = interfaceC27313f0;
        this.f193246h = interfaceC27582n1;
        this.f193247i = interfaceC27576l1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return new C27574l(this.f193245g, new C27608x0(RuntimeViewModel.getShowState(), RuntimeViewModel.getShowEffect(), RuntimeViewModel.getSource(), this.f193246h, this.f193247i));
    }
}
