package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import com.yandex.metrica.IReporter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.C27308d1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27314f1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27339q;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.n0 */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27232n0 implements Factory<InterfaceC27339q> {

    /* JADX INFO: renamed from: a */
    public final C27229m0 f192538a;

    /* JADX INFO: renamed from: b */
    public final Provider f192539b;

    /* JADX INFO: renamed from: c */
    public final Provider f192540c;

    /* JADX INFO: renamed from: d */
    public final Provider f192541d;

    public C27232n0(C27229m0 c27229m0, Provider provider, Provider provider2, Provider provider3) {
        this.f192538a = c27229m0;
        this.f192539b = provider;
        this.f192540c = provider2;
        this.f192541d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27229m0 c27229m0 = this.f192538a;
        TestParameters testParameters = (TestParameters) this.f192539b.get();
        Context context = (Context) this.f192540c.get();
        IReporter metrica = (IReporter) this.f192541d.get();
        c27229m0.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(metrica, "metrica");
        return (InterfaceC27339q) Preconditions.m143820e(new C27314f1(testParameters.getShowLogs(), context, new C27308d1(metrica)));
    }
}
