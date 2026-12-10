package com.kursx.smartbook.reader;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SameLanguagesDialog_Factory implements Factory<SameLanguagesDialog> {

    /* JADX INFO: renamed from: a */
    private final Provider f112995a;

    /* JADX INFO: renamed from: b */
    private final Provider f112996b;

    /* JADX INFO: renamed from: c */
    private final Provider f112997c;

    /* JADX INFO: renamed from: d */
    private final Provider f112998d;

    /* JADX INFO: renamed from: e */
    private final Provider f112999e;

    /* JADX INFO: renamed from: b */
    public static SameLanguagesDialog m105202b(FragmentActivity fragmentActivity, Router router, LanguageStorage languageStorage, BooksDao booksDao, Preferences preferences) {
        return new SameLanguagesDialog(fragmentActivity, router, languageStorage, booksDao, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SameLanguagesDialog get() {
        return m105202b((FragmentActivity) this.f112995a.get(), (Router) this.f112996b.get(), (LanguageStorage) this.f112997c.get(), (BooksDao) this.f112998d.get(), (Preferences) this.f112999e.get());
    }
}
