package com.kursx.smartbook.dictionary.settings;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DictionarySettingsManager_Factory implements Factory<DictionarySettingsManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f108999a;

    /* JADX INFO: renamed from: b */
    public static DictionarySettingsManager m102448b(Preferences preferences) {
        return new DictionarySettingsManager(preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DictionarySettingsManager get() {
        return m102448b((Preferences) this.f108999a.get());
    }
}
