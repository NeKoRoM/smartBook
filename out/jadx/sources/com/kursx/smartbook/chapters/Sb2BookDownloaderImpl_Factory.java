package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Sb2BookDownloaderImpl_Factory implements Factory<Sb2BookDownloaderImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f106800a;

    /* JADX INFO: renamed from: b */
    private final Provider f106801b;

    /* JADX INFO: renamed from: c */
    private final Provider f106802c;

    /* JADX INFO: renamed from: d */
    private final Provider f106803d;

    /* JADX INFO: renamed from: b */
    public static Sb2BookDownloaderImpl m100857b(Api api, Preferences preferences, DirectoriesManager directoriesManager, AnalyticsImpl analyticsImpl) {
        return new Sb2BookDownloaderImpl(api, preferences, directoriesManager, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Sb2BookDownloaderImpl get() {
        return m100857b((Api) this.f106800a.get(), (Preferences) this.f106801b.get(), (DirectoriesManager) this.f106802c.get(), (AnalyticsImpl) this.f106803d.get());
    }
}
