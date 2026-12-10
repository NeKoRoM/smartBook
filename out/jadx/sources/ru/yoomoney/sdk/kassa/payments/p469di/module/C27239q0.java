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
import ru.yoomoney.sdk.kassa.payments.logging.C27282a;
import ru.yoomoney.sdk.kassa.payments.metrics.C27317g1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.q0 */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27239q0 implements Factory<InterfaceC27313f0> {

    /* JADX INFO: renamed from: a */
    public final C27229m0 f192556a;

    /* JADX INFO: renamed from: b */
    public final Provider f192557b;

    /* JADX INFO: renamed from: c */
    public final Provider f192558c;

    /* JADX INFO: renamed from: d */
    public final Provider f192559d;

    public C27239q0(C27229m0 c27229m0, Provider provider, Provider provider2, Provider provider3) {
        this.f192556a = c27229m0;
        this.f192557b = provider;
        this.f192558c = provider2;
        this.f192559d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27229m0 c27229m0 = this.f192556a;
        IReporter metrica = (IReporter) this.f192557b.get();
        TestParameters testParameters = (TestParameters) this.f192558c.get();
        Context context = (Context) this.f192559d.get();
        c27229m0.getClass();
        Intrinsics.m151744j(metrica, "metrica");
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(context, "context");
        return (InterfaceC27313f0) Preconditions.m143820e(new C27282a(new C27317g1(metrica), testParameters.getShowLogs(), context));
    }
}
