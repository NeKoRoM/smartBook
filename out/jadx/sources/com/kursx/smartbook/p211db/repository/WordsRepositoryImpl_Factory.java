package com.kursx.smartbook.p211db.repository;

import android.content.Context;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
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
public final class WordsRepositoryImpl_Factory implements Factory<WordsRepositoryImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f108170a;

    /* JADX INFO: renamed from: b */
    private final Provider f108171b;

    /* JADX INFO: renamed from: c */
    private final Provider f108172c;

    /* JADX INFO: renamed from: d */
    private final Provider f108173d;

    /* JADX INFO: renamed from: e */
    private final Provider f108174e;

    /* JADX INFO: renamed from: f */
    private final Provider f108175f;

    /* JADX INFO: renamed from: b */
    public static WordsRepositoryImpl m101666b(WordsDao wordsDao, WordSelector wordSelector, Preferences preferences, Colors colors, Context context, CoroutineScope coroutineScope) {
        return new WordsRepositoryImpl(wordsDao, wordSelector, preferences, colors, context, coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordsRepositoryImpl get() {
        return m101666b((WordsDao) this.f108170a.get(), (WordSelector) this.f108171b.get(), (Preferences) this.f108172c.get(), (Colors) this.f108173d.get(), (Context) this.f108174e.get(), (CoroutineScope) this.f108175f.get());
    }
}
