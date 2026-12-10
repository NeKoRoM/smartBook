package com.kursx.smartbook.parallator;

import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.parallator.BookUpdatingViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28444BookUpdatingViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f112253a;

    /* JADX INFO: renamed from: b */
    private final Provider f112254b;

    /* JADX INFO: renamed from: c */
    private final Provider f112255c;

    /* JADX INFO: renamed from: d */
    private final Provider f112256d;

    /* JADX INFO: renamed from: e */
    private final Provider f112257e;

    /* JADX INFO: renamed from: f */
    private final Provider f112258f;

    /* JADX INFO: renamed from: g */
    private final Provider f112259g;

    /* JADX INFO: renamed from: b */
    public static BookUpdatingViewModel m104696b(SavedStateHandle savedStateHandle, StringResource stringResource, LanguageStorage languageStorage, Preferences preferences, DatabaseHelper databaseHelper, FilesManager filesManager, PreferredLanguage preferredLanguage, BookmarksDao bookmarksDao) {
        return new BookUpdatingViewModel(savedStateHandle, stringResource, languageStorage, preferences, databaseHelper, filesManager, preferredLanguage, bookmarksDao);
    }

    /* JADX INFO: renamed from: a */
    public BookUpdatingViewModel m104697a(SavedStateHandle savedStateHandle) {
        return m104696b(savedStateHandle, (StringResource) this.f112253a.get(), (LanguageStorage) this.f112254b.get(), (Preferences) this.f112255c.get(), (DatabaseHelper) this.f112256d.get(), (FilesManager) this.f112257e.get(), (PreferredLanguage) this.f112258f.get(), (BookmarksDao) this.f112259g.get());
    }
}
