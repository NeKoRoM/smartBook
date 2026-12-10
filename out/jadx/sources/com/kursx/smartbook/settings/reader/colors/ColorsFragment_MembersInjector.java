package com.kursx.smartbook.settings.reader.colors;

import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class ColorsFragment_MembersInjector implements MembersInjector<ColorsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107642a(ColorsFragment colorsFragment, ColorPreferences colorPreferences) {
        colorsFragment.colorPreferences = colorPreferences;
    }

    /* JADX INFO: renamed from: b */
    public static void m107643b(ColorsFragment colorsFragment, Colors colors) {
        colorsFragment.colors = colors;
    }

    /* JADX INFO: renamed from: c */
    public static void m107644c(ColorsFragment colorsFragment, Preferences preferences) {
        colorsFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m107645d(ColorsFragment colorsFragment, PurchasesChecker purchasesChecker) {
        colorsFragment.purchasesChecker = purchasesChecker;
    }
}
