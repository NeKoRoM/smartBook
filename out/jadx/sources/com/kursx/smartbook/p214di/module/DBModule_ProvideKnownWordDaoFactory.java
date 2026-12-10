package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.KnownWordsDao;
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
public final class DBModule_ProvideKnownWordDaoFactory implements Factory<KnownWordsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108402a;

    /* JADX INFO: renamed from: b */
    public static KnownWordsDao m101950b(Context context) {
        return (KnownWordsDao) Preconditions.m143820e(DBModule.f108387a.m101917i(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public KnownWordsDao get() {
        return m101950b((Context) this.f108402a.get());
    }
}
