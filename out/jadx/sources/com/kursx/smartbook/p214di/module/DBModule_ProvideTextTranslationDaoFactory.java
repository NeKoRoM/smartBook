package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.TextTranslationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideTextTranslationDaoFactory implements Factory<TextTranslationDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108419a;

    /* JADX INFO: renamed from: b */
    public static TextTranslationDao m101978b(Context context) {
        return (TextTranslationDao) Preconditions.m143820e(DBModule.f108387a.m101931w(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TextTranslationDao get() {
        return m101978b((Context) this.f108419a.get());
    }
}
