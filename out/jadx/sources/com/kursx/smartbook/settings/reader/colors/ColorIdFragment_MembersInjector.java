package com.kursx.smartbook.settings.reader.colors;

import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class ColorIdFragment_MembersInjector implements MembersInjector<ColorIdFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107591a(ColorIdFragment colorIdFragment, ColorPicker colorPicker) {
        colorIdFragment.colorPicker = colorPicker;
    }

    /* JADX INFO: renamed from: b */
    public static void m107592b(ColorIdFragment colorIdFragment, Colors colors) {
        colorIdFragment.colors = colors;
    }
}
