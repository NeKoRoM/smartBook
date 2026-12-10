package ru.yoomoney.sdk.auth.qrAuth.p459di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class QrAuthModule_ProvideFailureMapperFactory implements Factory<ResourceMapper> {
    private final Provider<Context> contextProvider;
    private final QrAuthModule module;

    public QrAuthModule_ProvideFailureMapperFactory(QrAuthModule qrAuthModule, Provider<Context> provider) {
        this.module = qrAuthModule;
        this.contextProvider = provider;
    }

    public static QrAuthModule_ProvideFailureMapperFactory create(QrAuthModule qrAuthModule, Provider<Context> provider) {
        return new QrAuthModule_ProvideFailureMapperFactory(qrAuthModule, provider);
    }

    public static ResourceMapper provideFailureMapper(QrAuthModule qrAuthModule, Context context) {
        return (ResourceMapper) Preconditions.m143820e(qrAuthModule.provideFailureMapper(context));
    }

    @Override // javax.inject.Provider
    public ResourceMapper get() {
        return provideFailureMapper(this.module, (Context) this.contextProvider.get());
    }
}
