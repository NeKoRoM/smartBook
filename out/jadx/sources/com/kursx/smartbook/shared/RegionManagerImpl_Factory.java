package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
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
public final class RegionManagerImpl_Factory implements Factory<RegionManagerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f117949a;

    /* JADX INFO: renamed from: b */
    private final Provider f117950b;

    /* JADX INFO: renamed from: c */
    private final Provider f117951c;

    /* JADX INFO: renamed from: b */
    public static RegionManagerImpl m108436b(Context context, Preferences preferences, InstalledFrom installedFrom) {
        return new RegionManagerImpl(context, preferences, installedFrom);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RegionManagerImpl get() {
        return m108436b((Context) this.f117949a.get(), (Preferences) this.f117950b.get(), (InstalledFrom) this.f117951c.get());
    }
}
