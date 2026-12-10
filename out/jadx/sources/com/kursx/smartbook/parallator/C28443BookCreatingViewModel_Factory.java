package com.kursx.smartbook.parallator;

import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.parallator.BookCreatingViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28443BookCreatingViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f112235a;

    /* JADX INFO: renamed from: b */
    private final Provider f112236b;

    /* JADX INFO: renamed from: c */
    private final Provider f112237c;

    /* JADX INFO: renamed from: d */
    private final Provider f112238d;

    /* JADX INFO: renamed from: e */
    private final Provider f112239e;

    /* JADX INFO: renamed from: f */
    private final Provider f112240f;

    /* JADX INFO: renamed from: g */
    private final Provider f112241g;

    /* JADX INFO: renamed from: h */
    private final Provider f112242h;

    /* JADX INFO: renamed from: b */
    public static BookCreatingViewModel m104690b(SavedStateHandle savedStateHandle, StringResource stringResource, LanguageStorage languageStorage, Preferences preferences, DatabaseHelper databaseHelper, BooksRepository booksRepository, FilesManager filesManager, PreferredLanguage preferredLanguage, BookmarksDao bookmarksDao) {
        return new BookCreatingViewModel(savedStateHandle, stringResource, languageStorage, preferences, databaseHelper, booksRepository, filesManager, preferredLanguage, bookmarksDao);
    }

    /* JADX INFO: renamed from: a */
    public BookCreatingViewModel m104691a(SavedStateHandle savedStateHandle) {
        return m104690b(savedStateHandle, (StringResource) this.f112235a.get(), (LanguageStorage) this.f112236b.get(), (Preferences) this.f112237c.get(), (DatabaseHelper) this.f112238d.get(), (BooksRepository) this.f112239e.get(), (FilesManager) this.f112240f.get(), (PreferredLanguage) this.f112241g.get(), (BookmarksDao) this.f112242h.get());
    }
}
