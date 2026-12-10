package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.colors.ColorPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideColorPreferencesFactory implements Factory<ColorPreferences> {

    /* JADX INFO: renamed from: a */
    private final Provider f108373a;

    /* JADX INFO: renamed from: b */
    public static ColorPreferences m101881b(Context context) {
        return (ColorPreferences) Preconditions.m143820e(ApplicationModule.f108372a.m101871a(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ColorPreferences get() {
        return m101881b((Context) this.f108373a.get());
    }
}
