package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideBookmarksDaoFactory implements Factory<BookmarksDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108390a;

    /* JADX INFO: renamed from: b */
    public static BookmarksDao m101936b(DBHelper dBHelper) {
        return (BookmarksDao) Preconditions.m143820e(DBModule.f108387a.m101910b(dBHelper));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookmarksDao get() {
        return m101936b((DBHelper) this.f108390a.get());
    }
}
