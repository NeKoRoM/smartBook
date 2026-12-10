package com.kursx.smartbook.settings.subsettings;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class CollapsableRadioSetting_Factory implements Factory<CollapsableRadioSetting> {

    /* JADX INFO: renamed from: a */
    private final Provider f116620a;

    /* JADX INFO: renamed from: b */
    public static CollapsableRadioSetting m107727b(Preferences preferences) {
        return new CollapsableRadioSetting(preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollapsableRadioSetting get() {
        return m107727b((Preferences) this.f116620a.get());
    }
}
