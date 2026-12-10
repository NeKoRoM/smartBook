package com.kursx.smartbook.settings.reader.colors;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class ColorsPagerFragment_MembersInjector implements MembersInjector<ColorsPagerFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107651a(ColorsPagerFragment colorsPagerFragment, ColorPicker colorPicker) {
        colorsPagerFragment.colorPicker = colorPicker;
    }

    /* JADX INFO: renamed from: b */
    public static void m107652b(ColorsPagerFragment colorsPagerFragment, Colors colors) {
        colorsPagerFragment.colors = colors;
    }

    /* JADX INFO: renamed from: c */
    public static void m107653c(ColorsPagerFragment colorsPagerFragment, Preferences preferences) {
        colorsPagerFragment.prefs = preferences;
    }
}
