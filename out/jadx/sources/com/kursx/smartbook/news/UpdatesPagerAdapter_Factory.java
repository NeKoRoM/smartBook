package com.kursx.smartbook.news;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UpdatesPagerAdapter_Factory implements Factory<UpdatesPagerAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f111466a;

    /* JADX INFO: renamed from: b */
    private final Provider f111467b;

    /* JADX INFO: renamed from: c */
    private final Provider f111468c;

    /* JADX INFO: renamed from: d */
    private final Provider f111469d;

    /* JADX INFO: renamed from: e */
    private final Provider f111470e;

    /* JADX INFO: renamed from: b */
    public static UpdatesPagerAdapter m104161b(Context context, RegionManagerImpl regionManagerImpl, UpdatesPrefs updatesPrefs, Router router, Preferences preferences) {
        return new UpdatesPagerAdapter(context, regionManagerImpl, updatesPrefs, router, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdatesPagerAdapter get() {
        return m104161b((Context) this.f111466a.get(), (RegionManagerImpl) this.f111467b.get(), (UpdatesPrefs) this.f111468c.get(), (Router) this.f111469d.get(), (Preferences) this.f111470e.get());
    }
}
