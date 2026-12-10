package com.kursx.smartbook.settings.reader.colors;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class ColorWheelFragment_MembersInjector implements MembersInjector<ColorWheelFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107615a(ColorWheelFragment colorWheelFragment, ColorPicker colorPicker) {
        colorWheelFragment.colorPicker = colorPicker;
    }

    /* JADX INFO: renamed from: b */
    public static void m107616b(ColorWheelFragment colorWheelFragment, Colors colors) {
        colorWheelFragment.colors = colors;
    }

    /* JADX INFO: renamed from: c */
    public static void m107617c(ColorWheelFragment colorWheelFragment, Preferences preferences) {
        colorWheelFragment.prefs = preferences;
    }
}
