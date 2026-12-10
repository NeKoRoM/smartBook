package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.p211db.DatabaseHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BooksRepository_Factory implements Factory<BooksRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f107973a;

    /* JADX INFO: renamed from: b */
    public static BooksRepository m101567b(DatabaseHelper databaseHelper) {
        return new BooksRepository(databaseHelper);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BooksRepository get() {
        return m101567b((DatabaseHelper) this.f107973a.get());
    }
}
