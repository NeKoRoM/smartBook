package com.kursx.smartbook.p211db.book;

import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/db/book/MirrorableModel;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "sourceLanguage", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class MirrorableModel extends ChapterModel {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String sourceLanguage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MirrorableModel(Preferences prefs, BookEntity bookEntity, Bookmark bookmark) {
        String strM101715t;
        super(prefs, bookEntity, bookmark);
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        if (prefs.m104950k(SBKey.SETTINGS_REVERSE_READING.f112698c.m104992b(bookEntity.getFilename()), false)) {
            strM101715t = bookEntity.m101721z();
            if (strM101715t == null) {
                strM101715t = "ru";
            }
        } else {
            strM101715t = bookEntity.m101715t();
        }
        this.sourceLanguage = strM101715t;
    }

    @Override // com.kursx.smartbook.p211db.book.ChapterModel
    /* JADX INFO: renamed from: e, reason: from getter */
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }
}
