package tables;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J&\u0010\u0013\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/NotTranslatableQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", "text", "direction", "translator", "Lapp/cash/sqldelight/Query;", "", "A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "", "H", "(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "C", "", "E", "(Ljava/util/Collection;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CountQuery", "FindNotTranslatableQuery", "CountOfListQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NotTranslatableQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00150\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, m150671d2 = {"Ltables/NotTranslatableQueries$CountOfListQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "", "text", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/NotTranslatableQueries;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Collection;", "getText", "()Ljava/util/Collection;", "c", "Ljava/lang/String;", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class CountOfListQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Collection text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ NotTranslatableQueries f194869e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountOfListQuery(NotTranslatableQueries notTranslatableQueries, Collection text, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194869e = notTranslatableQueries;
            this.text = text;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167704i(CountOfListQuery countOfListQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            int i3 = 0;
            for (T t2 : countOfListQuery.text) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                executeQuery.mo42654f(i3, (String) t2);
                i3 = i4;
            }
            executeQuery.mo42654f(countOfListQuery.text.size(), countOfListQuery.direction);
            executeQuery.mo42654f(countOfListQuery.text.size() + 1, countOfListQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            String strM42576l = this.f194869e.m42576l(this.text.size());
            return this.f194869e.getDriver().mo42649q0(null, "SELECT COUNT(*) FROM not_translatable WHERE text IN " + strM42576l + " AND direction = ? AND translator = ?", mapper, this.text.size() + 2, new Function1() { // from class: tables.u1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotTranslatableQueries.CountOfListQuery.m167704i(this.f195236b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194869e.getDriver().mo42646U1(new String[]{"not_translatable"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194869e.getDriver().mo42651v1(new String[]{"not_translatable"}, listener);
        }

        public String toString() {
            return "NotTranslatable.sq:countOfList";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m150671d2 = {"Ltables/NotTranslatableQueries$CountQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "text", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/NotTranslatableQueries;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getText", "c", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class CountQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ NotTranslatableQueries f194873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountQuery(NotTranslatableQueries notTranslatableQueries, String text, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194873e = notTranslatableQueries;
            this.text = text;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167706i(CountQuery countQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, countQuery.text);
            executeQuery.mo42654f(1, countQuery.direction);
            executeQuery.mo42654f(2, countQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194873e.getDriver().mo42649q0(2073554162, "SELECT COUNT(*) FROM not_translatable WHERE text = ? AND direction = ? AND translator = ?", mapper, 3, new Function1() { // from class: tables.v1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotTranslatableQueries.CountQuery.m167706i(this.f195238b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194873e.getDriver().mo42646U1(new String[]{"not_translatable"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194873e.getDriver().mo42651v1(new String[]{"not_translatable"}, listener);
        }

        public String toString() {
            return "NotTranslatable.sq:count";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00150\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, m150671d2 = {"Ltables/NotTranslatableQueries$FindNotTranslatableQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "", "text", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/NotTranslatableQueries;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Collection;", "getText", "()Ljava/util/Collection;", "c", "Ljava/lang/String;", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class FindNotTranslatableQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Collection text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ NotTranslatableQueries f194877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindNotTranslatableQuery(NotTranslatableQueries notTranslatableQueries, Collection text, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194877e = notTranslatableQueries;
            this.text = text;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167708i(FindNotTranslatableQuery findNotTranslatableQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            int i3 = 0;
            for (T t2 : findNotTranslatableQuery.text) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                executeQuery.mo42654f(i3, (String) t2);
                i3 = i4;
            }
            executeQuery.mo42654f(findNotTranslatableQuery.text.size(), findNotTranslatableQuery.direction);
            executeQuery.mo42654f(findNotTranslatableQuery.text.size() + 1, findNotTranslatableQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            String strM42576l = this.f194877e.m42576l(this.text.size());
            return this.f194877e.getDriver().mo42649q0(null, "SELECT DISTINCT text FROM not_translatable WHERE text IN " + strM42576l + " AND direction = ? AND translator = ?", mapper, this.text.size() + 2, new Function1() { // from class: tables.w1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotTranslatableQueries.FindNotTranslatableQuery.m167708i(this.f195242b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194877e.getDriver().mo42646U1(new String[]{"not_translatable"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194877e.getDriver().mo42651v1(new String[]{"not_translatable"}, listener);
        }

        public String toString() {
            return "NotTranslatable.sq:findNotTranslatable";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotTranslatableQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final long m167682B(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final long m167683D(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Unit m167684F(Collection collection, String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        int i3 = 0;
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            execute.mo42654f(i3, (String) obj);
            i3 = i4;
        }
        execute.mo42654f(collection.size(), str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m167685G(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("not_translatable");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final String m167686I(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167687K(String str, String str2, String str3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        execute.mo42654f(2, str3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m167688L(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("not_translatable");
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: A */
    public final Query m167698A(String text, String direction, String translator) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return new CountQuery(this, text, direction, translator, new Function1() { // from class: tables.t1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(NotTranslatableQueries.m167682B((SqlCursor) obj));
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public final Query m167699C(Collection text, String direction, String translator) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return new CountOfListQuery(this, text, direction, translator, new Function1() { // from class: tables.s1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(NotTranslatableQueries.m167683D((SqlCursor) obj));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: E */
    public final Object m167700E(final Collection collection, final String str, Continuation continuation) {
        NotTranslatableQueries$delete$1 notTranslatableQueries$delete$1;
        NotTranslatableQueries notTranslatableQueries;
        if (continuation instanceof NotTranslatableQueries$delete$1) {
            notTranslatableQueries$delete$1 = (NotTranslatableQueries$delete$1) continuation;
            int i3 = notTranslatableQueries$delete$1.f194881o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notTranslatableQueries$delete$1.f194881o = i3 - Integer.MIN_VALUE;
            } else {
                notTranslatableQueries$delete$1 = new NotTranslatableQueries$delete$1(this, continuation);
            }
        } else {
            notTranslatableQueries$delete$1 = new NotTranslatableQueries$delete$1(this, continuation);
        }
        Object obj = notTranslatableQueries$delete$1.f194879m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notTranslatableQueries$delete$1.f194881o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String strM42576l = m42576l(collection.size());
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(null, "DELETE FROM not_translatable WHERE text IN " + strM42576l + " AND direction = ?", collection.size() + 1, new Function1() { // from class: tables.p1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NotTranslatableQueries.m167684F(collection, str, (SqlPreparedStatement) obj2);
                }
            });
            notTranslatableQueries$delete$1.f194878l = this;
            notTranslatableQueries$delete$1.f194881o = 1;
            if (queryResultMo42647V1.mo42628d(notTranslatableQueries$delete$1) == objF) {
                return objF;
            }
            notTranslatableQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notTranslatableQueries = (NotTranslatableQueries) notTranslatableQueries$delete$1.f194878l;
            ResultKt.m150695b(obj);
        }
        notTranslatableQueries.m42578n(-125213144, new Function1() { // from class: tables.q1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NotTranslatableQueries.m167685G((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: H */
    public final Query m167701H(Collection text, String direction, String translator) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return new FindNotTranslatableQuery(this, text, direction, translator, new Function1() { // from class: tables.r1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotTranslatableQueries.m167686I((SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public final Object m167702J(final String str, final String str2, final String str3, Continuation continuation) {
        NotTranslatableQueries$insert$1 notTranslatableQueries$insert$1;
        NotTranslatableQueries notTranslatableQueries;
        if (continuation instanceof NotTranslatableQueries$insert$1) {
            notTranslatableQueries$insert$1 = (NotTranslatableQueries$insert$1) continuation;
            int i3 = notTranslatableQueries$insert$1.f194885o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notTranslatableQueries$insert$1.f194885o = i3 - Integer.MIN_VALUE;
            } else {
                notTranslatableQueries$insert$1 = new NotTranslatableQueries$insert$1(this, continuation);
            }
        } else {
            notTranslatableQueries$insert$1 = new NotTranslatableQueries$insert$1(this, continuation);
        }
        Object obj = notTranslatableQueries$insert$1.f194883m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notTranslatableQueries$insert$1.f194885o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(26452790), "INSERT OR IGNORE INTO not_translatable (text, translator, direction) VALUES (?, ?, ?)", 3, new Function1() { // from class: tables.n1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NotTranslatableQueries.m167687K(str, str2, str3, (SqlPreparedStatement) obj2);
                }
            });
            notTranslatableQueries$insert$1.f194882l = this;
            notTranslatableQueries$insert$1.f194885o = 1;
            if (queryResultMo42647V1.mo42628d(notTranslatableQueries$insert$1) == objF) {
                return objF;
            }
            notTranslatableQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notTranslatableQueries = (NotTranslatableQueries) notTranslatableQueries$insert$1.f194882l;
            ResultKt.m150695b(obj);
        }
        notTranslatableQueries.m42578n(26452790, new Function1() { // from class: tables.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NotTranslatableQueries.m167688L((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }
}
