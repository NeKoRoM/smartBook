package com.kursx.smartbook.p211db.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C12918ad;
import com.json.C13474fc;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.extension.ExtensionsKt;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001@B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0096@¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0096@¢\u0006\u0004\b'\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010\u001dJ\u0019\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0016¢\u0006\u0004\b-\u0010\u0019J\u0017\u00100\u001a\u00020\"2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0016¢\u0006\u0004\b5\u0010\u0019J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0096@¢\u0006\u0004\b9\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010;R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010<R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010>¨\u0006A"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "Landroid/content/Context;", "context", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsDao", "<init>", "(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Ljavax/inject/Provider;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Landroid/content/ContentValues;", "r", "(Lcom/kursx/smartbook/db/table/BookEntity;)Landroid/content/ContentValues;", "Lcom/kursx/smartbook/shared/model/SB;", "e", "(Lcom/kursx/smartbook/shared/model/SB;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "query", "", "u", "(Ljava/lang/String;)Ljava/util/List;", "s", "()Ljava/util/List;", "", "id", "t", "(I)Lcom/kursx/smartbook/db/table/BookEntity;", "i", "(Lcom/kursx/smartbook/db/table/BookEntity;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "o", "", "l", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "f", "j", C13474fc.c.f100190b, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/kursx/smartbook/db/table/BookEntity;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/table/LangEntity;", C12918ad.f95477p, "g", "(Lcom/kursx/smartbook/db/table/LangEntity;)V", AppLovinEventTypes.USER_COMPLETED_LEVEL, TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;)V", "a", "", "h", "()J", "m", "Landroid/content/Context;", "Landroid/database/sqlite/SQLiteDatabase;", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/db/dao/LangsDao;", "Lcom/kursx/smartbook/db/dao/LangsDao;", "langsDao", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BooksDaoImpl implements BooksDao {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider bookStatisticsDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LangsDao langsDao;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¥\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/BooksDaoImpl$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/db/dao/LangsDao;", "langsDao", "Landroid/database/Cursor;", "cursor", "", "idIndex", "languageIndex", "translationIndex", "nameIndex", "authorIndex", "configIndex", "hashIndex", "thumbnailIndex", "isPaidIndex", "versionIndex", "usedIndex", "isWrappedIndex", "offlineIndex", "filenameIndex", "encodingIndex", "splitterIndex", "levelIndex", "Lcom/kursx/smartbook/db/table/BookEntity;", "a", "(Lcom/kursx/smartbook/db/dao/LangsDao;Landroid/database/Cursor;IIIIIIIIIIIIIIIII)Lcom/kursx/smartbook/db/table/BookEntity;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final BookEntity m101457a(LangsDao langsDao, Cursor cursor, int idIndex, int languageIndex, int translationIndex, int nameIndex, int authorIndex, int configIndex, int hashIndex, int thumbnailIndex, int isPaidIndex, int versionIndex, int usedIndex, int isWrappedIndex, int offlineIndex, int filenameIndex, int encodingIndex, int splitterIndex, int levelIndex) {
            Intrinsics.m151744j(langsDao, "langsDao");
            Intrinsics.m151744j(cursor, "cursor");
            BookEntity bookEntity = new BookEntity();
            bookEntity.setId(cursor.getInt(idIndex));
            String string = cursor.getString(languageIndex);
            if (string == null) {
                string = "";
            }
            bookEntity.m101687T(string);
            bookEntity.m101695a0(cursor.getString(translationIndex));
            String string2 = cursor.getString(nameIndex);
            bookEntity.m101689V(string2 != null ? string2 : "");
            bookEntity.m101679L(cursor.getString(authorIndex));
            bookEntity.m101682O(cursor.getString(configIndex));
            bookEntity.m101685R(cursor.getString(hashIndex));
            bookEntity.m101693Z(cursor.getString(thumbnailIndex));
            bookEntity.m101691X(cursor.getInt(isPaidIndex) == 1);
            bookEntity.m101699c0(cursor.getFloat(versionIndex));
            bookEntity.m101697b0(cursor.getInt(usedIndex));
            bookEntity.m101701d0(cursor.getInt(isWrappedIndex) == 1);
            String string3 = cursor.getString(offlineIndex);
            bookEntity.m101690W(string3 != null ? Boolean.valueOf(Intrinsics.m151739e(string3, "1")) : null);
            bookEntity.m101684Q(cursor.getString(filenameIndex));
            bookEntity.m101683P(cursor.getString(encodingIndex));
            bookEntity.m101692Y(cursor.getString(splitterIndex));
            bookEntity.m101688U(cursor.getString(levelIndex));
            bookEntity.m101686S(langsDao.m101463c(bookEntity));
            return bookEntity;
        }
    }

    public BooksDaoImpl(Context context, SQLiteDatabase database, Provider bookStatisticsDao) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(bookStatisticsDao, "bookStatisticsDao");
        this.context = context;
        this.database = database;
        this.bookStatisticsDao = bookStatisticsDao;
        this.langsDao = new LangsDao(database);
    }

    /* JADX INFO: renamed from: r */
    private final ContentValues m101452r(BookEntity book) {
        String str;
        ContentValues contentValues = new ContentValues();
        contentValues.put("language", book.getLanguage());
        contentValues.put("translation", book.getTranslation());
        contentValues.put("english_name", book.getName());
        contentValues.put("author", book.getAuthor());
        contentValues.put("config", book.getConfig());
        contentValues.put("hash", book.getHash());
        contentValues.put("thumbnail", book.m101719x());
        contentValues.put("premium", Boolean.valueOf(book.getIsPaid()));
        contentValues.put("version", Float.valueOf(book.m101698c()));
        contentValues.put("used", Integer.valueOf(book.getUsed()));
        contentValues.put("wrapped", Boolean.valueOf(book.getIsWrapped()));
        Boolean offline = book.getOffline();
        if (offline != null) {
            str = offline.booleanValue() ? "1" : "0";
        } else {
            str = null;
        }
        contentValues.put("offline", str);
        contentValues.put("filename", book.getFilename());
        contentValues.put("encoding", book.getEncoding());
        contentValues.put("splitter", book.getSplitter());
        contentValues.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, book.getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String());
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final BookEntity m101453v(BooksDaoImpl booksDaoImpl, Cursor cursor, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        Companion companion = INSTANCE;
        LangsDao langsDao = booksDaoImpl.langsDao;
        Intrinsics.m151741g(cursor);
        return companion.m101457a(langsDao, cursor, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19);
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: a */
    public List mo101435a() {
        return m101454s();
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: b */
    public BookEntity mo101436b(String fileName) {
        Intrinsics.m151744j(fileName, "fileName");
        try {
            return (BookEntity) CollectionsKt.m151152w0(m101456u("SELECT * FROM book WHERE filename = '" + fileName + "'"));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: c */
    public Object mo101437c(Continuation continuation) {
        BooksDaoImpl$getFinishedBooks$1 booksDaoImpl$getFinishedBooks$1;
        BooksDaoImpl booksDaoImpl;
        if (continuation instanceof BooksDaoImpl$getFinishedBooks$1) {
            booksDaoImpl$getFinishedBooks$1 = (BooksDaoImpl$getFinishedBooks$1) continuation;
            int i3 = booksDaoImpl$getFinishedBooks$1.f107827o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                booksDaoImpl$getFinishedBooks$1.f107827o = i3 - Integer.MIN_VALUE;
            } else {
                booksDaoImpl$getFinishedBooks$1 = new BooksDaoImpl$getFinishedBooks$1(this, continuation);
            }
        } else {
            booksDaoImpl$getFinishedBooks$1 = new BooksDaoImpl$getFinishedBooks$1(this, continuation);
        }
        Object objM101556i = booksDaoImpl$getFinishedBooks$1.f107825m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = booksDaoImpl$getFinishedBooks$1.f107827o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM101556i);
                BookStatisticsRepository bookStatisticsRepository = (BookStatisticsRepository) this.bookStatisticsDao.get();
                booksDaoImpl$getFinishedBooks$1.f107824l = this;
                booksDaoImpl$getFinishedBooks$1.f107827o = 1;
                objM101556i = bookStatisticsRepository.m101556i(booksDaoImpl$getFinishedBooks$1);
                if (objM101556i == objF) {
                    return objF;
                }
                booksDaoImpl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booksDaoImpl = (BooksDaoImpl) booksDaoImpl$getFinishedBooks$1.f107824l;
                ResultKt.m150695b(objM101556i);
            }
            return booksDaoImpl.m101456u("SELECT * FROM book WHERE filename IN (" + CollectionsKt.m151091E0((Iterable) objM101556i, "', '", "'", "'", 0, null, null, 56, null) + ") ORDER by used DESC");
        } catch (SQLException e3) {
            e3.printStackTrace();
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: d */
    public int mo101438d(BookEntity book) {
        Intrinsics.m151744j(book, "book");
        try {
            return this.database.update("book", m101452r(book), "_id = ?", new String[]{String.valueOf(book.getId())});
        } catch (SQLiteException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            String message = e3.getMessage();
            if (message != null && StringsKt.m157971R(message, "no such column: level", false, 2, null)) {
                this.database.execSQL("ALTER TABLE book ADD COLUMN level TEXT");
                mo101438d(book);
            }
            return 0;
        } catch (SQLException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
            return 0;
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: e */
    public Object mo101439e(C15665SB c15665sb, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new BooksDaoImpl$createBook$2(this, c15665sb, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: f */
    public BookEntity mo101440f(int id) {
        try {
            return m101455t(id);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: g */
    public void mo101441g(LangEntity lang) {
        Intrinsics.m151744j(lang, "lang");
        this.langsDao.m101464e(lang);
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: h */
    public long mo101442h() {
        return Long.parseLong((String) CollectionsKt.m151148u0((List) CollectionsKt.m151148u0(ExtensionsKt.m101525a(this.database, "SELECT COUNT(*) FROM book"))));
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: i */
    public int mo101443i(BookEntity book) {
        Intrinsics.m151744j(book, "book");
        this.database.delete("book", "_id = ?", new String[]{String.valueOf(book.getId())});
        for (LangEntity langEntity : book.getLangs()) {
            this.database.execSQL("DELETE FROM lang WHERE _id = " + langEntity.getId());
        }
        return 1;
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: j */
    public BookEntity mo101444j(int id) {
        BookEntity bookEntityM101455t = m101455t(id);
        Intrinsics.m151741g(bookEntityM101455t);
        return bookEntityM101455t;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: k */
    public Object mo101445k(Continuation continuation) {
        BooksDaoImpl$getNotFinishedBooks$1 booksDaoImpl$getNotFinishedBooks$1;
        BooksDaoImpl booksDaoImpl;
        if (continuation instanceof BooksDaoImpl$getNotFinishedBooks$1) {
            booksDaoImpl$getNotFinishedBooks$1 = (BooksDaoImpl$getNotFinishedBooks$1) continuation;
            int i3 = booksDaoImpl$getNotFinishedBooks$1.f107831o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                booksDaoImpl$getNotFinishedBooks$1.f107831o = i3 - Integer.MIN_VALUE;
            } else {
                booksDaoImpl$getNotFinishedBooks$1 = new BooksDaoImpl$getNotFinishedBooks$1(this, continuation);
            }
        } else {
            booksDaoImpl$getNotFinishedBooks$1 = new BooksDaoImpl$getNotFinishedBooks$1(this, continuation);
        }
        Object objM101556i = booksDaoImpl$getNotFinishedBooks$1.f107829m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = booksDaoImpl$getNotFinishedBooks$1.f107831o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM101556i);
                BookStatisticsRepository bookStatisticsRepository = (BookStatisticsRepository) this.bookStatisticsDao.get();
                booksDaoImpl$getNotFinishedBooks$1.f107828l = this;
                booksDaoImpl$getNotFinishedBooks$1.f107831o = 1;
                objM101556i = bookStatisticsRepository.m101556i(booksDaoImpl$getNotFinishedBooks$1);
                if (objM101556i == objF) {
                    return objF;
                }
                booksDaoImpl = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booksDaoImpl = (BooksDaoImpl) booksDaoImpl$getNotFinishedBooks$1.f107828l;
                ResultKt.m150695b(objM101556i);
            }
            return booksDaoImpl.m101456u("SELECT * FROM book WHERE filename NOT IN (" + CollectionsKt.m151091E0((Iterable) objM101556i, "', '", "'", "'", 0, null, null, 56, null) + ") ORDER by used DESC");
        } catch (SQLException e3) {
            e3.printStackTrace();
            return new ArrayList();
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: l */
    public void mo101446l(BookEntity book) {
        String str;
        Intrinsics.m151744j(book, "book");
        try {
            List list = (List) CollectionsKt.m151152w0(ExtensionsKt.m101525a(this.database, "SELECT MAX(used) FROM book"));
            book.m101697b0(KotlinExtensionsKt.m108753h((list == null || (str = (String) CollectionsKt.m151152w0(list)) == null) ? null : Integer.valueOf(Integer.parseInt(str))) + 1);
            mo101438d(book);
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: m */
    public Object mo101447m(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new BooksDaoImpl$txtBooks$2(this, null), continuation);
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: n */
    public List mo101448n() {
        List listM101525a = ExtensionsKt.m101525a(this.database, "SELECT DISTINCT(language) FROM book");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101525a, 10));
        Iterator it = listM101525a.iterator();
        while (it.hasNext()) {
            arrayList.add((String) CollectionsKt.m151148u0((List) it.next()));
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: o */
    public int mo101449o(BookEntity book) {
        Intrinsics.m151744j(book, "book");
        try {
            book.setId((int) this.database.insert("book", null, m101452r(book)));
            for (LangEntity langEntity : book.getLangs()) {
                langEntity.m101777d(book);
                this.langsDao.m101462b(langEntity);
            }
            mo101446l(book);
            return 1;
        } catch (SQLiteException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            String message = e3.getMessage();
            if (message != null && StringsKt.m157971R(message, "no such column: level", false, 2, null)) {
                this.database.execSQL("ALTER TABLE book ADD COLUMN level TEXT");
                mo101449o(book);
            }
            return 0;
        } catch (SQLException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
            return 0;
        }
    }

    @Override // com.kursx.smartbook.p211db.dao.BooksDao
    /* JADX INFO: renamed from: p */
    public void mo101450p(String fileName, String level) {
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(level, "level");
        ExtensionsKt.m101525a(this.database, "UPDATE book SET level = '" + level + "' WHERE filename = '" + fileName + "'");
    }

    /* JADX INFO: renamed from: s */
    public final List m101454s() {
        return m101456u("SELECT * FROM book");
    }

    /* JADX INFO: renamed from: t */
    public final BookEntity m101455t(int id) {
        return (BookEntity) CollectionsKt.m151152w0(m101456u("SELECT * FROM book WHERE _id = " + id));
    }

    /* JADX INFO: renamed from: u */
    public final List m101456u(String query) {
        Cursor cursor;
        Intrinsics.m151744j(query, "query");
        final Cursor cursorRawQuery = this.database.rawQuery(query, null);
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("language");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("translation");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("english_name");
            final int columnIndex5 = cursorRawQuery.getColumnIndex("author");
            final int columnIndex6 = cursorRawQuery.getColumnIndex("config");
            final int columnIndex7 = cursorRawQuery.getColumnIndex("hash");
            final int columnIndex8 = cursorRawQuery.getColumnIndex("thumbnail");
            final int columnIndex9 = cursorRawQuery.getColumnIndex("premium");
            final int columnIndex10 = cursorRawQuery.getColumnIndex("version");
            final int columnIndex11 = cursorRawQuery.getColumnIndex("used");
            final int columnIndex12 = cursorRawQuery.getColumnIndex("wrapped");
            final int columnIndex13 = cursorRawQuery.getColumnIndex("offline");
            final int columnIndex14 = cursorRawQuery.getColumnIndex("filename");
            final int columnIndex15 = cursorRawQuery.getColumnIndex("encoding");
            final int columnIndex16 = cursorRawQuery.getColumnIndex("splitter");
            final int columnIndex17 = cursorRawQuery.getColumnIndex(AppLovinEventTypes.USER_COMPLETED_LEVEL);
            Intrinsics.m151741g(cursorRawQuery);
            try {
                cursor = cursorRawQuery;
                try {
                    List listM108737i = com.kursx.smartbook.shared.extensions.ExtensionsKt.m108737i(cursor, new Function1() { // from class: com.kursx.smartbook.db.dao.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BooksDaoImpl.m101453v(this.f107845b, cursorRawQuery, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, columnIndex7, columnIndex8, columnIndex9, columnIndex10, columnIndex11, columnIndex12, columnIndex13, columnIndex14, columnIndex15, columnIndex16, columnIndex17, (Cursor) obj);
                        }
                    });
                    CloseableKt.m151481a(cursor, null);
                    return listM108737i;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.m151481a(cursor, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = cursorRawQuery;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor = cursorRawQuery;
        }
    }
}
