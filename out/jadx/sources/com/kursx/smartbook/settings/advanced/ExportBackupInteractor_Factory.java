package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ExportBackupInteractor_Factory implements Factory<ExportBackupInteractor> {

    /* JADX INFO: renamed from: a */
    private final Provider f115824a;

    /* JADX INFO: renamed from: b */
    private final Provider f115825b;

    /* JADX INFO: renamed from: c */
    private final Provider f115826c;

    /* JADX INFO: renamed from: d */
    private final Provider f115827d;

    /* JADX INFO: renamed from: e */
    private final Provider f115828e;

    /* JADX INFO: renamed from: f */
    private final Provider f115829f;

    /* JADX INFO: renamed from: g */
    private final Provider f115830g;

    /* JADX INFO: renamed from: h */
    private final Provider f115831h;

    /* JADX INFO: renamed from: i */
    private final Provider f115832i;

    /* JADX INFO: renamed from: j */
    private final Provider f115833j;

    /* JADX INFO: renamed from: k */
    private final Provider f115834k;

    /* JADX INFO: renamed from: l */
    private final Provider f115835l;

    /* JADX INFO: renamed from: m */
    private final Provider f115836m;

    /* JADX INFO: renamed from: b */
    public static ExportBackupInteractor m107082b(CoroutineScope coroutineScope, Context context, UnnecessaryFilesMigration unnecessaryFilesMigration, FilesManager filesManager, DirectoriesManager directoriesManager, BookStatisticsRepository bookStatisticsRepository, KnownWordsRepository knownWordsRepository, RecommendationsRepository recommendationsRepository, PurchasesChecker purchasesChecker, Profile profile, EncrDataImpl encrDataImpl, Json json, Ads ads) {
        return new ExportBackupInteractor(coroutineScope, context, unnecessaryFilesMigration, filesManager, directoriesManager, bookStatisticsRepository, knownWordsRepository, recommendationsRepository, purchasesChecker, profile, encrDataImpl, json, ads);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExportBackupInteractor get() {
        return m107082b((CoroutineScope) this.f115824a.get(), (Context) this.f115825b.get(), (UnnecessaryFilesMigration) this.f115826c.get(), (FilesManager) this.f115827d.get(), (DirectoriesManager) this.f115828e.get(), (BookStatisticsRepository) this.f115829f.get(), (KnownWordsRepository) this.f115830g.get(), (RecommendationsRepository) this.f115831h.get(), (PurchasesChecker) this.f115832i.get(), (Profile) this.f115833j.get(), (EncrDataImpl) this.f115834k.get(), (Json) this.f115835l.get(), (Ads) this.f115836m.get());
    }
}
