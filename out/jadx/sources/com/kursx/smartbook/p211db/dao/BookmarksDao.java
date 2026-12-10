package com.kursx.smartbook.p211db.dao;

import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b-\u0010.J7\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H&¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b4\u0010&¨\u00065"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/BookmarksDao;", "", "", "filename", "Lcom/kursx/smartbook/db/table/Bookmark;", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookmark", "", C14170v8.h.f104147L, "", "last", "", "time", "", "i", "(Lcom/kursx/smartbook/db/table/Bookmark;IZJ)V", "book", "path", "m", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/kursx/smartbook/db/table/Bookmark;", "id", "o", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "e", "Ljava/util/ArrayList;", TtmlNode.TAG_P, "()Ljava/util/ArrayList;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;)Ljava/util/List;", "h", "(Ljava/lang/String;)Ljava/util/List;", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "(Ljava/lang/String;)Z", C13832nb.f102296q, "(Ljava/lang/String;)V", "bookFilename", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;IJZ)V", "j", "()V", "l", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BookmarksDao {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Bookmark m101423a(BookmarksDao bookmarksDao, String str, String str2, long j3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBookmark");
            }
            if ((i3 & 4) != 0) {
                j3 = new Date().getTime();
            }
            return bookmarksDao.mo101418m(str, str2, j3);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m101424b(BookmarksDao bookmarksDao, Bookmark bookmark, int i3, boolean z2, long j3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveBookmark");
            }
            if ((i4 & 8) != 0) {
                j3 = new Date().getTime();
            }
            bookmarksDao.mo101414i(bookmark, i3, z2, j3);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo101406a(String filename, String path);

    /* JADX INFO: renamed from: b */
    Object mo101407b(Continuation continuation);

    /* JADX INFO: renamed from: c */
    boolean mo101408c(String book);

    /* JADX INFO: renamed from: d */
    List mo101409d(BookEntity bookEntity);

    /* JADX INFO: renamed from: e */
    void mo101410e(Bookmark bookmark);

    /* JADX INFO: renamed from: f */
    Object mo101411f(String str, Continuation continuation);

    /* JADX INFO: renamed from: g */
    void mo101412g(Bookmark bookmark);

    /* JADX INFO: renamed from: h */
    List mo101413h(String filename);

    /* JADX INFO: renamed from: i */
    void mo101414i(Bookmark bookmark, int position, boolean last, long time);

    /* JADX INFO: renamed from: j */
    void mo101415j();

    /* JADX INFO: renamed from: k */
    List mo101416k();

    /* JADX INFO: renamed from: l */
    List mo101417l(BookEntity bookEntity);

    /* JADX INFO: renamed from: m */
    Bookmark mo101418m(String book, String path, long time);

    /* JADX INFO: renamed from: n */
    void mo101419n(String book);

    /* JADX INFO: renamed from: o */
    Object mo101420o(int i3, Continuation continuation);

    /* JADX INFO: renamed from: p */
    ArrayList mo101421p();

    /* JADX INFO: renamed from: q */
    void mo101422q(String bookFilename, String path, int position, long time, boolean last);
}
