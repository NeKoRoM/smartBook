package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideSBEnDaoFactory implements Factory<SBWordsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108416a;

    /* JADX INFO: renamed from: b */
    public static SBWordsDao m101972b(DBHelper dBHelper) {
        return (SBWordsDao) Preconditions.m143820e(DBModule.f108387a.m101928t(dBHelper));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SBWordsDao get() {
        return m101972b((DBHelper) this.f108416a.get());
    }
}
