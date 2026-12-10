package com.kursx.smartbook.reader.provider.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JP\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b \u0010!J:\u0010#\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b0\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/StringResource;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "translator", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "text", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "", C14170v8.h.f104147L, "Lcom/kursx/smartbook/translation/TranslationType;", "translationType", "Lcom/kursx/smartbook/entities/Direction;", "direction", "c", "(Landroidx/appcompat/widget/AppCompatImageView;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;ILcom/kursx/smartbook/translation/TranslationType;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "book", "e", "(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;Lcom/kursx/smartbook/translation/TranslationType;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/shared/NetworkManager;", "getNetworkManager", "()Lcom/kursx/smartbook/shared/NetworkManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "f", "Lcom/kursx/smartbook/translation/TranslationManager;", "()Lcom/kursx/smartbook/translation/TranslationManager;", "g", "Lcom/kursx/smartbook/shared/StringResource;", "Lkotlinx/coroutines/sync/Semaphore;", "h", "Lkotlinx/coroutines/sync/Semaphore;", "semaphore", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class ChapterTranslationProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Semaphore semaphore;

    public ChapterTranslationProvider(TranslateInspector translateInspector, Server server, NetworkManager networkManager, FirebaseRemoteConfig remoteConfig, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, StringResource stringResource) {
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(stringResource, "stringResource");
        this.translateInspector = translateInspector;
        this.server = server;
        this.networkManager = networkManager;
        this.remoteConfig = remoteConfig;
        this.recommendationsRepository = recommendationsRepository;
        this.translationManager = translationManager;
        this.stringResource = stringResource;
        this.semaphore = SemaphoreKt.m159761b(5, 0, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo105866c(AppCompatImageView appCompatImageView, BookEntity bookEntity, String str, ChapterTextProvider chapterTextProvider, int i3, TranslationType translationType, Direction direction, Continuation continuation);

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TranslationManager getTranslationManager() {
        return this.translationManager;
    }

    /* JADX INFO: renamed from: e */
    public final Object m105868e(AppCompatImageView appCompatImageView, String str, TranslationType translationType, Direction direction, BookEntity bookEntity, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ChapterTranslationProvider$onlineTranslation$2(this, str, direction, translationType, appCompatImageView, bookEntity, null), continuation);
    }
}
