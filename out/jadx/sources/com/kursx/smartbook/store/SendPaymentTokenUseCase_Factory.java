package com.kursx.smartbook.store;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SendPaymentTokenUseCase_Factory implements Factory<SendPaymentTokenUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f119109a;

    /* JADX INFO: renamed from: b */
    private final Provider f119110b;

    /* JADX INFO: renamed from: c */
    private final Provider f119111c;

    /* JADX INFO: renamed from: b */
    public static SendPaymentTokenUseCase m109377b(Api api, Provider provider, AnalyticsImpl analyticsImpl) {
        return new SendPaymentTokenUseCase(api, provider, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SendPaymentTokenUseCase get() {
        return m109377b((Api) this.f119109a.get(), this.f119110b, (AnalyticsImpl) this.f119111c.get());
    }
}
