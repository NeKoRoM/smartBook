package com.kursx.smartbook.home;

import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.p216vm.HomeViewModel;
import com.kursx.smartbook.news.UpdateAppUseCase;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class HomeFragment_MembersInjector implements MembersInjector<HomeFragment> {
    /* JADX INFO: renamed from: a */
    public static void m103041a(HomeFragment homeFragment, HomeAdapter homeAdapter) {
        homeFragment.adapter = homeAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m103042b(HomeFragment homeFragment, AnalyticsImpl analyticsImpl) {
        homeFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m103043c(HomeFragment homeFragment, Provider provider) {
        homeFragment.email = provider;
    }

    /* JADX INFO: renamed from: d */
    public static void m103044d(HomeFragment homeFragment, HomeViewModel.Factory factory) {
        homeFragment.factory = factory;
    }

    /* JADX INFO: renamed from: e */
    public static void m103045e(HomeFragment homeFragment, Preferences preferences) {
        homeFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: f */
    public static void m103046f(HomeFragment homeFragment, PurchasesChecker purchasesChecker) {
        homeFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: g */
    public static void m103047g(HomeFragment homeFragment, RatingManager ratingManager) {
        homeFragment.ratingManager = ratingManager;
    }

    /* JADX INFO: renamed from: h */
    public static void m103048h(HomeFragment homeFragment, ReadingTimeRepository readingTimeRepository) {
        homeFragment.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: i */
    public static void m103049i(HomeFragment homeFragment, RegionManagerImpl regionManagerImpl) {
        homeFragment.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: j */
    public static void m103050j(HomeFragment homeFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        homeFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: k */
    public static void m103051k(HomeFragment homeFragment, Router router) {
        homeFragment.router = router;
    }

    /* JADX INFO: renamed from: l */
    public static void m103052l(HomeFragment homeFragment, UpdateAppUseCase updateAppUseCase) {
        homeFragment.updateApp = updateAppUseCase;
    }

    /* JADX INFO: renamed from: m */
    public static void m103053m(HomeFragment homeFragment, UpdatesManager updatesManager) {
        homeFragment.updatesManager = updatesManager;
    }
}
