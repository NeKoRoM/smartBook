package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class GoogleWordTranslationFragment_MembersInjector implements MembersInjector<GoogleWordTranslationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110321a(GoogleWordTranslationFragment googleWordTranslationFragment, Colors colors) {
        googleWordTranslationFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m110322b(GoogleWordTranslationFragment googleWordTranslationFragment, GoogleWordAdaptersProvider.Factory factory) {
        googleWordTranslationFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110323c(GoogleWordTranslationFragment googleWordTranslationFragment, IFonts iFonts) {
        googleWordTranslationFragment.fonts = iFonts;
    }

    /* JADX INFO: renamed from: d */
    public static void m110324d(GoogleWordTranslationFragment googleWordTranslationFragment, Preferences preferences) {
        googleWordTranslationFragment.prefs = preferences;
    }
}
