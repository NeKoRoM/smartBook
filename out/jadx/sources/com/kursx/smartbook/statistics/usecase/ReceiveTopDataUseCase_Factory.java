package com.kursx.smartbook.statistics.usecase;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReceiveTopDataUseCase_Factory implements Factory<ReceiveTopDataUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f118768a;

    /* JADX INFO: renamed from: b */
    private final Provider f118769b;

    /* JADX INFO: renamed from: c */
    private final Provider f118770c;

    /* JADX INFO: renamed from: b */
    public static ReceiveTopDataUseCase m109234b(Api api, String str, AnalyticsImpl analyticsImpl) {
        return new ReceiveTopDataUseCase(api, str, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReceiveTopDataUseCase get() {
        return m109234b((Api) this.f118768a.get(), (String) this.f118769b.get(), (AnalyticsImpl) this.f118770c.get());
    }
}
