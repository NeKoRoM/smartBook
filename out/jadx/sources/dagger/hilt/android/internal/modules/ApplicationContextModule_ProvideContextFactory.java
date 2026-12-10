package dagger.hilt.android.internal.modules;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationContextModule_ProvideContextFactory implements Factory<Context> {

    /* JADX INFO: renamed from: a */
    private final ApplicationContextModule f162380a;

    /* JADX INFO: renamed from: b */
    public static Context m143782b(ApplicationContextModule applicationContextModule) {
        return (Context) Preconditions.m143820e(applicationContextModule.m143779b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return m143782b(this.f162380a);
    }
}
