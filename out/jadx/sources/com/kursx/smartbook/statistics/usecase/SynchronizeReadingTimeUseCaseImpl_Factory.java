package com.kursx.smartbook.statistics.usecase;

import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SynchronizeReadingTimeUseCaseImpl_Factory implements Factory<SynchronizeReadingTimeUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f118800a;

    /* JADX INFO: renamed from: b */
    private final Provider f118801b;

    /* JADX INFO: renamed from: c */
    private final Provider f118802c;

    /* JADX INFO: renamed from: d */
    private final Provider f118803d;

    /* JADX INFO: renamed from: e */
    private final Provider f118804e;

    /* JADX INFO: renamed from: f */
    private final Provider f118805f;

    /* JADX INFO: renamed from: g */
    private final Provider f118806g;

    /* JADX INFO: renamed from: b */
    public static SynchronizeReadingTimeUseCaseImpl m109248b(Api api, ReadingTimeRepository readingTimeRepository, AnalyticsImpl analyticsImpl, DirectoriesManager directoriesManager, InstalledFrom installedFrom, String str, CoroutineScope coroutineScope) {
        return new SynchronizeReadingTimeUseCaseImpl(api, readingTimeRepository, analyticsImpl, directoriesManager, installedFrom, str, coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SynchronizeReadingTimeUseCaseImpl get() {
        return m109248b((Api) this.f118800a.get(), (ReadingTimeRepository) this.f118801b.get(), (AnalyticsImpl) this.f118802c.get(), (DirectoriesManager) this.f118803d.get(), (InstalledFrom) this.f118804e.get(), (String) this.f118805f.get(), (CoroutineScope) this.f118806g.get());
    }
}
