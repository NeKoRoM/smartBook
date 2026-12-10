package com.kursx.smartbook.p211db.migration;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.files.Files;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration95;", "", "<init>", "()V", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "booksDao", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "", "a", "(Lcom/kursx/smartbook/db/dao/BooksDaoImpl;Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Migration95 {

    /* JADX INFO: renamed from: a */
    public static final Migration95 f107926a = new Migration95();

    private Migration95() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101536a(BooksDaoImpl booksDao, DirectoriesManager directoriesManager) {
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        List<BookEntity> listM101456u = booksDao.m101456u("SELECT * FROM book WHERE filename LIKE '%.txt'");
        List listM101456u2 = booksDao.m101456u("SELECT * FROM book");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101456u2, 10));
        Iterator it = listM101456u2.iterator();
        while (it.hasNext()) {
            arrayList.add(((BookEntity) it.next()).m101713r());
        }
        File[] fileArrListFiles = directoriesManager.getBooksDirectory().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            Intrinsics.m151741g(file);
            if (!arrayList.contains(FilesKt.m151511q(file)) && !CollectionsKt.m151045q("thumbnails", "imgs").contains(file.getName())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Files.f118226a.m108812e(file);
                    Result.m150685b(Unit.f175455a);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m150685b(ResultKt.m150694a(th));
                }
            }
        }
        for (BookEntity bookEntity : listM101456u) {
            try {
                File file2 = new File(directoriesManager.m101090h(bookEntity.m101713r()), "1# Single Chapter");
                file2.mkdirs();
                directoriesManager.m101090h(bookEntity.getFilename()).renameTo(new File(file2, FilesManager.INSTANCE.m101118a()));
            } catch (Throwable th2) {
                LoggerKt.m108356c(th2, null, 2, null);
            }
        }
    }
}
