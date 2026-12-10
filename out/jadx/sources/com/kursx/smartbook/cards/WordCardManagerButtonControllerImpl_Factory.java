package com.kursx.smartbook.cards;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class WordCardManagerButtonControllerImpl_Factory implements Factory<WordCardManagerButtonControllerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f106466a;

    /* JADX INFO: renamed from: b */
    private final Provider f106467b;

    /* JADX INFO: renamed from: c */
    private final Provider f106468c;

    /* JADX INFO: renamed from: d */
    private final Provider f106469d;

    /* JADX INFO: renamed from: e */
    private final Provider f106470e;

    /* JADX INFO: renamed from: f */
    private final Provider f106471f;

    /* JADX INFO: renamed from: g */
    private final Provider f106472g;

    /* JADX INFO: renamed from: h */
    private final Provider f106473h;

    /* JADX INFO: renamed from: i */
    private final Provider f106474i;

    /* JADX INFO: renamed from: j */
    private final Provider f106475j;

    /* JADX INFO: renamed from: k */
    private final Provider f106476k;

    /* JADX INFO: renamed from: l */
    private final Provider f106477l;

    /* JADX INFO: renamed from: b */
    public static WordCardManagerButtonControllerImpl m100639b(FragmentActivity fragmentActivity, Context context, CoroutineScope coroutineScope, WordsDao wordsDao, WordsRepository wordsRepository, Colors colors, StringResource stringResource, FilesManager filesManager, Preferences preferences, WordSelector wordSelector, Router router, TranslationManager translationManager) {
        return new WordCardManagerButtonControllerImpl(fragmentActivity, context, coroutineScope, wordsDao, wordsRepository, colors, stringResource, filesManager, preferences, wordSelector, router, translationManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordCardManagerButtonControllerImpl get() {
        return m100639b((FragmentActivity) this.f106466a.get(), (Context) this.f106467b.get(), (CoroutineScope) this.f106468c.get(), (WordsDao) this.f106469d.get(), (WordsRepository) this.f106470e.get(), (Colors) this.f106471f.get(), (StringResource) this.f106472g.get(), (FilesManager) this.f106473h.get(), (Preferences) this.f106474i.get(), (WordSelector) this.f106475j.get(), (Router) this.f106476k.get(), (TranslationManager) this.f106477l.get());
    }
}
