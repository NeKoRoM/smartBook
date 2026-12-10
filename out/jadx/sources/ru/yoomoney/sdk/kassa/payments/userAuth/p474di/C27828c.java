package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.kassa.payments.userAuth.AbstractC27824c;
import ru.yoomoney.sdk.kassa.payments.userAuth.AbstractC27837e;
import ru.yoomoney.sdk.kassa.payments.userAuth.C27838f;
import ru.yoomoney.sdk.kassa.payments.userAuth.C27857y;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27820a;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C27828c extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27837e, AbstractC27824c, Unit>, Function2<? super AbstractC27837e, ? super AbstractC27824c, ? extends Out<? extends AbstractC27837e, ? extends AbstractC27824c>>> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC27313f0 f194043g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27729a f194044h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC27428b f194045i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C27728i f194046j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC27653i2 f194047k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC27820a f194048l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ PaymentParameters f194049m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC27429c f194050n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27828c(PaymentParameters paymentParameters, InterfaceC27313f0 interfaceC27313f0, InterfaceC27428b interfaceC27428b, InterfaceC27429c interfaceC27429c, InterfaceC27653i2 interfaceC27653i2, C27728i c27728i, C27729a c27729a, InterfaceC27820a interfaceC27820a) {
        super(1);
        this.f194043g = interfaceC27313f0;
        this.f194044h = c27729a;
        this.f194045i = interfaceC27428b;
        this.f194046j = c27728i;
        this.f194047k = interfaceC27653i2;
        this.f194048l = interfaceC27820a;
        this.f194049m = paymentParameters;
        this.f194050n = interfaceC27429c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return new C27838f(this.f194043g, new C27857y(RuntimeViewModel.getShowState(), RuntimeViewModel.getSource(), this.f194044h, this.f194045i, this.f194046j, this.f194047k, this.f194048l, this.f194049m, this.f194050n));
    }
}
