package com.kursx.smartbook.offline;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class EmphasisManager_Factory implements Factory<EmphasisManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f111566a;

    /* JADX INFO: renamed from: b */
    private final Provider f111567b;

    /* JADX INFO: renamed from: c */
    private final Provider f111568c;

    /* JADX INFO: renamed from: d */
    private final Provider f111569d;

    /* JADX INFO: renamed from: e */
    private final Provider f111570e;

    /* JADX INFO: renamed from: f */
    private final Provider f111571f;

    /* JADX INFO: renamed from: g */
    private final Provider f111572g;

    /* JADX INFO: renamed from: b */
    public static EmphasisManager m104227b(Api api, AnalyticsImpl analyticsImpl, FilesManager filesManager, DatabaseHelper databaseHelper, Preferences preferences, EmphasisRepository emphasisRepository, DividingRepository dividingRepository) {
        return new EmphasisManager(api, analyticsImpl, filesManager, databaseHelper, preferences, emphasisRepository, dividingRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EmphasisManager get() {
        return m104227b((Api) this.f111566a.get(), (AnalyticsImpl) this.f111567b.get(), (FilesManager) this.f111568c.get(), (DatabaseHelper) this.f111569d.get(), (Preferences) this.f111570e.get(), (EmphasisRepository) this.f111571f.get(), (DividingRepository) this.f111572g.get());
    }
}
