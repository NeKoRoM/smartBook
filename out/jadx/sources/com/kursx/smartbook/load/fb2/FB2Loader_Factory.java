package com.kursx.smartbook.load.fb2;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.BookLoadedInformer;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FB2Loader_Factory implements Factory<FB2Loader> {

    /* JADX INFO: renamed from: a */
    private final Provider f111153a;

    /* JADX INFO: renamed from: b */
    private final Provider f111154b;

    /* JADX INFO: renamed from: c */
    private final Provider f111155c;

    /* JADX INFO: renamed from: d */
    private final Provider f111156d;

    /* JADX INFO: renamed from: e */
    private final Provider f111157e;

    /* JADX INFO: renamed from: f */
    private final Provider f111158f;

    /* JADX INFO: renamed from: g */
    private final Provider f111159g;

    /* JADX INFO: renamed from: b */
    public static FB2Loader m104048b(Router router, FilesManager filesManager, BooksRepository booksRepository, BookLoadedInformer bookLoadedInformer, LanguageStorage languageStorage, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
        return new FB2Loader(router, filesManager, booksRepository, bookLoadedInformer, languageStorage, defaultBooks, dividingRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FB2Loader get() {
        return m104048b((Router) this.f111153a.get(), (FilesManager) this.f111154b.get(), (BooksRepository) this.f111155c.get(), (BookLoadedInformer) this.f111156d.get(), (LanguageStorage) this.f111157e.get(), (DefaultBooks) this.f111158f.get(), (DividingRepository) this.f111159g.get());
    }
}
