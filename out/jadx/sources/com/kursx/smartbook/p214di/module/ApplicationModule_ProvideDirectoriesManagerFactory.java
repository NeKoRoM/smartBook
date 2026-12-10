package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideDirectoriesManagerFactory implements Factory<DirectoriesManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f108375a;

    /* JADX INFO: renamed from: b */
    private final Provider f108376b;

    /* JADX INFO: renamed from: b */
    public static DirectoriesManager m101885b(Preferences preferences, Context context) {
        return (DirectoriesManager) Preconditions.m143820e(ApplicationModule.f108372a.m101873c(preferences, context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DirectoriesManager get() {
        return m101885b((Preferences) this.f108375a.get(), (Context) this.f108376b.get());
    }
}
