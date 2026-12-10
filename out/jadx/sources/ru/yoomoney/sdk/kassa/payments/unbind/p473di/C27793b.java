package ru.yoomoney.sdk.kassa.payments.unbind.p473di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27810q;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27811r;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27812s;
import ru.yoomoney.sdk.kassa.payments.unbind.C27809p;
import ru.yoomoney.sdk.kassa.payments.unbind.C27813t;
import ru.yoomoney.sdk.kassa.payments.unbind.InterfaceC27816w;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.di.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C27793b extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27812s, AbstractC27810q, AbstractC27811r>, Function2<? super AbstractC27812s, ? super AbstractC27810q, ? extends Out<? extends AbstractC27812s, ? extends AbstractC27810q>>> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC27816w f193940g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC27313f0 f193941h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27793b(InterfaceC27313f0 interfaceC27313f0, InterfaceC27816w interfaceC27816w) {
        super(1);
        this.f193940g = interfaceC27816w;
        this.f193941h = interfaceC27313f0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return new C27813t(this.f193941h, new C27809p(RuntimeViewModel.getShowState(), RuntimeViewModel.getShowEffect(), RuntimeViewModel.getSource(), this.f193940g));
    }
}
