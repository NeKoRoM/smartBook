package ru.yoomoney.sdk.kassa.payments.tokenize.p471di;

import androidx.p504lifecycle.ViewModel;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27343s;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tokenize.InterfaceC27763z;
import ru.yoomoney.sdk.march.CodeKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.di.g */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27741g implements Factory<ViewModel> {

    /* JADX INFO: renamed from: a */
    public final C27739e f193835a;

    /* JADX INFO: renamed from: b */
    public final Provider f193836b;

    /* JADX INFO: renamed from: c */
    public final Provider f193837c;

    /* JADX INFO: renamed from: d */
    public final Provider f193838d;

    /* JADX INFO: renamed from: e */
    public final Provider f193839e;

    /* JADX INFO: renamed from: f */
    public final Provider f193840f;

    /* JADX INFO: renamed from: g */
    public final Provider f193841g;

    /* JADX INFO: renamed from: h */
    public final Provider f193842h;

    /* JADX INFO: renamed from: i */
    public final Provider f193843i;

    public C27741g(C27739e c27739e, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.f193835a = c27739e;
        this.f193836b = provider;
        this.f193837c = provider2;
        this.f193838d = provider3;
        this.f193839e = provider4;
        this.f193840f = provider5;
        this.f193841g = provider6;
        this.f193842h = provider7;
        this.f193843i = provider8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27739e c27739e = this.f193835a;
        InterfaceC27763z tokenizeUseCase = (InterfaceC27763z) this.f193836b.get();
        InterfaceC27313f0 reporter = (InterfaceC27313f0) this.f193837c.get();
        InterfaceC27343s errorScreenReporter = (InterfaceC27343s) this.f193838d.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f193839e.get();
        UiParameters uiParameters = (UiParameters) this.f193840f.get();
        C27728i tokensStorage = (C27728i) this.f193841g.get();
        C27305c1 userAuthTypeParamProvider = (C27305c1) this.f193842h.get();
        C27346t0 tokenizeSchemeParamProvider = (C27346t0) this.f193843i.get();
        c27739e.getClass();
        Intrinsics.m151744j(tokenizeUseCase, "tokenizeUseCase");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(errorScreenReporter, "errorScreenReporter");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(uiParameters, "uiParameters");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        Intrinsics.m151744j(userAuthTypeParamProvider, "userAuthTypeParamProvider");
        Intrinsics.m151744j(tokenizeSchemeParamProvider, "tokenizeSchemeParamProvider");
        return (ViewModel) Preconditions.m143820e(CodeKt.m167209e("Tokenize", C27737c.f193821g, new C27738d(paymentParameters, uiParameters, errorScreenReporter, reporter, tokenizeSchemeParamProvider, userAuthTypeParamProvider, tokensStorage, tokenizeUseCase), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null));
    }
}
