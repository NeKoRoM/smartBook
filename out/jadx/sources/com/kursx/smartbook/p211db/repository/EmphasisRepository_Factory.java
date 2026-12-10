package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.EmphasisDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class EmphasisRepository_Factory implements Factory<EmphasisRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108016a;

    /* JADX INFO: renamed from: b */
    private final Provider f108017b;

    /* JADX INFO: renamed from: b */
    public static EmphasisRepository m101587b(CoroutineScope coroutineScope, EmphasisDao emphasisDao) {
        return new EmphasisRepository(coroutineScope, emphasisDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EmphasisRepository get() {
        return m101587b((CoroutineScope) this.f108016a.get(), (EmphasisDao) this.f108017b.get());
    }
}
