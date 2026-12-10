package com.kursx.smartbook.p211db.table;

import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001<B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\nB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0004\b\u0003\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00104\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0019\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b3\u0010\u001cR\"\u00107\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010,\u001a\u0004\b2\u0010.\"\u0004\b6\u00100R\u0018\u00109\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00108R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010:¨\u0006="}, m150671d2 = {"Lcom/kursx/smartbook/db/table/Bookmark;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "Ljava/io/Serializable;", "<init>", "()V", "", "chaptersPath", "filename", "", "time", "(Ljava/lang/String;Ljava/lang/String;J)V", "", "raw", "(Ljava/util/List;)V", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/table/BookEntity;", "a", "(Lcom/kursx/smartbook/db/dao/BooksDao;)Lcom/kursx/smartbook/db/table/BookEntity;", "r", "()Ljava/lang/String;", "", "j", "toString", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "m", "(Ljava/lang/String;)V", "chapterPath", "", "I", "e", "()I", TtmlNode.TAG_P, "(I)V", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "f", "()J", CampaignEx.JSON_KEY_AD_Q, "(J)V", "", "Z", "i", "()Z", "o", "(Z)V", "isLast", "g", CampaignEx.JSON_KEY_AD_K, "bookFilename", "h", C13832nb.f102296q, "isDeleted", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "()Ljava/util/List;", "chapterPathList", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Bookmark extends BaseEntity implements Serializable {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String chapterPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long time;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isLast;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String bookFilename;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isDeleted;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private BookEntity book;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/Bookmark$Companion;", "", "<init>", "()V", "", "data", "Lkotlin/Triple;", "", "", "", "a", "(Ljava/lang/String;)Lkotlin/Triple;", "TABLE_NAME", "Ljava/lang/String;", "CHAPTERS_PATH", "POSITION", "LAST", "DELETED", "TIME", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Triple m101764a(String data) {
            Intrinsics.m151744j(data, "data");
            List listO0 = StringsKt.m157995O0(data, new String[]{"|"}, false, 0, 6, null);
            return new Triple(Integer.valueOf(Integer.parseInt((String) listO0.get(0))), Long.valueOf(Long.parseLong((String) listO0.get(1)) * ((long) 1000) * ((long) 60)), Boolean.valueOf(Intrinsics.m151739e(listO0.get(2), "1")));
        }
    }

    public Bookmark() {
        this.chapterPath = "";
        this.bookFilename = "";
    }

    public Bookmark(String chaptersPath, String filename, long j3) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        Intrinsics.m151744j(filename, "filename");
        this.chapterPath = chaptersPath;
        this.position = 0;
        this.isLast = false;
        this.isDeleted = false;
        this.bookFilename = filename;
        this.time = j3;
    }

    public Bookmark(List raw) {
        Intrinsics.m151744j(raw, "raw");
        this.chapterPath = "";
        this.bookFilename = "";
        setId(Integer.parseInt((String) raw.get(0)));
        this.chapterPath = (String) raw.get(1);
        this.isLast = Intrinsics.m151739e(raw.get(2), "1");
        this.position = Integer.parseInt((String) raw.get(3));
        this.time = Long.parseLong((String) raw.get(4));
        this.bookFilename = (String) raw.get(5);
    }

    /* JADX INFO: renamed from: a */
    public final BookEntity m101748a(BooksDao booksDao) {
        Intrinsics.m151744j(booksDao, "booksDao");
        if (this.book == null) {
            this.book = booksDao.mo101436b(this.bookFilename);
        }
        BookEntity bookEntity = this.book;
        Intrinsics.m151741g(bookEntity);
        return bookEntity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBookFilename() {
        return this.bookFilename;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getChapterPath() {
        return this.chapterPath;
    }

    /* JADX INFO: renamed from: d */
    public final List m101751d() {
        return StringUtil.f107087a.m101067j(this.chapterPath);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsDeleted() {
        return this.isDeleted;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsLast() {
        return this.isLast;
    }

    /* JADX INFO: renamed from: j */
    public final void m101756j() {
        if (StringsKt.m157971R(this.chapterPath, "0", false, 2, null)) {
            String strSubstring = this.chapterPath.substring(1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            this.chapterPath = "1" + strSubstring;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m101757k(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.bookFilename = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m101758m(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.chapterPath = str;
    }

    /* JADX INFO: renamed from: n */
    public final void m101759n(boolean z2) {
        this.isDeleted = z2;
    }

    /* JADX INFO: renamed from: o */
    public final void m101760o(boolean z2) {
        this.isLast = z2;
    }

    /* JADX INFO: renamed from: p */
    public final void m101761p(int i3) {
        this.position = i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m101762q(long j3) {
        this.time = j3;
    }

    /* JADX INFO: renamed from: r */
    public final String m101763r() {
        return this.position + "|" + ((this.time / ((long) 1000)) / ((long) 60)) + "|" + (this.isLast ? "1" : "0");
    }

    public String toString() {
        return this.bookFilename + ": " + this.chapterPath;
    }
}
