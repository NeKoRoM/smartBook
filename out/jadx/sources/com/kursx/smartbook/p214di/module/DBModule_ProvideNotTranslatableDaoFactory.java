package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.NotTranslatableDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideNotTranslatableDaoFactory implements Factory<NotTranslatableDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108404a;

    /* JADX INFO: renamed from: b */
    public static NotTranslatableDao m101954b(Context context) {
        return (NotTranslatableDao) Preconditions.m143820e(DBModule.f108387a.m101919k(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotTranslatableDao get() {
        return m101954b((Context) this.f108404a.get());
    }
}
