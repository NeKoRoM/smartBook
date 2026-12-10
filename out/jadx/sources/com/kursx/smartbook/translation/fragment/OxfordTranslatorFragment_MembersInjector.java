package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.provider.OxfordAdaptersProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class OxfordTranslatorFragment_MembersInjector implements MembersInjector<OxfordTranslatorFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110359a(OxfordTranslatorFragment oxfordTranslatorFragment, Colors colors) {
        oxfordTranslatorFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m110360b(OxfordTranslatorFragment oxfordTranslatorFragment, OxfordAdaptersProvider.Factory factory) {
        oxfordTranslatorFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110361c(OxfordTranslatorFragment oxfordTranslatorFragment, IFonts iFonts) {
        oxfordTranslatorFragment.fonts = iFonts;
    }

    /* JADX INFO: renamed from: d */
    public static void m110362d(OxfordTranslatorFragment oxfordTranslatorFragment, Preferences preferences) {
        oxfordTranslatorFragment.prefs = preferences;
    }
}
