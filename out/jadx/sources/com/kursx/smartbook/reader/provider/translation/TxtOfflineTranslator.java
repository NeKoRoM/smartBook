package com.kursx.smartbook.reader.provider.translation;

import com.json.C13474fc;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookFileSystemException;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u001f\u0010 R'\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\"j\b\u0012\u0004\u0012\u00020\u000b`#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0017\u0010&R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/translation/TxtOfflineTranslator;", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "", "chaptersPath", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;Lcom/kursx/smartbook/common/files/FilesManager;)V", "", C13474fc.c.f100190b, "Ljava/io/File;", "a", "(Ljava/lang/String;Ljava/util/List;)Ljava/io/File;", "Lcom/kursx/smartbook/db/table/BookEntity;", "getBookEntity", "()Lcom/kursx/smartbook/db/table/BookEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getChaptersPath", "()Ljava/util/List;", "c", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "setOfflineExists", "(Z)V", "offlineExists", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "paragraphs", "f", "Ljava/lang/String;", "nameId", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TxtOfflineTranslator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List chaptersPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean offlineExists;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList paragraphs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String nameId;

    public TxtOfflineTranslator(BookEntity bookEntity, List chaptersPath, FilesManager filesManager) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        Intrinsics.m151744j(filesManager, "filesManager");
        this.bookEntity = bookEntity;
        this.chaptersPath = chaptersPath;
        this.filesManager = filesManager;
        this.paragraphs = new ArrayList();
        String strM101713r = bookEntity.m101713r();
        this.nameId = strM101713r;
        File file = new File(m105872a(strM101713r, chaptersPath), FilesManager.INSTANCE.m101119b());
        if (file.exists()) {
            this.offlineExists = true;
            Iterator it = Splitter.INSTANCE.m108507d(filesManager.m101114i(file, bookEntity.getEncoding()), bookEntity.getSplitter()).iterator();
            while (it.hasNext()) {
                this.paragraphs.add((String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m105872a(String fileName, List chaptersPath) throws ChapterNotFound, BookFileSystemException {
        List listM108740l;
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        File fileM101111f = this.filesManager.m101111f(fileName);
        int size = chaptersPath.size();
        for (int i3 = 0; i3 < size; i3++) {
            File[] fileArrListFiles = fileM101111f.listFiles();
            if (fileArrListFiles == null || (listM108740l = ExtensionsKt.m108740l(fileArrListFiles)) == null) {
                throw BookFileSystemException.f107633d;
            }
            fileM101111f = (File) CollectionsKt.m151154x0(listM108740l, ((Number) chaptersPath.get(i3)).intValue());
            if (fileM101111f == null) {
                throw new ChapterNotFound(chaptersPath);
            }
        }
        return fileM101111f;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getOfflineExists() {
        return this.offlineExists;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ArrayList getParagraphs() {
        return this.paragraphs;
    }
}
