package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideKnownWordsRepositoryFactory implements Factory<KnownWordsRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108403a;

    /* JADX INFO: renamed from: b */
    public static KnownWordsRepository m101952b(Context context) {
        return (KnownWordsRepository) Preconditions.m143820e(DBModule.f108387a.m101918j(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public KnownWordsRepository get() {
        return m101952b((Context) this.f108403a.get());
    }
}
