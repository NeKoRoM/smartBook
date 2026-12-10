package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookLevelUseCase_Factory implements Factory<BookLevelUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f115146a;

    /* JADX INFO: renamed from: b */
    private final Provider f115147b;

    /* JADX INFO: renamed from: c */
    private final Provider f115148c;

    /* JADX INFO: renamed from: b */
    public static BookLevelUseCase m106568b(Api api, AnalyticsImpl analyticsImpl, EncrDataImpl encrDataImpl) {
        return new BookLevelUseCase(api, analyticsImpl, encrDataImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookLevelUseCase get() {
        return m106568b((Api) this.f115146a.get(), (AnalyticsImpl) this.f115147b.get(), (EncrDataImpl) this.f115148c.get());
    }
}
