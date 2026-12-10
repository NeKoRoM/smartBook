package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.EmphasisDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideEmphasisDaoFactory implements Factory<EmphasisDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108393a;

    /* JADX INFO: renamed from: b */
    public static EmphasisDao m101942b(Context context) {
        return (EmphasisDao) Preconditions.m143820e(DBModule.f108387a.m101914f(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EmphasisDao get() {
        return m101942b((Context) this.f108393a.get());
    }
}
