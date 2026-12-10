package com.kursx.smartbook.p211db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0019j\b\u0012\u0004\u0012\u00020\f`\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010#\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010&J\u0017\u0010,\u001a\u00020\"2\u0006\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\f2\u0006\u0010(\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b/\u00100J7\u00102\u001a\u00020\"2\u0006\u00101\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u000eJ\u001f\u00106\u001a\u00020\"2\u0006\u00104\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u00107J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J\u001b\u0010=\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u00109\u001a\u000208¢\u0006\u0004\b=\u0010;J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\"H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\bB\u0010&J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0004\bC\u0010DJ\u001a\u0010E\u001a\u0004\u0018\u00010\f2\u0006\u00104\u001a\u00020\tH\u0096@¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010GR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010HR\u0014\u0010K\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;Ljavax/inject/Provider;)V", "", "query", "", "Lcom/kursx/smartbook/db/table/Bookmark;", "y", "(Ljava/lang/String;)Ljava/util/List;", "", "id", "x", "(I)Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Landroid/content/ContentValues;", "t", "(Lcom/kursx/smartbook/db/table/Bookmark;)Landroid/content/ContentValues;", "o", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TtmlNode.TAG_P, "()Ljava/util/ArrayList;", C14170v8.h.f104147L, "", "last", "", "time", "", "i", "(Lcom/kursx/smartbook/db/table/Bookmark;IZJ)V", "u", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "A", "book", "c", "(Ljava/lang/String;)Z", "e", C13832nb.f102296q, "(Ljava/lang/String;)V", "path", "m", "(Ljava/lang/String;Ljava/lang/String;J)Lcom/kursx/smartbook/db/table/Bookmark;", "bookFilename", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/lang/String;IJZ)V", "filename", "h", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;)Ljava/util/List;", "l", "w", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "j", "()V", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/database/sqlite/SQLiteDatabase;", "Ljavax/inject/Provider;", "v", "()Ljava/lang/String;", "baseQuery", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookmarksDaoImpl implements BookmarksDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider bookStatisticsRepository;

    public BookmarksDaoImpl(SQLiteDatabase database, Provider bookStatisticsRepository) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        this.database = database;
        this.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: t */
    private final ContentValues m101427t(Bookmark bookmark) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("chapters_path", bookmark.getChapterPath());
        contentValues.put("last", Integer.valueOf(bookmark.getIsLast() ? 1 : 0));
        contentValues.put(C14170v8.h.f104147L, Integer.valueOf(bookmark.getCom.ironsource.v8.h.L java.lang.String()));
        contentValues.put("time", Long.valueOf(bookmark.getTime()));
        contentValues.put("filename", bookmark.getBookFilename());
        contentValues.put("deleted", Integer.valueOf(bookmark.getIsDeleted() ? 1 : 0));
        return contentValues;
    }

    /* JADX INFO: renamed from: v */
    private final String m101428v() {
        return "SELECT _id, chapters_path, last, position, time, filename, (SELECT used from book WHERE filename = bookmark.filename) AS used FROM bookmark WHERE deleted = 0 AND last = 0 AND position != 0 AND filename IS NOT NULL AND filename IN (SELECT DISTINCT filename FROM book) ORDER BY used DESC";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Bookmark m101429x(int id) {
        try {
            return (Bookmark) CollectionsKt.m151152w0(m101430y("SELECT * FROM bookmark WHERE _id = " + id));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    private final List m101430y(String query) {
        final Cursor cursorRawQuery = this.database.rawQuery(query, null);
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("chapters_path");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("time");
            final int columnIndex4 = cursorRawQuery.getColumnIndex(C14170v8.h.f104147L);
            final int columnIndex5 = cursorRawQuery.getColumnIndex("last");
            final int columnIndex6 = cursorRawQuery.getColumnIndex("filename");
            final int columnIndex7 = cursorRawQuery.getColumnIndex("deleted");
            Intrinsics.m151741g(cursorRawQuery);
            List listM108737i = ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.dao.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookmarksDaoImpl.m101431z(cursorRawQuery, columnIndex, columnIndex2, columnIndex4, columnIndex3, columnIndex5, columnIndex6, columnIndex7, (Cursor) obj);
                }
            });
            CloseableKt.m151481a(cursorRawQuery, null);
            return listM108737i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Bookmark m101431z(Cursor cursor, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        Bookmark bookmark = new Bookmark();
        bookmark.setId(cursor.getInt(i3));
        bookmark.m101758m(cursor.getString(i4));
        bookmark.m101761p(cursor.getInt(i5));
        bookmark.m101762q(cursor.getLong(i6));
        bookmark.m101760o(cursor.getInt(i7) == 1);
        bookmark.m101757k(cursor.getString(i8));
        bookmark.m101759n(cursor.getInt(i9) == 1);
        return bookmark;
    }

    /* JADX INFO: renamed from: A */
    public final void m101432A(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
        this.database.update("bookmark", m101427t(bookmark), "_id = ?", new String[]{String.valueOf(bookmark.getId())});
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: a */
    public void mo101406a(String filename, String path) {
        Intrinsics.m151744j(filename, "filename");
        Intrinsics.m151744j(path, "path");
        this.database.execSQL("UPDATE bookmark SET deleted = 1 WHERE filename = '" + filename + "' AND chapters_path = '" + path + "'");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: b */
    public Object mo101407b(Continuation continuation) {
        BookmarksDaoImpl$getLastBookmarks$1 bookmarksDaoImpl$getLastBookmarks$1;
        BookmarksDaoImpl bookmarksDaoImpl;
        if (continuation instanceof BookmarksDaoImpl$getLastBookmarks$1) {
            bookmarksDaoImpl$getLastBookmarks$1 = (BookmarksDaoImpl$getLastBookmarks$1) continuation;
            int i3 = bookmarksDaoImpl$getLastBookmarks$1.f107815o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookmarksDaoImpl$getLastBookmarks$1.f107815o = i3 - Integer.MIN_VALUE;
            } else {
                bookmarksDaoImpl$getLastBookmarks$1 = new BookmarksDaoImpl$getLastBookmarks$1(this, continuation);
            }
        } else {
            bookmarksDaoImpl$getLastBookmarks$1 = new BookmarksDaoImpl$getLastBookmarks$1(this, continuation);
        }
        Object objM101556i = bookmarksDaoImpl$getLastBookmarks$1.f107813m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookmarksDaoImpl$getLastBookmarks$1.f107815o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM101556i);
                BookStatisticsRepository bookStatisticsRepository = (BookStatisticsRepository) this.bookStatisticsRepository.get();
                bookmarksDaoImpl$getLastBookmarks$1.f107812l = this;
                bookmarksDaoImpl$getLastBookmarks$1.f107815o = 1;
                objM101556i = bookStatisticsRepository.m101556i(bookmarksDaoImpl$getLastBookmarks$1);
                if (objM101556i == objF) {
                    return objF;
                }
                bookmarksDaoImpl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bookmarksDaoImpl = (BookmarksDaoImpl) bookmarksDaoImpl$getLastBookmarks$1.f107812l;
                ResultKt.m150695b(objM101556i);
            }
            String strE0 = CollectionsKt.m151091E0((Iterable) objM101556i, "', '", "'", "'", 0, null, null, 56, null);
            Calendar calendar = Calendar.getInstance();
            calendar.add(6, -7);
            List listM101430y = bookmarksDaoImpl.m101430y("SELECT * FROM bookmark WHERE deleted = 0 AND time > 0 AND time >= '" + calendar.getTime().getTime() + "' AND filename IN (SELECT filename FROM book) AND filename NOT IN (" + strE0 + ") ORDER BY time DESC");
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM101430y) {
                if (hashSet.add(((Bookmark) obj).getBookFilename())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                List listM101430y2 = bookmarksDaoImpl.m101430y("SELECT * FROM bookmark WHERE deleted = 0 AND time > 0 AND filename IN (SELECT filename FROM book) AND filename NOT IN (" + strE0 + ") ORDER BY time DESC");
                HashSet hashSet2 = new HashSet();
                arrayList = new ArrayList();
                for (Object obj2 : listM101430y2) {
                    if (hashSet2.add(((Bookmark) obj2).getBookFilename())) {
                        arrayList.add(obj2);
                    }
                }
            }
            return CollectionsKt.m151119f1(arrayList, 5);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return CollectionsKt.m151042n();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: c */
    public boolean mo101408c(String book) {
        Intrinsics.m151744j(book, "book");
        return !com.kursx.smartbook.p211db.extension.ExtensionsKt.m101525a(this.database, "SELECT _id FROM bookmark WHERE filename = '" + book + "' AND deleted = 0 AND position > 0").isEmpty();
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: d */
    public List mo101409d(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        try {
            return m101430y("SELECT * FROM bookmark WHERE filename = '" + bookEntity.getFilename() + "' AND last = 1 AND deleted = 0");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: e */
    public void mo101410e(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
        this.database.execSQL("DELETE FROM bookmark WHERE _id = " + bookmark.getId());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: f */
    public Object mo101411f(String str, Continuation continuation) {
        BookmarksDaoImpl$getLastBookmark$1 bookmarksDaoImpl$getLastBookmark$1;
        BookmarksDaoImpl bookmarksDaoImpl;
        if (continuation instanceof BookmarksDaoImpl$getLastBookmark$1) {
            bookmarksDaoImpl$getLastBookmark$1 = (BookmarksDaoImpl$getLastBookmark$1) continuation;
            int i3 = bookmarksDaoImpl$getLastBookmark$1.f107811p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookmarksDaoImpl$getLastBookmark$1.f107811p = i3 - Integer.MIN_VALUE;
            } else {
                bookmarksDaoImpl$getLastBookmark$1 = new BookmarksDaoImpl$getLastBookmark$1(this, continuation);
            }
        } else {
            bookmarksDaoImpl$getLastBookmark$1 = new BookmarksDaoImpl$getLastBookmark$1(this, continuation);
        }
        Object objM101556i = bookmarksDaoImpl$getLastBookmark$1.f107809n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookmarksDaoImpl$getLastBookmark$1.f107811p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM101556i);
                BookStatisticsRepository bookStatisticsRepository = (BookStatisticsRepository) this.bookStatisticsRepository.get();
                bookmarksDaoImpl$getLastBookmark$1.f107807l = this;
                bookmarksDaoImpl$getLastBookmark$1.f107808m = str;
                bookmarksDaoImpl$getLastBookmark$1.f107811p = 1;
                objM101556i = bookStatisticsRepository.m101556i(bookmarksDaoImpl$getLastBookmark$1);
                if (objM101556i == objF) {
                    return objF;
                }
                bookmarksDaoImpl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) bookmarksDaoImpl$getLastBookmark$1.f107808m;
                bookmarksDaoImpl = (BookmarksDaoImpl) bookmarksDaoImpl$getLastBookmark$1.f107807l;
                ResultKt.m150695b(objM101556i);
            }
            return (Bookmark) CollectionsKt.m151152w0(bookmarksDaoImpl.m101430y("SELECT * FROM bookmark WHERE deleted = 0 AND time > 0 AND filename = '" + str + "' AND filename NOT IN (" + CollectionsKt.m151091E0((Iterable) objM101556i, "', '", "'", "'", 0, null, null, 56, null) + ")ORDER BY time DESC LIMIT 1"));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: g */
    public void mo101412g(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
        bookmark.m101759n(true);
        try {
            m101432A(bookmark);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: h */
    public List mo101413h(String filename) {
        Intrinsics.m151744j(filename, "filename");
        try {
            return m101430y("SELECT * FROM bookmark WHERE filename = '" + filename + "'");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: i */
    public void mo101414i(Bookmark bookmark, int position, boolean last, long time) {
        Intrinsics.m151744j(bookmark, "bookmark");
        try {
            bookmark.m101759n(false);
            bookmark.m101761p(position);
            bookmark.m101760o(last);
            bookmark.m101762q(time);
            m101432A(bookmark);
        } catch (SQLException e3) {
            Throwable cause = e3.getCause();
            if ((cause != null ? cause.getCause() : null) instanceof SQLiteDatabaseLockedException) {
                e3.printStackTrace();
            } else {
                LoggerKt.m108356c(e3, null, 2, null);
            }
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: j */
    public void mo101415j() {
        try {
            this.database.execSQL("DELETE FROM bookmark WHERE deleted = 1");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: k */
    public List mo101416k() {
        try {
            return m101430y("SELECT * FROM bookmark WHERE deleted = 0");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: l */
    public List mo101417l(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        try {
            return m101430y("SELECT * FROM bookmark WHERE last = 0 AND filename = '" + bookEntity.getFilename() + "' AND deleted = 0 AND position > 0");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: m */
    public Bookmark mo101418m(String book, String path, long time) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(path, "path");
        try {
            Bookmark bookmark = (Bookmark) CollectionsKt.m151152w0(m101430y("SELECT * FROM bookmark WHERE chapters_path = '" + path + "' AND filename = '" + book + "' AND deleted = 0 LIMIT 1"));
            if (bookmark != null) {
                return bookmark;
            }
            Bookmark bookmark2 = new Bookmark(path, book, time);
            m101433u(bookmark2);
            return bookmark2;
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new Bookmark(path, book, time);
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: n */
    public void mo101419n(String book) {
        Intrinsics.m151744j(book, "book");
        this.database.execSQL("UPDATE bookmark SET deleted = 1 WHERE filename = '" + book + "'");
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: o */
    public Object mo101420o(int i3, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new BookmarksDaoImpl$bookmark$2(this, i3, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: p */
    public ArrayList mo101421p() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = com.kursx.smartbook.p211db.extension.ExtensionsKt.m101525a(this.database, m101428v()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Bookmark((List) it.next()));
            }
            return arrayList;
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BookmarksDao
    /* JADX INFO: renamed from: q */
    public void mo101422q(String bookFilename, String path, int position, long time, boolean last) {
        Intrinsics.m151744j(bookFilename, "bookFilename");
        Intrinsics.m151744j(path, "path");
        try {
            mo101414i(mo101418m(bookFilename, path, time), position, last, time);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m101433u(Bookmark bookmark) {
        Intrinsics.m151744j(bookmark, "bookmark");
        bookmark.setId((int) this.database.insert("bookmark", null, m101427t(bookmark)));
    }

    /* JADX INFO: renamed from: w */
    public final List m101434w(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        return mo101413h(bookEntity.getFilename());
    }
}
