package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.provider.ReversoAdaptersProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class ReversoTranslationFragment_MembersInjector implements MembersInjector<ReversoTranslationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110370a(ReversoTranslationFragment reversoTranslationFragment, Colors colors) {
        reversoTranslationFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m110371b(ReversoTranslationFragment reversoTranslationFragment, ReversoAdaptersProvider.Factory factory) {
        reversoTranslationFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110372c(ReversoTranslationFragment reversoTranslationFragment, IFonts iFonts) {
        reversoTranslationFragment.fonts = iFonts;
    }
}
