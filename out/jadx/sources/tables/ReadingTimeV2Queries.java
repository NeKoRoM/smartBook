package tables;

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
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import tables.readingTimeV2.Clicks;
import tables.readingTimeV2.GetAllTimeSeconds;
import tables.readingTimeV2.GetBookTimeSeconds;
import tables.readingTimeV2.GetBookTimeSecondsForBook;
import tables.readingTimeV2.UpdatedAt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0007KLMNOPQB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\u0012\u0010\u0013JÈ\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2 \u0001\u0010\r\u001a\u009b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b!\u0010\"JB\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b$\u0010\u0010J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u000e¢\u0006\u0004\b&\u0010\u0013JJ\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b*\u0010\"JR\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u000e2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b.\u0010/JJ\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b0\u0010(J\u001b\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000e2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b2\u0010\"JÈ\u0001\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\t2 \u0001\u0010\r\u001a\u009b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b3\u0010\u001fJ\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b4\u0010\"J\u001b\u00106\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u00105\u001a\u00020\u0018¢\u0006\u0004\b6\u00107JÈ\u0001\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u00108\u001a\u00020\t2 \u0001\u0010\r\u001a\u009b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b9\u0010\u001fJ\u001b\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u00108\u001a\u00020\t¢\u0006\u0004\b:\u0010\"J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b;\u0010\u0013J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020?H\u0086@¢\u0006\u0004\b@\u0010AJ\u0018\u0010B\u001a\u00020?2\u0006\u00105\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bB\u0010CJ8\u0010E\u001a\u00020?2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010D\u001a\u00020\tH\u0086@¢\u0006\u0004\bE\u0010FJ8\u0010G\u001a\u00020?2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0086@¢\u0006\u0004\bG\u0010FJ\u0010\u0010H\u001a\u00020?H\u0086@¢\u0006\u0004\bH\u0010AJ@\u0010I\u001a\u00020?2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bI\u0010J¨\u0006R"}, m150671d2 = {"Ltables/ReadingTimeV2Queries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "MAX", "mapper", "Lapp/cash/sqldelight/Query;", "U0", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/Query;", "Ltables/readingTimeV2/UpdatedAt;", "T0", "()Lapp/cash/sqldelight/Query;", "dayTo", "Lkotlin/Function7;", "book", "translation", "", "seconds", "clicks", "sent", BaseEntity.f107935ID, "day", "I0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function7;)Lapp/cash/sqldelight/Query;", "Ltables/Reading_time_v2;", "H0", "(Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "SUM", "m0", "Ltables/readingTimeV2/GetAllTimeSeconds;", "l0", "u0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/Query;", "Ltables/readingTimeV2/GetBookTimeSecondsForBook;", "t0", "q0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/Query;", "Ltables/readingTimeV2/GetBookTimeSeconds;", "p0", "(Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "d0", "Ltables/readingTimeV2/Clicks;", "c0", "y0", "x0", "id", "F0", "(J)Lapp/cash/sqldelight/Query;", "like", "C0", "B0", "L0", "Lapp/cash/sqldelight/ExecutableQuery;", "Y", "()Lapp/cash/sqldelight/ExecutableQuery;", "", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "today", "V", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q0", "a0", "N0", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetSynchronizationDataQuery", "GetBookTimeSecondsForBookQuery", "GetBookTimeSecondsQuery", "ClicksQuery", "GetByDayQuery", "GetDayForIdQuery", "GetByLikeQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReadingTimeV2Queries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$ClicksQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "book", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class ClicksQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194974c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClicksQuery(ReadingTimeV2Queries readingTimeV2Queries, String book, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(book, "book");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194974c = readingTimeV2Queries;
            this.book = book;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167907i(ClicksQuery clicksQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, clicksQuery.book);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194974c.getDriver().mo42649q0(-1171806343, "SELECT SUM(clicks) FROM reading_time_v2 WHERE book = ?", mapper, 1, new Function1() { // from class: tables.n4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.ClicksQuery.m167907i(this.f195185b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194974c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194974c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:clicks";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetBookTimeSecondsForBookQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "book", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetBookTimeSecondsForBookQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194976c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBookTimeSecondsForBookQuery(ReadingTimeV2Queries readingTimeV2Queries, String book, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(book, "book");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194976c = readingTimeV2Queries;
            this.book = book;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167909i(GetBookTimeSecondsForBookQuery getBookTimeSecondsForBookQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getBookTimeSecondsForBookQuery.book);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194976c.getDriver().mo42649q0(90171249, "SELECT SUM(seconds) FROM reading_time_v2 WHERE book = ?", mapper, 1, new Function1() { // from class: tables.o4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetBookTimeSecondsForBookQuery.m167909i(this.f195189b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194976c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194976c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getBookTimeSecondsForBook";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0001\u0010\u00122\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetBookTimeSecondsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "book", "day", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "c", "getDay", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetBookTimeSecondsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String day;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReadingTimeV2Queries f194979d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBookTimeSecondsQuery(ReadingTimeV2Queries readingTimeV2Queries, String book, String day, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(book, "book");
            Intrinsics.m151744j(day, "day");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194979d = readingTimeV2Queries;
            this.book = book;
            this.day = day;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167911i(GetBookTimeSecondsQuery getBookTimeSecondsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getBookTimeSecondsQuery.book);
            executeQuery.mo42654f(1, getBookTimeSecondsQuery.day);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194979d.getDriver().mo42649q0(-303654751, "SELECT SUM(seconds) FROM reading_time_v2 WHERE book = ? AND `day` = ?", mapper, 2, new Function1() { // from class: tables.p4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetBookTimeSecondsQuery.m167911i(this.f195200b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194979d.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194979d.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getBookTimeSeconds";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetByDayQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "day", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDay", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetByDayQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String day;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194981c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetByDayQuery(ReadingTimeV2Queries readingTimeV2Queries, String day, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(day, "day");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194981c = readingTimeV2Queries;
            this.day = day;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167913i(GetByDayQuery getByDayQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getByDayQuery.day);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194981c.getDriver().mo42649q0(219071005, "SELECT `reading_time_v2`.`book`, `reading_time_v2`.`translation`, `reading_time_v2`.`seconds`, `reading_time_v2`.`clicks`, `reading_time_v2`.`sent`, `reading_time_v2`.`_id`, `reading_time_v2`.`day` FROM reading_time_v2 WHERE `day` = ?", mapper, 1, new Function1() { // from class: tables.q4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetByDayQuery.m167913i(this.f195202b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194981c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194981c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getByDay";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetByLikeQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "like", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLike", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetByLikeQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String like;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194983c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetByLikeQuery(ReadingTimeV2Queries readingTimeV2Queries, String like, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(like, "like");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194983c = readingTimeV2Queries;
            this.like = like;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167915i(GetByLikeQuery getByLikeQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getByLikeQuery.like);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194983c.getDriver().mo42649q0(-1798487754, "SELECT `reading_time_v2`.`book`, `reading_time_v2`.`translation`, `reading_time_v2`.`seconds`, `reading_time_v2`.`clicks`, `reading_time_v2`.`sent`, `reading_time_v2`.`_id`, `reading_time_v2`.`day` FROM reading_time_v2 WHERE `day` LIKE ?", mapper, 1, new Function1() { // from class: tables.r4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetByLikeQuery.m167915i(this.f195204b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194983c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194983c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getByLike";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetDayForIdQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "id", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;JLkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getId", "()J", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetDayForIdQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long id;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194985c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetDayForIdQuery(ReadingTimeV2Queries readingTimeV2Queries, long j3, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(mapper, "mapper");
            this.f194985c = readingTimeV2Queries;
            this.id = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167917i(GetDayForIdQuery getDayForIdQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42653c(0, Long.valueOf(getDayForIdQuery.id));
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194985c.getDriver().mo42649q0(-1148354512, "SELECT `day` FROM reading_time_v2 WHERE `_id` = ?", mapper, 1, new Function1() { // from class: tables.s4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetDayForIdQuery.m167917i(this.f195216b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194985c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194985c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getDayForId";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeV2Queries$GetSynchronizationDataQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "dayTo", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/ReadingTimeV2Queries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDayTo", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetSynchronizationDataQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String dayTo;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeV2Queries f194987c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetSynchronizationDataQuery(ReadingTimeV2Queries readingTimeV2Queries, String dayTo, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(dayTo, "dayTo");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194987c = readingTimeV2Queries;
            this.dayTo = dayTo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167919i(GetSynchronizationDataQuery getSynchronizationDataQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getSynchronizationDataQuery.dayTo);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194987c.getDriver().mo42649q0(-1050549630, "SELECT `reading_time_v2`.`book`, `reading_time_v2`.`translation`, `reading_time_v2`.`seconds`, `reading_time_v2`.`clicks`, `reading_time_v2`.`sent`, `reading_time_v2`.`_id`, `reading_time_v2`.`day` FROM reading_time_v2 WHERE `day` < ? AND sent = 0", mapper, 1, new Function1() { // from class: tables.t4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeV2Queries.GetSynchronizationDataQuery.m167919i(this.f195230b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194987c.getDriver().mo42646U1(new String[]{"reading_time_v2"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194987c.getDriver().mo42651v1(new String[]{"reading_time_v2"}, listener);
        }

        public String toString() {
            return "ReadingTimeV2.sq:getSynchronizationData";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadingTimeV2Queries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final Reading_time_v2 m167823A0(String book, String translation, long j3, long j4, long j5, long j6, String day_) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(day_, "day_");
        return new Reading_time_v2(book, translation, j3, j4, j5, j6, day_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final Object m167827D0(Function7 function7, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(4);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(5);
        Intrinsics.m151741g(l5);
        String string3 = cursor.getString(6);
        Intrinsics.m151741g(string3);
        return function7.mo16466H(string, string2, l2, l3, l4, l5, string3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final Reading_time_v2 m167829E0(String book, String translation, long j3, long j4, long j5, long j6, String day) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(day, "day");
        return new Reading_time_v2(book, translation, j3, j4, j5, j6, day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final String m167832G0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static final Object m167836J0(Function7 function7, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(4);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(5);
        Intrinsics.m151741g(l5);
        String string3 = cursor.getString(6);
        Intrinsics.m151741g(string3);
        return function7.mo16466H(string, string2, l2, l3, l4, l5, string3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final Reading_time_v2 m167838K0(String book, String translation, long j3, long j4, long j5, long j6, String day) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(day, "day");
        return new Reading_time_v2(book, translation, j3, j4, j5, j6, day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final String m167841M0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final Unit m167844O0(String str, String str2, long j3, long j4, String str3, long j5, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        execute.mo42653c(2, Long.valueOf(j3));
        execute.mo42653c(3, Long.valueOf(j4));
        execute.mo42654f(4, str3);
        execute.mo42653c(5, Long.valueOf(j5));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final Unit m167846P0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final Unit m167849R0(long j3, long j4, String str, String str2, String str3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42653c(1, Long.valueOf(j4));
        execute.mo42654f(2, str);
        execute.mo42654f(3, str2);
        execute.mo42654f(4, str3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final Unit m167851S0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static final Object m167854V0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getString(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m167855W(long j3, long j4, String str, String str2, String str3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42653c(1, Long.valueOf(j4));
        execute.mo42654f(2, str);
        execute.mo42654f(3, str2);
        execute.mo42654f(4, str3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static final UpdatedAt m167856W0(String str) {
        return new UpdatedAt(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m167857X(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final long m167858Z(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Unit m167859b0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Object m167860e0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final Clicks m167861f0(Long l2) {
        return new Clicks(l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final Unit m167862h0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final Unit m167863j0(long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final Unit m167864k0(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time_v2");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Object m167865n0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final GetAllTimeSeconds m167866o0(Long l2) {
        return new GetAllTimeSeconds(l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Object m167868r0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final GetBookTimeSeconds m167870s0(Long l2) {
        return new GetBookTimeSeconds(l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Object m167874v0(Function1 function1, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        return function1.invoke(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final GetBookTimeSecondsForBook m167876w0(Long l2) {
        return new GetBookTimeSecondsForBook(l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final Object m167880z0(Function7 function7, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(4);
        Intrinsics.m151741g(l4);
        Long l5 = cursor.getLong(5);
        Intrinsics.m151741g(l5);
        String string3 = cursor.getString(6);
        Intrinsics.m151741g(string3);
        return function7.mo16466H(string, string2, l2, l3, l4, l5, string3);
    }

    /* JADX INFO: renamed from: B0 */
    public final Query m167881B0(String like) {
        Intrinsics.m151744j(like, "like");
        return m167882C0(like, new Function7() { // from class: tables.g4
            @Override // kotlin.jvm.functions.Function7
            /* JADX INFO: renamed from: H */
            public final Object mo16466H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return ReadingTimeV2Queries.m167829E0((String) obj, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), (String) obj7);
            }
        });
    }

    /* JADX INFO: renamed from: C0 */
    public final Query m167882C0(String like, final Function7 mapper) {
        Intrinsics.m151744j(like, "like");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetByLikeQuery(this, like, new Function1() { // from class: tables.b4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167827D0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: F0 */
    public final Query m167883F0(long id) {
        return new GetDayForIdQuery(this, id, new Function1() { // from class: tables.n3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167832G0((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: H0 */
    public final Query m167884H0(String dayTo) {
        Intrinsics.m151744j(dayTo, "dayTo");
        return m167885I0(dayTo, new Function7() { // from class: tables.m3
            @Override // kotlin.jvm.functions.Function7
            /* JADX INFO: renamed from: H */
            public final Object mo16466H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return ReadingTimeV2Queries.m167838K0((String) obj, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), (String) obj7);
            }
        });
    }

    /* JADX INFO: renamed from: I0 */
    public final Query m167885I0(String dayTo, final Function7 mapper) {
        Intrinsics.m151744j(dayTo, "dayTo");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetSynchronizationDataQuery(this, dayTo, new Function1() { // from class: tables.x3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167836J0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L0 */
    public final Query m167886L0() {
        return QueryKt.m42591b(62967262, new String[]{"reading_time_v2"}, getDriver(), "ReadingTimeV2.sq", "getYearsWithData", "SELECT DISTINCT(SUBSTR(`day`, 0, 5)) FROM reading_time_v2", new Function1() { // from class: tables.k4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167841M0((SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: N0 */
    public final Object m167887N0(final String str, final String str2, final long j3, final long j4, final String str3, final long j5, Continuation continuation) {
        ReadingTimeV2Queries$insertOrAbort$1 readingTimeV2Queries$insertOrAbort$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$insertOrAbort$1) {
            readingTimeV2Queries$insertOrAbort$1 = (ReadingTimeV2Queries$insertOrAbort$1) continuation;
            int i3 = readingTimeV2Queries$insertOrAbort$1.f195007o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$insertOrAbort$1.f195007o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$insertOrAbort$1 = new ReadingTimeV2Queries$insertOrAbort$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$insertOrAbort$1 = new ReadingTimeV2Queries$insertOrAbort$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$insertOrAbort$1.f195005m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$insertOrAbort$1.f195007o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-927258938), "INSERT OR ABORT INTO reading_time_v2 (book, translation, seconds, clicks, `day`, sent) VALUES (?, ?, ?, ?, ?, ?)", 6, new Function1() { // from class: tables.t3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeV2Queries.m167844O0(str, str2, j3, j4, str3, j5, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeV2Queries$insertOrAbort$1.f195004l = this;
            readingTimeV2Queries$insertOrAbort$1.f195007o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeV2Queries$insertOrAbort$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$insertOrAbort$1.f195004l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(-927258938, new Function1() { // from class: tables.u3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167846P0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: Q0 */
    public final Object m167888Q0(final long j3, final long j4, final String str, final String str2, final String str3, Continuation continuation) {
        ReadingTimeV2Queries$updateTime$1 readingTimeV2Queries$updateTime$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$updateTime$1) {
            readingTimeV2Queries$updateTime$1 = (ReadingTimeV2Queries$updateTime$1) continuation;
            int i3 = readingTimeV2Queries$updateTime$1.f195011o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$updateTime$1.f195011o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$updateTime$1 = new ReadingTimeV2Queries$updateTime$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$updateTime$1 = new ReadingTimeV2Queries$updateTime$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$updateTime$1.f195009m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$updateTime$1.f195011o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1569933372), "UPDATE reading_time_v2 SET clicks = ?, seconds = ?, sent = 1 WHERE translation = ? AND book = ? AND `day` = ?", 5, new Function1() { // from class: tables.h4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeV2Queries.m167849R0(j3, j4, str, str2, str3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeV2Queries$updateTime$1.f195008l = this;
            readingTimeV2Queries$updateTime$1.f195011o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeV2Queries$updateTime$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$updateTime$1.f195008l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(-1569933372, new Function1() { // from class: tables.i4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167851S0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: T0 */
    public final Query m167889T0() {
        return m167890U0(new Function1() { // from class: tables.j4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167856W0((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: U0 */
    public final Query m167890U0(final Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(226465792, new String[]{"reading_time_v2"}, getDriver(), "ReadingTimeV2.sq", "updatedAt", "SELECT MAX(`day`) FROM reading_time_v2 WHERE sent = 1", new Function1() { // from class: tables.y3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167854V0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: V */
    public final Object m167891V(final long j3, final long j4, final String str, final String str2, final String str3, Continuation continuation) {
        ReadingTimeV2Queries$appendTime$1 readingTimeV2Queries$appendTime$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$appendTime$1) {
            readingTimeV2Queries$appendTime$1 = (ReadingTimeV2Queries$appendTime$1) continuation;
            int i3 = readingTimeV2Queries$appendTime$1.f194991o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$appendTime$1.f194991o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$appendTime$1 = new ReadingTimeV2Queries$appendTime$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$appendTime$1 = new ReadingTimeV2Queries$appendTime$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$appendTime$1.f194989m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$appendTime$1.f194991o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(881573269), "UPDATE reading_time_v2 SET clicks = clicks + ?, seconds = seconds + ? WHERE translation = ? AND book = ? AND `day` = ?", 5, new Function1() { // from class: tables.p3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeV2Queries.m167855W(j3, j4, str, str2, str3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeV2Queries$appendTime$1.f194988l = this;
            readingTimeV2Queries$appendTime$1.f194991o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeV2Queries$appendTime$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$appendTime$1.f194988l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(881573269, new Function1() { // from class: tables.q3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167857X((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Y */
    public final ExecutableQuery m167892Y() {
        return QueryKt.m42590a(-2087839499, getDriver(), "ReadingTimeV2.sq", "changes", "SELECT changes()", new Function1() { // from class: tables.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(ReadingTimeV2Queries.m167858Z((SqlCursor) obj));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a0 */
    public final Object m167893a0(Continuation continuation) {
        ReadingTimeV2Queries$clearSynchronizedTime$1 readingTimeV2Queries$clearSynchronizedTime$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$clearSynchronizedTime$1) {
            readingTimeV2Queries$clearSynchronizedTime$1 = (ReadingTimeV2Queries$clearSynchronizedTime$1) continuation;
            int i3 = readingTimeV2Queries$clearSynchronizedTime$1.f194995o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$clearSynchronizedTime$1.f194995o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$clearSynchronizedTime$1 = new ReadingTimeV2Queries$clearSynchronizedTime$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$clearSynchronizedTime$1 = new ReadingTimeV2Queries$clearSynchronizedTime$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$clearSynchronizedTime$1.f194993m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$clearSynchronizedTime$1.f194995o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(810113312), "DELETE FROM reading_time_v2 WHERE sent = 1", 0, null, 8, null);
            readingTimeV2Queries$clearSynchronizedTime$1.f194992l = this;
            readingTimeV2Queries$clearSynchronizedTime$1.f194995o = 1;
            if (queryResultM42652a.mo42628d(readingTimeV2Queries$clearSynchronizedTime$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$clearSynchronizedTime$1.f194992l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(810113312, new Function1() { // from class: tables.w3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167859b0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c0 */
    public final Query m167894c0(String book) {
        Intrinsics.m151744j(book, "book");
        return m167895d0(book, new Function1() { // from class: tables.l4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167861f0((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public final Query m167895d0(String book, final Function1 mapper) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(mapper, "mapper");
        return new ClicksQuery(this, book, new Function1() { // from class: tables.e4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167860e0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g0 */
    public final Object m167896g0(Continuation continuation) {
        ReadingTimeV2Queries$delete0day$1 readingTimeV2Queries$delete0day$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$delete0day$1) {
            readingTimeV2Queries$delete0day$1 = (ReadingTimeV2Queries$delete0day$1) continuation;
            int i3 = readingTimeV2Queries$delete0day$1.f194999o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$delete0day$1.f194999o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$delete0day$1 = new ReadingTimeV2Queries$delete0day$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$delete0day$1 = new ReadingTimeV2Queries$delete0day$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$delete0day$1.f194997m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$delete0day$1.f194999o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(489509413), "DELETE FROM reading_time_v2 WHERE `day` = '0'", 0, null, 8, null);
            readingTimeV2Queries$delete0day$1.f194996l = this;
            readingTimeV2Queries$delete0day$1.f194999o = 1;
            if (queryResultM42652a.mo42628d(readingTimeV2Queries$delete0day$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$delete0day$1.f194996l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(489509413, new Function1() { // from class: tables.o3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167862h0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i0 */
    public final Object m167897i0(final long j3, Continuation continuation) {
        ReadingTimeV2Queries$deleteById$1 readingTimeV2Queries$deleteById$1;
        ReadingTimeV2Queries readingTimeV2Queries;
        if (continuation instanceof ReadingTimeV2Queries$deleteById$1) {
            readingTimeV2Queries$deleteById$1 = (ReadingTimeV2Queries$deleteById$1) continuation;
            int i3 = readingTimeV2Queries$deleteById$1.f195003o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeV2Queries$deleteById$1.f195003o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeV2Queries$deleteById$1 = new ReadingTimeV2Queries$deleteById$1(this, continuation);
            }
        } else {
            readingTimeV2Queries$deleteById$1 = new ReadingTimeV2Queries$deleteById$1(this, continuation);
        }
        Object obj = readingTimeV2Queries$deleteById$1.f195001m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeV2Queries$deleteById$1.f195003o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(490065067), "DELETE FROM reading_time_v2 WHERE _id = ?", 1, new Function1() { // from class: tables.v3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeV2Queries.m167863j0(j3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeV2Queries$deleteById$1.f195000l = this;
            readingTimeV2Queries$deleteById$1.f195003o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeV2Queries$deleteById$1) == objF) {
                return objF;
            }
            readingTimeV2Queries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeV2Queries = (ReadingTimeV2Queries) readingTimeV2Queries$deleteById$1.f195000l;
            ResultKt.m150695b(obj);
        }
        readingTimeV2Queries.m42578n(490065067, new Function1() { // from class: tables.f4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeV2Queries.m167864k0((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: l0 */
    public final Query m167898l0() {
        return m167899m0(new Function1() { // from class: tables.l3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167866o0((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    public final Query m167899m0(final Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1835383609, new String[]{"reading_time_v2"}, getDriver(), "ReadingTimeV2.sq", "getAllTimeSeconds", "SELECT SUM(seconds) FROM reading_time_v2", new Function1() { // from class: tables.z3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167865n0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public final Query m167900p0(String book, String day) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(day, "day");
        return m167901q0(book, day, new Function1() { // from class: tables.s3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167870s0((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: q0 */
    public final Query m167901q0(String book, String day, final Function1 mapper) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(day, "day");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetBookTimeSecondsQuery(this, book, day, new Function1() { // from class: tables.c4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167868r0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    public final Query m167902t0(String book) {
        Intrinsics.m151744j(book, "book");
        return m167903u0(book, new Function1() { // from class: tables.m4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167876w0((Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    public final Query m167903u0(String book, final Function1 mapper) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetBookTimeSecondsForBookQuery(this, book, new Function1() { // from class: tables.a4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167874v0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final Query m167904x0(String day) {
        Intrinsics.m151744j(day, "day");
        return m167905y0(day, new Function7() { // from class: tables.r3
            @Override // kotlin.jvm.functions.Function7
            /* JADX INFO: renamed from: H */
            public final Object mo16466H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return ReadingTimeV2Queries.m167823A0((String) obj, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue(), ((Long) obj6).longValue(), (String) obj7);
            }
        });
    }

    /* JADX INFO: renamed from: y0 */
    public final Query m167905y0(String day, final Function7 mapper) {
        Intrinsics.m151744j(day, "day");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetByDayQuery(this, day, new Function1() { // from class: tables.d4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadingTimeV2Queries.m167880z0(mapper, (SqlCursor) obj);
            }
        });
    }
}
