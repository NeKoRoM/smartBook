package com.kursx.smartbook.home.p216vm.mapper;

import com.kursx.smartbook.chapters.ChaptersActivityKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u000026\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001B9\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u001b\u001a\u00020\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/mapper/BookmarkItemMapper;", "Lkotlin/Function4;", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "Lcom/kursx/smartbook/db/table/Bookmark;", "", "Lkotlin/coroutines/Continuation;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "<init>", "(Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "onEvent", "bookmark", "withProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/db/table/Bookmark;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "c", "Lcom/kursx/smartbook/shared/StringResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/DatabaseHelper;", "f", "Lcom/kursx/smartbook/common/files/FilesManager;", "g", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "h", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookmarkItemMapper implements Function4<Function1<? super HomeViewModelEvent, ? extends Unit>, Bookmark, Boolean, Continuation<? super HomeAdapterItem.BookmarkItem>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    public BookmarkItemMapper(BooksDao booksDao, StringResource stringResource, DatabaseHelper databaseHelper, FilesManager filesManager, BookStatisticsRepository bookStatisticsRepository, ReadingTimeRepository readingTimeRepository) {
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        this.booksDao = booksDao;
        this.stringResource = stringResource;
        this.databaseHelper = databaseHelper;
        this.filesManager = filesManager;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.readingTimeRepository = readingTimeRepository;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0163  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: b */
    public Object m103527b(Function1 function1, Bookmark bookmark, boolean z2, Continuation continuation) {
        BookmarkItemMapper$invoke$1 bookmarkItemMapper$invoke$1;
        String hash;
        String strJ;
        Object objM101557j;
        String str;
        String str2;
        String str3;
        Object objM101557j2;
        String str4;
        String str5;
        String str6;
        Bookmark bookmark2;
        String str7;
        String str8;
        Function1 function2;
        BookmarkItemMapper bookmarkItemMapper;
        BookStatisticsEntity bookStatisticsEntity;
        Function1 function3;
        BookStatisticsEntity bookStatisticsEntity2;
        String str9;
        String str10;
        String str11;
        Bookmark bookmark3;
        String str12;
        String str13;
        String str14;
        String str15;
        Function1 function4;
        BookStatisticsEntity bookStatisticsEntity3;
        ReadingTimeRepository readingTimeRepository;
        BookEntity bookEntityM101748a;
        BookStatisticsRepository bookStatisticsRepository;
        FilesManager filesManager;
        DatabaseHelper databaseHelper;
        int i3;
        Bookmark bookmark4;
        Function1 function5;
        String str16;
        String str17;
        String str18;
        String str19;
        Function1 function6 = function1;
        Bookmark bookmark5 = bookmark;
        if (continuation instanceof BookmarkItemMapper$invoke$1) {
            bookmarkItemMapper$invoke$1 = (BookmarkItemMapper$invoke$1) continuation;
            int i4 = bookmarkItemMapper$invoke$1.f110392v;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bookmarkItemMapper$invoke$1.f110392v = i4 - Integer.MIN_VALUE;
            } else {
                bookmarkItemMapper$invoke$1 = new BookmarkItemMapper$invoke$1(this, continuation);
            }
        } else {
            bookmarkItemMapper$invoke$1 = new BookmarkItemMapper$invoke$1(this, continuation);
        }
        BookmarkItemMapper$invoke$1 bookmarkItemMapper$invoke$2 = bookmarkItemMapper$invoke$1;
        Object obj = bookmarkItemMapper$invoke$2.f110390t;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = bookmarkItemMapper$invoke$2.f110392v;
        if (i5 != 0) {
            if (i5 == 1) {
                String str20 = (String) bookmarkItemMapper$invoke$2.f110389s;
                String str21 = (String) bookmarkItemMapper$invoke$2.f110388r;
                String str22 = (String) bookmarkItemMapper$invoke$2.f110387q;
                String str23 = (String) bookmarkItemMapper$invoke$2.f110386p;
                String str24 = (String) bookmarkItemMapper$invoke$2.f110385o;
                Bookmark bookmark6 = (Bookmark) bookmarkItemMapper$invoke$2.f110384n;
                Function1 function7 = (Function1) bookmarkItemMapper$invoke$2.f110383m;
                BookmarkItemMapper bookmarkItemMapper2 = (BookmarkItemMapper) bookmarkItemMapper$invoke$2.f110382l;
                ResultKt.m150695b(obj);
                str4 = str20;
                str6 = str21;
                str5 = str22;
                function2 = function7;
                bookmarkItemMapper = bookmarkItemMapper2;
                str8 = str23;
                str7 = str24;
                objM101557j2 = obj;
                bookmark2 = bookmark6;
                bookStatisticsEntity = (BookStatisticsEntity) objM101557j2;
                try {
                    readingTimeRepository = bookmarkItemMapper.readingTimeRepository;
                    bookEntityM101748a = bookmark2.m101748a(bookmarkItemMapper.booksDao);
                    bookStatisticsRepository = bookmarkItemMapper.bookStatisticsRepository;
                    filesManager = bookmarkItemMapper.filesManager;
                    databaseHelper = bookmarkItemMapper.databaseHelper;
                    bookmarkItemMapper$invoke$2.f110382l = function2;
                    bookmarkItemMapper$invoke$2.f110383m = bookmark2;
                    bookmarkItemMapper$invoke$2.f110384n = str7;
                    bookmarkItemMapper$invoke$2.f110385o = str8;
                    bookmarkItemMapper$invoke$2.f110386p = str5;
                    bookmarkItemMapper$invoke$2.f110387q = str6;
                    bookmarkItemMapper$invoke$2.f110388r = str4;
                    bookmarkItemMapper$invoke$2.f110389s = bookStatisticsEntity;
                    function3 = function2;
                    try {
                        bookmarkItemMapper$invoke$2.f110392v = 2;
                        bookStatisticsEntity2 = bookStatisticsEntity;
                        str9 = str7;
                        str10 = str8;
                        try {
                            if (ChaptersActivityKt.m100803a(bookStatisticsEntity, readingTimeRepository, bookEntityM101748a, bookStatisticsRepository, filesManager, databaseHelper, bookmarkItemMapper$invoke$2) == objF) {
                                return objF;
                            }
                            str11 = str9;
                            bookmark3 = bookmark2;
                            str12 = str10;
                            str13 = str4;
                            str14 = str6;
                            str15 = str5;
                            function4 = function3;
                            bookStatisticsEntity3 = bookStatisticsEntity2;
                        } catch (BookException e3) {
                            e = e3;
                            str11 = str9;
                            bookmark3 = bookmark2;
                            str12 = str10;
                            str13 = str4;
                            str14 = str6;
                            str15 = str5;
                            function4 = function3;
                            bookStatisticsEntity3 = bookStatisticsEntity2;
                            e.m101338b();
                        } catch (Throwable th) {
                            th = th;
                            str11 = str9;
                            bookmark3 = bookmark2;
                            str12 = str10;
                            str13 = str4;
                            str14 = str6;
                            str15 = str5;
                            function4 = function3;
                            bookStatisticsEntity3 = bookStatisticsEntity2;
                            LoggerKt.m108356c(th, null, 2, null);
                        }
                    } catch (BookException e4) {
                        e = e4;
                        bookStatisticsEntity2 = bookStatisticsEntity;
                        str9 = str7;
                        str10 = str8;
                        str11 = str9;
                        bookmark3 = bookmark2;
                        str12 = str10;
                        str13 = str4;
                        str14 = str6;
                        str15 = str5;
                        function4 = function3;
                        bookStatisticsEntity3 = bookStatisticsEntity2;
                        e.m101338b();
                        i3 = bookStatisticsEntity3.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
                        bookmark4 = bookmark3;
                        function5 = function4;
                        String str25 = str15;
                        str16 = str13;
                        str17 = str11;
                        str18 = str14;
                        str2 = str12;
                        str19 = str25;
                        return new HomeAdapterItem.BookmarkItem(bookmark4, str17, str2, str16, str19, str18, Boxing.m151437e(i3), bookmark4.getBookFilename(), function5);
                    } catch (Throwable th2) {
                        th = th2;
                        bookStatisticsEntity2 = bookStatisticsEntity;
                        str9 = str7;
                        str10 = str8;
                        str11 = str9;
                        bookmark3 = bookmark2;
                        str12 = str10;
                        str13 = str4;
                        str14 = str6;
                        str15 = str5;
                        function4 = function3;
                        bookStatisticsEntity3 = bookStatisticsEntity2;
                        LoggerKt.m108356c(th, null, 2, null);
                        i3 = bookStatisticsEntity3.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
                        bookmark4 = bookmark3;
                        function5 = function4;
                        String str26 = str15;
                        str16 = str13;
                        str17 = str11;
                        str18 = str14;
                        str2 = str12;
                        str19 = str26;
                        return new HomeAdapterItem.BookmarkItem(bookmark4, str17, str2, str16, str19, str18, Boxing.m151437e(i3), bookmark4.getBookFilename(), function5);
                    }
                } catch (BookException e5) {
                    e = e5;
                    function3 = function2;
                } catch (Throwable th3) {
                    th = th3;
                    function3 = function2;
                }
            } else if (i5 == 2) {
                bookStatisticsEntity3 = (BookStatisticsEntity) bookmarkItemMapper$invoke$2.f110389s;
                str13 = (String) bookmarkItemMapper$invoke$2.f110388r;
                str14 = (String) bookmarkItemMapper$invoke$2.f110387q;
                str15 = (String) bookmarkItemMapper$invoke$2.f110386p;
                str12 = (String) bookmarkItemMapper$invoke$2.f110385o;
                str11 = (String) bookmarkItemMapper$invoke$2.f110384n;
                bookmark3 = (Bookmark) bookmarkItemMapper$invoke$2.f110383m;
                function4 = (Function1) bookmarkItemMapper$invoke$2.f110382l;
                try {
                    ResultKt.m150695b(obj);
                } catch (BookException e6) {
                    e = e6;
                    e.m101338b();
                } catch (Throwable th4) {
                    th = th4;
                    LoggerKt.m108356c(th, null, 2, null);
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str27 = (String) bookmarkItemMapper$invoke$2.f110388r;
                String str28 = (String) bookmarkItemMapper$invoke$2.f110387q;
                str3 = (String) bookmarkItemMapper$invoke$2.f110386p;
                str2 = (String) bookmarkItemMapper$invoke$2.f110385o;
                String str29 = (String) bookmarkItemMapper$invoke$2.f110384n;
                Bookmark bookmark7 = (Bookmark) bookmarkItemMapper$invoke$2.f110383m;
                Function1 function8 = (Function1) bookmarkItemMapper$invoke$2.f110382l;
                ResultKt.m150695b(obj);
                hash = str28;
                bookmark5 = bookmark7;
                str = str29;
                objM101557j = obj;
                strJ = str27;
                function6 = function8;
                function5 = function6;
                i3 = ((BookStatisticsEntity) objM101557j).getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
                str18 = hash;
                str16 = strJ;
                bookmark4 = bookmark5;
                String str30 = str;
                str19 = str3;
                str17 = str30;
            }
            i3 = bookStatisticsEntity3.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
            bookmark4 = bookmark3;
            function5 = function4;
            String str210 = str15;
            str16 = str13;
            str17 = str11;
            str18 = str14;
            str2 = str12;
            str19 = str210;
        } else {
            ResultKt.m150695b(obj);
            BookEntity bookEntityM101748a2 = bookmark5.m101748a(this.booksDao);
            String strM101709n = bookEntityM101748a2.m101709n(this.stringResource.invoke(R.string.f117907x2, new Object[0]));
            String strM101696b = bookEntityM101748a2.m101696b(this.stringResource.invoke(R.string.f117907x2, new Object[0]));
            String strM101719x = bookEntityM101748a2.m101719x();
            hash = bookEntityM101748a2.getHash();
            strJ = StringsKt.m157963J(bookEntityM101748a2.getLanguage(), "_", "-", false, 4, null);
            if (z2) {
                BookStatisticsRepository bookStatisticsRepository2 = this.bookStatisticsRepository;
                String bookFilename = bookmark.getBookFilename();
                bookmarkItemMapper$invoke$2.f110382l = this;
                bookmarkItemMapper$invoke$2.f110383m = function6;
                bookmarkItemMapper$invoke$2.f110384n = bookmark5;
                bookmarkItemMapper$invoke$2.f110385o = strM101709n;
                bookmarkItemMapper$invoke$2.f110386p = strM101696b;
                bookmarkItemMapper$invoke$2.f110387q = strM101719x;
                bookmarkItemMapper$invoke$2.f110388r = hash;
                bookmarkItemMapper$invoke$2.f110389s = strJ;
                bookmarkItemMapper$invoke$2.f110392v = 1;
                objM101557j2 = bookStatisticsRepository2.m101557j(bookFilename, bookmarkItemMapper$invoke$2);
                if (objM101557j2 == objF) {
                    return objF;
                }
                str4 = strJ;
                str5 = strM101719x;
                str6 = hash;
                bookmark2 = bookmark5;
                str7 = strM101709n;
                str8 = strM101696b;
                function2 = function6;
                bookmarkItemMapper = this;
                bookStatisticsEntity = (BookStatisticsEntity) objM101557j2;
                readingTimeRepository = bookmarkItemMapper.readingTimeRepository;
                bookEntityM101748a = bookmark2.m101748a(bookmarkItemMapper.booksDao);
                bookStatisticsRepository = bookmarkItemMapper.bookStatisticsRepository;
                filesManager = bookmarkItemMapper.filesManager;
                databaseHelper = bookmarkItemMapper.databaseHelper;
                bookmarkItemMapper$invoke$2.f110382l = function2;
                bookmarkItemMapper$invoke$2.f110383m = bookmark2;
                bookmarkItemMapper$invoke$2.f110384n = str7;
                bookmarkItemMapper$invoke$2.f110385o = str8;
                bookmarkItemMapper$invoke$2.f110386p = str5;
                bookmarkItemMapper$invoke$2.f110387q = str6;
                bookmarkItemMapper$invoke$2.f110388r = str4;
                bookmarkItemMapper$invoke$2.f110389s = bookStatisticsEntity;
                function3 = function2;
                bookmarkItemMapper$invoke$2.f110392v = 2;
                bookStatisticsEntity2 = bookStatisticsEntity;
                str9 = str7;
                str10 = str8;
                if (ChaptersActivityKt.m100803a(bookStatisticsEntity, readingTimeRepository, bookEntityM101748a, bookStatisticsRepository, filesManager, databaseHelper, bookmarkItemMapper$invoke$2) == objF) {
                    return objF;
                }
                str11 = str9;
                bookmark3 = bookmark2;
                str12 = str10;
                str13 = str4;
                str14 = str6;
                str15 = str5;
                function4 = function3;
                bookStatisticsEntity3 = bookStatisticsEntity2;
                i3 = bookStatisticsEntity3.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
                bookmark4 = bookmark3;
                function5 = function4;
                String str211 = str15;
                str16 = str13;
                str17 = str11;
                str18 = str14;
                str2 = str12;
                str19 = str211;
            } else {
                BookStatisticsRepository bookStatisticsRepository3 = this.bookStatisticsRepository;
                String bookFilename2 = bookmark.getBookFilename();
                bookmarkItemMapper$invoke$2.f110382l = function6;
                bookmarkItemMapper$invoke$2.f110383m = bookmark5;
                bookmarkItemMapper$invoke$2.f110384n = strM101709n;
                bookmarkItemMapper$invoke$2.f110385o = strM101696b;
                bookmarkItemMapper$invoke$2.f110386p = strM101719x;
                bookmarkItemMapper$invoke$2.f110387q = hash;
                bookmarkItemMapper$invoke$2.f110388r = strJ;
                bookmarkItemMapper$invoke$2.f110392v = 3;
                objM101557j = bookStatisticsRepository3.m101557j(bookFilename2, bookmarkItemMapper$invoke$2);
                if (objM101557j == objF) {
                    return objF;
                }
                str = strM101709n;
                str2 = strM101696b;
                str3 = strM101719x;
                function5 = function6;
                i3 = ((BookStatisticsEntity) objM101557j).getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
                str18 = hash;
                str16 = strJ;
                bookmark4 = bookmark5;
                String str31 = str;
                str19 = str3;
                str17 = str31;
            }
        }
        return new HomeAdapterItem.BookmarkItem(bookmark4, str17, str2, str16, str19, str18, Boxing.m151437e(i3), bookmark4.getBookFilename(), function5);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        return m103527b((Function1) obj, (Bookmark) obj2, ((Boolean) obj3).booleanValue(), (Continuation) obj4);
    }
}
