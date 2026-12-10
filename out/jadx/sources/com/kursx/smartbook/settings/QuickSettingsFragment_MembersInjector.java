package com.kursx.smartbook.settings;

import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class QuickSettingsFragment_MembersInjector implements MembersInjector<QuickSettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m106684a(QuickSettingsFragment quickSettingsFragment, SettingsAdapter settingsAdapter) {
        quickSettingsFragment.adapter = settingsAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m106685b(QuickSettingsFragment quickSettingsFragment, Ads ads) {
        quickSettingsFragment.com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS java.lang.String = ads;
    }

    /* JADX INFO: renamed from: c */
    public static void m106686c(QuickSettingsFragment quickSettingsFragment, Analytics analytics) {
        quickSettingsFragment.analytics = analytics;
    }

    /* JADX INFO: renamed from: d */
    public static void m106687d(QuickSettingsFragment quickSettingsFragment, Colors colors) {
        quickSettingsFragment.colors = colors;
    }

    /* JADX INFO: renamed from: e */
    public static void m106688e(QuickSettingsFragment quickSettingsFragment, FilesManager filesManager) {
        quickSettingsFragment.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m106689f(QuickSettingsFragment quickSettingsFragment, LanguageStorage languageStorage) {
        quickSettingsFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: g */
    public static void m106690g(QuickSettingsFragment quickSettingsFragment, Preferences preferences) {
        quickSettingsFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m106691h(QuickSettingsFragment quickSettingsFragment, QuestionLinksImpl questionLinksImpl) {
        quickSettingsFragment.questionLinks = questionLinksImpl;
    }

    /* JADX INFO: renamed from: i */
    public static void m106692i(QuickSettingsFragment quickSettingsFragment, RemoteConfig remoteConfig) {
        quickSettingsFragment.remoteConfig = remoteConfig;
    }

    /* JADX INFO: renamed from: j */
    public static void m106693j(QuickSettingsFragment quickSettingsFragment, Router router) {
        quickSettingsFragment.router = router;
    }

    /* JADX INFO: renamed from: k */
    public static void m106694k(QuickSettingsFragment quickSettingsFragment, VideoAdsManager videoAdsManager) {
        quickSettingsFragment.videoAdsManager = videoAdsManager;
    }
}
