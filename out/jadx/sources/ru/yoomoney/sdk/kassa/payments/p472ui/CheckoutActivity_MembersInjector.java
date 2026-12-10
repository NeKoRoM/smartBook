package ru.yoomoney.sdk.kassa.payments.p472ui;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27347u;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class CheckoutActivity_MembersInjector implements MembersInjector<CheckoutActivity> {
    private final Provider<InterfaceC27259b> errorFormatterProvider;
    private final Provider<InterfaceC27347u> exceptionReporterProvider;
    private final Provider<InterfaceC27313f0> reporterProvider;
    private final Provider<C27728i> tokensStorageProvider;
    private final Provider<C27305c1> userAuthParamProvider;

    public CheckoutActivity_MembersInjector(Provider<InterfaceC27259b> provider, Provider<InterfaceC27347u> provider2, Provider<InterfaceC27313f0> provider3, Provider<C27305c1> provider4, Provider<C27728i> provider5) {
        this.errorFormatterProvider = provider;
        this.exceptionReporterProvider = provider2;
        this.reporterProvider = provider3;
        this.userAuthParamProvider = provider4;
        this.tokensStorageProvider = provider5;
    }

    public static MembersInjector<CheckoutActivity> create(Provider<InterfaceC27259b> provider, Provider<InterfaceC27347u> provider2, Provider<InterfaceC27313f0> provider3, Provider<C27305c1> provider4, Provider<C27728i> provider5) {
        return new CheckoutActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    @InjectedFieldSignature
    public static void injectErrorFormatter(CheckoutActivity checkoutActivity, InterfaceC27259b interfaceC27259b) {
        checkoutActivity.errorFormatter = interfaceC27259b;
    }

    @InjectedFieldSignature
    public static void injectExceptionReporter(CheckoutActivity checkoutActivity, InterfaceC27347u interfaceC27347u) {
        checkoutActivity.exceptionReporter = interfaceC27347u;
    }

    @InjectedFieldSignature
    public static void injectReporter(CheckoutActivity checkoutActivity, InterfaceC27313f0 interfaceC27313f0) {
        checkoutActivity.reporter = interfaceC27313f0;
    }

    @InjectedFieldSignature
    public static void injectTokensStorage(CheckoutActivity checkoutActivity, C27728i c27728i) {
        checkoutActivity.tokensStorage = c27728i;
    }

    @InjectedFieldSignature
    public static void injectUserAuthParamProvider(CheckoutActivity checkoutActivity, C27305c1 c27305c1) {
        checkoutActivity.userAuthParamProvider = c27305c1;
    }

    public void injectMembers(CheckoutActivity checkoutActivity) {
        injectErrorFormatter(checkoutActivity, (InterfaceC27259b) this.errorFormatterProvider.get());
        injectExceptionReporter(checkoutActivity, (InterfaceC27347u) this.exceptionReporterProvider.get());
        injectReporter(checkoutActivity, (InterfaceC27313f0) this.reporterProvider.get());
        injectUserAuthParamProvider(checkoutActivity, (C27305c1) this.userAuthParamProvider.get());
        injectTokensStorage(checkoutActivity, (C27728i) this.tokensStorageProvider.get());
    }
}
