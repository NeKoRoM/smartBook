package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.YandexMetrica;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.n1 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27233n1 implements Factory<IReporter> {

    /* JADX INFO: renamed from: a */
    public final C27230m1 f192542a;

    /* JADX INFO: renamed from: b */
    public final Provider f192543b;

    public C27233n1(C27230m1 c27230m1, Factory factory) {
        this.f192542a = c27230m1;
        this.f192543b = factory;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27230m1 c27230m1 = this.f192542a;
        Context context = (Context) this.f192543b.get();
        c27230m1.getClass();
        Intrinsics.m151744j(context, "context");
        IReporter reporter = YandexMetrica.getReporter(context.getApplicationContext(), "304c54b9-e8cd-424a-9e4c-a29cf9e9f6b5");
        Intrinsics.m151743i(reporter, "getReporter(context.appl…ldConfig.APP_METRICA_KEY)");
        return (IReporter) Preconditions.m143820e(reporter);
    }
}
