package com.kursx.smartbook.books;

import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookmarksAdapter_Factory implements Factory<BookmarksAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f106125a;

    /* JADX INFO: renamed from: b */
    private final Provider f106126b;

    /* JADX INFO: renamed from: c */
    private final Provider f106127c;

    /* JADX INFO: renamed from: b */
    public static BookmarksAdapter m100427b(BooksDao booksDao, BookmarksDao bookmarksDao, Router router) {
        return new BookmarksAdapter(booksDao, bookmarksDao, router);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookmarksAdapter get() {
        return m100427b((BooksDao) this.f106125a.get(), (BookmarksDao) this.f106126b.get(), (Router) this.f106127c.get());
    }
}
