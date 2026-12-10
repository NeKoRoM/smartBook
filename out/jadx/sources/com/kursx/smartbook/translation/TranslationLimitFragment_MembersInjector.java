package com.kursx.smartbook.translation;

import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class TranslationLimitFragment_MembersInjector implements MembersInjector<TranslationLimitFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110101a(TranslationLimitFragment translationLimitFragment, Preferences preferences) {
        translationLimitFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: b */
    public static void m110102b(TranslationLimitFragment translationLimitFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        translationLimitFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: c */
    public static void m110103c(TranslationLimitFragment translationLimitFragment, Router router) {
        translationLimitFragment.router = router;
    }

    /* JADX INFO: renamed from: d */
    public static void m110104d(TranslationLimitFragment translationLimitFragment, TranslateInspector translateInspector) {
        translationLimitFragment.translateInspector = translateInspector;
    }

    /* JADX INFO: renamed from: e */
    public static void m110105e(TranslationLimitFragment translationLimitFragment, VideoAdsManager videoAdsManager) {
        translationLimitFragment.videoAdsManager = videoAdsManager;
    }
}
