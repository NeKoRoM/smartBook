package com.kursx.smartbook.settings;

import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.NetworkManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ShitStub_Factory implements Factory<ShitStub> {

    /* JADX INFO: renamed from: a */
    private final Provider f115510a;

    /* JADX INFO: renamed from: b */
    private final Provider f115511b;

    /* JADX INFO: renamed from: c */
    private final Provider f115512c;

    /* JADX INFO: renamed from: d */
    private final Provider f115513d;

    /* JADX INFO: renamed from: e */
    private final Provider f115514e;

    /* JADX INFO: renamed from: f */
    private final Provider f115515f;

    /* JADX INFO: renamed from: b */
    public static ShitStub m106755b(Preferences preferences, NetworkManager networkManager, UserEmailProvider userEmailProvider, BookStatisticsRepository bookStatisticsRepository, DatabaseHelper databaseHelper, ReadingTimeRepository readingTimeRepository) {
        return new ShitStub(preferences, networkManager, userEmailProvider, bookStatisticsRepository, databaseHelper, readingTimeRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShitStub get() {
        return m106755b((Preferences) this.f115510a.get(), (NetworkManager) this.f115511b.get(), (UserEmailProvider) this.f115512c.get(), (BookStatisticsRepository) this.f115513d.get(), (DatabaseHelper) this.f115514e.get(), (ReadingTimeRepository) this.f115515f.get());
    }
}
