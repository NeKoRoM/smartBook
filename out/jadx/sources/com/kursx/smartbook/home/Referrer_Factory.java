package com.kursx.smartbook.home;

import android.content.Context;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Referrer_Factory implements Factory<Referrer> {

    /* JADX INFO: renamed from: a */
    private final Provider f109810a;

    /* JADX INFO: renamed from: b */
    private final Provider f109811b;

    /* JADX INFO: renamed from: c */
    private final Provider f109812c;

    /* JADX INFO: renamed from: d */
    private final Provider f109813d;

    /* JADX INFO: renamed from: e */
    private final Provider f109814e;

    /* JADX INFO: renamed from: f */
    private final Provider f109815f;

    /* JADX INFO: renamed from: g */
    private final Provider f109816g;

    /* JADX INFO: renamed from: b */
    public static Referrer m103074b(CoroutineScope coroutineScope, Context context, Api api, Preferences preferences, DeviceIds deviceIds, InstalledFrom installedFrom, AnalyticsImpl analyticsImpl) {
        return new Referrer(coroutineScope, context, api, preferences, deviceIds, installedFrom, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Referrer get() {
        return m103074b((CoroutineScope) this.f109810a.get(), (Context) this.f109811b.get(), (Api) this.f109812c.get(), (Preferences) this.f109813d.get(), (DeviceIds) this.f109814e.get(), (InstalledFrom) this.f109815f.get(), (AnalyticsImpl) this.f109816g.get());
    }
}
