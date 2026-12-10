package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideNotTranslatableRepositoryFactory implements Factory<NotTranslatableRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108405a;

    /* JADX INFO: renamed from: b */
    public static NotTranslatableRepository m101956b(Context context) {
        return (NotTranslatableRepository) Preconditions.m143820e(DBModule.f108387a.m101920l(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotTranslatableRepository get() {
        return m101956b((Context) this.f108405a.get());
    }
}
