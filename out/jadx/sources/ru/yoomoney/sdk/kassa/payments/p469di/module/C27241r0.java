package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.yandex.metrica.IReporter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27320h1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27332m0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.r0 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27241r0 implements Factory<InterfaceC27332m0> {

    /* JADX INFO: renamed from: a */
    public final C27229m0 f192560a;

    /* JADX INFO: renamed from: b */
    public final Provider f192561b;

    public C27241r0(C27229m0 c27229m0, Provider provider) {
        this.f192560a = c27229m0;
        this.f192561b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27229m0 c27229m0 = this.f192560a;
        IReporter metrica = (IReporter) this.f192561b.get();
        c27229m0.getClass();
        Intrinsics.m151744j(metrica, "metrica");
        return (InterfaceC27332m0) Preconditions.m143820e(new C27320h1(metrica));
    }
}
