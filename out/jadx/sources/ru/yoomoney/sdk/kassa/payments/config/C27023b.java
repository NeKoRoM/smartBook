package ru.yoomoney.sdk.kassa.payments.config;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.config.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C27023b extends Lambda implements Function0<String> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ TestParameters f191790g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27023b(TestParameters testParameters) {
        super(0);
        this.f191790g = testParameters;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f191790g.getHostParameters().getConfigHost() + '/';
    }
}
