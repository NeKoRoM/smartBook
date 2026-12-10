package com.kursx.smartbook.reader;

import com.kursx.smartbook.p211db.dao.WordsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class StaticWordSelector_Factory implements Factory<StaticWordSelector> {

    /* JADX INFO: renamed from: a */
    private final Provider f113012a;

    /* JADX INFO: renamed from: b */
    private final Provider f113013b;

    /* JADX INFO: renamed from: b */
    public static StaticWordSelector m105207b(CoroutineScope coroutineScope, WordsDao wordsDao) {
        return new StaticWordSelector(coroutineScope, wordsDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StaticWordSelector get() {
        return m105207b((CoroutineScope) this.f113012a.get(), (WordsDao) this.f113013b.get());
    }
}
