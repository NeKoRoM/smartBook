package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.dao.NotificationDao;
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
public final class DBModule_ProvideNotificationDaoFactory implements Factory<NotificationDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108406a;

    /* JADX INFO: renamed from: b */
    public static NotificationDao m101958b(Context context) {
        return (NotificationDao) Preconditions.m143820e(DBModule.f108387a.m101921m(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationDao get() {
        return m101958b((Context) this.f108406a.get());
    }
}
