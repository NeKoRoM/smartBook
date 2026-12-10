package tables;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.QueryKt;
import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0011\u0010\fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\u0015J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0019\u0010\u0015¨\u0006\u001d"}, m150671d2 = {"Ltables/KnownWordsQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", "language", "Lapp/cash/sqldelight/Query;", "Z", "(Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "V", "()Lapp/cash/sqldelight/Query;", "word", "", "F", "(Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "H", "X", "", "J", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "S", "WordsForLanguageQuery", "WordsFlowQuery", "ContainsQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class KnownWordsQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0001\u0010\u00122\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Ltables/KnownWordsQueries$ContainsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "language", "word", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/KnownWordsQueries;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLanguage", "c", "getWord", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class ContainsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String word;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ KnownWordsQueries f194842d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContainsQuery(KnownWordsQueries knownWordsQueries, String language, String word, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(word, "word");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194842d = knownWordsQueries;
            this.language = language;
            this.word = word;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167677i(ContainsQuery containsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, containsQuery.language);
            executeQuery.mo42654f(1, containsQuery.word);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194842d.getDriver().mo42649q0(1476527048, "SELECT COUNT(*) FROM known_word WHERE language = ? AND word = ?", mapper, 2, new Function1() { // from class: tables.k1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnownWordsQueries.ContainsQuery.m167677i(this.f195164b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194842d.getDriver().mo42646U1(new String[]{"known_word"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194842d.getDriver().mo42651v1(new String[]{"known_word"}, listener);
        }

        public String toString() {
            return "KnownWords.sq:contains";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m150671d2 = {"Ltables/KnownWordsQueries$WordsFlowQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLanguage", "language", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class WordsFlowQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ KnownWordsQueries f194844c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167679i(WordsFlowQuery wordsFlowQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, wordsFlowQuery.language);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194844c.getDriver().mo42649q0(-154125586, "SELECT word FROM known_word WHERE language = ?", mapper, 1, new Function1() { // from class: tables.l1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnownWordsQueries.WordsFlowQuery.m167679i(this.f195175b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194844c.getDriver().mo42646U1(new String[]{"known_word"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194844c.getDriver().mo42651v1(new String[]{"known_word"}, listener);
        }

        public String toString() {
            return "KnownWords.sq:wordsFlow";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/KnownWordsQueries$WordsForLanguageQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "language", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/KnownWordsQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLanguage", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class WordsForLanguageQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ KnownWordsQueries f194846c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsForLanguageQuery(KnownWordsQueries knownWordsQueries, String language, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194846c = knownWordsQueries;
            this.language = language;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167681i(WordsForLanguageQuery wordsForLanguageQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, wordsForLanguageQuery.language);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194846c.getDriver().mo42649q0(1247607169, "SELECT word FROM known_word WHERE language = ?", mapper, 1, new Function1() { // from class: tables.m1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnownWordsQueries.WordsForLanguageQuery.m167681i(this.f195178b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194846c.getDriver().mo42646U1(new String[]{"known_word"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194846c.getDriver().mo42651v1(new String[]{"known_word"}, listener);
        }

        public String toString() {
            return "KnownWords.sq:wordsForLanguage";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KnownWordsQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final long m167645G(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final long m167646I(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167647K(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m167648L(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("known_word");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m167649N(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("known_word");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m167650O(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m167651Q(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m167652R(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("known_word");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final Unit m167653T(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m167654U(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("known_word");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final String m167655W(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final String m167656Y(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final String m167657a0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: renamed from: F */
    public final Query m167667F(String language, String word) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(word, "word");
        return new ContainsQuery(this, language, word, new Function1() { // from class: tables.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(KnownWordsQueries.m167645G((SqlCursor) obj));
            }
        });
    }

    /* JADX INFO: renamed from: H */
    public final Query m167668H() {
        return QueryKt.m42591b(-1575433210, new String[]{"known_word"}, getDriver(), "KnownWords.sq", "count", "SELECT COUNT(*) FROM known_word", new Function1() { // from class: tables.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(KnownWordsQueries.m167646I((SqlCursor) obj));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public final Object m167669J(final String str, final String str2, Continuation continuation) {
        KnownWordsQueries$delete$1 knownWordsQueries$delete$1;
        KnownWordsQueries knownWordsQueries;
        if (continuation instanceof KnownWordsQueries$delete$1) {
            knownWordsQueries$delete$1 = (KnownWordsQueries$delete$1) continuation;
            int i3 = knownWordsQueries$delete$1.f194850o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsQueries$delete$1.f194850o = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsQueries$delete$1 = new KnownWordsQueries$delete$1(this, continuation);
            }
        } else {
            knownWordsQueries$delete$1 = new KnownWordsQueries$delete$1(this, continuation);
        }
        Object obj = knownWordsQueries$delete$1.f194848m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsQueries$delete$1.f194850o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1574671980), "DELETE FROM known_word WHERE word = ? AND language = ?", 2, new Function1() { // from class: tables.d1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return KnownWordsQueries.m167647K(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            knownWordsQueries$delete$1.f194847l = this;
            knownWordsQueries$delete$1.f194850o = 1;
            if (queryResultMo42647V1.mo42628d(knownWordsQueries$delete$1) == objF) {
                return objF;
            }
            knownWordsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            knownWordsQueries = (KnownWordsQueries) knownWordsQueries$delete$1.f194847l;
            ResultKt.m150695b(obj);
        }
        knownWordsQueries.m42578n(-1574671980, new Function1() { // from class: tables.e1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnownWordsQueries.m167648L((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: M */
    public final Object m167670M(final String str, Continuation continuation) {
        KnownWordsQueries$deleteAll$1 knownWordsQueries$deleteAll$1;
        KnownWordsQueries knownWordsQueries;
        if (continuation instanceof KnownWordsQueries$deleteAll$1) {
            knownWordsQueries$deleteAll$1 = (KnownWordsQueries$deleteAll$1) continuation;
            int i3 = knownWordsQueries$deleteAll$1.f194854o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsQueries$deleteAll$1.f194854o = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsQueries$deleteAll$1 = new KnownWordsQueries$deleteAll$1(this, continuation);
            }
        } else {
            knownWordsQueries$deleteAll$1 = new KnownWordsQueries$deleteAll$1(this, continuation);
        }
        Object obj = knownWordsQueries$deleteAll$1.f194852m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsQueries$deleteAll$1.f194854o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1420083347), "DELETE FROM known_word WHERE language = ?", 1, new Function1() { // from class: tables.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return KnownWordsQueries.m167650O(str, (SqlPreparedStatement) obj2);
                }
            });
            knownWordsQueries$deleteAll$1.f194851l = this;
            knownWordsQueries$deleteAll$1.f194854o = 1;
            if (queryResultMo42647V1.mo42628d(knownWordsQueries$deleteAll$1) == objF) {
                return objF;
            }
            knownWordsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            knownWordsQueries = (KnownWordsQueries) knownWordsQueries$deleteAll$1.f194851l;
            ResultKt.m150695b(obj);
        }
        knownWordsQueries.m42578n(-1420083347, new Function1() { // from class: tables.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnownWordsQueries.m167649N((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P */
    public final Object m167671P(final String str, final String str2, Continuation continuation) {
        KnownWordsQueries$insert$1 knownWordsQueries$insert$1;
        KnownWordsQueries knownWordsQueries;
        if (continuation instanceof KnownWordsQueries$insert$1) {
            knownWordsQueries$insert$1 = (KnownWordsQueries$insert$1) continuation;
            int i3 = knownWordsQueries$insert$1.f194858o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsQueries$insert$1.f194858o = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsQueries$insert$1 = new KnownWordsQueries$insert$1(this, continuation);
            }
        } else {
            knownWordsQueries$insert$1 = new KnownWordsQueries$insert$1(this, continuation);
        }
        Object obj = knownWordsQueries$insert$1.f194856m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsQueries$insert$1.f194858o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1423006046), "INSERT OR IGNORE INTO known_word (word, language) VALUES (?, ?)", 2, new Function1() { // from class: tables.z0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return KnownWordsQueries.m167651Q(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            knownWordsQueries$insert$1.f194855l = this;
            knownWordsQueries$insert$1.f194858o = 1;
            if (queryResultMo42647V1.mo42628d(knownWordsQueries$insert$1) == objF) {
                return objF;
            }
            knownWordsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            knownWordsQueries = (KnownWordsQueries) knownWordsQueries$insert$1.f194855l;
            ResultKt.m150695b(obj);
        }
        knownWordsQueries.m42578n(-1423006046, new Function1() { // from class: tables.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnownWordsQueries.m167652R((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: S */
    public final Object m167672S(final String str, final String str2, Continuation continuation) {
        KnownWordsQueries$insertAbort$1 knownWordsQueries$insertAbort$1;
        KnownWordsQueries knownWordsQueries;
        if (continuation instanceof KnownWordsQueries$insertAbort$1) {
            knownWordsQueries$insertAbort$1 = (KnownWordsQueries$insertAbort$1) continuation;
            int i3 = knownWordsQueries$insertAbort$1.f194862o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                knownWordsQueries$insertAbort$1.f194862o = i3 - Integer.MIN_VALUE;
            } else {
                knownWordsQueries$insertAbort$1 = new KnownWordsQueries$insertAbort$1(this, continuation);
            }
        } else {
            knownWordsQueries$insertAbort$1 = new KnownWordsQueries$insertAbort$1(this, continuation);
        }
        Object obj = knownWordsQueries$insertAbort$1.f194860m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = knownWordsQueries$insertAbort$1.f194862o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(2117886382), "INSERT OR ABORT INTO known_word (word, language) VALUES (?, ?)", 2, new Function1() { // from class: tables.h1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return KnownWordsQueries.m167653T(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            knownWordsQueries$insertAbort$1.f194859l = this;
            knownWordsQueries$insertAbort$1.f194862o = 1;
            if (queryResultMo42647V1.mo42628d(knownWordsQueries$insertAbort$1) == objF) {
                return objF;
            }
            knownWordsQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            knownWordsQueries = (KnownWordsQueries) knownWordsQueries$insertAbort$1.f194859l;
            ResultKt.m150695b(obj);
        }
        knownWordsQueries.m42578n(2117886382, new Function1() { // from class: tables.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnownWordsQueries.m167654U((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: V */
    public final Query m167673V() {
        return QueryKt.m42591b(456982418, new String[]{"known_word"}, getDriver(), "KnownWords.sq", "languages", "SELECT DISTINCT(language) FROM known_word", new Function1() { // from class: tables.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnownWordsQueries.m167655W((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public final Query m167674X() {
        return QueryKt.m42591b(-1556965984, new String[]{"known_word"}, getDriver(), "KnownWords.sq", "words", "SELECT word FROM known_word", new Function1() { // from class: tables.x0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnownWordsQueries.m167656Y((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public final Query m167675Z(String language) {
        Intrinsics.m151744j(language, "language");
        return new WordsForLanguageQuery(this, language, new Function1() { // from class: tables.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnownWordsQueries.m167657a0((SqlCursor) obj);
            }
        });
    }
}
