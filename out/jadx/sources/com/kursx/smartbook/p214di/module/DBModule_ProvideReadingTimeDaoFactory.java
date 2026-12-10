package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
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
public final class DBModule_ProvideReadingTimeDaoFactory implements Factory<ReadingTimeDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108409a;

    /* JADX INFO: renamed from: b */
    public static ReadingTimeDao m101964b(Context context) {
        return (ReadingTimeDao) Preconditions.m143820e(DBModule.f108387a.m101924p(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReadingTimeDao get() {
        return m101964b((Context) this.f108409a.get());
    }
}
