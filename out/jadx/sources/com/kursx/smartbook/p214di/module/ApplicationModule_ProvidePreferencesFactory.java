package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvidePreferencesFactory implements Factory<Preferences> {

    /* JADX INFO: renamed from: a */
    private final Provider f108378a;

    /* JADX INFO: renamed from: b */
    public static Preferences m101889b(Context context) {
        return (Preferences) Preconditions.m143820e(ApplicationModule.f108372a.m101875e(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Preferences get() {
        return m101889b((Context) this.f108378a.get());
    }
}
