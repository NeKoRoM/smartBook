package com.kursx.smartbook.home;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RatingManager_Factory implements Factory<RatingManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f109787a;

    /* JADX INFO: renamed from: b */
    private final Provider f109788b;

    /* JADX INFO: renamed from: c */
    private final Provider f109789c;

    /* JADX INFO: renamed from: b */
    public static RatingManager m103062b(Preferences preferences, ReadingTimeRepository readingTimeRepository, AnalyticsImpl analyticsImpl) {
        return new RatingManager(preferences, readingTimeRepository, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RatingManager get() {
        return m103062b((Preferences) this.f109787a.get(), (ReadingTimeRepository) this.f109788b.get(), (AnalyticsImpl) this.f109789c.get());
    }
}
