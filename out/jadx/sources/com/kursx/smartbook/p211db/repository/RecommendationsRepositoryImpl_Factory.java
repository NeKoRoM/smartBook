package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RecommendationsRepositoryImpl_Factory implements Factory<RecommendationsRepositoryImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f108143a;

    /* JADX INFO: renamed from: b */
    private final Provider f108144b;

    /* JADX INFO: renamed from: c */
    private final Provider f108145c;

    /* JADX INFO: renamed from: d */
    private final Provider f108146d;

    /* JADX INFO: renamed from: e */
    private final Provider f108147e;

    /* JADX INFO: renamed from: f */
    private final Provider f108148f;

    /* JADX INFO: renamed from: b */
    public static RecommendationsRepositoryImpl m101650b(CoroutineScope coroutineScope, RecommendationsDao recommendationsDao, Preferences preferences, WordSelector wordSelector, PurchasesChecker purchasesChecker, KnownWordsDao knownWordsDao) {
        return new RecommendationsRepositoryImpl(coroutineScope, recommendationsDao, preferences, wordSelector, purchasesChecker, knownWordsDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RecommendationsRepositoryImpl get() {
        return m101650b((CoroutineScope) this.f108143a.get(), (RecommendationsDao) this.f108144b.get(), (Preferences) this.f108145c.get(), (WordSelector) this.f108146d.get(), (PurchasesChecker) this.f108147e.get(), (KnownWordsDao) this.f108148f.get());
    }
}
