package com.kursx.smartbook.load;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookLoadedInformerUseCase_Factory implements Factory<BookLoadedInformerUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f111009a;

    /* JADX INFO: renamed from: b */
    private final Provider f111010b;

    /* JADX INFO: renamed from: c */
    private final Provider f111011c;

    /* JADX INFO: renamed from: b */
    public static BookLoadedInformerUseCase m103936b(Api api, CoroutineScope coroutineScope, AnalyticsImpl analyticsImpl) {
        return new BookLoadedInformerUseCase(api, coroutineScope, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookLoadedInformerUseCase get() {
        return m103936b((Api) this.f111009a.get(), (CoroutineScope) this.f111010b.get(), (AnalyticsImpl) this.f111011c.get());
    }
}
