package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bu\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010>¨\u0006@"}, m150671d2 = {"Lcom/kursx/smartbook/settings/advanced/ExportBackupInteractor;", "", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", "unnecessaryFilesMigration", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lkotlinx/serialization/json/Json;", "json", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/EncrDataImpl;Lkotlinx/serialization/json/Json;Lcom/kursx/smartbook/ads/Ads;)V", "", "secret", "Landroid/net/Uri;", C13832nb.f102296q, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/settings/UnnecessaryFilesMigration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/files/FilesManager;", "e", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "f", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "g", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "h", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "i", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/Profile;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "l", "Lkotlinx/serialization/json/Json;", "m", "Lcom/kursx/smartbook/ads/Ads;", "Lcom/kursx/smartbook/shared/FileLogger;", "Lcom/kursx/smartbook/shared/FileLogger;", "fileLogger", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExportBackupInteractor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final UnnecessaryFilesMigration unnecessaryFilesMigration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Ads ads;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FileLogger fileLogger;

    public ExportBackupInteractor(CoroutineScope coroutineScope, Context context, UnnecessaryFilesMigration unnecessaryFilesMigration, FilesManager filesManager, DirectoriesManager directoriesManager, BookStatisticsRepository bookStatisticsRepository, KnownWordsRepository knownWordsRepository, RecommendationsRepository recommendationsRepository, PurchasesChecker purchasesChecker, Profile profile, EncrDataImpl encrData, Json json, Ads ads) {
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(unnecessaryFilesMigration, "unnecessaryFilesMigration");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(ads, "ads");
        this.coroutineScope = coroutineScope;
        this.context = context;
        this.unnecessaryFilesMigration = unnecessaryFilesMigration;
        this.filesManager = filesManager;
        this.directoriesManager = directoriesManager;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.knownWordsRepository = knownWordsRepository;
        this.recommendationsRepository = recommendationsRepository;
        this.purchasesChecker = purchasesChecker;
        this.profile = profile;
        this.encrData = encrData;
        this.json = json;
        this.ads = ads;
        this.fileLogger = new FileLogger(coroutineScope, directoriesManager);
    }

    /* JADX INFO: renamed from: n */
    public final Object m107078n(boolean z2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ExportBackupInteractor$export$2(this, z2, null), continuation);
    }
}
