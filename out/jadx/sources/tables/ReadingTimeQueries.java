package tables;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0007\u001b\u001c\u001d\u001e\u001f !B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\bJ@\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\""}, m150671d2 = {"Ltables/ReadingTimeQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", "H", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clicks", "seconds", "", "translation", "book", "today", "C", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "date", "P", "F", "sent", "M", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetSynchronizationDataQuery", "GetBookTimeSecondsForBookQuery", "GetBookTimeSecondsQuery", "ClicksQuery", "GetByDateQuery", "GetDateForIdQuery", "GetByLikeQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReadingTimeQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/ReadingTimeQueries$ClicksQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "book", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class ClicksQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194935c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167809i(ClicksQuery clicksQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, clicksQuery.book);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194935c.getDriver().mo42649q0(-768978723, "SELECT SUM(clicks) FROM reading_time WHERE book = ?", mapper, 1, new Function1() { // from class: tables.d3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.ClicksQuery.m167809i(this.f195118b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194935c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194935c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:clicks";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetBookTimeSecondsForBookQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "book", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetBookTimeSecondsForBookQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194937c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167811i(GetBookTimeSecondsForBookQuery getBookTimeSecondsForBookQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getBookTimeSecondsForBookQuery.book);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194937c.getDriver().mo42649q0(-338011251, "SELECT SUM(seconds) FROM reading_time WHERE book = ?", mapper, 1, new Function1() { // from class: tables.e3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetBookTimeSecondsForBookQuery.m167811i(this.f195120b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194937c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194937c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getBookTimeSecondsForBook";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetBookTimeSecondsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getBook", "book", "c", "getDate", "date", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetBookTimeSecondsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String book;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String date;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReadingTimeQueries f194940d;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167813i(GetBookTimeSecondsQuery getBookTimeSecondsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getBookTimeSecondsQuery.book);
            executeQuery.mo42654f(1, getBookTimeSecondsQuery.date);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194940d.getDriver().mo42649q0(-1117631483, "SELECT SUM(seconds) FROM reading_time WHERE book = ? AND `date` = ?", mapper, 2, new Function1() { // from class: tables.f3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetBookTimeSecondsQuery.m167813i(this.f195136b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194940d.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194940d.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getBookTimeSeconds";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetByDateQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDate", "date", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetByDateQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String date;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194942c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167815i(GetByDateQuery getByDateQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getByDateQuery.date);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194942c.getDriver().mo42649q0(-1299731095, "SELECT `reading_time`.`book`, `reading_time`.`translation`, `reading_time`.`seconds`, `reading_time`.`clicks`, `reading_time`.`sent`, `reading_time`.`_id`, `reading_time`.`date` FROM reading_time WHERE `date` = ?", mapper, 1, new Function1() { // from class: tables.g3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetByDateQuery.m167815i(this.f195138b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194942c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194942c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getByDate";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetByLikeQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLike", "like", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetByLikeQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String like;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194944c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167817i(GetByLikeQuery getByLikeQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getByLikeQuery.like);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194944c.getDriver().mo42649q0(-1299485358, "SELECT `reading_time`.`book`, `reading_time`.`translation`, `reading_time`.`seconds`, `reading_time`.`clicks`, `reading_time`.`sent`, `reading_time`.`_id`, `reading_time`.`date` FROM reading_time WHERE `date` LIKE ?", mapper, 1, new Function1() { // from class: tables.h3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetByLikeQuery.m167817i(this.f195144b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194944c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194944c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getByLike";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetDateForIdQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getId", "()J", "id", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetDateForIdQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long id;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194946c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167819i(GetDateForIdQuery getDateForIdQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42653c(0, Long.valueOf(getDateForIdQuery.id));
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194946c.getDriver().mo42649q0(366353778, "SELECT `date` FROM reading_time WHERE `_id` = ?", mapper, 1, new Function1() { // from class: tables.i3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetDateForIdQuery.m167819i(this.f195151b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194946c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194946c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getDateForId";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/ReadingTimeQueries$GetSynchronizationDataQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getDateTo", "dateTo", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetSynchronizationDataQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String dateTo;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReadingTimeQueries f194948c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167821i(GetSynchronizationDataQuery getSynchronizationDataQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getSynchronizationDataQuery.dateTo);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194948c.getDriver().mo42649q0(994919398, "SELECT `reading_time`.`book`, `reading_time`.`translation`, `reading_time`.`seconds`, `reading_time`.`clicks`, `reading_time`.`sent`, `reading_time`.`_id`, `reading_time`.`date` FROM reading_time WHERE `date` < ? AND sent = 0", mapper, 1, new Function1() { // from class: tables.j3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadingTimeQueries.GetSynchronizationDataQuery.m167821i(this.f195159b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194948c.getDriver().mo42646U1(new String[]{"reading_time"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194948c.getDriver().mo42651v1(new String[]{"reading_time"}, listener);
        }

        public String toString() {
            return "ReadingTime.sq:getSynchronizationData";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadingTimeQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Unit m167783D(long j3, long j4, String str, String str2, String str3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42653c(1, Long.valueOf(j4));
        execute.mo42654f(2, str);
        execute.mo42654f(3, str2);
        execute.mo42654f(4, str3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m167784E(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m167785G(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m167786I(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167787K(long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m167788L(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m167789N(String str, String str2, long j3, long j4, String str3, long j5, SqlPreparedStatement execute) {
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
    /* JADX INFO: renamed from: O */
    public static final Unit m167790O(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m167791Q(long j3, long j4, String str, String str2, String str3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42653c(1, Long.valueOf(j4));
        execute.mo42654f(2, str);
        execute.mo42654f(3, str2);
        execute.mo42654f(4, str3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m167792R(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reading_time");
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: C */
    public final Object m167802C(final long j3, final long j4, final String str, final String str2, final String str3, Continuation continuation) {
        ReadingTimeQueries$appendTime$1 readingTimeQueries$appendTime$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$appendTime$1) {
            readingTimeQueries$appendTime$1 = (ReadingTimeQueries$appendTime$1) continuation;
            int i3 = readingTimeQueries$appendTime$1.f194952o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$appendTime$1.f194952o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$appendTime$1 = new ReadingTimeQueries$appendTime$1(this, continuation);
            }
        } else {
            readingTimeQueries$appendTime$1 = new ReadingTimeQueries$appendTime$1(this, continuation);
        }
        Object obj = readingTimeQueries$appendTime$1.f194950m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$appendTime$1.f194952o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-829221639), "UPDATE reading_time SET clicks = clicks + ?, seconds = seconds + ? WHERE translation = ? AND book = ? AND `date` = ?", 5, new Function1() { // from class: tables.b3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeQueries.m167783D(j3, j4, str, str2, str3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeQueries$appendTime$1.f194949l = this;
            readingTimeQueries$appendTime$1.f194952o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeQueries$appendTime$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$appendTime$1.f194949l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(-829221639, new Function1() { // from class: tables.c3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167784E((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m167803F(Continuation continuation) {
        ReadingTimeQueries$clearSynchronizedTime$1 readingTimeQueries$clearSynchronizedTime$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$clearSynchronizedTime$1) {
            readingTimeQueries$clearSynchronizedTime$1 = (ReadingTimeQueries$clearSynchronizedTime$1) continuation;
            int i3 = readingTimeQueries$clearSynchronizedTime$1.f194956o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$clearSynchronizedTime$1.f194956o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$clearSynchronizedTime$1 = new ReadingTimeQueries$clearSynchronizedTime$1(this, continuation);
            }
        } else {
            readingTimeQueries$clearSynchronizedTime$1 = new ReadingTimeQueries$clearSynchronizedTime$1(this, continuation);
        }
        Object obj = readingTimeQueries$clearSynchronizedTime$1.f194954m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$clearSynchronizedTime$1.f194956o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(1014643516), "DELETE FROM reading_time WHERE sent = 1", 0, null, 8, null);
            readingTimeQueries$clearSynchronizedTime$1.f194953l = this;
            readingTimeQueries$clearSynchronizedTime$1.f194956o = 1;
            if (queryResultM42652a.mo42628d(readingTimeQueries$clearSynchronizedTime$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$clearSynchronizedTime$1.f194953l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(1014643516, new Function1() { // from class: tables.x2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167785G((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m167804H(Continuation continuation) {
        ReadingTimeQueries$delete0date$1 readingTimeQueries$delete0date$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$delete0date$1) {
            readingTimeQueries$delete0date$1 = (ReadingTimeQueries$delete0date$1) continuation;
            int i3 = readingTimeQueries$delete0date$1.f194960o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$delete0date$1.f194960o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$delete0date$1 = new ReadingTimeQueries$delete0date$1(this, continuation);
            }
        } else {
            readingTimeQueries$delete0date$1 = new ReadingTimeQueries$delete0date$1(this, continuation);
        }
        Object obj = readingTimeQueries$delete0date$1.f194958m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$delete0date$1.f194960o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(794855265), "DELETE FROM reading_time WHERE `date` = '0'", 0, null, 8, null);
            readingTimeQueries$delete0date$1.f194957l = this;
            readingTimeQueries$delete0date$1.f194960o = 1;
            if (queryResultM42652a.mo42628d(readingTimeQueries$delete0date$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$delete0date$1.f194957l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(794855265, new Function1() { // from class: tables.a3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167786I((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public final Object m167805J(final long j3, Continuation continuation) {
        ReadingTimeQueries$deleteById$1 readingTimeQueries$deleteById$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$deleteById$1) {
            readingTimeQueries$deleteById$1 = (ReadingTimeQueries$deleteById$1) continuation;
            int i3 = readingTimeQueries$deleteById$1.f194964o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$deleteById$1.f194964o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$deleteById$1 = new ReadingTimeQueries$deleteById$1(this, continuation);
            }
        } else {
            readingTimeQueries$deleteById$1 = new ReadingTimeQueries$deleteById$1(this, continuation);
        }
        Object obj = readingTimeQueries$deleteById$1.f194962m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$deleteById$1.f194964o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1220729841), "DELETE FROM reading_time WHERE _id = ?", 1, new Function1() { // from class: tables.v2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeQueries.m167787K(j3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeQueries$deleteById$1.f194961l = this;
            readingTimeQueries$deleteById$1.f194964o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeQueries$deleteById$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$deleteById$1.f194961l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(-1220729841, new Function1() { // from class: tables.w2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167788L((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: M */
    public final Object m167806M(final String str, final String str2, final long j3, final long j4, final String str3, final long j5, Continuation continuation) {
        ReadingTimeQueries$insertOrAbort$1 readingTimeQueries$insertOrAbort$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$insertOrAbort$1) {
            readingTimeQueries$insertOrAbort$1 = (ReadingTimeQueries$insertOrAbort$1) continuation;
            int i3 = readingTimeQueries$insertOrAbort$1.f194968o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$insertOrAbort$1.f194968o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$insertOrAbort$1 = new ReadingTimeQueries$insertOrAbort$1(this, continuation);
            }
        } else {
            readingTimeQueries$insertOrAbort$1 = new ReadingTimeQueries$insertOrAbort$1(this, continuation);
        }
        Object obj = readingTimeQueries$insertOrAbort$1.f194966m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$insertOrAbort$1.f194968o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(1158538466), "INSERT OR ABORT INTO reading_time (book, translation, seconds, clicks, `date`, sent) VALUES (?, ?, ?, ?, ?, ?)", 6, new Function1() { // from class: tables.y2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeQueries.m167789N(str, str2, j3, j4, str3, j5, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeQueries$insertOrAbort$1.f194965l = this;
            readingTimeQueries$insertOrAbort$1.f194968o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeQueries$insertOrAbort$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$insertOrAbort$1.f194965l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(1158538466, new Function1() { // from class: tables.z2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167790O((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: P */
    public final Object m167807P(final long j3, final long j4, final String str, final String str2, final String str3, Continuation continuation) {
        ReadingTimeQueries$updateTime$1 readingTimeQueries$updateTime$1;
        ReadingTimeQueries readingTimeQueries;
        if (continuation instanceof ReadingTimeQueries$updateTime$1) {
            readingTimeQueries$updateTime$1 = (ReadingTimeQueries$updateTime$1) continuation;
            int i3 = readingTimeQueries$updateTime$1.f194972o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readingTimeQueries$updateTime$1.f194972o = i3 - Integer.MIN_VALUE;
            } else {
                readingTimeQueries$updateTime$1 = new ReadingTimeQueries$updateTime$1(this, continuation);
            }
        } else {
            readingTimeQueries$updateTime$1 = new ReadingTimeQueries$updateTime$1(this, continuation);
        }
        Object obj = readingTimeQueries$updateTime$1.f194970m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readingTimeQueries$updateTime$1.f194972o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(1014239016), "UPDATE reading_time SET clicks = ?, seconds = ?, sent = 1 WHERE translation = ? AND book = ? AND `date` = ?", 5, new Function1() { // from class: tables.t2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadingTimeQueries.m167791Q(j3, j4, str, str2, str3, (SqlPreparedStatement) obj2);
                }
            });
            readingTimeQueries$updateTime$1.f194969l = this;
            readingTimeQueries$updateTime$1.f194972o = 1;
            if (queryResultMo42647V1.mo42628d(readingTimeQueries$updateTime$1) == objF) {
                return objF;
            }
            readingTimeQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            readingTimeQueries = (ReadingTimeQueries) readingTimeQueries$updateTime$1.f194969l;
            ResultKt.m150695b(obj);
        }
        readingTimeQueries.m42578n(1014239016, new Function1() { // from class: tables.u2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ReadingTimeQueries.m167792R((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }
}
