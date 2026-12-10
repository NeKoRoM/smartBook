package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.offline.EmphasisManager;
import com.kursx.smartbook.server.EmphasisM;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideEmphasisFactory implements Factory<EmphasisM> {

    /* JADX INFO: renamed from: a */
    private final Provider f108394a;

    /* JADX INFO: renamed from: b */
    public static EmphasisM m101944b(EmphasisManager emphasisManager) {
        return (EmphasisM) Preconditions.m143820e(DBModule.f108387a.m101913e(emphasisManager));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EmphasisM get() {
        return m101944b((EmphasisManager) this.f108394a.get());
    }
}
