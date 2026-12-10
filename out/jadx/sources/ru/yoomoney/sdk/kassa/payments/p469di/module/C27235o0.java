package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.yandex.metrica.IReporter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27308d1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.o0 */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27235o0 implements Factory<InterfaceC27341r> {

    /* JADX INFO: renamed from: a */
    public final C27229m0 f192549a;

    /* JADX INFO: renamed from: b */
    public final Provider f192550b;

    public C27235o0(C27229m0 c27229m0, Provider provider) {
        this.f192549a = c27229m0;
        this.f192550b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27229m0 c27229m0 = this.f192549a;
        IReporter metrica = (IReporter) this.f192550b.get();
        c27229m0.getClass();
        Intrinsics.m151744j(metrica, "metrica");
        return (InterfaceC27341r) Preconditions.m143820e(new C27308d1(metrica));
    }
}
