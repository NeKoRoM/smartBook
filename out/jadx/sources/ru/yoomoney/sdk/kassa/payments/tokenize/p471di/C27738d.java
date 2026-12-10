package ru.yoomoney.sdk.kassa.payments.tokenize.p471di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27343s;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27730a;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27732b;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27733c;
import ru.yoomoney.sdk.kassa.payments.tokenize.C27734d;
import ru.yoomoney.sdk.kassa.payments.tokenize.C27759v;
import ru.yoomoney.sdk.kassa.payments.tokenize.InterfaceC27763z;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.di.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C27738d extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27733c, AbstractC27730a, AbstractC27732b>, Function2<? super AbstractC27733c, ? super AbstractC27730a, ? extends Out<? extends AbstractC27733c, ? extends AbstractC27730a>>> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC27313f0 f193822g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC27343s f193823h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC27763z f193824i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C27305c1 f193825j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C27728i f193826k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C27346t0 f193827l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ PaymentParameters f193828m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ UiParameters f193829n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27738d(PaymentParameters paymentParameters, UiParameters uiParameters, InterfaceC27343s interfaceC27343s, InterfaceC27313f0 interfaceC27313f0, C27346t0 c27346t0, C27305c1 c27305c1, C27728i c27728i, InterfaceC27763z interfaceC27763z) {
        super(1);
        this.f193822g = interfaceC27313f0;
        this.f193823h = interfaceC27343s;
        this.f193824i = interfaceC27763z;
        this.f193825j = c27305c1;
        this.f193826k = c27728i;
        this.f193827l = c27346t0;
        this.f193828m = paymentParameters;
        this.f193829n = uiParameters;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return new C27734d(this.f193822g, this.f193823h, new C27759v(RuntimeViewModel.getShowState(), RuntimeViewModel.getShowEffect(), RuntimeViewModel.getSource(), this.f193824i), this.f193825j, this.f193826k, this.f193827l, this.f193828m, this.f193829n);
    }
}
