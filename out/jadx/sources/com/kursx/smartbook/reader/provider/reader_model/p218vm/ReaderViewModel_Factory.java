package com.kursx.smartbook.reader.provider.reader_model.p218vm;

import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReaderViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113943a;

    /* JADX INFO: renamed from: b */
    private final Provider f113944b;

    /* JADX INFO: renamed from: c */
    private final Provider f113945c;

    /* JADX INFO: renamed from: d */
    private final Provider f113946d;

    /* JADX INFO: renamed from: e */
    private final Provider f113947e;

    /* JADX INFO: renamed from: f */
    private final Provider f113948f;

    /* JADX INFO: renamed from: g */
    private final Provider f113949g;

    /* JADX INFO: renamed from: h */
    private final Provider f113950h;

    /* JADX INFO: renamed from: i */
    private final Provider f113951i;

    /* JADX INFO: renamed from: j */
    private final Provider f113952j;

    /* JADX INFO: renamed from: k */
    private final Provider f113953k;

    /* JADX INFO: renamed from: l */
    private final Provider f113954l;

    /* JADX INFO: renamed from: m */
    private final Provider f113955m;

    /* JADX INFO: renamed from: n */
    private final Provider f113956n;

    /* JADX INFO: renamed from: o */
    private final Provider f113957o;

    /* JADX INFO: renamed from: b */
    public static ReaderViewModel m105808b(SavedStateHandle savedStateHandle, SbReaderUIState.Factory factory, Sb2ReaderUIState.Factory factory2, TxtReaderUIState.Factory factory3, OldFb2ReaderUIState.Factory factory4, Fb2ReaderUIState.Factory factory5, EpubReaderUIState.Factory factory6, BookmarksDao bookmarksDao, BooksDao booksDao, Preferences preferences, RecommendationsRepository recommendationsRepository, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository, GoogleOfflineTranslator googleOfflineTranslator, ColorPreferences colorPreferences, ReadingTimeRepository readingTimeRepository) {
        return new ReaderViewModel(savedStateHandle, factory, factory2, factory3, factory4, factory5, factory6, bookmarksDao, booksDao, preferences, recommendationsRepository, knownWordsRepository, wordsRepository, googleOfflineTranslator, colorPreferences, readingTimeRepository);
    }

    /* JADX INFO: renamed from: a */
    public ReaderViewModel m105809a(SavedStateHandle savedStateHandle) {
        return m105808b(savedStateHandle, (SbReaderUIState.Factory) this.f113943a.get(), (Sb2ReaderUIState.Factory) this.f113944b.get(), (TxtReaderUIState.Factory) this.f113945c.get(), (OldFb2ReaderUIState.Factory) this.f113946d.get(), (Fb2ReaderUIState.Factory) this.f113947e.get(), (EpubReaderUIState.Factory) this.f113948f.get(), (BookmarksDao) this.f113949g.get(), (BooksDao) this.f113950h.get(), (Preferences) this.f113951i.get(), (RecommendationsRepository) this.f113952j.get(), (KnownWordsRepository) this.f113953k.get(), (WordsRepository) this.f113954l.get(), (GoogleOfflineTranslator) this.f113955m.get(), (ColorPreferences) this.f113956n.get(), (ReadingTimeRepository) this.f113957o.get());
    }
}
