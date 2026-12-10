package com.kursx.smartbook.books;

import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.usecase.BookLevelUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BooksAdapter_Factory implements Factory<BooksAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f106202a;

    /* JADX INFO: renamed from: b */
    private final Provider f106203b;

    /* JADX INFO: renamed from: c */
    private final Provider f106204c;

    /* JADX INFO: renamed from: d */
    private final Provider f106205d;

    /* JADX INFO: renamed from: e */
    private final Provider f106206e;

    /* JADX INFO: renamed from: f */
    private final Provider f106207f;

    /* JADX INFO: renamed from: b */
    public static BooksAdapter m100528b(Preferences preferences, ThumbnailDrawer thumbnailDrawer, BooksMvpPresenter booksMvpPresenter, BookLevelUseCase bookLevelUseCase, BooksDao booksDao, CoroutineScope coroutineScope) {
        return new BooksAdapter(preferences, thumbnailDrawer, booksMvpPresenter, bookLevelUseCase, booksDao, coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BooksAdapter get() {
        return m100528b((Preferences) this.f106202a.get(), (ThumbnailDrawer) this.f106203b.get(), (BooksMvpPresenter) this.f106204c.get(), (BookLevelUseCase) this.f106205d.get(), (BooksDao) this.f106206e.get(), (CoroutineScope) this.f106207f.get());
    }
}
