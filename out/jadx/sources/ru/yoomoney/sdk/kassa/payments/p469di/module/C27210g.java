package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;
import ru.yoomoney.sdk.yooprofiler.YooProfilerHelper;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.g */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27210g implements Factory<YooProfiler> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192490a;

    /* JADX INFO: renamed from: b */
    public final Provider f192491b;

    public C27210g(C27192a c27192a, Provider provider) {
        this.f192490a = c27192a;
        this.f192491b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27192a c27192a = this.f192490a;
        Context context = (Context) this.f192491b.get();
        c27192a.getClass();
        Intrinsics.m151744j(context, "context");
        return (YooProfiler) Preconditions.m143820e(YooProfilerHelper.INSTANCE.create(context));
    }
}
