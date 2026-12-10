package com.kursx.smartbook.p211db.migration;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.kursx.smartbook.book.text.FileParser;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.epub.EpubLoader;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.model.BookConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration84;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "booksDao", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "", "a", "(Landroid/content/Context;Lcom/kursx/smartbook/db/dao/BooksDaoImpl;Lcom/kursx/smartbook/common/files/FilesManager;)V", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration84 {

    /* JADX INFO: renamed from: a */
    public static final Migration84 f107923a = new Migration84();

    private Migration84() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101533a(Context context, BooksDaoImpl booksDao, FilesManager filesManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(filesManager, "filesManager");
        for (BookEntity bookEntity : booksDao.m101456u("SELECT * FROM book WHERE filename LIKE '%.epub'")) {
            try {
                String strM87090v = new Gson().m87090v(new BookConfig(EpubLoader.INSTANCE.m104034c(context, FileParser.f106021a.m100330a(bookEntity, filesManager), 3)));
                Intrinsics.m151743i(strM87090v, "toJson(...)");
                bookEntity.m101681N(strM87090v);
            } catch (Throwable th) {
                LoggerKt.m108356c(th, null, 2, null);
            }
        }
    }
}
