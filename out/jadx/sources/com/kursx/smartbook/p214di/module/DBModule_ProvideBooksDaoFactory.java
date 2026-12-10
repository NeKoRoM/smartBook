package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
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
public final class DBModule_ProvideBooksDaoFactory implements Factory<BooksDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108391a;

    /* JADX INFO: renamed from: b */
    public static BooksDao m101938b(DBHelper dBHelper) {
        return (BooksDao) Preconditions.m143820e(DBModule.f108387a.m101911c(dBHelper));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BooksDao get() {
        return m101938b((DBHelper) this.f108391a.get());
    }
}
