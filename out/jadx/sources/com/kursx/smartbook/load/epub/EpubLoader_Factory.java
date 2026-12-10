package com.kursx.smartbook.load.epub;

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

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class EpubLoader_Factory implements Factory<EpubLoader> {

    /* JADX INFO: renamed from: a */
    private final Provider f111120a;

    /* JADX INFO: renamed from: b */
    private final Provider f111121b;

    /* JADX INFO: renamed from: c */
    private final Provider f111122c;

    /* JADX INFO: renamed from: d */
    private final Provider f111123d;

    /* JADX INFO: renamed from: e */
    private final Provider f111124e;

    /* JADX INFO: renamed from: f */
    private final Provider f111125f;

    /* JADX INFO: renamed from: g */
    private final Provider f111126g;

    /* JADX INFO: renamed from: b */
    public static EpubLoader m104036b(Router router, FilesManager filesManager, BooksRepository booksRepository, BookLoadedInformer bookLoadedInformer, LanguageStorage languageStorage, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
        return new EpubLoader(router, filesManager, booksRepository, bookLoadedInformer, languageStorage, defaultBooks, dividingRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EpubLoader get() {
        return m104036b((Router) this.f111120a.get(), (FilesManager) this.f111121b.get(), (BooksRepository) this.f111122c.get(), (BookLoadedInformer) this.f111123d.get(), (LanguageStorage) this.f111124e.get(), (DefaultBooks) this.f111125f.get(), (DividingRepository) this.f111126g.get());
    }
}
