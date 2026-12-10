package com.kursx.smartbook.book.text;

import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookNotFound;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/BookTextProviderCreator;", "", "<init>", "()V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/book/text/BookTextProvider;", "a", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/DatabaseHelper;)Lcom/kursx/smartbook/book/text/BookTextProvider;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookTextProviderCreator {

    /* JADX INFO: renamed from: a */
    public static final BookTextProviderCreator f106016a = new BookTextProviderCreator();

    private BookTextProviderCreator() {
    }

    /* JADX INFO: renamed from: a */
    public final BookTextProvider m100298a(BookEntity bookEntity, FilesManager filesManager, DatabaseHelper dbHelper) throws BookNotFound, SimpleBookException, OutOfMemoryBookException {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.FB2)) {
            return new Fb2BookTextProvider(FileParser.f106021a.m100332c(filesManager.getDirectoriesManager().m101090h(bookEntity.getFilename())), bookEntity, dbHelper.getBooksDao(), dbHelper.getBookmarksDao());
        }
        if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.EPUB)) {
            return new EpubBookTextProvider(FileParser.f106021a.m100330a(bookEntity, filesManager), bookEntity, dbHelper.getBooksDao(), dbHelper.getBookmarksDao());
        }
        if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.TXT)) {
            try {
                return new TxtBookTextProvider(bookEntity, filesManager, false, 4, null);
            } catch (IOException unused) {
                throw BookNotFound.f107634d;
            } catch (OutOfMemoryError e3) {
                throw new OutOfMemoryBookException(e3);
            }
        }
        if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.SB2) || bookEntity.getIsWrapped()) {
            return new SB2BookTextProvider(SBSecurity.f106033a.m100353d(filesManager.getDirectoriesManager().m101090h(bookEntity.getFilename())), bookEntity, filesManager);
        }
        if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.SB)) {
            return new SBBookTextProvider(SBSecurity.f106033a.m100354e(filesManager.getDirectoriesManager().m101090h(bookEntity.getFilename())), bookEntity);
        }
        throw new SimpleBookException("Filename error");
    }
}
