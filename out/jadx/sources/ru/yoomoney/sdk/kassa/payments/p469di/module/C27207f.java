package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.navigation.C27423a;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.f */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27207f implements Factory<InterfaceC27425c> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192481a;

    /* JADX INFO: renamed from: b */
    public final Provider f192482b;

    /* JADX INFO: renamed from: c */
    public final Provider f192483c;

    public C27207f(C27192a c27192a, Provider provider, Factory factory) {
        this.f192481a = c27192a;
        this.f192482b = provider;
        this.f192483c = factory;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27192a c27192a = this.f192481a;
        Context context = (Context) this.f192482b.get();
        TestParameters testParameters = (TestParameters) this.f192483c.get();
        c27192a.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(testParameters, "testParameters");
        return (InterfaceC27425c) Preconditions.m143820e(new C27423a(context, testParameters.getShowLogs()));
    }
}
