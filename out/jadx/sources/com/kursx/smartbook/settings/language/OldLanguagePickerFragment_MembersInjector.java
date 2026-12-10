package com.kursx.smartbook.settings.language;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LanguageStorage;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class OldLanguagePickerFragment_MembersInjector implements MembersInjector<OldLanguagePickerFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107312a(OldLanguagePickerFragment oldLanguagePickerFragment, LanguageStorage languageStorage) {
        oldLanguagePickerFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: b */
    public static void m107313b(OldLanguagePickerFragment oldLanguagePickerFragment, Preferences preferences) {
        oldLanguagePickerFragment.prefs = preferences;
    }
}
