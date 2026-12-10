package com.kursx.smartbook.store;

import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class StoreFragment_MembersInjector implements MembersInjector<StoreFragment> {
    /* JADX INFO: renamed from: a */
    public static void m109482a(StoreFragment storeFragment, AnalyticsImpl analyticsImpl) {
        storeFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m109483b(StoreFragment storeFragment, DeviceIds deviceIds) {
        storeFragment.deviceIds = deviceIds;
    }

    /* JADX INFO: renamed from: c */
    public static void m109484c(StoreFragment storeFragment, DirectoriesManager directoriesManager) {
        storeFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m109485d(StoreFragment storeFragment, DownloadVideos downloadVideos) {
        storeFragment.downloadVideos = downloadVideos;
    }

    /* JADX INFO: renamed from: e */
    public static void m109486e(StoreFragment storeFragment, Provider provider) {
        storeFragment.emailProvider = provider;
    }

    /* JADX INFO: renamed from: f */
    public static void m109487f(StoreFragment storeFragment, EncrDataImpl encrDataImpl) {
        storeFragment.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: g */
    public static void m109488g(StoreFragment storeFragment, Preferences preferences) {
        storeFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m109489h(StoreFragment storeFragment, PurchasesChecker purchasesChecker) {
        storeFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: i */
    public static void m109490i(StoreFragment storeFragment, RegionManagerImpl regionManagerImpl) {
        storeFragment.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: j */
    public static void m109491j(StoreFragment storeFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        storeFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: k */
    public static void m109492k(StoreFragment storeFragment, Router router) {
        storeFragment.router = router;
    }

    /* JADX INFO: renamed from: l */
    public static void m109493l(StoreFragment storeFragment, StoreListItems storeListItems) {
        storeFragment.storeListItems = storeListItems;
    }

    /* JADX INFO: renamed from: m */
    public static void m109494m(StoreFragment storeFragment, DeepLinkFlow deepLinkFlow) {
        storeFragment.successPaymentFlow = deepLinkFlow;
    }

    /* JADX INFO: renamed from: n */
    public static void m109495n(StoreFragment storeFragment, UserDialog userDialog) {
        storeFragment.userDialog = userDialog;
    }
}
