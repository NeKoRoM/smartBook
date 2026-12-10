package com.kursx.smartbook.server;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Interceptors_Factory implements Factory<Interceptors> {

    /* JADX INFO: renamed from: a */
    private final Provider f114500a;

    /* JADX INFO: renamed from: b */
    private final Provider f114501b;

    /* JADX INFO: renamed from: c */
    private final Provider f114502c;

    /* JADX INFO: renamed from: d */
    private final Provider f114503d;

    /* JADX INFO: renamed from: e */
    private final Provider f114504e;

    /* JADX INFO: renamed from: f */
    private final Provider f114505f;

    /* JADX INFO: renamed from: g */
    private final Provider f114506g;

    /* JADX INFO: renamed from: h */
    private final Provider f114507h;

    /* JADX INFO: renamed from: i */
    private final Provider f114508i;

    /* JADX INFO: renamed from: b */
    public static Interceptors m106071b(Context context, Provider provider, Preferences preferences, EncrDataImpl encrDataImpl, FirebaseToken firebaseToken, DeviceIds deviceIds, InstalledFrom installedFrom, PurchasesChecker purchasesChecker, RegionManagerImpl regionManagerImpl) {
        return new Interceptors(context, provider, preferences, encrDataImpl, firebaseToken, deviceIds, installedFrom, purchasesChecker, regionManagerImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Interceptors get() {
        return m106071b((Context) this.f114500a.get(), this.f114501b, (Preferences) this.f114502c.get(), (EncrDataImpl) this.f114503d.get(), (FirebaseToken) this.f114504e.get(), (DeviceIds) this.f114505f.get(), (InstalledFrom) this.f114506g.get(), (PurchasesChecker) this.f114507h.get(), (RegionManagerImpl) this.f114508i.get());
    }
}
