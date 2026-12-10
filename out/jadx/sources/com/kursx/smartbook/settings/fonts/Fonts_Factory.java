package com.kursx.smartbook.settings.fonts;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Fonts_Factory implements Factory<Fonts> {

    /* JADX INFO: renamed from: a */
    private final Provider f116155a;

    /* JADX INFO: renamed from: b */
    private final Provider f116156b;

    /* JADX INFO: renamed from: b */
    public static Fonts m107262b(DirectoriesManager directoriesManager, Preferences preferences) {
        return new Fonts(directoriesManager, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Fonts get() {
        return m107262b((DirectoriesManager) this.f116155a.get(), (Preferences) this.f116156b.get());
    }
}
