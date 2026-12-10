package dagger.hilt.android.internal.modules;

import android.app.Application;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationContextModule_ProvideApplicationFactory implements Factory<Application> {

    /* JADX INFO: renamed from: a */
    private final ApplicationContextModule f162379a;

    /* JADX INFO: renamed from: b */
    public static Application m143780b(ApplicationContextModule applicationContextModule) {
        return (Application) Preconditions.m143820e(applicationContextModule.m143778a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return m143780b(this.f162379a);
    }
}
