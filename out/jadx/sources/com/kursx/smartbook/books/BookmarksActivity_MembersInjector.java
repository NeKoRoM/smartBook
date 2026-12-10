package com.kursx.smartbook.books;

import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes14.dex */
@DaggerGenerated
@QualifierMetadata
public final class BookmarksActivity_MembersInjector implements MembersInjector<BookmarksActivity> {
    /* JADX INFO: renamed from: a */
    public static void m100402a(BookmarksActivity bookmarksActivity, BookmarksAdapter bookmarksAdapter) {
        bookmarksActivity.adapter = bookmarksAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m100403b(BookmarksActivity bookmarksActivity, BannerAds bannerAds) {
        bookmarksActivity.com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS java.lang.String = bannerAds;
    }

    /* JADX INFO: renamed from: c */
    public static void m100404c(BookmarksActivity bookmarksActivity, FilesManager filesManager) {
        bookmarksActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m100405d(BookmarksActivity bookmarksActivity, PurchasesChecker purchasesChecker) {
        bookmarksActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: e */
    public static void m100406e(BookmarksActivity bookmarksActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        bookmarksActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: f */
    public static void m100407f(BookmarksActivity bookmarksActivity, Router router) {
        bookmarksActivity.router = router;
    }
}
