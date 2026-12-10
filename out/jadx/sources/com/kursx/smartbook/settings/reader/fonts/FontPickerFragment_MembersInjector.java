package com.kursx.smartbook.settings.reader.fonts;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.fonts.Fonts;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
@QualifierMetadata
public final class FontPickerFragment_MembersInjector implements MembersInjector<FontPickerFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107686a(FontPickerFragment fontPickerFragment, DirectoriesManager directoriesManager) {
        fontPickerFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: b */
    public static void m107687b(FontPickerFragment fontPickerFragment, Fonts fonts) {
        fontPickerFragment.fonts = fonts;
    }

    /* JADX INFO: renamed from: c */
    public static void m107688c(FontPickerFragment fontPickerFragment, Preferences preferences) {
        fontPickerFragment.prefs = preferences;
    }
}
