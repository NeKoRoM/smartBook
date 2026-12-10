package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.DividingDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DividingRepository_Factory implements Factory<DividingRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f107995a;

    /* JADX INFO: renamed from: b */
    private final Provider f107996b;

    /* JADX INFO: renamed from: b */
    public static DividingRepository m101577b(CoroutineScope coroutineScope, DividingDao dividingDao) {
        return new DividingRepository(coroutineScope, dividingDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DividingRepository get() {
        return m101577b((CoroutineScope) this.f107995a.get(), (DividingDao) this.f107996b.get());
    }
}
