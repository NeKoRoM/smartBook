package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27345t;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27343s;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.l */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27225l implements Factory<InterfaceC27343s> {

    /* JADX INFO: renamed from: a */
    public final C27222k f192527a;

    /* JADX INFO: renamed from: b */
    public final Provider f192528b;

    /* JADX INFO: renamed from: c */
    public final Provider f192529c;

    /* JADX INFO: renamed from: d */
    public final Provider f192530d;

    public C27225l(C27222k c27222k, Provider provider, Provider provider2, Provider provider3) {
        this.f192527a = c27222k;
        this.f192528b = provider;
        this.f192529c = provider2;
        this.f192530d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27222k c27222k = this.f192527a;
        InterfaceC27313f0 reporter = (InterfaceC27313f0) this.f192528b.get();
        C27305c1 userAuthTypeParamProvider = (C27305c1) this.f192529c.get();
        C27346t0 tokenizeSchemeParamProvider = (C27346t0) this.f192530d.get();
        c27222k.getClass();
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(userAuthTypeParamProvider, "userAuthTypeParamProvider");
        Intrinsics.m151744j(tokenizeSchemeParamProvider, "tokenizeSchemeParamProvider");
        return (InterfaceC27343s) Preconditions.m143820e(new C27345t(userAuthTypeParamProvider, tokenizeSchemeParamProvider, reporter));
    }
}
