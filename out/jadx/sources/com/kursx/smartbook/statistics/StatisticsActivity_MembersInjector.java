package com.kursx.smartbook.statistics;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlay;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class StatisticsActivity_MembersInjector implements MembersInjector<StatisticsActivity> {
    /* JADX INFO: renamed from: a */
    public static void m109166a(StatisticsActivity statisticsActivity, BookStatisticsRepository bookStatisticsRepository) {
        statisticsActivity.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: b */
    public static void m109167b(StatisticsActivity statisticsActivity, DatabaseHelper databaseHelper) {
        statisticsActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: c */
    public static void m109168c(StatisticsActivity statisticsActivity, FilesManager filesManager) {
        statisticsActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m109169d(StatisticsActivity statisticsActivity, StatisticsMvpPresenter statisticsMvpPresenter) {
        statisticsActivity.presenter = statisticsMvpPresenter;
    }

    /* JADX INFO: renamed from: e */
    public static void m109170e(StatisticsActivity statisticsActivity, ReadingTimeRepository readingTimeRepository) {
        statisticsActivity.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: f */
    public static void m109171f(StatisticsActivity statisticsActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        statisticsActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: g */
    public static void m109172g(StatisticsActivity statisticsActivity, KnownWordsRepository knownWordsRepository) {
        statisticsActivity.repository = knownWordsRepository;
    }

    /* JADX INFO: renamed from: h */
    public static void m109173h(StatisticsActivity statisticsActivity, Router router) {
        statisticsActivity.router = router;
    }

    /* JADX INFO: renamed from: i */
    public static void m109174i(StatisticsActivity statisticsActivity, SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay) {
        statisticsActivity.sendTimeStatisticsToGooglePlay = sendTimeStatisticsToGooglePlay;
    }

    /* JADX INFO: renamed from: j */
    public static void m109175j(StatisticsActivity statisticsActivity, StatisticsViewModel.Factory factory) {
        statisticsActivity.viewModelFactory = factory;
    }
}
