package ru.yoomoney.sdk.kassa.payments.p472ui;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27332m0;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;

/* JADX INFO: loaded from: classes14.dex */
@DaggerGenerated
@QualifierMetadata
public final class MainDialogFragment_MembersInjector implements MembersInjector<MainDialogFragment> {
    private final Provider<InterfaceC27429c> loadedPaymentOptionListRepositoryProvider;
    private final Provider<InterfaceC27425c> routerProvider;
    private final Provider<InterfaceC27332m0> sessionReporterProvider;

    public MainDialogFragment_MembersInjector(Provider<InterfaceC27332m0> provider, Provider<InterfaceC27425c> provider2, Provider<InterfaceC27429c> provider3) {
        this.sessionReporterProvider = provider;
        this.routerProvider = provider2;
        this.loadedPaymentOptionListRepositoryProvider = provider3;
    }

    public static MembersInjector<MainDialogFragment> create(Provider<InterfaceC27332m0> provider, Provider<InterfaceC27425c> provider2, Provider<InterfaceC27429c> provider3) {
        return new MainDialogFragment_MembersInjector(provider, provider2, provider3);
    }

    @InjectedFieldSignature
    public static void injectLoadedPaymentOptionListRepository(MainDialogFragment mainDialogFragment, InterfaceC27429c interfaceC27429c) {
        mainDialogFragment.loadedPaymentOptionListRepository = interfaceC27429c;
    }

    @InjectedFieldSignature
    public static void injectRouter(MainDialogFragment mainDialogFragment, InterfaceC27425c interfaceC27425c) {
        mainDialogFragment.router = interfaceC27425c;
    }

    @InjectedFieldSignature
    public static void injectSessionReporter(MainDialogFragment mainDialogFragment, InterfaceC27332m0 interfaceC27332m0) {
        mainDialogFragment.sessionReporter = interfaceC27332m0;
    }

    public void injectMembers(MainDialogFragment mainDialogFragment) {
        injectSessionReporter(mainDialogFragment, (InterfaceC27332m0) this.sessionReporterProvider.get());
        injectRouter(mainDialogFragment, (InterfaceC27425c) this.routerProvider.get());
        injectLoadedPaymentOptionListRepository(mainDialogFragment, (InterfaceC27429c) this.loadedPaymentOptionListRepositoryProvider.get());
    }
}
