package com.kursx.smartbook.cards;

import android.content.Context;
import com.kursx.smartbook.cards.WordCreatingMvpView;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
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
public final class WordCreatingPresenter_Factory<V extends WordCreatingMvpView> implements Factory<WordCreatingPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f106543a;

    /* JADX INFO: renamed from: b */
    private final Provider f106544b;

    /* JADX INFO: renamed from: c */
    private final Provider f106545c;

    /* JADX INFO: renamed from: d */
    private final Provider f106546d;

    /* JADX INFO: renamed from: e */
    private final Provider f106547e;

    /* JADX INFO: renamed from: f */
    private final Provider f106548f;

    /* JADX INFO: renamed from: g */
    private final Provider f106549g;

    /* JADX INFO: renamed from: b */
    public static WordCreatingPresenter m100724b(Context context, CoroutineScope coroutineScope, WordsDao wordsDao, TTS tts, WordSelector wordSelector, StringResource stringResource, WordsRepository wordsRepository) {
        return new WordCreatingPresenter(context, coroutineScope, wordsDao, tts, wordSelector, stringResource, wordsRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordCreatingPresenter get() {
        return m100724b((Context) this.f106543a.get(), (CoroutineScope) this.f106544b.get(), (WordsDao) this.f106545c.get(), (TTS) this.f106546d.get(), (WordSelector) this.f106547e.get(), (StringResource) this.f106548f.get(), (WordsRepository) this.f106549g.get());
    }
}
