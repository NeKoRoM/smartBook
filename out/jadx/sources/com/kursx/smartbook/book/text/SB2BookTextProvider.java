package com.kursx.smartbook.book.text;

import com.kursx.smartbook.book.text.dto.ChapterDto;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/SB2BookTextProvider;", "Lcom/kursx/smartbook/book/text/SBBookTextProvider;", "Lcom/kursx/smartbook/book/text/Sb2;", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "<init>", "(Lcom/kursx/smartbook/book/text/Sb2;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;)V", "", "", "chaptersPath", "Lcom/kursx/smartbook/book/text/dto/ChapterDto;", "g", "(Ljava/util/List;)Lcom/kursx/smartbook/book/text/dto/ChapterDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SB2BookTextProvider extends SBBookTextProvider {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SB2BookTextProvider(Sb2 sb, BookEntity bookEntity, FilesManager filesManager) {
        super(sb, bookEntity);
        Intrinsics.m151744j(sb, "sb");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(filesManager, "filesManager");
        this.filesManager = filesManager;
    }

    @Override // com.kursx.smartbook.book.text.SBBookTextProvider
    /* JADX INFO: renamed from: g */
    public ChapterDto mo100338g(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        return new ChapterDto(SBBookTextProvider.INSTANCE.m100341a(this.filesManager, getBookEntity(), chaptersPath), ((Number) CollectionsKt.m151093G0(chaptersPath)).intValue());
    }
}
