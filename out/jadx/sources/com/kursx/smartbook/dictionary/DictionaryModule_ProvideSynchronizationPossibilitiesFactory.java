package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DictionaryModule_ProvideSynchronizationPossibilitiesFactory implements Factory<SynchronizationPossibilities> {

    /* JADX INFO: renamed from: a */
    private final Provider f108548a;

    /* JADX INFO: renamed from: b */
    private final Provider f108549b;

    /* JADX INFO: renamed from: b */
    public static SynchronizationPossibilities m102148b(Preferences preferences, SDSynchronization sDSynchronization) {
        return (SynchronizationPossibilities) Preconditions.m143820e(DictionaryModule.f108539a.m102145b(preferences, sDSynchronization));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SynchronizationPossibilities get() {
        return m102148b((Preferences) this.f108548a.get(), (SDSynchronization) this.f108549b.get());
    }
}
