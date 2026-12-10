package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.NotificationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class NotificationsRepository_Factory implements Factory<NotificationsRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108032a;

    /* JADX INFO: renamed from: b */
    public static NotificationsRepository m101593b(NotificationDao notificationDao) {
        return new NotificationsRepository(notificationDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationsRepository get() {
        return m101593b((NotificationDao) this.f108032a.get());
    }
}
