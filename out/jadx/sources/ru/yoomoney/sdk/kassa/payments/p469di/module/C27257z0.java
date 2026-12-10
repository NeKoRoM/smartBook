package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.z0 */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27257z0 implements Factory<SharedPreferences> {

    /* JADX INFO: renamed from: a */
    public final C27255y0 f192595a;

    /* JADX INFO: renamed from: b */
    public final Provider f192596b;

    /* JADX INFO: renamed from: c */
    public final Provider f192597c;

    public C27257z0(C27255y0 c27255y0, Provider provider, Provider provider2) {
        this.f192595a = c27255y0;
        this.f192596b = provider;
        this.f192597c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27255y0 c27255y0 = this.f192595a;
        Context context = (Context) this.f192596b.get();
        TestParameters testParameters = (TestParameters) this.f192597c.get();
        c27255y0.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(testParameters, "testParameters");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(testParameters.getMockConfiguration() == null ? "userStorageRealMode" : "userStorageTestMode", 0);
        Intrinsics.m151743i(sharedPreferences, "context.applicationConte…ge, Context.MODE_PRIVATE)");
        return (SharedPreferences) Preconditions.m143820e(sharedPreferences);
    }
}
