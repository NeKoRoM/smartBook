package com.kursx.smartbook.p211db.migration;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.kursx.fb2.FictionBook;
import com.kursx.smartbook.book.text.Fb2BookTextProviderKt;
import com.kursx.smartbook.book.text.FileParser;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.load.fb2.FB2Loader;
import com.kursx.smartbook.p211db.dao.BookmarksDaoImpl;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.shared.model.BookConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration94;", "", "<init>", "()V", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;", "bookmarksDaoImpl", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "", "a", "(Lcom/kursx/smartbook/db/dao/BooksDaoImpl;Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;Landroid/content/Context;Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration94 {

    /* JADX INFO: renamed from: a */
    public static final Migration94 f107925a = new Migration94();

    private Migration94() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101535a(BooksDaoImpl booksDao, BookmarksDaoImpl bookmarksDaoImpl, Context context, DirectoriesManager directoriesManager) {
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDaoImpl, "bookmarksDaoImpl");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        for (BookEntity bookEntity : booksDao.m101456u("SELECT * FROM book WHERE filename LIKE '%.fb2'")) {
            try {
                FictionBook fictionBookM100332c = FileParser.f106021a.m100332c(directoriesManager.m101090h(bookEntity.getFilename()));
                if (bookEntity.m101703f().m108832f().size() == Fb2BookTextProviderKt.m100329a(fictionBookM100332c).size() - 1) {
                    String strM87090v = new Gson().m87090v(new BookConfig(FB2Loader.INSTANCE.m104045b(fictionBookM100332c, context)));
                    Intrinsics.m151743i(strM87090v, "toJson(...)");
                    bookEntity.m101681N(strM87090v);
                    booksDao.mo101438d(bookEntity);
                    for (Bookmark bookmark : bookmarksDaoImpl.m101434w(bookEntity)) {
                        bookmark.m101756j();
                        bookmarksDaoImpl.m101432A(bookmark);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
