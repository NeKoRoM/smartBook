package com.kursx.smartbook.p211db.repository;

import com.json.C13832nb;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.shared.model.BookConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import tables.Book_statistics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\rJ\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0086@¢\u0006\u0004\b\u001b\u0010\rJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001d\u0010\u0014J\u0018\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001e\u0010\u0014J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0086@¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010 \u001a\u00020\u001cH\u0086@¢\u0006\u0004\b \u0010\rJ\u0018\u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\bH\u0086@¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\bH\u0086@¢\u0006\u0004\b$\u0010#J\u0018\u0010%\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\bH\u0086@¢\u0006\u0004\b%\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "dao", "<init>", "(Lcom/kursx/smartbook/database/dao/BookStatisticsDao;)V", "Ltables/Book_statistics;", "it", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "o", "(Ltables/Book_statistics;)Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "l", "", "filename", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", C13832nb.f102296q, "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "bookStatistics", "m", "(Lcom/kursx/smartbook/db/table/BookStatisticsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "c", "a", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookStatisticsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookStatisticsDao dao;

    public BookStatisticsRepository(BookStatisticsDao dao) {
        Intrinsics.m151744j(dao, "dao");
        this.dao = dao;
    }

    /* JADX INFO: renamed from: o */
    private final BookStatisticsEntity m101548o(Book_statistics it) {
        BookStatisticsEntity bookStatisticsEntity = new BookStatisticsEntity();
        bookStatisticsEntity.m101747z(Long.valueOf(it.get_id()));
        bookStatisticsEntity.m101738q(it.getFile_name());
        bookStatisticsEntity.m101746y((int) it.getTime());
        bookStatisticsEntity.m101742u((int) it.getRead_words());
        bookStatisticsEntity.m101741t((int) it.getProgress());
        bookStatisticsEntity.m101740s((int) it.getGrade());
        bookStatisticsEntity.m101737p((int) it.getClicks());
        bookStatisticsEntity.m101739r(it.getFinished() == 1);
        bookStatisticsEntity.m101745x(it.getSent() == 1);
        return bookStatisticsEntity;
    }

    /* JADX INFO: renamed from: b */
    public final Object m101549b(String str, Continuation continuation) {
        Object objMo101139e = this.dao.mo101139e(str, continuation);
        return objMo101139e == IntrinsicsKt.m151432f() ? objMo101139e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m101550c(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new BookStatisticsRepository$delete$2(this, bookStatisticsEntity, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m101551d(Continuation continuation) {
        Object objMo101138d = this.dao.mo101138d(continuation);
        return objMo101138d == IntrinsicsKt.m151432f() ? objMo101138d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public final Object m101552e(String str, Continuation continuation) {
        Object objMo101140f = this.dao.mo101140f(str, continuation);
        return objMo101140f == IntrinsicsKt.m151432f() ? objMo101140f : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m101553f(Continuation continuation) {
        BookStatisticsRepository$getAll$1 bookStatisticsRepository$getAll$1;
        BookStatisticsRepository bookStatisticsRepository;
        if (continuation instanceof BookStatisticsRepository$getAll$1) {
            bookStatisticsRepository$getAll$1 = (BookStatisticsRepository$getAll$1) continuation;
            int i3 = bookStatisticsRepository$getAll$1.f107945o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$getAll$1.f107945o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$getAll$1 = new BookStatisticsRepository$getAll$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$getAll$1 = new BookStatisticsRepository$getAll$1(this, continuation);
        }
        Object objMo101144j = bookStatisticsRepository$getAll$1.f107943m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$getAll$1.f107945o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101144j);
            BookStatisticsDao bookStatisticsDao = this.dao;
            bookStatisticsRepository$getAll$1.f107942l = this;
            bookStatisticsRepository$getAll$1.f107945o = 1;
            objMo101144j = bookStatisticsDao.mo101144j(bookStatisticsRepository$getAll$1);
            if (objMo101144j == objF) {
                return objF;
            }
            bookStatisticsRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsRepository = (BookStatisticsRepository) bookStatisticsRepository$getAll$1.f107942l;
            ResultKt.m150695b(objMo101144j);
        }
        Iterable iterable = (Iterable) objMo101144j;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(bookStatisticsRepository.m101548o((Book_statistics) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final Object m101554g(Continuation continuation) {
        return this.dao.mo101136b(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m101555h(Continuation continuation) {
        BookStatisticsRepository$getFinishedBooks$1 bookStatisticsRepository$getFinishedBooks$1;
        BookStatisticsRepository bookStatisticsRepository;
        if (continuation instanceof BookStatisticsRepository$getFinishedBooks$1) {
            bookStatisticsRepository$getFinishedBooks$1 = (BookStatisticsRepository$getFinishedBooks$1) continuation;
            int i3 = bookStatisticsRepository$getFinishedBooks$1.f107949o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$getFinishedBooks$1.f107949o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$getFinishedBooks$1 = new BookStatisticsRepository$getFinishedBooks$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$getFinishedBooks$1 = new BookStatisticsRepository$getFinishedBooks$1(this, continuation);
        }
        Object objMo101137c = bookStatisticsRepository$getFinishedBooks$1.f107947m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$getFinishedBooks$1.f107949o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101137c);
            BookStatisticsDao bookStatisticsDao = this.dao;
            bookStatisticsRepository$getFinishedBooks$1.f107946l = this;
            bookStatisticsRepository$getFinishedBooks$1.f107949o = 1;
            objMo101137c = bookStatisticsDao.mo101137c(bookStatisticsRepository$getFinishedBooks$1);
            if (objMo101137c == objF) {
                return objF;
            }
            bookStatisticsRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsRepository = (BookStatisticsRepository) bookStatisticsRepository$getFinishedBooks$1.f107946l;
            ResultKt.m150695b(objMo101137c);
        }
        Iterable iterable = (Iterable) objMo101137c;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(bookStatisticsRepository.m101548o((Book_statistics) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final Object m101556i(Continuation continuation) {
        return this.dao.mo101141g(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m101557j(String str, Continuation continuation) {
        BookStatisticsRepository$getOrCreateStatisticsFor$1 bookStatisticsRepository$getOrCreateStatisticsFor$1;
        BookStatisticsRepository bookStatisticsRepository;
        BookStatisticsEntity bookStatisticsEntity;
        if (continuation instanceof BookStatisticsRepository$getOrCreateStatisticsFor$1) {
            bookStatisticsRepository$getOrCreateStatisticsFor$1 = (BookStatisticsRepository$getOrCreateStatisticsFor$1) continuation;
            int i3 = bookStatisticsRepository$getOrCreateStatisticsFor$1.f107954p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$getOrCreateStatisticsFor$1.f107954p = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$getOrCreateStatisticsFor$1 = new BookStatisticsRepository$getOrCreateStatisticsFor$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$getOrCreateStatisticsFor$1 = new BookStatisticsRepository$getOrCreateStatisticsFor$1(this, continuation);
        }
        Object objMo101143i = bookStatisticsRepository$getOrCreateStatisticsFor$1.f107952n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$getOrCreateStatisticsFor$1.f107954p;
        if (i4 != 0) {
            if (i4 == 1) {
                str = (String) bookStatisticsRepository$getOrCreateStatisticsFor$1.f107951m;
                bookStatisticsRepository = (BookStatisticsRepository) bookStatisticsRepository$getOrCreateStatisticsFor$1.f107950l;
                ResultKt.m150695b(objMo101143i);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bookStatisticsEntity = (BookStatisticsEntity) bookStatisticsRepository$getOrCreateStatisticsFor$1.f107950l;
                ResultKt.m150695b(objMo101143i);
            }
            return bookStatisticsEntity;
        }
        ResultKt.m150695b(objMo101143i);
        BookStatisticsDao bookStatisticsDao = this.dao;
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107950l = this;
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107951m = str;
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107954p = 1;
        objMo101143i = bookStatisticsDao.mo101143i(str, bookStatisticsRepository$getOrCreateStatisticsFor$1);
        if (objMo101143i == objF) {
            return objF;
        }
        bookStatisticsRepository = this;
        Book_statistics book_statistics = (Book_statistics) objMo101143i;
        BookStatisticsEntity bookStatisticsEntityM101548o = book_statistics != null ? bookStatisticsRepository.m101548o(book_statistics) : null;
        if (bookStatisticsEntityM101548o != null) {
            return bookStatisticsEntityM101548o;
        }
        BookStatisticsEntity bookStatisticsEntity2 = new BookStatisticsEntity(str);
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107950l = bookStatisticsEntity2;
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107951m = null;
        bookStatisticsRepository$getOrCreateStatisticsFor$1.f107954p = 2;
        if (bookStatisticsRepository.m101560m(bookStatisticsEntity2, bookStatisticsRepository$getOrCreateStatisticsFor$1) == objF) {
            return objF;
        }
        bookStatisticsEntity = bookStatisticsEntity2;
        return bookStatisticsEntity;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m101558k(String str, Continuation continuation) {
        BookStatisticsRepository$getStatisticsFor$1 bookStatisticsRepository$getStatisticsFor$1;
        BookStatisticsRepository bookStatisticsRepository;
        if (continuation instanceof BookStatisticsRepository$getStatisticsFor$1) {
            bookStatisticsRepository$getStatisticsFor$1 = (BookStatisticsRepository$getStatisticsFor$1) continuation;
            int i3 = bookStatisticsRepository$getStatisticsFor$1.f107958o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$getStatisticsFor$1.f107958o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$getStatisticsFor$1 = new BookStatisticsRepository$getStatisticsFor$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$getStatisticsFor$1 = new BookStatisticsRepository$getStatisticsFor$1(this, continuation);
        }
        Object objMo101143i = bookStatisticsRepository$getStatisticsFor$1.f107956m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$getStatisticsFor$1.f107958o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101143i);
            BookStatisticsDao bookStatisticsDao = this.dao;
            bookStatisticsRepository$getStatisticsFor$1.f107955l = this;
            bookStatisticsRepository$getStatisticsFor$1.f107958o = 1;
            objMo101143i = bookStatisticsDao.mo101143i(str, bookStatisticsRepository$getStatisticsFor$1);
            if (objMo101143i == objF) {
                return objF;
            }
            bookStatisticsRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsRepository = (BookStatisticsRepository) bookStatisticsRepository$getStatisticsFor$1.f107955l;
            ResultKt.m150695b(objMo101143i);
        }
        Book_statistics book_statistics = (Book_statistics) objMo101143i;
        if (book_statistics != null) {
            return bookStatisticsRepository.m101548o(book_statistics);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m101559l(Continuation continuation) {
        BookStatisticsRepository$getStatisticsForSending$1 bookStatisticsRepository$getStatisticsForSending$1;
        BookStatisticsRepository bookStatisticsRepository;
        if (continuation instanceof BookStatisticsRepository$getStatisticsForSending$1) {
            bookStatisticsRepository$getStatisticsForSending$1 = (BookStatisticsRepository$getStatisticsForSending$1) continuation;
            int i3 = bookStatisticsRepository$getStatisticsForSending$1.f107962o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$getStatisticsForSending$1.f107962o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$getStatisticsForSending$1 = new BookStatisticsRepository$getStatisticsForSending$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$getStatisticsForSending$1 = new BookStatisticsRepository$getStatisticsForSending$1(this, continuation);
        }
        Object objMo101147m = bookStatisticsRepository$getStatisticsForSending$1.f107960m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$getStatisticsForSending$1.f107962o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101147m);
            BookStatisticsDao bookStatisticsDao = this.dao;
            bookStatisticsRepository$getStatisticsForSending$1.f107959l = this;
            bookStatisticsRepository$getStatisticsForSending$1.f107962o = 1;
            objMo101147m = bookStatisticsDao.mo101147m(bookStatisticsRepository$getStatisticsForSending$1);
            if (objMo101147m == objF) {
                return objF;
            }
            bookStatisticsRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsRepository = (BookStatisticsRepository) bookStatisticsRepository$getStatisticsForSending$1.f107959l;
            ResultKt.m150695b(objMo101147m);
        }
        Iterable iterable = (Iterable) objMo101147m;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(bookStatisticsRepository.m101548o((Book_statistics) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m */
    public final Object m101560m(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        BookStatisticsRepository$insert$1 bookStatisticsRepository$insert$1;
        if (continuation instanceof BookStatisticsRepository$insert$1) {
            bookStatisticsRepository$insert$1 = (BookStatisticsRepository$insert$1) continuation;
            int i3 = bookStatisticsRepository$insert$1.f107966o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$insert$1.f107966o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$insert$1 = new BookStatisticsRepository$insert$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$insert$1 = new BookStatisticsRepository$insert$1(this, continuation);
        }
        BookStatisticsRepository$insert$1 bookStatisticsRepository$insert$2 = bookStatisticsRepository$insert$1;
        Object objMo101146l = bookStatisticsRepository$insert$2.f107964m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$insert$2.f107966o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101146l);
            BookStatisticsDao bookStatisticsDao = this.dao;
            String fileName = bookStatisticsEntity.getFileName();
            int timeInSeconds = bookStatisticsEntity.getTimeInSeconds();
            int readWords = bookStatisticsEntity.getReadWords();
            int progress = bookStatisticsEntity.getProgress();
            int grade = bookStatisticsEntity.getGrade();
            int clicks = bookStatisticsEntity.getClicks();
            boolean finished = bookStatisticsEntity.getFinished();
            boolean sent = bookStatisticsEntity.getSent();
            bookStatisticsRepository$insert$2.f107963l = bookStatisticsEntity;
            bookStatisticsRepository$insert$2.f107966o = 1;
            objMo101146l = bookStatisticsDao.mo101146l(fileName, timeInSeconds, readWords, progress, grade, clicks, finished, sent, bookStatisticsRepository$insert$2);
            if (objMo101146l == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsEntity = (BookStatisticsEntity) bookStatisticsRepository$insert$2.f107963l;
            ResultKt.m150695b(objMo101146l);
        }
        bookStatisticsEntity.m101747z(Boxing.m151438f(((Number) objMo101146l).longValue()));
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m101561n(BookEntity bookEntity, Continuation continuation) {
        BookStatisticsRepository$isRead$1 bookStatisticsRepository$isRead$1;
        if (continuation instanceof BookStatisticsRepository$isRead$1) {
            bookStatisticsRepository$isRead$1 = (BookStatisticsRepository$isRead$1) continuation;
            int i3 = bookStatisticsRepository$isRead$1.f107970o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsRepository$isRead$1.f107970o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsRepository$isRead$1 = new BookStatisticsRepository$isRead$1(this, continuation);
            }
        } else {
            bookStatisticsRepository$isRead$1 = new BookStatisticsRepository$isRead$1(this, continuation);
        }
        Object objM101557j = bookStatisticsRepository$isRead$1.f107968m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsRepository$isRead$1.f107970o;
        if (i4 == 0) {
            ResultKt.m150695b(objM101557j);
            String filename = bookEntity.getFilename();
            bookStatisticsRepository$isRead$1.f107967l = bookEntity;
            bookStatisticsRepository$isRead$1.f107970o = 1;
            objM101557j = m101557j(filename, bookStatisticsRepository$isRead$1);
            if (objM101557j == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookEntity = (BookEntity) bookStatisticsRepository$isRead$1.f107967l;
            ResultKt.m150695b(objM101557j);
        }
        BookStatisticsEntity bookStatisticsEntity = (BookStatisticsEntity) objM101557j;
        BookConfig bookConfigM101703f = bookEntity.m101703f();
        if (bookConfigM101703f.m108833g() == 0) {
            return Boxing.m151433a(false);
        }
        return Boxing.m151433a(bookStatisticsEntity.getReadWords() >= bookConfigM101703f.m108833g());
    }

    /* JADX INFO: renamed from: p */
    public final Object m101562p(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        BookStatisticsDao bookStatisticsDao = this.dao;
        Long l2 = bookStatisticsEntity.get_id();
        Intrinsics.m151741g(l2);
        Object objMo101145k = bookStatisticsDao.mo101145k(l2.longValue(), bookStatisticsEntity.getFileName(), bookStatisticsEntity.getTimeInSeconds(), bookStatisticsEntity.getReadWords(), bookStatisticsEntity.getProgress(), bookStatisticsEntity.getGrade(), bookStatisticsEntity.getClicks(), bookStatisticsEntity.getFinished(), bookStatisticsEntity.getSent(), continuation);
        return objMo101145k == IntrinsicsKt.m151432f() ? objMo101145k : Unit.f175455a;
    }
}
