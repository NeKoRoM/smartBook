package com.kursx.smartbook.settings.booksettings;

import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class BookSettingsFragment_MembersInjector implements MembersInjector<BookSettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107118a(BookSettingsFragment bookSettingsFragment, EmphasisM emphasisM) {
        bookSettingsFragment.emphasisManager = emphasisM;
    }

    /* JADX INFO: renamed from: b */
    public static void m107119b(BookSettingsFragment bookSettingsFragment, BookSettingsViewModel.Factory factory) {
        bookSettingsFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m107120c(BookSettingsFragment bookSettingsFragment, Router router) {
        bookSettingsFragment.router = router;
    }

    /* JADX INFO: renamed from: d */
    public static void m107121d(BookSettingsFragment bookSettingsFragment, SettingsAdapter settingsAdapter) {
        bookSettingsFragment.settingsAdapter = settingsAdapter;
    }
}
