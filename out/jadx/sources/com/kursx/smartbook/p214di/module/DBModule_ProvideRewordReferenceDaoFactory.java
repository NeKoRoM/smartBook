package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.RewordReferenceDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideRewordReferenceDaoFactory implements Factory<RewordReferenceDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108415a;

    /* JADX INFO: renamed from: b */
    public static RewordReferenceDao m101970b(Context context) {
        return (RewordReferenceDao) Preconditions.m143820e(DBModule.f108387a.m101927s(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RewordReferenceDao get() {
        return m101970b((Context) this.f108415a.get());
    }
}
