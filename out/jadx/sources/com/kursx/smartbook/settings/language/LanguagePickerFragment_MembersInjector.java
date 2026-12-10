package com.kursx.smartbook.settings.language;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LanguageStorage;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes5.dex */
@DaggerGenerated
@QualifierMetadata
public final class LanguagePickerFragment_MembersInjector implements MembersInjector<LanguagePickerFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107289a(LanguagePickerFragment languagePickerFragment, LanguageStorage languageStorage) {
        languagePickerFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: b */
    public static void m107290b(LanguagePickerFragment languagePickerFragment, Preferences preferences) {
        languagePickerFragment.prefs = preferences;
    }
}
