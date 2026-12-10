package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27008d;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27530b;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27591q1;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.g */
/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27545g implements Factory<C27530b> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193248a;

    /* JADX INFO: renamed from: b */
    public final Provider f193249b;

    /* JADX INFO: renamed from: c */
    public final Provider f193250c;

    /* JADX INFO: renamed from: d */
    public final Provider f193251d;

    public C27545g(C27544f c27544f, Provider provider, Provider provider2, Provider provider3) {
        this.f193248a = c27544f;
        this.f193249b = provider;
        this.f193250c = provider2;
        this.f193251d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193248a;
        YooProfiler profiler = (YooProfiler) this.f193249b.get();
        C27729a profilingSessionIdStorage = (C27729a) this.f193250c.get();
        InterfaceC27008d paymentsAuthApi = (InterfaceC27008d) this.f193251d.get();
        c27544f.getClass();
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(paymentsAuthApi, "paymentsAuthApi");
        return (C27530b) Preconditions.m143820e(new C27530b(profilingSessionIdStorage, profiler, new C27591q1(), paymentsAuthApi));
    }
}
