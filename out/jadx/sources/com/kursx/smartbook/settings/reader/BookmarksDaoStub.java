package com.kursx.smartbook.settings.reader;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00060\"j\b\u0012\u0004\u0012\u00020\u0006`#H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J7\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u0010\u0003J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b6\u0010+¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/BookmarksDaoStub;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "<init>", "()V", "", "filename", "Lcom/kursx/smartbook/db/table/Bookmark;", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookmark", "", C14170v8.h.f104147L, "", "last", "", "time", "", "i", "(Lcom/kursx/smartbook/db/table/Bookmark;IZJ)V", "book", "path", "m", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/kursx/smartbook/db/table/Bookmark;", "id", "o", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "e", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TtmlNode.TAG_P, "()Ljava/util/ArrayList;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;)Ljava/util/List;", "h", "(Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;)Z", C13832nb.f102296q, "(Ljava/lang/String;)V", "bookFilename", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;IJZ)V", "j", "l", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookmarksDaoStub implements BookmarksDao {
    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: a */
    public void mo101406a(String filename, String path) {
        Intrinsics.m151744j(filename, "filename");
        Intrinsics.m151744j(path, "path");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: b */
    public Object mo101407b(Continuation continuation) {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: c */
    public boolean mo101408c(String book) {
        Intrinsics.m151744j(book, "book");
        return false;
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: d */
    public List mo101409d(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: e */
    public void mo101410e(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: f */
    public Object mo101411f(String str, Continuation continuation) {
        return null;
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: g */
    public void mo101412g(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: h */
    public List mo101413h(String filename) {
        Intrinsics.m151744j(filename, "filename");
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: i */
    public void mo101414i(Bookmark bookmark, int position, boolean last, long time) {
        Intrinsics.m151744j(bookmark, "bookmark");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: j */
    public void mo101415j() {
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: k */
    public List mo101416k() {
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: l */
    public List mo101417l(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        return CollectionsKt.m151042n();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: m */
    public Bookmark mo101418m(String book, String path, long time) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(path, "path");
        return new Bookmark();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: n */
    public void mo101419n(String book) {
        Intrinsics.m151744j(book, "book");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: o */
    public Object mo101420o(int i3, Continuation continuation) {
        return new Bookmark();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: p */
    public ArrayList mo101421p() {
        return new ArrayList();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: q */
    public void mo101422q(String bookFilename, String path, int position, long time, boolean last) {
        Intrinsics.m151744j(bookFilename, "bookFilename");
        Intrinsics.m151744j(path, "path");
    }
}
