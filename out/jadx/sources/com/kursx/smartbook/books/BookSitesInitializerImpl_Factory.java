package com.kursx.smartbook.books;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookSitesInitializerImpl_Factory implements Factory<BookSitesInitializerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f106101a;

    /* JADX INFO: renamed from: b */
    private final Provider f106102b;

    /* JADX INFO: renamed from: c */
    private final Provider f106103c;

    /* JADX INFO: renamed from: d */
    private final Provider f106104d;

    /* JADX INFO: renamed from: e */
    private final Provider f106105e;

    /* JADX INFO: renamed from: f */
    private final Provider f106106f;

    /* JADX INFO: renamed from: g */
    private final Provider f106107g;

    /* JADX INFO: renamed from: h */
    private final Provider f106108h;

    /* JADX INFO: renamed from: b */
    public static BookSitesInitializerImpl m100398b(RegionManagerImpl regionManagerImpl, FileSystemStateManager fileSystemStateManager, Preferences preferences, FirebaseRemoteConfig firebaseRemoteConfig, Backends backends, AnalyticsImpl analyticsImpl, PurchasesChecker purchasesChecker, Router router) {
        return new BookSitesInitializerImpl(regionManagerImpl, fileSystemStateManager, preferences, firebaseRemoteConfig, backends, analyticsImpl, purchasesChecker, router);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookSitesInitializerImpl get() {
        return m100398b((RegionManagerImpl) this.f106101a.get(), (FileSystemStateManager) this.f106102b.get(), (Preferences) this.f106103c.get(), (FirebaseRemoteConfig) this.f106104d.get(), (Backends) this.f106105e.get(), (AnalyticsImpl) this.f106106f.get(), (PurchasesChecker) this.f106107g.get(), (Router) this.f106108h.get());
    }
}
