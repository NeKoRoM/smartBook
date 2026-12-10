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
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0003,-.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u008f\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2`\u0010\u0011\u001a\\\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0087\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000e2`\u0010\u0011\u001a\\\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0004\b$\u0010 J \u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b&\u0010'J \u0010(\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020%H\u0086@¢\u0006\u0004\b)\u0010*J \u0010\u0007\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0007\u0010'J \u0010+\u001a\u00020%2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b+\u0010'¨\u0006/"}, m150671d2 = {"Ltables/RecommendationQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "word", "language", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "", "count", BaseEntity.f107935ID, "mapper", "Lapp/cash/sqldelight/Query;", "k0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)Lapp/cash/sqldelight/Query;", "Ltables/Recommendation;", "j0", "(Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "minCount", "e0", "(JLkotlin/jvm/functions/Function4;)Lapp/cash/sqldelight/Query;", "d0", "(J)Lapp/cash/sqldelight/Query;", "h0", "(JLjava/lang/String;)Lapp/cash/sqldelight/Query;", "Z", "()Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/ExecutableQuery;", "b0", "()Lapp/cash/sqldelight/ExecutableQuery;", "L", "", "Q", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N", "J", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "WordQuery", "RecommendationsQuery", "RecommendationsWordsQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RecommendationQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Ltables/RecommendationQueries$RecommendationsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "minCount", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/RecommendationQueries;JLkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getMinCount", "()J", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class RecommendationsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long minCount;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RecommendationQueries f195031c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendationsQuery(RecommendationQueries recommendationQueries, long j3, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(mapper, "mapper");
            this.f195031c = recommendationQueries;
            this.minCount = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167980i(RecommendationsQuery recommendationsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42653c(0, Long.valueOf(recommendationsQuery.minCount));
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f195031c.getDriver().mo42649q0(-2140094690, "SELECT `recommendation`.`word`, `recommendation`.`language`, `recommendation`.`count`, `recommendation`.`_id` FROM recommendation WHERE count >= ? AND LOWER(word) NOT IN (SELECT DISTINCT(word) FROM known_word)", mapper, 1, new Function1() { // from class: tables.l5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendationQueries.RecommendationsQuery.m167980i(this.f195176b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195031c.getDriver().mo42646U1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION, "known_word"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195031c.getDriver().mo42651v1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION, "known_word"}, listener);
        }

        public String toString() {
            return "Recommendation.sq:recommendations";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m150671d2 = {"Ltables/RecommendationQueries$RecommendationsWordsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "minCount", "", "language", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/RecommendationQueries;JLjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getMinCount", "()J", "c", "Ljava/lang/String;", "getLanguage", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class RecommendationsWordsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long minCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RecommendationQueries f195034d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendationsWordsQuery(RecommendationQueries recommendationQueries, long j3, String language, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(mapper, "mapper");
            this.f195034d = recommendationQueries;
            this.minCount = j3;
            this.language = language;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167982i(RecommendationsWordsQuery recommendationsWordsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42653c(0, Long.valueOf(recommendationsWordsQuery.minCount));
            executeQuery.mo42654f(1, recommendationsWordsQuery.language);
            executeQuery.mo42654f(2, recommendationsWordsQuery.language);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f195034d.getDriver().mo42649q0(1801334315, "SELECT DISTINCT LOWER(word) FROM recommendation WHERE count >= ? AND language = ? AND LOWER(word) NOT IN (SELECT DISTINCT(word) FROM known_word WHERE language = ?)", mapper, 3, new Function1() { // from class: tables.m5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendationQueries.RecommendationsWordsQuery.m167982i(this.f195180b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195034d.getDriver().mo42646U1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION, "known_word"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195034d.getDriver().mo42651v1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION, "known_word"}, listener);
        }

        public String toString() {
            return "Recommendation.sq:recommendationsWords";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0001\u0010\u00122\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Ltables/RecommendationQueries$WordQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "word", "language", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/RecommendationQueries;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getWord", "c", "getLanguage", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class WordQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String word;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String language;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RecommendationQueries f195037d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordQuery(RecommendationQueries recommendationQueries, String word, String language, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(word, "word");
            Intrinsics.m151744j(language, "language");
            Intrinsics.m151744j(mapper, "mapper");
            this.f195037d = recommendationQueries;
            this.word = word;
            this.language = language;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167984i(WordQuery wordQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, wordQuery.word);
            executeQuery.mo42654f(1, wordQuery.language);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f195037d.getDriver().mo42649q0(1274716742, "SELECT `recommendation`.`word`, `recommendation`.`language`, `recommendation`.`count`, `recommendation`.`_id` FROM recommendation WHERE LOWER(word) = ? AND language = ? LIMIT 1", mapper, 2, new Function1() { // from class: tables.n5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecommendationQueries.WordQuery.m167984i(this.f195186b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195037d.getDriver().mo42646U1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195037d.getDriver().mo42651v1(new String[]{NotificationCompat.CATEGORY_RECOMMENDATION}, listener);
        }

        public String toString() {
            return "Recommendation.sq:word";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167940K(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke(NotificationCompat.CATEGORY_RECOMMENDATION);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final long m167941M(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m167942O(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m167943P(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke(NotificationCompat.CATEGORY_RECOMMENDATION);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m167944R(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final Unit m167945S(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke(NotificationCompat.CATEGORY_RECOMMENDATION);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m167946U(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final Unit m167947V(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke(NotificationCompat.CATEGORY_RECOMMENDATION);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m167948X(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m167949Y(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke(NotificationCompat.CATEGORY_RECOMMENDATION);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final String m167950a0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final long m167951c0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final Object m167952f0(Function4 function4, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        return function4.mo2346z(string, string2, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Recommendation m167953g0(String word, String language, long j3, long j4) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        return new Recommendation(word, language, j3, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final String m167954i0(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final Object m167955l0(Function4 function4, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        return function4.mo2346z(string, string2, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Recommendation m167956m0(String word_, String language_, long j3, long j4) {
        Intrinsics.m151744j(word_, "word_");
        Intrinsics.m151744j(language_, "language_");
        return new Recommendation(word_, language_, j3, j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public final Object m167966J(Continuation continuation) {
        RecommendationQueries$clearText$1 recommendationQueries$clearText$1;
        RecommendationQueries recommendationQueries;
        if (continuation instanceof RecommendationQueries$clearText$1) {
            recommendationQueries$clearText$1 = (RecommendationQueries$clearText$1) continuation;
            int i3 = recommendationQueries$clearText$1.f195041o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationQueries$clearText$1.f195041o = i3 - Integer.MIN_VALUE;
            } else {
                recommendationQueries$clearText$1 = new RecommendationQueries$clearText$1(this, continuation);
            }
        } else {
            recommendationQueries$clearText$1 = new RecommendationQueries$clearText$1(this, continuation);
        }
        Object obj = recommendationQueries$clearText$1.f195039m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = recommendationQueries$clearText$1.f195041o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(-1922020514), "DELETE FROM recommendation WHERE word LIKE '% %'", 0, null, 8, null);
            recommendationQueries$clearText$1.f195038l = this;
            recommendationQueries$clearText$1.f195041o = 1;
            if (queryResultM42652a.mo42628d(recommendationQueries$clearText$1) == objF) {
                return objF;
            }
            recommendationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationQueries = (RecommendationQueries) recommendationQueries$clearText$1.f195038l;
            ResultKt.m150695b(obj);
        }
        recommendationQueries.m42578n(-1922020514, new Function1() { // from class: tables.h5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendationQueries.m167940K((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: L */
    public final Query m167967L() {
        return QueryKt.m42591b(843046227, new String[]{NotificationCompat.CATEGORY_RECOMMENDATION}, getDriver(), "Recommendation.sq", "count", "SELECT COUNT(*) FROM recommendation", new Function1() { // from class: tables.z4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(RecommendationQueries.m167941M((SqlCursor) obj));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N */
    public final Object m167968N(final String str, final String str2, Continuation continuation) {
        RecommendationQueries$delete$1 recommendationQueries$delete$1;
        RecommendationQueries recommendationQueries;
        if (continuation instanceof RecommendationQueries$delete$1) {
            recommendationQueries$delete$1 = (RecommendationQueries$delete$1) continuation;
            int i3 = recommendationQueries$delete$1.f195045o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationQueries$delete$1.f195045o = i3 - Integer.MIN_VALUE;
            } else {
                recommendationQueries$delete$1 = new RecommendationQueries$delete$1(this, continuation);
            }
        } else {
            recommendationQueries$delete$1 = new RecommendationQueries$delete$1(this, continuation);
        }
        Object obj = recommendationQueries$delete$1.f195043m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = recommendationQueries$delete$1.f195045o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(383746535), "DELETE FROM recommendation WHERE LOWER(word) = ? AND language = ?", 2, new Function1() { // from class: tables.e5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RecommendationQueries.m167942O(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            recommendationQueries$delete$1.f195042l = this;
            recommendationQueries$delete$1.f195045o = 1;
            if (queryResultMo42647V1.mo42628d(recommendationQueries$delete$1) == objF) {
                return objF;
            }
            recommendationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationQueries = (RecommendationQueries) recommendationQueries$delete$1.f195042l;
            ResultKt.m150695b(obj);
        }
        recommendationQueries.m42578n(383746535, new Function1() { // from class: tables.f5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendationQueries.m167943P((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Q */
    public final Object m167969Q(final String str, final String str2, Continuation continuation) {
        RecommendationQueries$increment$1 recommendationQueries$increment$1;
        RecommendationQueries recommendationQueries;
        if (continuation instanceof RecommendationQueries$increment$1) {
            recommendationQueries$increment$1 = (RecommendationQueries$increment$1) continuation;
            int i3 = recommendationQueries$increment$1.f195049o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationQueries$increment$1.f195049o = i3 - Integer.MIN_VALUE;
            } else {
                recommendationQueries$increment$1 = new RecommendationQueries$increment$1(this, continuation);
            }
        } else {
            recommendationQueries$increment$1 = new RecommendationQueries$increment$1(this, continuation);
        }
        Object obj = recommendationQueries$increment$1.f195047m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = recommendationQueries$increment$1.f195049o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1990765133), "UPDATE recommendation SET count = count + 1 WHERE LOWER(word) = ? AND language = ?", 2, new Function1() { // from class: tables.j5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RecommendationQueries.m167944R(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            recommendationQueries$increment$1.f195046l = this;
            recommendationQueries$increment$1.f195049o = 1;
            if (queryResultMo42647V1.mo42628d(recommendationQueries$increment$1) == objF) {
                return objF;
            }
            recommendationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationQueries = (RecommendationQueries) recommendationQueries$increment$1.f195046l;
            ResultKt.m150695b(obj);
        }
        recommendationQueries.m42578n(-1990765133, new Function1() { // from class: tables.k5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendationQueries.m167945S((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public final Object m167970T(final String str, final String str2, Continuation continuation) {
        RecommendationQueries$insertOrAbort$1 recommendationQueries$insertOrAbort$1;
        RecommendationQueries recommendationQueries;
        if (continuation instanceof RecommendationQueries$insertOrAbort$1) {
            recommendationQueries$insertOrAbort$1 = (RecommendationQueries$insertOrAbort$1) continuation;
            int i3 = recommendationQueries$insertOrAbort$1.f195053o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationQueries$insertOrAbort$1.f195053o = i3 - Integer.MIN_VALUE;
            } else {
                recommendationQueries$insertOrAbort$1 = new RecommendationQueries$insertOrAbort$1(this, continuation);
            }
        } else {
            recommendationQueries$insertOrAbort$1 = new RecommendationQueries$insertOrAbort$1(this, continuation);
        }
        Object obj = recommendationQueries$insertOrAbort$1.f195051m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = recommendationQueries$insertOrAbort$1.f195053o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(2065393240), "INSERT OR ABORT INTO recommendation (word, language, count) VALUES (?, ?, 1)", 2, new Function1() { // from class: tables.c5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RecommendationQueries.m167946U(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            recommendationQueries$insertOrAbort$1.f195050l = this;
            recommendationQueries$insertOrAbort$1.f195053o = 1;
            if (queryResultMo42647V1.mo42628d(recommendationQueries$insertOrAbort$1) == objF) {
                return objF;
            }
            recommendationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationQueries = (RecommendationQueries) recommendationQueries$insertOrAbort$1.f195050l;
            ResultKt.m150695b(obj);
        }
        recommendationQueries.m42578n(2065393240, new Function1() { // from class: tables.d5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendationQueries.m167947V((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: W */
    public final Object m167971W(final String str, final String str2, Continuation continuation) {
        RecommendationQueries$insertOrIgnore$1 recommendationQueries$insertOrIgnore$1;
        RecommendationQueries recommendationQueries;
        if (continuation instanceof RecommendationQueries$insertOrIgnore$1) {
            recommendationQueries$insertOrIgnore$1 = (RecommendationQueries$insertOrIgnore$1) continuation;
            int i3 = recommendationQueries$insertOrIgnore$1.f195057o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationQueries$insertOrIgnore$1.f195057o = i3 - Integer.MIN_VALUE;
            } else {
                recommendationQueries$insertOrIgnore$1 = new RecommendationQueries$insertOrIgnore$1(this, continuation);
            }
        } else {
            recommendationQueries$insertOrIgnore$1 = new RecommendationQueries$insertOrIgnore$1(this, continuation);
        }
        Object obj = recommendationQueries$insertOrIgnore$1.f195055m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = recommendationQueries$insertOrIgnore$1.f195057o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-163700822), "INSERT OR IGNORE INTO recommendation (word, language, count) VALUES (?, ?, 1)", 2, new Function1() { // from class: tables.x4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RecommendationQueries.m167948X(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            recommendationQueries$insertOrIgnore$1.f195054l = this;
            recommendationQueries$insertOrIgnore$1.f195057o = 1;
            if (queryResultMo42647V1.mo42628d(recommendationQueries$insertOrIgnore$1) == objF) {
                return objF;
            }
            recommendationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationQueries = (RecommendationQueries) recommendationQueries$insertOrIgnore$1.f195054l;
            ResultKt.m150695b(obj);
        }
        recommendationQueries.m42578n(-163700822, new Function1() { // from class: tables.y4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendationQueries.m167949Y((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Z */
    public final Query m167972Z() {
        return QueryKt.m42591b(867213919, new String[]{NotificationCompat.CATEGORY_RECOMMENDATION}, getDriver(), "Recommendation.sq", "languages", "SELECT DISTINCT language FROM recommendation", new Function1() { // from class: tables.g5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendationQueries.m167950a0((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final ExecutableQuery m167973b0() {
        return QueryKt.m42590a(1754829834, getDriver(), "Recommendation.sq", "lastInsertRowid", "SELECT last_insert_rowid()", new Function1() { // from class: tables.u4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(RecommendationQueries.m167951c0((SqlCursor) obj));
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public final Query m167974d0(long minCount) {
        return m167975e0(minCount, new Function4() { // from class: tables.v4
            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public final Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                return RecommendationQueries.m167953g0((String) obj, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    public final Query m167975e0(long minCount, final Function4 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return new RecommendationsQuery(this, minCount, new Function1() { // from class: tables.a5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendationQueries.m167952f0(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final Query m167976h0(long minCount, String language) {
        Intrinsics.m151744j(language, "language");
        return new RecommendationsWordsQuery(this, minCount, language, new Function1() { // from class: tables.i5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendationQueries.m167954i0((SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final Query m167977j0(String word, String language) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        return m167978k0(word, language, new Function4() { // from class: tables.w4
            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public final Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                return RecommendationQueries.m167956m0((String) obj, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final Query m167978k0(String word, String language, final Function4 mapper) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(mapper, "mapper");
        return new WordQuery(this, word, language, new Function1() { // from class: tables.b5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendationQueries.m167955l0(mapper, (SqlCursor) obj);
            }
        });
    }
}
