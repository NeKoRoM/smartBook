package ru.yoomoney.sdk.kassa.payments.unbind.p473di;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27810q;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27811r;
import ru.yoomoney.sdk.kassa.payments.unbind.AbstractC27812s;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.di.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C27792a extends Lambda implements Function1<RuntimeViewModelDependencies<AbstractC27812s, AbstractC27810q, AbstractC27811r>, Out<? extends AbstractC27812s, ? extends AbstractC27810q>> {

    /* JADX INFO: renamed from: g */
    public static final C27792a f193939g = new C27792a();

    public C27792a() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RuntimeViewModelDependencies RuntimeViewModel = (RuntimeViewModelDependencies) obj;
        Intrinsics.m151744j(RuntimeViewModel, "$this$RuntimeViewModel");
        return Out.INSTANCE.m167263b(AbstractC27812s.c.f193987a, RuntimeViewModel.getSource());
    }
}
