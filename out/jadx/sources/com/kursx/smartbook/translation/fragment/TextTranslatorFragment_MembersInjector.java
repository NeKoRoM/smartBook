package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.holder.AiTextTranslationHolderFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class TextTranslatorFragment_MembersInjector implements MembersInjector<TextTranslatorFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110400a(TextTranslatorFragment textTranslatorFragment, ABTesting aBTesting) {
        textTranslatorFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m110401b(TextTranslatorFragment textTranslatorFragment, AiTextTranslationHolderFactory aiTextTranslationHolderFactory) {
        textTranslatorFragment.aiTextTranslationHolderFactory = aiTextTranslationHolderFactory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110402c(TextTranslatorFragment textTranslatorFragment, Colors colors) {
        textTranslatorFragment.colors = colors;
    }

    /* JADX INFO: renamed from: d */
    public static void m110403d(TextTranslatorFragment textTranslatorFragment, IFonts iFonts) {
        textTranslatorFragment.fonts = iFonts;
    }

    /* JADX INFO: renamed from: e */
    public static void m110404e(TextTranslatorFragment textTranslatorFragment, KnownWordsRepository knownWordsRepository) {
        textTranslatorFragment.knownWordsRepository = knownWordsRepository;
    }

    /* JADX INFO: renamed from: f */
    public static void m110405f(TextTranslatorFragment textTranslatorFragment, Preferences preferences) {
        textTranslatorFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: g */
    public static void m110406g(TextTranslatorFragment textTranslatorFragment, Router router) {
        textTranslatorFragment.router = router;
    }
}
