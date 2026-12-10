package com.kursx.smartbook.news;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes2.dex */
@DaggerGenerated
@QualifierMetadata
public final class UpdatesFragment_MembersInjector implements MembersInjector<UpdatesFragment> {
    /* JADX INFO: renamed from: a */
    public static void m104154a(UpdatesFragment updatesFragment, UpdatesPagerAdapter updatesPagerAdapter) {
        updatesFragment.adapter = updatesPagerAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m104155b(UpdatesFragment updatesFragment, AnalyticsImpl analyticsImpl) {
        updatesFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m104156c(UpdatesFragment updatesFragment, Preferences preferences) {
        updatesFragment.appPrefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m104157d(UpdatesFragment updatesFragment, UpdatesPrefs updatesPrefs) {
        updatesFragment.prefs = updatesPrefs;
    }

    /* JADX INFO: renamed from: e */
    public static void m104158e(UpdatesFragment updatesFragment, UpdateAppUseCase updateAppUseCase) {
        updatesFragment.updateApp = updateAppUseCase;
    }

    /* JADX INFO: renamed from: f */
    public static void m104159f(UpdatesFragment updatesFragment, UpdatesManager updatesManager) {
        updatesFragment.updatesManager = updatesManager;
    }
}
