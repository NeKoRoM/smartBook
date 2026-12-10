package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class BrightnessFragment_MembersInjector implements MembersInjector<BrightnessFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107445a(BrightnessFragment brightnessFragment, Colors colors) {
        brightnessFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m107446b(BrightnessFragment brightnessFragment, Preferences preferences) {
        brightnessFragment.prefs = preferences;
    }
}
