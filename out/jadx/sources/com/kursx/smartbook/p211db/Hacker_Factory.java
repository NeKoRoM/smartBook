package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Hacker_Factory implements Factory<Hacker> {

    /* JADX INFO: renamed from: a */
    private final Provider f107679a;

    /* JADX INFO: renamed from: b */
    private final Provider f107680b;

    /* JADX INFO: renamed from: c */
    private final Provider f107681c;

    /* JADX INFO: renamed from: d */
    private final Provider f107682d;

    /* JADX INFO: renamed from: e */
    private final Provider f107683e;

    /* JADX INFO: renamed from: b */
    public static Hacker m101359b(CoroutineScope coroutineScope, Provider provider, DatabaseHelper databaseHelper, AnalyticsImpl analyticsImpl, BookStatisticsRepository bookStatisticsRepository) {
        return new Hacker(coroutineScope, provider, databaseHelper, analyticsImpl, bookStatisticsRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Hacker get() {
        return m101359b((CoroutineScope) this.f107679a.get(), this.f107680b, (DatabaseHelper) this.f107681c.get(), (AnalyticsImpl) this.f107682d.get(), (BookStatisticsRepository) this.f107683e.get());
    }
}
