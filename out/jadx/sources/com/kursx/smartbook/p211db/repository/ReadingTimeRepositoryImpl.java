package com.kursx.smartbook.p211db.repository;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.json.C13832nb;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.table.ReadingTimeEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.ReadingTimeDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import tables.Reading_time_v2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J@\u0010 \u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b \u0010!J8\u0010\"\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\"\u0010#J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%2\u0006\u0010$\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0004\b(\u0010\u0018J\u0010\u0010)\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b,\u0010'J\u0018\u0010-\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b-\u0010'J \u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u001303j\b\u0012\u0004\u0012\u00020\u0013`4H\u0016¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b7\u0010\u0018J(\u00108\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b:\u0010'J\u0018\u0010;\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b;\u0010'J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010=J\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020>0%2\u0006\u0010\u001d\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b?\u0010'J\u0015\u0010B\u001a\u00020>2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020>0%2\u0006\u0010D\u001a\u00020\u0013H\u0096@¢\u0006\u0004\bE\u0010'J\u0010\u0010F\u001a\u00020\u0016H\u0096@¢\u0006\u0004\bF\u0010\u0018J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110GH\u0096@¢\u0006\u0004\bH\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010L¨\u0006M"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/ReadingTimeRepositoryImpl;", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "readingTimeDao", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/database/dao/ReadingTimeDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/prefs/Preferences;)V", "Ltables/Reading_time_v2;", "readingTime", "Lcom/kursx/smartbook/db/table/ReadingTimeEntity;", "x", "(Ltables/Reading_time_v2;)Lcom/kursx/smartbook/db/table/ReadingTimeEntity;", "", "id", "", "f", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "book", "translation", "seconds", "clicks", "date", "", "sent", "t", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateTo", "", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "i", C13832nb.f102296q, "()I", "m", "s", "bookNameId", "o", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "r", "()Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "u", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "()V", "Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "v", "Landroid/database/Cursor;", "cursor", "y", "(Landroid/database/Cursor;)Lcom/kursx/smartbook/shared/dto/ReadingTimeDto;", "like", "c", "e", "", "h", "Landroid/database/sqlite/SQLiteDatabase;", "Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "Lcom/kursx/smartbook/prefs/Preferences;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReadingTimeRepositoryImpl implements ReadingTimeRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReadingTimeDao readingTimeDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    public ReadingTimeRepositoryImpl(SQLiteDatabase database, ReadingTimeDao readingTimeDao, BookStatisticsRepository bookStatisticsRepository, Preferences prefs) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(readingTimeDao, "readingTimeDao");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(prefs, "prefs");
        this.database = database;
        this.readingTimeDao = readingTimeDao;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.prefs = prefs;
    }

    /* JADX INFO: renamed from: x */
    private final ReadingTimeEntity m101618x(Reading_time_v2 readingTime) {
        ReadingTimeEntity readingTimeEntity = new ReadingTimeEntity(readingTime.getBook(), readingTime.getTranslation(), (int) readingTime.getSeconds(), (int) readingTime.getClicks(), readingTime.getDay(), readingTime.getSent() == 1);
        readingTimeEntity.setId((int) readingTime.get_id());
        return readingTimeEntity;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: a */
    public Object mo101595a(String str, Continuation continuation) {
        return this.readingTimeDao.mo101192a(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: b */
    public Object mo101596b(Continuation continuation) {
        ReadingTimeRepositoryImpl$getAllTime$1 readingTimeRepositoryImpl$getAllTime$1;
        DateTime dateTime;
        if (continuation instanceof ReadingTimeRepositoryImpl$getAllTime$1) {
            readingTimeRepositoryImpl$getAllTime$1 = (ReadingTimeRepositoryImpl$getAllTime$1) continuation;
            int i3 = readingTimeRepositoryImpl$getAllTime$1.f108040o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getAllTime$1.f108040o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getAllTime$1 = new ReadingTimeRepositoryImpl$getAllTime$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getAllTime$1 = new ReadingTimeRepositoryImpl$getAllTime$1(this, continuation);
        }
        Object obj = readingTimeRepositoryImpl$getAllTime$1.f108038m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeRepositoryImpl$getAllTime$1.f108040o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            DateTime dateTime2 = DateTime.f117260a;
            readingTimeRepositoryImpl$getAllTime$1.f108037l = dateTime2;
            readingTimeRepositoryImpl$getAllTime$1.f108040o = 1;
            Object objMo101603i = mo101603i(readingTimeRepositoryImpl$getAllTime$1);
            if (objMo101603i == objF) {
                return objF;
            }
            dateTime = dateTime2;
            obj = objMo101603i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dateTime = (DateTime) readingTimeRepositoryImpl$getAllTime$1.f108037l;
            ResultKt.m150695b(obj);
        }
        return dateTime.m108203c(((Number) obj).longValue() * 1000);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: c */
    public Object mo101597c(String str, Continuation continuation) {
        ReadingTimeRepositoryImpl$getByLike$1 readingTimeRepositoryImpl$getByLike$1;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        Collection collection;
        if (continuation instanceof ReadingTimeRepositoryImpl$getByLike$1) {
            readingTimeRepositoryImpl$getByLike$1 = (ReadingTimeRepositoryImpl$getByLike$1) continuation;
            int i3 = readingTimeRepositoryImpl$getByLike$1.f108055p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getByLike$1.f108055p = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getByLike$1 = new ReadingTimeRepositoryImpl$getByLike$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getByLike$1 = new ReadingTimeRepositoryImpl$getByLike$1(this, continuation);
        }
        Object obj = readingTimeRepositoryImpl$getByLike$1.f108053n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeRepositoryImpl$getByLike$1.f108055p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            ArrayList arrayList = new ArrayList();
            Cursor cursorRawQuery = this.database.rawQuery("SELECT * FROM daytime WHERE date LIKE '" + str + "'", null);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        Intrinsics.m151741g(cursorRawQuery);
                        arrayList.add(m101619y(cursorRawQuery));
                    } while (cursorRawQuery.moveToNext());
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(cursorRawQuery, null);
                ReadingTimeDao readingTimeDao = this.readingTimeDao;
                readingTimeRepositoryImpl$getByLike$1.f108051l = this;
                readingTimeRepositoryImpl$getByLike$1.f108052m = arrayList;
                readingTimeRepositoryImpl$getByLike$1.f108055p = 1;
                Object objMo101193c = readingTimeDao.mo101193c(str, readingTimeRepositoryImpl$getByLike$1);
                if (objMo101193c == objF) {
                    return objF;
                }
                readingTimeRepositoryImpl = this;
                obj = objMo101193c;
                collection = arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorRawQuery, th);
                    throw th2;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) readingTimeRepositoryImpl$getByLike$1.f108052m;
            readingTimeRepositoryImpl = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$getByLike$1.f108051l;
            ResultKt.m150695b(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(readingTimeRepositoryImpl.m101618x((Reading_time_v2) it.next()));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ReadingTimeEntity) it2.next()).m101783a());
        }
        return CollectionsKt.m151106T0(collection, arrayList3);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: d */
    public Object mo101598d(Continuation continuation) {
        Object objMo101194d = this.readingTimeDao.mo101194d(continuation);
        return objMo101194d == IntrinsicsKt.m151432f() ? objMo101194d : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: e */
    public Object mo101599e(Continuation continuation) {
        Object objMo101195e = this.readingTimeDao.mo101195e(continuation);
        return objMo101195e == IntrinsicsKt.m151432f() ? objMo101195e : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: f */
    public Object mo101600f(int i3, Continuation continuation) {
        return this.readingTimeDao.mo101196f(i3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: g */
    public Object mo101601g(String str, Continuation continuation) {
        ReadingTimeRepositoryImpl$getSynchronizationData$1 readingTimeRepositoryImpl$getSynchronizationData$1;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        if (continuation instanceof ReadingTimeRepositoryImpl$getSynchronizationData$1) {
            readingTimeRepositoryImpl$getSynchronizationData$1 = (ReadingTimeRepositoryImpl$getSynchronizationData$1) continuation;
            int i3 = readingTimeRepositoryImpl$getSynchronizationData$1.f108059o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getSynchronizationData$1.f108059o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getSynchronizationData$1 = new ReadingTimeRepositoryImpl$getSynchronizationData$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getSynchronizationData$1 = new ReadingTimeRepositoryImpl$getSynchronizationData$1(this, continuation);
        }
        Object objMo101197g = readingTimeRepositoryImpl$getSynchronizationData$1.f108057m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeRepositoryImpl$getSynchronizationData$1.f108059o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101197g);
            ReadingTimeDao readingTimeDao = this.readingTimeDao;
            readingTimeRepositoryImpl$getSynchronizationData$1.f108056l = this;
            readingTimeRepositoryImpl$getSynchronizationData$1.f108059o = 1;
            objMo101197g = readingTimeDao.mo101197g(str, readingTimeRepositoryImpl$getSynchronizationData$1);
            if (objMo101197g == objF) {
                return objF;
            }
            readingTimeRepositoryImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeRepositoryImpl = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$getSynchronizationData$1.f108056l;
            ResultKt.m150695b(objMo101197g);
        }
        Iterable iterable = (Iterable) objMo101197g;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(readingTimeRepositoryImpl.m101618x((Reading_time_v2) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: h */
    public Object mo101602h(Continuation continuation) {
        ReadingTimeRepositoryImpl$getYearsWithData$1 readingTimeRepositoryImpl$getYearsWithData$1;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        if (continuation instanceof ReadingTimeRepositoryImpl$getYearsWithData$1) {
            readingTimeRepositoryImpl$getYearsWithData$1 = (ReadingTimeRepositoryImpl$getYearsWithData$1) continuation;
            int i3 = readingTimeRepositoryImpl$getYearsWithData$1.f108063o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getYearsWithData$1.f108063o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getYearsWithData$1 = new ReadingTimeRepositoryImpl$getYearsWithData$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getYearsWithData$1 = new ReadingTimeRepositoryImpl$getYearsWithData$1(this, continuation);
        }
        Object objMo101198h = readingTimeRepositoryImpl$getYearsWithData$1.f108061m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeRepositoryImpl$getYearsWithData$1.f108063o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101198h);
            ReadingTimeDao readingTimeDao = this.readingTimeDao;
            readingTimeRepositoryImpl$getYearsWithData$1.f108060l = this;
            readingTimeRepositoryImpl$getYearsWithData$1.f108063o = 1;
            objMo101198h = readingTimeDao.mo101198h(readingTimeRepositoryImpl$getYearsWithData$1);
            if (objMo101198h == objF) {
                return objF;
            }
            readingTimeRepositoryImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeRepositoryImpl = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$getYearsWithData$1.f108060l;
            ResultKt.m150695b(objMo101198h);
        }
        List listR1 = CollectionsKt.m151143r1((Collection) objMo101198h);
        Cursor cursorRawQuery = readingTimeRepositoryImpl.database.rawQuery("SELECT DISTINCT(SUBSTR(date, 0, 5)) FROM daytime", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                String string = cursorRawQuery.getString(0);
                Intrinsics.m151743i(string, "getString(...)");
                listR1.add(string);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        Set setT1 = CollectionsKt.m151147t1(listR1);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setT1, 10));
        Iterator it = setT1.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.m151437e(Integer.parseInt((String) it.next())));
        }
        return CollectionsKt.m151147t1(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: i */
    public Object mo101603i(Continuation continuation) {
        ReadingTimeRepositoryImpl$getAllTimeSeconds$1 readingTimeRepositoryImpl$getAllTimeSeconds$1;
        int i3;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        int i4;
        if (continuation instanceof ReadingTimeRepositoryImpl$getAllTimeSeconds$1) {
            readingTimeRepositoryImpl$getAllTimeSeconds$1 = (ReadingTimeRepositoryImpl$getAllTimeSeconds$1) continuation;
            int i5 = readingTimeRepositoryImpl$getAllTimeSeconds$1.f108045p;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getAllTimeSeconds$1.f108045p = i5 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getAllTimeSeconds$1 = new ReadingTimeRepositoryImpl$getAllTimeSeconds$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getAllTimeSeconds$1 = new ReadingTimeRepositoryImpl$getAllTimeSeconds$1(this, continuation);
        }
        Object objM101554g = readingTimeRepositoryImpl$getAllTimeSeconds$1.f108043n;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = readingTimeRepositoryImpl$getAllTimeSeconds$1.f108045p;
        if (i6 != 0) {
            if (i6 == 1) {
                i3 = readingTimeRepositoryImpl$getAllTimeSeconds$1.f108042m;
                readingTimeRepositoryImpl = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$getAllTimeSeconds$1.f108041l;
                ResultKt.m150695b(objM101554g);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = readingTimeRepositoryImpl$getAllTimeSeconds$1.f108042m;
                ResultKt.m150695b(objM101554g);
            }
            return Boxing.m151437e(i4 + ((Number) objM101554g).intValue());
        }
        ResultKt.m150695b(objM101554g);
        int i7 = 0;
        try {
            Cursor cursorRawQuery = this.database.rawQuery("SELECT sum(time) FROM daytime WHERE sent = 0", null);
            if (cursorRawQuery.moveToFirst()) {
                int iIntValue = 0;
                do {
                    try {
                        Intrinsics.m151741g(cursorRawQuery);
                        Integer numM151437e = cursorRawQuery.isNull(0) ? null : Boxing.m151437e(cursorRawQuery.getInt(0));
                        if (numM151437e != null) {
                            iIntValue = (int) (((long) numM151437e.intValue()) / ((long) 1000));
                        }
                    } catch (SQLiteException unused) {
                        i7 = iIntValue;
                    }
                } while (cursorRawQuery.moveToNext());
                i7 = iIntValue;
                cursorRawQuery.close();
            } else {
                cursorRawQuery.close();
            }
        } catch (SQLiteException unused2) {
        }
        i3 = i7;
        BookStatisticsRepository bookStatisticsRepository = this.bookStatisticsRepository;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108041l = this;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108042m = i3;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108045p = 1;
        objM101554g = bookStatisticsRepository.m101554g(readingTimeRepositoryImpl$getAllTimeSeconds$1);
        if (objM101554g == objF) {
            return objF;
        }
        readingTimeRepositoryImpl = this;
        int iIntValue2 = ((Number) objM101554g).intValue() + i3;
        ReadingTimeDao readingTimeDao = readingTimeRepositoryImpl.readingTimeDao;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108041l = null;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108042m = iIntValue2;
        readingTimeRepositoryImpl$getAllTimeSeconds$1.f108045p = 2;
        Object objMo101199i = readingTimeDao.mo101199i(readingTimeRepositoryImpl$getAllTimeSeconds$1);
        if (objMo101199i == objF) {
            return objF;
        }
        i4 = iIntValue2;
        objM101554g = objMo101199i;
        return Boxing.m151437e(i4 + ((Number) objM101554g).intValue());
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: j */
    public Object mo101604j(int i3, int i4, String str, String str2, String str3, Continuation continuation) {
        return this.readingTimeDao.mo101200j(i3, i4, str, str2, str3, continuation);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: k */
    public Object mo101605k(Continuation continuation) {
        return this.readingTimeDao.mo101201k(continuation);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: l */
    public void mo101606l(String book) {
        Intrinsics.m151744j(book, "book");
        String strM108212m = DateTime.f117260a.m108212m();
        this.database.execSQL("UPDATE daytime SET book = NULL AND sent = 1 WHERE book = '" + book + "' AND date != '" + strM108212m + "'");
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: m */
    public Object mo101607m(String str, Continuation continuation) {
        int i3 = 0;
        try {
            Cursor cursorRawQuery = this.database.rawQuery("SELECT sum(time) FROM daytime WHERE book = '" + str + "' AND date != '" + DateTime.f117260a.m108201a(new Date()) + "'", null);
            if (cursorRawQuery.moveToFirst()) {
                int iIntValue = 0;
                do {
                    try {
                        Intrinsics.m151741g(cursorRawQuery);
                        Integer numM151437e = cursorRawQuery.isNull(0) ? null : Boxing.m151437e(cursorRawQuery.getInt(0));
                        if (numM151437e != null) {
                            iIntValue = numM151437e.intValue() / 1000;
                        }
                    } catch (SQLiteException unused) {
                        i3 = iIntValue;
                    } catch (SQLException e3) {
                        e = e3;
                        i3 = iIntValue;
                        LoggerKt.m108356c(e, null, 2, null);
                    }
                } while (cursorRawQuery.moveToNext());
                i3 = iIntValue;
                cursorRawQuery.close();
            } else {
                cursorRawQuery.close();
            }
        } catch (SQLiteException unused2) {
        } catch (SQLException e4) {
            e = e4;
        }
        return Boxing.m151437e(i3);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: n */
    public int mo101608n() {
        try {
            String strM108212m = DateTime.f117260a.m108212m();
            Cursor cursorRawQuery = this.database.rawQuery("SELECT sum(time) FROM daytime WHERE sent = 0 AND date != '" + strM108212m + "' AND book IS NULL", null);
            if (cursorRawQuery.moveToFirst()) {
                do {
                    Intrinsics.m151741g(cursorRawQuery);
                    Integer numValueOf = cursorRawQuery.isNull(0) ? null : Integer.valueOf(cursorRawQuery.getInt(0));
                    if (numValueOf != null) {
                        cursorRawQuery.close();
                        return (int) (((long) numValueOf.intValue()) / ((long) 1000));
                    }
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
        return 0;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: o */
    public Object mo101609o(String str, String str2, Continuation continuation) {
        return this.readingTimeDao.mo101203m(str, str2, continuation);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: p */
    public Object mo101610p(String str, Continuation continuation) {
        this.database.execSQL("UPDATE daytime SET book = NULL WHERE book = '" + str + "'");
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: q */
    public void mo101611q() {
        String strM108212m = DateTime.f117260a.m108212m();
        this.database.execSQL("UPDATE daytime SET sent = 1 WHERE date != '" + strM108212m + "' AND book = NULL");
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: r */
    public ArrayList mo101612r() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = this.database.rawQuery("SELECT DISTINCT(book) FROM daytime WHERE book IS NOT NULL", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                arrayList.add(cursorRawQuery.getString(0));
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: s */
    public Object mo101613s(String str, Continuation continuation) {
        return this.readingTimeDao.mo101202l(str, continuation);
    }

    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: t */
    public Object mo101614t(String str, String str2, int i3, int i4, String str3, boolean z2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ReadingTimeRepositoryImpl$insert$2(this, str, str2, i3, i4, str3, z2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:35:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: u */
    public Object mo101615u(int i3, int i4, String str, Continuation continuation) {
        ReadingTimeRepositoryImpl$writeTime$1 readingTimeRepositoryImpl$writeTime$1;
        String str2;
        int i5;
        int i6;
        Object objMo101204n;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        int iIntValue;
        String str3;
        int i7;
        int i8;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl2;
        int i9;
        ReadingTimeDao readingTimeDao;
        String strM104959v;
        String strM108212m;
        int i10;
        if (continuation instanceof ReadingTimeRepositoryImpl$writeTime$1) {
            readingTimeRepositoryImpl$writeTime$1 = (ReadingTimeRepositoryImpl$writeTime$1) continuation;
            int i11 = readingTimeRepositoryImpl$writeTime$1.f108079s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$writeTime$1.f108079s = i11 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$writeTime$1 = new ReadingTimeRepositoryImpl$writeTime$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$writeTime$1 = new ReadingTimeRepositoryImpl$writeTime$1(this, continuation);
        }
        Object obj = readingTimeRepositoryImpl$writeTime$1.f108077q;
        Object objF = IntrinsicsKt.m151432f();
        int i12 = readingTimeRepositoryImpl$writeTime$1.f108079s;
        if (i12 != 0) {
            if (i12 == 1) {
                int i13 = readingTimeRepositoryImpl$writeTime$1.f108075o;
                int i14 = readingTimeRepositoryImpl$writeTime$1.f108074n;
                String str4 = (String) readingTimeRepositoryImpl$writeTime$1.f108073m;
                ReadingTimeRepositoryImpl readingTimeRepositoryImpl3 = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$writeTime$1.f108072l;
                ResultKt.m150695b(obj);
                i6 = i13;
                i5 = i14;
                readingTimeRepositoryImpl = readingTimeRepositoryImpl3;
                objMo101204n = obj;
                str2 = str4;
            } else {
                if (i12 == 2) {
                    int i15 = readingTimeRepositoryImpl$writeTime$1.f108076p;
                    int i16 = readingTimeRepositoryImpl$writeTime$1.f108075o;
                    int i17 = readingTimeRepositoryImpl$writeTime$1.f108074n;
                    str3 = (String) readingTimeRepositoryImpl$writeTime$1.f108073m;
                    readingTimeRepositoryImpl2 = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$writeTime$1.f108072l;
                    ResultKt.m150695b(obj);
                    i9 = i15;
                    i8 = i16;
                    i7 = i17;
                    if (((Boolean) obj).booleanValue()) {
                        iIntValue = i9;
                    } else {
                        readingTimeDao = readingTimeRepositoryImpl2.readingTimeDao;
                        strM104959v = readingTimeRepositoryImpl2.prefs.m104959v();
                        strM108212m = DateTime.f117260a.m108212m();
                        readingTimeRepositoryImpl$writeTime$1.f108072l = null;
                        readingTimeRepositoryImpl$writeTime$1.f108073m = null;
                        readingTimeRepositoryImpl$writeTime$1.f108074n = i9;
                        readingTimeRepositoryImpl$writeTime$1.f108079s = 3;
                        if (readingTimeDao.mo101204n(i7, i8, str3, strM104959v, strM108212m, readingTimeRepositoryImpl$writeTime$1) == objF) {
                            return objF;
                        }
                        i10 = i9;
                    }
                    return Boxing.m151433a(iIntValue == 0);
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = readingTimeRepositoryImpl$writeTime$1.f108074n;
                ResultKt.m150695b(obj);
            }
            iIntValue = i10;
            return Boxing.m151433a(iIntValue == 0);
        }
        ResultKt.m150695b(obj);
        ReadingTimeDao readingTimeDao2 = this.readingTimeDao;
        String strM104959v2 = this.prefs.m104959v();
        String strM108212m2 = DateTime.f117260a.m108212m();
        readingTimeRepositoryImpl$writeTime$1.f108072l = this;
        str2 = str;
        readingTimeRepositoryImpl$writeTime$1.f108073m = str2;
        i5 = i3;
        readingTimeRepositoryImpl$writeTime$1.f108074n = i5;
        i6 = i4;
        readingTimeRepositoryImpl$writeTime$1.f108075o = i6;
        readingTimeRepositoryImpl$writeTime$1.f108079s = 1;
        objMo101204n = readingTimeDao2.mo101204n(i3, i4, str, strM104959v2, strM108212m2, readingTimeRepositoryImpl$writeTime$1);
        if (objMo101204n == objF) {
            return objF;
        }
        readingTimeRepositoryImpl = this;
        iIntValue = ((Number) objMo101204n).intValue();
        if (iIntValue == 0) {
            String strM104959v3 = readingTimeRepositoryImpl.prefs.m104959v();
            String strM108212m3 = DateTime.f117260a.m108212m();
            readingTimeRepositoryImpl$writeTime$1.f108072l = readingTimeRepositoryImpl;
            readingTimeRepositoryImpl$writeTime$1.f108073m = str2;
            readingTimeRepositoryImpl$writeTime$1.f108074n = i5;
            readingTimeRepositoryImpl$writeTime$1.f108075o = i6;
            readingTimeRepositoryImpl$writeTime$1.f108076p = iIntValue;
            readingTimeRepositoryImpl$writeTime$1.f108079s = 2;
            ReadingTimeRepositoryImpl readingTimeRepositoryImpl4 = readingTimeRepositoryImpl;
            Object objMo101614t = readingTimeRepositoryImpl.mo101614t(str2, strM104959v3, i5, i6, strM108212m3, false, readingTimeRepositoryImpl$writeTime$1);
            if (objMo101614t == objF) {
                return objF;
            }
            str3 = str2;
            obj = objMo101614t;
            i7 = i5;
            i8 = i6;
            readingTimeRepositoryImpl2 = readingTimeRepositoryImpl4;
            i9 = iIntValue;
            if (((Boolean) obj).booleanValue()) {
                readingTimeDao = readingTimeRepositoryImpl2.readingTimeDao;
                strM104959v = readingTimeRepositoryImpl2.prefs.m104959v();
                strM108212m = DateTime.f117260a.m108212m();
                readingTimeRepositoryImpl$writeTime$1.f108072l = null;
                readingTimeRepositoryImpl$writeTime$1.f108073m = null;
                readingTimeRepositoryImpl$writeTime$1.f108074n = i9;
                readingTimeRepositoryImpl$writeTime$1.f108079s = 3;
                if (readingTimeDao.mo101204n(i7, i8, str3, strM104959v, strM108212m, readingTimeRepositoryImpl$writeTime$1) == objF) {
                    return objF;
                }
                i10 = i9;
                iIntValue = i10;
            } else {
                iIntValue = i9;
            }
        }
        return Boxing.m151433a(iIntValue == 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.repository.ReadingTimeRepository
    /* JADX INFO: renamed from: v */
    public Object mo101616v(String str, Continuation continuation) {
        ReadingTimeRepositoryImpl$getBy$1 readingTimeRepositoryImpl$getBy$1;
        ReadingTimeRepositoryImpl readingTimeRepositoryImpl;
        Collection collection;
        if (continuation instanceof ReadingTimeRepositoryImpl$getBy$1) {
            readingTimeRepositoryImpl$getBy$1 = (ReadingTimeRepositoryImpl$getBy$1) continuation;
            int i3 = readingTimeRepositoryImpl$getBy$1.f108050p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeRepositoryImpl$getBy$1.f108050p = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeRepositoryImpl$getBy$1 = new ReadingTimeRepositoryImpl$getBy$1(this, continuation);
            }
        } else {
            readingTimeRepositoryImpl$getBy$1 = new ReadingTimeRepositoryImpl$getBy$1(this, continuation);
        }
        Object obj = readingTimeRepositoryImpl$getBy$1.f108048n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeRepositoryImpl$getBy$1.f108050p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            ArrayList arrayList = new ArrayList();
            Cursor cursorRawQuery = this.database.rawQuery("SELECT * FROM daytime WHERE date = '" + str + "'", null);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        Intrinsics.m151741g(cursorRawQuery);
                        arrayList.add(m101619y(cursorRawQuery));
                    } while (cursorRawQuery.moveToNext());
                }
                Unit unit = Unit.f175455a;
                CloseableKt.m151481a(cursorRawQuery, null);
                ReadingTimeDao readingTimeDao = this.readingTimeDao;
                readingTimeRepositoryImpl$getBy$1.f108046l = this;
                readingTimeRepositoryImpl$getBy$1.f108047m = arrayList;
                readingTimeRepositoryImpl$getBy$1.f108050p = 1;
                Object objMo101205o = readingTimeDao.mo101205o(str, readingTimeRepositoryImpl$getBy$1);
                if (objMo101205o == objF) {
                    return objF;
                }
                readingTimeRepositoryImpl = this;
                obj = objMo101205o;
                collection = arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursorRawQuery, th);
                    throw th2;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) readingTimeRepositoryImpl$getBy$1.f108047m;
            readingTimeRepositoryImpl = (ReadingTimeRepositoryImpl) readingTimeRepositoryImpl$getBy$1.f108046l;
            ResultKt.m150695b(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(readingTimeRepositoryImpl.m101618x((Reading_time_v2) it.next()));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ReadingTimeEntity) it2.next()).m101783a());
        }
        return CollectionsKt.m151106T0(collection, arrayList3);
    }

    /* JADX INFO: renamed from: y */
    public final ReadingTimeDto m101619y(Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        int i3 = cursor.getInt(cursor.getColumnIndex(BaseEntity.f107935ID));
        String string = cursor.getString(cursor.getColumnIndex("date"));
        Intrinsics.m151743i(string, "getString(...)");
        int columnIndex = cursor.getColumnIndex("book");
        String string2 = cursor.isNull(columnIndex) ? null : cursor.getString(columnIndex);
        if (string2 == null) {
            string2 = "";
        }
        return new ReadingTimeDto(i3, string, string2, cursor.getInt(cursor.getColumnIndex("time")) / 1000, "", 0);
    }
}
