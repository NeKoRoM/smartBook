package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.provider.YandexAdaptersProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class YandexTranslationFragment_MembersInjector implements MembersInjector<YandexTranslationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110430a(YandexTranslationFragment yandexTranslationFragment, Colors colors) {
        yandexTranslationFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m110431b(YandexTranslationFragment yandexTranslationFragment, YandexAdaptersProvider.Factory factory) {
        yandexTranslationFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110432c(YandexTranslationFragment yandexTranslationFragment, IFonts iFonts) {
        yandexTranslationFragment.fonts = iFonts;
    }
}
