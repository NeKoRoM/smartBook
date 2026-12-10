package ru.yoomoney.sdk.auth.qrAuth.success.p462di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory implements Factory<Fragment> {
    private final QrAuthSuccessModule module;

    public QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory(QrAuthSuccessModule qrAuthSuccessModule) {
        this.module = qrAuthSuccessModule;
    }

    public static QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory create(QrAuthSuccessModule qrAuthSuccessModule) {
        return new QrAuthSuccessModule_ProvideQrAuthSuccessFragmentFactory(qrAuthSuccessModule);
    }

    public static Fragment provideQrAuthSuccessFragment(QrAuthSuccessModule qrAuthSuccessModule) {
        return (Fragment) Preconditions.m143820e(qrAuthSuccessModule.provideQrAuthSuccessFragment());
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return provideQrAuthSuccessFragment(this.module);
    }
}
