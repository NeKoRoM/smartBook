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
import com.json.C13371cr;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002./B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JÃ\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u008b\u0001\u0010\u0013\u001a\u0086\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u007f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062`\u0010\u0013\u001a\\\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u0007\u0010\u001cJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0 2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100#¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\bH\u0086@¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\u00020&2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b+\u0010*J0\u0010,\u001a\u00020&2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0086@¢\u0006\u0004\b,\u0010-¨\u00060"}, m150671d2 = {"Ltables/OfflineTranslationQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "word", "direction", "translator", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", C13371cr.f99728n, "", "count", BaseEntity.f107935ID, "mapper", "Lapp/cash/sqldelight/Query;", "a0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function6;)Lapp/cash/sqldelight/Query;", "Ltables/Offline_translation;", "Z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "Lkotlin/Function4;", "language", "(Lkotlin/jvm/functions/Function4;)Lapp/cash/sqldelight/Query;", "Ltables/RecommendationsForMigration;", "S", "()Lapp/cash/sqldelight/Query;", "", "L", "(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/ExecutableQuery;", "Q", "()Lapp/cash/sqldelight/ExecutableQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "N", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TranslationQuery", "GetSavedCacheWordsQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OfflineTranslationQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00150\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, m150671d2 = {"Ltables/OfflineTranslationQueries$GetSavedCacheWordsQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "", "word", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/OfflineTranslationQueries;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Collection;", "getWord", "()Ljava/util/Collection;", "c", "Ljava/lang/String;", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class GetSavedCacheWordsQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Collection word;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ OfflineTranslationQueries f194907e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetSavedCacheWordsQuery(OfflineTranslationQueries offlineTranslationQueries, Collection word, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(word, "word");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194907e = offlineTranslationQueries;
            this.word = word;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167773i(GetSavedCacheWordsQuery getSavedCacheWordsQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            int i3 = 0;
            for (T t2 : getSavedCacheWordsQuery.word) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                executeQuery.mo42654f(i3, (String) t2);
                i3 = i4;
            }
            executeQuery.mo42654f(getSavedCacheWordsQuery.word.size(), getSavedCacheWordsQuery.direction);
            executeQuery.mo42654f(getSavedCacheWordsQuery.word.size() + 1, getSavedCacheWordsQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            String strM42576l = this.f194907e.m42576l(this.word.size());
            return this.f194907e.getDriver().mo42649q0(null, "SELECT DISTINCT word FROM offline_translation WHERE word IN " + strM42576l + " AND direction = ? AND translator = ?", mapper, this.word.size() + 2, new Function1() { // from class: tables.r2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OfflineTranslationQueries.GetSavedCacheWordsQuery.m167773i(this.f195203b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194907e.getDriver().mo42646U1(new String[]{"offline_translation"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194907e.getDriver().mo42651v1(new String[]{"offline_translation"}, listener);
        }

        public String toString() {
            return "OfflineTranslation.sq:getSavedCacheWords";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m150671d2 = {"Ltables/OfflineTranslationQueries$TranslationQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "word", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/OfflineTranslationQueries;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getWord", "c", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class TranslationQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String word;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ OfflineTranslationQueries f194911e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranslationQuery(OfflineTranslationQueries offlineTranslationQueries, String word, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(word, "word");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194911e = offlineTranslationQueries;
            this.word = word;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167775i(TranslationQuery translationQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, translationQuery.word);
            executeQuery.mo42654f(1, translationQuery.direction);
            executeQuery.mo42654f(2, translationQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194911e.getDriver().mo42649q0(491110592, "SELECT `offline_translation`.`word`, `offline_translation`.`translator`, `offline_translation`.`direction`, `offline_translation`.`response`, `offline_translation`.`count`, `offline_translation`.`_id` FROM offline_translation WHERE word = ? AND direction = ? AND translator = ?", mapper, 3, new Function1() { // from class: tables.s2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OfflineTranslationQueries.TranslationQuery.m167775i(this.f195215b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194911e.getDriver().mo42646U1(new String[]{"offline_translation"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194911e.getDriver().mo42651v1(new String[]{"offline_translation"}, listener);
        }

        public String toString() {
            return "OfflineTranslation.sq:translation";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineTranslationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m167740H(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("offline_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m167741J(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167742K(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("offline_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final String m167743M(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m167744O(String str, String str2, String str3, String str4, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        execute.mo42654f(2, str3);
        execute.mo42654f(3, str4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m167745P(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("offline_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final long m167746R(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Object m167747U(Function4 function4, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(2);
        Intrinsics.m151741g(string2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        return function4.mo2346z(l2, string, string2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final RecommendationsForMigration m167748V(long j3, String word, String language, long j4) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        return new RecommendationsForMigration(j3, word, language, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m167749X(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("offline_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m167750Y(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Object m167751b0(Function6 function6, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        String string3 = cursor.getString(2);
        Intrinsics.m151741g(string3);
        String string4 = cursor.getString(3);
        Intrinsics.m151741g(string4);
        Long l2 = cursor.getLong(4);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(5);
        Intrinsics.m151741g(l3);
        return function6.invoke(string, string2, string3, string4, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Offline_translation m167752c0(String word_, String translator_, String direction_, String response, long j3, long j4) {
        Intrinsics.m151744j(word_, "word_");
        Intrinsics.m151744j(translator_, "translator_");
        Intrinsics.m151744j(direction_, "direction_");
        Intrinsics.m151744j(response, "response");
        return new Offline_translation(word_, translator_, direction_, response, j3, j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public final Object m167762G(Continuation continuation) {
        OfflineTranslationQueries$clear$1 offlineTranslationQueries$clear$1;
        OfflineTranslationQueries offlineTranslationQueries;
        if (continuation instanceof OfflineTranslationQueries$clear$1) {
            offlineTranslationQueries$clear$1 = (OfflineTranslationQueries$clear$1) continuation;
            int i3 = offlineTranslationQueries$clear$1.f194915o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationQueries$clear$1.f194915o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationQueries$clear$1 = new OfflineTranslationQueries$clear$1(this, continuation);
            }
        } else {
            offlineTranslationQueries$clear$1 = new OfflineTranslationQueries$clear$1(this, continuation);
        }
        Object obj = offlineTranslationQueries$clear$1.f194913m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationQueries$clear$1.f194915o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(-1260586084), "DELETE FROM offline_translation", 0, null, 8, null);
            offlineTranslationQueries$clear$1.f194912l = this;
            offlineTranslationQueries$clear$1.f194915o = 1;
            if (queryResultM42652a.mo42628d(offlineTranslationQueries$clear$1) == objF) {
                return objF;
            }
            offlineTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationQueries = (OfflineTranslationQueries) offlineTranslationQueries$clear$1.f194912l;
            ResultKt.m150695b(obj);
        }
        offlineTranslationQueries.m42578n(-1260586084, new Function1() { // from class: tables.l2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return OfflineTranslationQueries.m167740H((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public final Object m167763I(final String str, Continuation continuation) {
        OfflineTranslationQueries$delete$1 offlineTranslationQueries$delete$1;
        OfflineTranslationQueries offlineTranslationQueries;
        if (continuation instanceof OfflineTranslationQueries$delete$1) {
            offlineTranslationQueries$delete$1 = (OfflineTranslationQueries$delete$1) continuation;
            int i3 = offlineTranslationQueries$delete$1.f194919o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationQueries$delete$1.f194919o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationQueries$delete$1 = new OfflineTranslationQueries$delete$1(this, continuation);
            }
        } else {
            offlineTranslationQueries$delete$1 = new OfflineTranslationQueries$delete$1(this, continuation);
        }
        Object obj = offlineTranslationQueries$delete$1.f194917m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationQueries$delete$1.f194919o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-401085892), "DELETE FROM offline_translation WHERE translator = ?", 1, new Function1() { // from class: tables.o2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OfflineTranslationQueries.m167741J(str, (SqlPreparedStatement) obj2);
                }
            });
            offlineTranslationQueries$delete$1.f194916l = this;
            offlineTranslationQueries$delete$1.f194919o = 1;
            if (queryResultMo42647V1.mo42628d(offlineTranslationQueries$delete$1) == objF) {
                return objF;
            }
            offlineTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationQueries = (OfflineTranslationQueries) offlineTranslationQueries$delete$1.f194916l;
            ResultKt.m150695b(obj);
        }
        offlineTranslationQueries.m42578n(-401085892, new Function1() { // from class: tables.p2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return OfflineTranslationQueries.m167742K((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: L */
    public final Query m167764L(Collection word, String direction, String translator) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return new GetSavedCacheWordsQuery(this, word, direction, translator, new Function1() { // from class: tables.e2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineTranslationQueries.m167743M((SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N */
    public final Object m167765N(final String str, final String str2, final String str3, final String str4, Continuation continuation) {
        OfflineTranslationQueries$insert$1 offlineTranslationQueries$insert$1;
        OfflineTranslationQueries offlineTranslationQueries;
        if (continuation instanceof OfflineTranslationQueries$insert$1) {
            offlineTranslationQueries$insert$1 = (OfflineTranslationQueries$insert$1) continuation;
            int i3 = offlineTranslationQueries$insert$1.f194923o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationQueries$insert$1.f194923o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationQueries$insert$1 = new OfflineTranslationQueries$insert$1(this, continuation);
            }
        } else {
            offlineTranslationQueries$insert$1 = new OfflineTranslationQueries$insert$1(this, continuation);
        }
        Object obj = offlineTranslationQueries$insert$1.f194921m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationQueries$insert$1.f194923o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-249419958), "INSERT OR IGNORE INTO offline_translation (word, translator, direction, response, count) VALUES (?, ?, ?, ?, 1)", 4, new Function1() { // from class: tables.j2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OfflineTranslationQueries.m167744O(str, str2, str3, str4, (SqlPreparedStatement) obj2);
                }
            });
            offlineTranslationQueries$insert$1.f194920l = this;
            offlineTranslationQueries$insert$1.f194923o = 1;
            if (queryResultMo42647V1.mo42628d(offlineTranslationQueries$insert$1) == objF) {
                return objF;
            }
            offlineTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationQueries = (OfflineTranslationQueries) offlineTranslationQueries$insert$1.f194920l;
            ResultKt.m150695b(obj);
        }
        offlineTranslationQueries.m42578n(-249419958, new Function1() { // from class: tables.k2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return OfflineTranslationQueries.m167745P((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Q */
    public final ExecutableQuery m167766Q() {
        return QueryKt.m42590a(1756871509, getDriver(), "OfflineTranslation.sq", "lastInsertRowid", "SELECT last_insert_rowid()", new Function1() { // from class: tables.i2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(OfflineTranslationQueries.m167746R((SqlCursor) obj));
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public final Query m167767S() {
        return m167768T(new Function4() { // from class: tables.f2
            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public final Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                return OfflineTranslationQueries.m167748V(((Long) obj).longValue(), (String) obj2, (String) obj3, ((Long) obj4).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final Query m167768T(final Function4 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1690172942, new String[]{"offline_translation"}, getDriver(), "OfflineTranslation.sq", "recommendationsForMigration", "SELECT _id, word AS word, SUBSTR(direction,0,3) AS language, count AS count FROM offline_translation WHERE count > 1", new Function1() { // from class: tables.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineTranslationQueries.m167747U(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: W */
    public final Object m167769W(final String str, Continuation continuation) {
        OfflineTranslationQueries$resetAfterMigration$1 offlineTranslationQueries$resetAfterMigration$1;
        OfflineTranslationQueries offlineTranslationQueries;
        if (continuation instanceof OfflineTranslationQueries$resetAfterMigration$1) {
            offlineTranslationQueries$resetAfterMigration$1 = (OfflineTranslationQueries$resetAfterMigration$1) continuation;
            int i3 = offlineTranslationQueries$resetAfterMigration$1.f194927o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationQueries$resetAfterMigration$1.f194927o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationQueries$resetAfterMigration$1 = new OfflineTranslationQueries$resetAfterMigration$1(this, continuation);
            }
        } else {
            offlineTranslationQueries$resetAfterMigration$1 = new OfflineTranslationQueries$resetAfterMigration$1(this, continuation);
        }
        Object obj = offlineTranslationQueries$resetAfterMigration$1.f194925m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationQueries$resetAfterMigration$1.f194927o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-526358640), "UPDATE offline_translation SET count = 0 WHERE word = ?", 1, new Function1() { // from class: tables.m2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OfflineTranslationQueries.m167750Y(str, (SqlPreparedStatement) obj2);
                }
            });
            offlineTranslationQueries$resetAfterMigration$1.f194924l = this;
            offlineTranslationQueries$resetAfterMigration$1.f194927o = 1;
            if (queryResultMo42647V1.mo42628d(offlineTranslationQueries$resetAfterMigration$1) == objF) {
                return objF;
            }
            offlineTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationQueries = (OfflineTranslationQueries) offlineTranslationQueries$resetAfterMigration$1.f194924l;
            ResultKt.m150695b(obj);
        }
        offlineTranslationQueries.m42578n(-526358640, new Function1() { // from class: tables.n2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return OfflineTranslationQueries.m167749X((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Z */
    public final Query m167770Z(String word, String direction, String translator) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return m167771a0(word, direction, translator, new Function6() { // from class: tables.q2
            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return OfflineTranslationQueries.m167752c0((String) obj, (String) obj2, (String) obj3, (String) obj4, ((Long) obj5).longValue(), ((Long) obj6).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final Query m167771a0(String word, String direction, String translator, final Function6 mapper) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(mapper, "mapper");
        return new TranslationQuery(this, word, direction, translator, new Function1() { // from class: tables.g2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineTranslationQueries.m167751b0(mapper, (SqlCursor) obj);
            }
        });
    }
}
