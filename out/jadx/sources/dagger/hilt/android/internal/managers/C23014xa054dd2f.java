package dagger.hilt.android.internal.managers;

import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory */
/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C23014xa054dd2f implements Factory<ActivityRetainedLifecycle> {

    /* JADX INFO: renamed from: dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory$InstanceHolder */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final C23014xa054dd2f f162355a = new C23014xa054dd2f();
    }

    /* JADX INFO: renamed from: b */
    public static ActivityRetainedLifecycle m143752b() {
        return (ActivityRetainedLifecycle) Preconditions.m143820e(ActivityRetainedComponentManager.LifecycleModule.m143751a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityRetainedLifecycle get() {
        return m143752b();
    }
}
