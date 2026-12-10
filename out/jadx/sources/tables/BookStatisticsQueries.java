package tables;

import androidx.core.app.NotificationCompat;
import app.cash.sqldelight.ExecutableQuery;
import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13474fc;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jê\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0007*\u00020\u00062Ê\u0001\u0010\u0016\u001aÅ\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017¢\u0006\u0004\b\u001b\u0010\u001cJB\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0007*\u00020\u00062#\u0010\u0016\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0017¢\u0006\u0004\b\"\u0010\u001cJò\u0001\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010#\u001a\u00020\r2Ê\u0001\u0010\u0016\u001aÅ\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\u0006\u0010#\u001a\u00020\r¢\u0006\u0004\b&\u0010'Jê\u0001\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0007*\u00020\u00062Ê\u0001\u0010\u0016\u001aÅ\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b(\u0010\u0019J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017¢\u0006\u0004\b)\u0010\u001cJ\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b*\u0010\u001cJê\u0001\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\b\b\u0000\u0010\u0007*\u00020\u00062Ê\u0001\u0010\u0016\u001aÅ\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b+\u0010\u0019J\u0013\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017¢\u0006\u0004\b,\u0010\u001cJ\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0-¢\u0006\u0004\b.\u0010/J\u0018\u00101\u001a\u0002002\u0006\u0010#\u001a\u00020\rH\u0086@¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u0002002\u0006\u0010#\u001a\u00020\rH\u0086@¢\u0006\u0004\b3\u00102J\u0010\u00104\u001a\u000200H\u0086@¢\u0006\u0004\b4\u00105JP\u00106\u001a\u0002002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0086@¢\u0006\u0004\b6\u00107JX\u0010:\u001a\u0002002\u0006\u00108\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0086@¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u0002002\u0006\u00109\u001a\u00020\tH\u0086@¢\u0006\u0004\b<\u0010=¨\u0006?"}, m150671d2 = {"Ltables/BookStatisticsQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function9;", "", "Lkotlin/ParameterName;", "name", BaseEntity.f107935ID, "", DownloadModel.FILE_NAME, "time", "read_words", NotificationCompat.CATEGORY_PROGRESS, "grade", "clicks", "finished", "sent", "mapper", "Lapp/cash/sqldelight/Query;", "t0", "(Lkotlin/jvm/functions/Function9;)Lapp/cash/sqldelight/Query;", "Ltables/Book_statistics;", "s0", "()Lapp/cash/sqldelight/Query;", "Lkotlin/Function1;", "SUM", "f0", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/Query;", "Ltables/GetAllTime;", "e0", "filename", "p0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function9;)Lapp/cash/sqldelight/Query;", "o0", "(Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "b0", "a0", "m0", "j0", "i0", "Lapp/cash/sqldelight/ExecutableQuery;", "z0", "()Lapp/cash/sqldelight/ExecutableQuery;", "", "X", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "V", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w0", "(Ljava/lang/String;JJJJJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13474fc.c.f100190b, "id", "B0", "(Ljava/lang/String;JJJJJJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetStatisticsQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookStatisticsQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/BookStatisticsQueries$GetStatisticsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "filename", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/BookStatisticsQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getFilename", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetStatisticsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String filename;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BookStatisticsQueries f194757c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetStatisticsQuery(BookStatisticsQueries bookStatisticsQueries, String filename, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(filename, "filename");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194757c = bookStatisticsQueries;
            this.filename = filename;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167553i(GetStatisticsQuery getStatisticsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getStatisticsQuery.filename);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194757c.getDriver().mo42649q0(-570563446, "SELECT `book_statistics`.`_id`, `book_statistics`.`file_name`, `book_statistics`.`time`, `book_statistics`.`read_words`, `book_statistics`.`progress`, `book_statistics`.`grade`, `book_statistics`.`clicks`, `book_statistics`.`finished`, `book_statistics`.`sent` FROM book_statistics WHERE file_name = ? LIMIT 1", mapper, 1, new Function1() { // from class: tables.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookStatisticsQueries.GetStatisticsQuery.m167553i(this.f195244b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194757c.getDriver().mo42646U1(new String[]{"book_statistics"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194757c.getDriver().mo42651v1(new String[]{"book_statistics"}, listener);
        }

        public String toString() {
            return "BookStatistics.sq:getStatistics";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookStatisticsQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final long m167488A0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final Unit m167491C0(String str, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42653c(1, Long.valueOf(j3));
        execute.mo42653c(2, Long.valueOf(j4));
        execute.mo42653c(3, Long.valueOf(j5));
        execute.mo42653c(4, Long.valueOf(j6));
        execute.mo42653c(5, Long.valueOf(j7));
        execute.mo42653c(6, Long.valueOf(j8));
        execute.mo42653c(7, Long.valueOf(j9));
        execute.mo42653c(8, Long.valueOf(j10));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final Unit m167493D0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m167505Q(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m167506R(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final Unit m167507T(long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m167508U(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m167509W(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m167510Y(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m167511Z(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Object m167512c0(Function9 function9, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        Long l3 = cursor.getLong(2);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(3);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.m151741g(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.m151741g(l6);
        Long l7 = cursor.getLong(6);
        Intrinsics.m151741g(l7);
        Long l8 = cursor.getLong(7);
        Intrinsics.m151741g(l8);
        Long l9 = cursor.getLong(8);
        Intrinsics.m151741g(l9);
        return function9.mo16470N(l2, string, l3, l4, l5, l6, l7, l8, l9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final Book_statistics m167513d0(long j3, String file_name, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        Intrinsics.m151744j(file_name, "file_name");
        return new Book_statistics(j3, file_name, j4, j5, j6, j7, j8, j9, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Object m167514g0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final GetAllTime m167515h0(Long l2) {
        return new GetAllTime(l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final Book_statistics m167516k0(long j3, String file_name, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        Intrinsics.m151744j(file_name, "file_name");
        return new Book_statistics(j3, file_name, j4, j5, j6, j7, j8, j9, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final Object m167517l0(Function9 function9, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        Long l3 = cursor.getLong(2);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(3);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.m151741g(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.m151741g(l6);
        Long l7 = cursor.getLong(6);
        Intrinsics.m151741g(l7);
        Long l8 = cursor.getLong(7);
        Intrinsics.m151741g(l8);
        Long l9 = cursor.getLong(8);
        Intrinsics.m151741g(l9);
        return function9.mo16470N(l2, string, l3, l4, l5, l6, l7, l8, l9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final String m167518n0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Object m167519q0(Function9 function9, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        Long l3 = cursor.getLong(2);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(3);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.m151741g(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.m151741g(l6);
        Long l7 = cursor.getLong(6);
        Intrinsics.m151741g(l7);
        Long l8 = cursor.getLong(7);
        Intrinsics.m151741g(l8);
        Long l9 = cursor.getLong(8);
        Intrinsics.m151741g(l9);
        return function9.mo16470N(l2, string, l3, l4, l5, l6, l7, l8, l9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Book_statistics m167521r0(long j3, String file_name, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        Intrinsics.m151744j(file_name, "file_name");
        return new Book_statistics(j3, file_name, j4, j5, j6, j7, j8, j9, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final Object m167525u0(Function9 function9, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        Long l3 = cursor.getLong(2);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(3);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(4);
        Intrinsics.m151741g(l5);
        Long l6 = cursor.getLong(5);
        Intrinsics.m151741g(l6);
        Long l7 = cursor.getLong(6);
        Intrinsics.m151741g(l7);
        Long l8 = cursor.getLong(7);
        Intrinsics.m151741g(l8);
        Long l9 = cursor.getLong(8);
        Intrinsics.m151741g(l9);
        return function9.mo16470N(l2, string, l3, l4, l5, l6, l7, l8, l9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Book_statistics m167527v0(long j3, String file_name, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        Intrinsics.m151744j(file_name, "file_name");
        return new Book_statistics(j3, file_name, j4, j5, j6, j7, j8, j9, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final Unit m167530x0(String str, long j3, long j4, long j5, long j6, long j7, long j8, long j9, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42653c(1, Long.valueOf(j3));
        execute.mo42653c(2, Long.valueOf(j4));
        execute.mo42653c(3, Long.valueOf(j5));
        execute.mo42653c(4, Long.valueOf(j6));
        execute.mo42653c(5, Long.valueOf(j7));
        execute.mo42653c(6, Long.valueOf(j8));
        execute.mo42653c(7, Long.valueOf(j9));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final Unit m167532y0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("book_statistics");
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: B0 */
    public final Object m167534B0(final String str, final long j3, final long j4, final long j5, final long j6, final long j7, final long j8, final long j9, final long j10, Continuation continuation) {
        BookStatisticsQueries$update$1 bookStatisticsQueries$update$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$update$1) {
            bookStatisticsQueries$update$1 = (BookStatisticsQueries$update$1) continuation;
            int i3 = bookStatisticsQueries$update$1.f194781o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$update$1.f194781o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$update$1 = new BookStatisticsQueries$update$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$update$1 = new BookStatisticsQueries$update$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$update$1.f194779m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$update$1.f194781o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1501017480), "UPDATE book_statistics SET file_name = ?, time = ?, read_words = ?, progress = ?, grade = ?, clicks = ?, finished = ?, sent = ? WHERE _id = ?", 9, new Function1() { // from class: tables.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BookStatisticsQueries.m167491C0(str, j3, j4, j5, j6, j7, j8, j9, j10, (SqlPreparedStatement) obj2);
                }
            });
            bookStatisticsQueries$update$1.f194778l = this;
            bookStatisticsQueries$update$1.f194781o = 1;
            if (queryResultMo42647V1.mo42628d(bookStatisticsQueries$update$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$update$1.f194778l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(-1501017480, new Function1() { // from class: tables.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167493D0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P */
    public final Object m167535P(final String str, Continuation continuation) {
        BookStatisticsQueries$decrementReadWords$1 bookStatisticsQueries$decrementReadWords$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$decrementReadWords$1) {
            bookStatisticsQueries$decrementReadWords$1 = (BookStatisticsQueries$decrementReadWords$1) continuation;
            int i3 = bookStatisticsQueries$decrementReadWords$1.f194761o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$decrementReadWords$1.f194761o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$decrementReadWords$1 = new BookStatisticsQueries$decrementReadWords$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$decrementReadWords$1 = new BookStatisticsQueries$decrementReadWords$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$decrementReadWords$1.f194759m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$decrementReadWords$1.f194761o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(2050304655), "UPDATE book_statistics SET read_words = read_words - 15 WHERE file_name = ?", 1, new Function1() { // from class: tables.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BookStatisticsQueries.m167505Q(str, (SqlPreparedStatement) obj2);
                }
            });
            bookStatisticsQueries$decrementReadWords$1.f194758l = this;
            bookStatisticsQueries$decrementReadWords$1.f194761o = 1;
            if (queryResultMo42647V1.mo42628d(bookStatisticsQueries$decrementReadWords$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$decrementReadWords$1.f194758l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(2050304655, new Function1() { // from class: tables.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167506R((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: S */
    public final Object m167536S(final long j3, Continuation continuation) {
        BookStatisticsQueries$delete$1 bookStatisticsQueries$delete$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$delete$1) {
            bookStatisticsQueries$delete$1 = (BookStatisticsQueries$delete$1) continuation;
            int i3 = bookStatisticsQueries$delete$1.f194765o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$delete$1.f194765o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$delete$1 = new BookStatisticsQueries$delete$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$delete$1 = new BookStatisticsQueries$delete$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$delete$1.f194763m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$delete$1.f194765o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1997629606), "DELETE FROM book_statistics WHERE _id = ?", 1, new Function1() { // from class: tables.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BookStatisticsQueries.m167507T(j3, (SqlPreparedStatement) obj2);
                }
            });
            bookStatisticsQueries$delete$1.f194762l = this;
            bookStatisticsQueries$delete$1.f194765o = 1;
            if (queryResultMo42647V1.mo42628d(bookStatisticsQueries$delete$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$delete$1.f194762l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(-1997629606, new Function1() { // from class: tables.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167508U((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: V */
    public final Object m167537V(Continuation continuation) {
        BookStatisticsQueries$deleteAll$1 bookStatisticsQueries$deleteAll$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$deleteAll$1) {
            bookStatisticsQueries$deleteAll$1 = (BookStatisticsQueries$deleteAll$1) continuation;
            int i3 = bookStatisticsQueries$deleteAll$1.f194769o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$deleteAll$1.f194769o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$deleteAll$1 = new BookStatisticsQueries$deleteAll$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$deleteAll$1 = new BookStatisticsQueries$deleteAll$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$deleteAll$1.f194767m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$deleteAll$1.f194769o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(-316673049), "DELETE FROM book_statistics", 0, null, 8, null);
            bookStatisticsQueries$deleteAll$1.f194766l = this;
            bookStatisticsQueries$deleteAll$1.f194769o = 1;
            if (queryResultM42652a.mo42628d(bookStatisticsQueries$deleteAll$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$deleteAll$1.f194766l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(-316673049, new Function1() { // from class: tables.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167509W((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: X */
    public final Object m167538X(final String str, Continuation continuation) {
        BookStatisticsQueries$finishBook$1 bookStatisticsQueries$finishBook$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$finishBook$1) {
            bookStatisticsQueries$finishBook$1 = (BookStatisticsQueries$finishBook$1) continuation;
            int i3 = bookStatisticsQueries$finishBook$1.f194773o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$finishBook$1.f194773o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$finishBook$1 = new BookStatisticsQueries$finishBook$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$finishBook$1 = new BookStatisticsQueries$finishBook$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$finishBook$1.f194771m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$finishBook$1.f194773o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1839965109), "UPDATE book_statistics SET finished = 1 WHERE file_name = ?", 1, new Function1() { // from class: tables.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BookStatisticsQueries.m167510Y(str, (SqlPreparedStatement) obj2);
                }
            });
            bookStatisticsQueries$finishBook$1.f194770l = this;
            bookStatisticsQueries$finishBook$1.f194773o = 1;
            if (queryResultMo42647V1.mo42628d(bookStatisticsQueries$finishBook$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$finishBook$1.f194770l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(-1839965109, new Function1() { // from class: tables.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167511Z((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: a0 */
    public final Query m167539a0() {
        return m167540b0(new Function9() { // from class: tables.b
            @Override // kotlin.jvm.functions.Function9
            /* JADX INFO: renamed from: N */
            public final Object mo16470N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                return BookStatisticsQueries.m167513d0(((Long) obj).longValue(), (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), ((Long) obj7).longValue(), ((Long) obj8).longValue(), ((Long) obj9).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final Query m167540b0(final Function9 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(-1911538662, new String[]{"book_statistics"}, getDriver(), "BookStatistics.sq", "getAll", "SELECT `book_statistics`.`_id`, `book_statistics`.`file_name`, `book_statistics`.`time`, `book_statistics`.`read_words`, `book_statistics`.`progress`, `book_statistics`.`grade`, `book_statistics`.`clicks`, `book_statistics`.`finished`, `book_statistics`.`sent` FROM book_statistics", new Function1() { // from class: tables.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167512c0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    public final Query m167541e0() {
        return m167542f0(new Function1() { // from class: tables.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167515h0((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    public final Query m167542f0(final Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1428710919, new String[]{"book_statistics"}, getDriver(), "BookStatistics.sq", "getAllTime", "SELECT SUM(time) FROM book_statistics", new Function1() { // from class: tables.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167514g0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    public final Query m167543i0() {
        return m167544j0(new Function9() { // from class: tables.t
            @Override // kotlin.jvm.functions.Function9
            /* JADX INFO: renamed from: N */
            public final Object mo16470N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                return BookStatisticsQueries.m167516k0(((Long) obj).longValue(), (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), ((Long) obj7).longValue(), ((Long) obj8).longValue(), ((Long) obj9).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final Query m167544j0(final Function9 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1008380049, new String[]{"book_statistics"}, getDriver(), "BookStatistics.sq", "getFinishedBooks", "SELECT `book_statistics`.`_id`, `book_statistics`.`file_name`, `book_statistics`.`time`, `book_statistics`.`read_words`, `book_statistics`.`progress`, `book_statistics`.`grade`, `book_statistics`.`clicks`, `book_statistics`.`finished`, `book_statistics`.`sent` FROM book_statistics WHERE finished = 1", new Function1() { // from class: tables.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167517l0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    public final Query m167545m0() {
        return QueryKt.m42591b(2030078363, new String[]{"book_statistics"}, getDriver(), "BookStatistics.sq", "getFinishedBooksFileNames", "SELECT file_name FROM book_statistics WHERE finished = 1", new Function1() { // from class: tables.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167518n0((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: o0 */
    public final Query m167546o0(String filename) {
        Intrinsics.m151744j(filename, "filename");
        return m167547p0(filename, new Function9() { // from class: tables.u
            @Override // kotlin.jvm.functions.Function9
            /* JADX INFO: renamed from: N */
            public final Object mo16470N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                return BookStatisticsQueries.m167521r0(((Long) obj).longValue(), (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), ((Long) obj7).longValue(), ((Long) obj8).longValue(), ((Long) obj9).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public final Query m167547p0(String filename, final Function9 mapper) {
        Intrinsics.m151744j(filename, "filename");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetStatisticsQuery(this, filename, new Function1() { // from class: tables.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167519q0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final Query m167548s0() {
        return m167549t0(new Function9() { // from class: tables.a
            @Override // kotlin.jvm.functions.Function9
            /* JADX INFO: renamed from: N */
            public final Object mo16470N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                return BookStatisticsQueries.m167527v0(((Long) obj).longValue(), (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), ((Long) obj7).longValue(), ((Long) obj8).longValue(), ((Long) obj9).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    public final Query m167549t0(final Function9 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1769741947, new String[]{"book_statistics"}, getDriver(), "BookStatistics.sq", "getStatisticsForSending", "SELECT `book_statistics`.`_id`, `book_statistics`.`file_name`, `book_statistics`.`time`, `book_statistics`.`read_words`, `book_statistics`.`progress`, `book_statistics`.`grade`, `book_statistics`.`clicks`, `book_statistics`.`finished`, `book_statistics`.`sent` FROM book_statistics WHERE time != 0 AND sent = 0 AND finished = 1 AND (file_name LIKE '%.sb%' OR file_name LIKE '%.fb2' OR file_name LIKE '%.epub')", new Function1() { // from class: tables.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookStatisticsQueries.m167525u0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: w0 */
    public final Object m167550w0(final String str, final long j3, final long j4, final long j5, final long j6, final long j7, final long j8, final long j9, Continuation continuation) {
        BookStatisticsQueries$insert$1 bookStatisticsQueries$insert$1;
        BookStatisticsQueries bookStatisticsQueries;
        if (continuation instanceof BookStatisticsQueries$insert$1) {
            bookStatisticsQueries$insert$1 = (BookStatisticsQueries$insert$1) continuation;
            int i3 = bookStatisticsQueries$insert$1.f194777o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookStatisticsQueries$insert$1.f194777o = i3 - Integer.MIN_VALUE;
            } else {
                bookStatisticsQueries$insert$1 = new BookStatisticsQueries$insert$1(this, continuation);
            }
        } else {
            bookStatisticsQueries$insert$1 = new BookStatisticsQueries$insert$1(this, continuation);
        }
        Object obj = bookStatisticsQueries$insert$1.f194775m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookStatisticsQueries$insert$1.f194777o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1845963672), "INSERT INTO book_statistics (file_name, time, read_words, progress, grade, clicks, finished, sent) VALUES (?, ?, ?, ?, ?, ?, ?, ?)", 8, new Function1() { // from class: tables.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BookStatisticsQueries.m167530x0(str, j3, j4, j5, j6, j7, j8, j9, (SqlPreparedStatement) obj2);
                }
            });
            bookStatisticsQueries$insert$1.f194774l = this;
            bookStatisticsQueries$insert$1.f194777o = 1;
            if (queryResultMo42647V1.mo42628d(bookStatisticsQueries$insert$1) == objF) {
                return objF;
            }
            bookStatisticsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bookStatisticsQueries = (BookStatisticsQueries) bookStatisticsQueries$insert$1.f194774l;
            ResultKt.m150695b(obj);
        }
        bookStatisticsQueries.m42578n(-1845963672, new Function1() { // from class: tables.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookStatisticsQueries.m167532y0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: z0 */
    public final ExecutableQuery m167551z0() {
        return QueryKt.m42590a(-1699811337, getDriver(), "BookStatistics.sq", "lastInsertRowid", "SELECT last_insert_rowid()", new Function1() { // from class: tables.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(BookStatisticsQueries.m167488A0((SqlCursor) obj));
            }
        });
    }
}
