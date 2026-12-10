package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideRecommendationsDaoFactory implements Factory<RecommendationsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108414a;

    /* JADX INFO: renamed from: b */
    public static RecommendationsDao m101968b(Context context) {
        return (RecommendationsDao) Preconditions.m143820e(DBModule.f108387a.m101926r(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RecommendationsDao get() {
        return m101968b((Context) this.f108414a.get());
    }
}
