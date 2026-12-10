package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.userAuth.AbstractC27824c;
import ru.yoomoney.sdk.kassa.payments.userAuth.AbstractC27837e;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C27827b extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27837e, AbstractC27824c, Unit>, Out<? extends AbstractC27837e, ? extends AbstractC27824c>> {

    /* JADX INFO: renamed from: g */
    public static final C27827b f194042g = new C27827b();

    public C27827b() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return Out.INSTANCE.m167263b(AbstractC27837e.d.f194079a, RuntimeViewModel.getSource());
    }
}
