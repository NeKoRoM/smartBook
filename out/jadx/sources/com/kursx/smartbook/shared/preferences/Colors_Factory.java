package com.kursx.smartbook.shared.preferences;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Colors_Factory implements Factory<Colors> {

    /* JADX INFO: renamed from: a */
    private final Provider f118280a;

    /* JADX INFO: renamed from: b */
    public static Colors m108908b(Preferences preferences) {
        return new Colors(preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Colors get() {
        return m108908b((Preferences) this.f118280a.get());
    }
}
