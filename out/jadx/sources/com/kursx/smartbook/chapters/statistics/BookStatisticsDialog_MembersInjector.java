package com.kursx.smartbook.chapters.statistics;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class BookStatisticsDialog_MembersInjector implements MembersInjector<BookStatisticsDialog> {
    /* JADX INFO: renamed from: a */
    public static void m100890a(BookStatisticsDialog bookStatisticsDialog, BookStatisticsRepository bookStatisticsRepository) {
        bookStatisticsDialog.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: b */
    public static void m100891b(BookStatisticsDialog bookStatisticsDialog, BooksDao booksDao) {
        bookStatisticsDialog.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: c */
    public static void m100892c(BookStatisticsDialog bookStatisticsDialog, DatabaseHelper databaseHelper) {
        bookStatisticsDialog.databaseHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: d */
    public static void m100893d(BookStatisticsDialog bookStatisticsDialog, FilesManager filesManager) {
        bookStatisticsDialog.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: e */
    public static void m100894e(BookStatisticsDialog bookStatisticsDialog, PurchasesChecker purchasesChecker) {
        bookStatisticsDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: f */
    public static void m100895f(BookStatisticsDialog bookStatisticsDialog, ReadingTimeRepository readingTimeRepository) {
        bookStatisticsDialog.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: g */
    public static void m100896g(BookStatisticsDialog bookStatisticsDialog, Router router) {
        bookStatisticsDialog.router = router;
    }
}
