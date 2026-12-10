package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.yandex.metrica.IReporter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27311e1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27347u;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.p0 */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27237p0 implements Factory<InterfaceC27347u> {

    /* JADX INFO: renamed from: a */
    public final C27229m0 f192551a;

    /* JADX INFO: renamed from: b */
    public final Provider f192552b;

    public C27237p0(C27229m0 c27229m0, Provider provider) {
        this.f192551a = c27229m0;
        this.f192552b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27229m0 c27229m0 = this.f192551a;
        IReporter metrica = (IReporter) this.f192552b.get();
        c27229m0.getClass();
        Intrinsics.m151744j(metrica, "metrica");
        return (InterfaceC27347u) Preconditions.m143820e(new C27311e1(metrica));
    }
}
