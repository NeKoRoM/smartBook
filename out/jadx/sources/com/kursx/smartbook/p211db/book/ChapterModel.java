package com.kursx.smartbook.p211db.book;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.NextChapterPathKt;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0019\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/db/book/ChapterModel;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;)V", "Lcom/kursx/smartbook/entities/Direction;", "a", "()Lcom/kursx/smartbook/entities/Direction;", "", "f", "()Z", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/table/BookEntity;", "()Lcom/kursx/smartbook/db/table/BookEntity;", "setBookEntity", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "c", "Lcom/kursx/smartbook/db/table/Bookmark;", "()Lcom/kursx/smartbook/db/table/Bookmark;", "setBookmark", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "nextChaptersPath", "", "e", "()Ljava/lang/String;", "sourceLanguage", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class ChapterModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Bookmark bookmark;

    public ChapterModel(Preferences prefs, BookEntity bookEntity, Bookmark bookmark) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        this.prefs = prefs;
        this.bookEntity = bookEntity;
        this.bookmark = bookmark;
    }

    /* JADX INFO: renamed from: a */
    public final Direction m101399a() {
        return new Direction(mo101403e(), this.prefs.m104959v());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Bookmark getBookmark() {
        return this.bookmark;
    }

    /* JADX INFO: renamed from: d */
    public final List m101402d() {
        return NextChapterPathKt.m101371a(this);
    }

    /* JADX INFO: renamed from: e */
    public String mo101403e() {
        return this.bookEntity.m101715t();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m101404f() {
        return !m101405g();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m101405g() {
        return !Intrinsics.m151739e(mo101403e(), this.prefs.m104959v());
    }
}
