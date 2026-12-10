package androidx.hilt.work;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class WorkerFactoryModule_ProvideFactoryFactory implements Factory<HiltWorkerFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f38080a;

    /* JADX INFO: renamed from: b */
    public static HiltWorkerFactory m31280b(Map map) {
        return (HiltWorkerFactory) Preconditions.m143820e(WorkerFactoryModule.m31279a(map));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HiltWorkerFactory get() {
        return m31280b((Map) this.f38080a.get());
    }
}
