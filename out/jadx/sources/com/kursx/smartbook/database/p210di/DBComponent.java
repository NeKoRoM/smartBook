package com.kursx.smartbook.database.p210di;

import app.cash.sqldelight.p011db.SqlDriver;
import com.json.C13832nb;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.database.dao.EmphasisDao;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.NotTranslatableDao;
import com.kursx.smartbook.database.dao.NotificationDao;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.database.dao.RewordReferenceDao;
import com.kursx.smartbook.database.dao.TextTranslationDao;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0005\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u000b\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0010\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0015\u0010!R\u001b\u0010&\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b \u0010%R\u001b\u0010*\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u00102R\u001b\u00107\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b5\u00106R\u001b\u0010:\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0019\u00109R\u001b\u0010>\u001a\u00020;8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b<\u0010=R\u001b\u0010A\u001a\u00020?8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b$\u0010@R\u001b\u0010F\u001a\u00020B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m150671d2 = {"Lcom/kursx/smartbook/database/di/DBComponent;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Lapp/cash/sqldelight/db/SqlDriver;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "o", "()Lapp/cash/sqldelight/db/SqlDriver;", "sqlDriver", "Lcom/kursx/smartbook/database/dao/NotificationDao;", "c", "h", "()Lcom/kursx/smartbook/database/dao/NotificationDao;", "notificationDao", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "()Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "bookStatisticsDao", "Lcom/kursx/smartbook/database/dao/DividingDao;", "f", "()Lcom/kursx/smartbook/database/dao/DividingDao;", "dividingDao", "Lcom/kursx/smartbook/database/dao/EmphasisDao;", "g", "()Lcom/kursx/smartbook/database/dao/EmphasisDao;", "emphasisDao", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "()Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "knownWordsDao", "Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "i", "()Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "notTranslatableDao", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "j", "()Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "offlineTranslationDao", "Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "readingTimeDao", "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "l", "()Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "recommendationsDao", "Lcom/kursx/smartbook/database/dao/RewordReferenceDao;", "m", C13832nb.f102296q, "()Lcom/kursx/smartbook/database/dao/RewordReferenceDao;", "rewordReferenceDao", "Lcom/kursx/smartbook/database/dao/TextTranslationDao;", TtmlNode.TAG_P, "()Lcom/kursx/smartbook/database/dao/TextTranslationDao;", "textTranslationDao", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "()Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "notTranslatableRepository", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "()Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "r", "e", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DBComponent implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy sqlDriver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy notificationDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy bookStatisticsDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy dividingDao;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy emphasisDao;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy knownWordsDao;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy notTranslatableDao;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy offlineTranslationDao;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy readingTimeDao;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy recommendationsDao;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy rewordReferenceDao;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy textTranslationDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy notTranslatableRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy textTranslationRepository;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Lazy offlineTranslationRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy knownWordsRepository;

    /* JADX WARN: Multi-variable type inference failed */
    public DBComponent() {
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.sqlDriver = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<SqlDriver>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(SqlDriver.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b2 = koinPlatformTools.m165216b();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.notificationDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<NotificationDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(NotificationDao.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b3 = koinPlatformTools.m165216b();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.bookStatisticsDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<BookStatisticsDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(BookStatisticsDao.class), objArr4, objArr5);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b4 = koinPlatformTools.m165216b();
        final Object[] objArr6 = 0 == true ? 1 : 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        this.dividingDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b4, new Function0<DividingDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(DividingDao.class), objArr6, objArr7);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b5 = koinPlatformTools.m165216b();
        final Object[] objArr8 = 0 == true ? 1 : 0;
        final Object[] objArr9 = 0 == true ? 1 : 0;
        this.emphasisDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b5, new Function0<EmphasisDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(EmphasisDao.class), objArr8, objArr9);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b6 = koinPlatformTools.m165216b();
        final Object[] objArr10 = 0 == true ? 1 : 0;
        final Object[] objArr11 = 0 == true ? 1 : 0;
        this.knownWordsDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b6, new Function0<KnownWordsDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(KnownWordsDao.class), objArr10, objArr11);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b7 = koinPlatformTools.m165216b();
        final Object[] objArr12 = 0 == true ? 1 : 0;
        final Object[] objArr13 = 0 == true ? 1 : 0;
        this.notTranslatableDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b7, new Function0<NotTranslatableDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(NotTranslatableDao.class), objArr12, objArr13);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b8 = koinPlatformTools.m165216b();
        final Object[] objArr14 = 0 == true ? 1 : 0;
        final Object[] objArr15 = 0 == true ? 1 : 0;
        this.offlineTranslationDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b8, new Function0<OfflineTranslationDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(OfflineTranslationDao.class), objArr14, objArr15);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b9 = koinPlatformTools.m165216b();
        final Object[] objArr16 = 0 == true ? 1 : 0;
        final Object[] objArr17 = 0 == true ? 1 : 0;
        this.readingTimeDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b9, new Function0<ReadingTimeDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(ReadingTimeDao.class), objArr16, objArr17);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b10 = koinPlatformTools.m165216b();
        final Object[] objArr18 = 0 == true ? 1 : 0;
        final Object[] objArr19 = 0 == true ? 1 : 0;
        this.recommendationsDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b10, new Function0<RecommendationsDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RecommendationsDao.class), objArr18, objArr19);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b11 = koinPlatformTools.m165216b();
        final Object[] objArr20 = 0 == true ? 1 : 0;
        final Object[] objArr21 = 0 == true ? 1 : 0;
        this.rewordReferenceDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b11, new Function0<RewordReferenceDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(RewordReferenceDao.class), objArr20, objArr21);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b12 = koinPlatformTools.m165216b();
        final Object[] objArr22 = 0 == true ? 1 : 0;
        final Object[] objArr23 = 0 == true ? 1 : 0;
        this.textTranslationDao = LazyKt.m150665a(lazyThreadSafetyModeM165216b12, new Function0<TextTranslationDao>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(TextTranslationDao.class), objArr22, objArr23);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b13 = koinPlatformTools.m165216b();
        final Object[] objArr24 = 0 == true ? 1 : 0;
        final Object[] objArr25 = 0 == true ? 1 : 0;
        this.notTranslatableRepository = LazyKt.m150665a(lazyThreadSafetyModeM165216b13, new Function0<NotTranslatableRepository>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(NotTranslatableRepository.class), objArr24, objArr25);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b14 = koinPlatformTools.m165216b();
        final Object[] objArr26 = 0 == true ? 1 : 0;
        final Object[] objArr27 = 0 == true ? 1 : 0;
        this.textTranslationRepository = LazyKt.m150665a(lazyThreadSafetyModeM165216b14, new Function0<TextTranslationRepository>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(TextTranslationRepository.class), objArr26, objArr27);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b15 = koinPlatformTools.m165216b();
        final Object[] objArr28 = 0 == true ? 1 : 0;
        final Object[] objArr29 = 0 == true ? 1 : 0;
        this.offlineTranslationRepository = LazyKt.m150665a(lazyThreadSafetyModeM165216b15, new Function0<OfflineTranslationRepository>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(OfflineTranslationRepository.class), objArr28, objArr29);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b16 = koinPlatformTools.m165216b();
        final Object[] objArr30 = 0 == true ? 1 : 0;
        final Object[] objArr31 = 0 == true ? 1 : 0;
        this.knownWordsRepository = LazyKt.m150665a(lazyThreadSafetyModeM165216b16, new Function0<KnownWordsRepository>() { // from class: com.kursx.smartbook.database.di.DBComponent$special$$inlined$inject$default$16
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(KnownWordsRepository.class), objArr30, objArr31);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final BookStatisticsDao m101232a() {
        return (BookStatisticsDao) this.bookStatisticsDao.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final DividingDao m101233b() {
        return (DividingDao) this.dividingDao.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final EmphasisDao m101234c() {
        return (EmphasisDao) this.emphasisDao.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final KnownWordsDao m101235d() {
        return (KnownWordsDao) this.knownWordsDao.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final KnownWordsRepository m101236e() {
        return (KnownWordsRepository) this.knownWordsRepository.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final NotTranslatableDao m101237f() {
        return (NotTranslatableDao) this.notTranslatableDao.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final NotTranslatableRepository m101238g() {
        return (NotTranslatableRepository) this.notTranslatableRepository.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final NotificationDao m101239h() {
        return (NotificationDao) this.notificationDao.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final OfflineTranslationDao m101240i() {
        return (OfflineTranslationDao) this.offlineTranslationDao.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final OfflineTranslationRepository m101241j() {
        return (OfflineTranslationRepository) this.offlineTranslationRepository.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final ReadingTimeDao m101242k() {
        return (ReadingTimeDao) this.readingTimeDao.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final RecommendationsDao m101243l() {
        return (RecommendationsDao) this.recommendationsDao.getValue();
    }

    @Override // org.koin.core.component.KoinComponent
    /* JADX INFO: renamed from: m */
    public Koin mo101244m() {
        return KoinComponent.DefaultImpls.m164996a(this);
    }

    /* JADX INFO: renamed from: n */
    public final RewordReferenceDao m101245n() {
        return (RewordReferenceDao) this.rewordReferenceDao.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final SqlDriver m101246o() {
        return (SqlDriver) this.sqlDriver.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final TextTranslationDao m101247p() {
        return (TextTranslationDao) this.textTranslationDao.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final TextTranslationRepository m101248q() {
        return (TextTranslationRepository) this.textTranslationRepository.getValue();
    }
}
