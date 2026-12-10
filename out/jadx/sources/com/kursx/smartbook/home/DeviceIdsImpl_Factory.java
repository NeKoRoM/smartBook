package com.kursx.smartbook.home;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DeviceIdsImpl_Factory implements Factory<DeviceIdsImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f109656a;

    /* JADX INFO: renamed from: b */
    private final Provider f109657b;

    /* JADX INFO: renamed from: c */
    private final Provider f109658c;

    /* JADX INFO: renamed from: b */
    public static DeviceIdsImpl m102988b(Context context, CoroutineScope coroutineScope, Preferences preferences) {
        return new DeviceIdsImpl(context, coroutineScope, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeviceIdsImpl get() {
        return m102988b((Context) this.f109656a.get(), (CoroutineScope) this.f109657b.get(), (Preferences) this.f109658c.get());
    }
}
