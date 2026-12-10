package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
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
public final class DBModule_ProvideBookStatisticsDaoFactory implements Factory<BookStatisticsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108389a;

    /* JADX INFO: renamed from: b */
    public static BookStatisticsDao m101934b(Context context) {
        return (BookStatisticsDao) Preconditions.m143820e(DBModule.f108387a.m101909a(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookStatisticsDao get() {
        return m101934b((Context) this.f108389a.get());
    }
}
