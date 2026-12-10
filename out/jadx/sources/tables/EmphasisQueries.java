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
import com.json.C13371cr;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002$%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jr\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0016Jj\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0007*\u00020\u00062K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001f\u0010 J \u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\"\u0010#J \u0010\u0007\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0007\u0010#¨\u0006&"}, m150671d2 = {"Ltables/EmphasisQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "hash", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", C13371cr.f99728n, "", BaseEntity.f107935ID, "mapper", "Lapp/cash/sqldelight/Query;", "M", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)Lapp/cash/sqldelight/Query;", "Ltables/Emphasis;", "L", "(Ljava/lang/String;)Lapp/cash/sqldelight/Query;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Q", "(Lkotlin/jvm/functions/Function3;)Lapp/cash/sqldelight/Query;", "P", "()Lapp/cash/sqldelight/Query;", "", "E", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "W", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetQuery", "CountOfQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EmphasisQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/EmphasisQueries$CountOfQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "hash", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/EmphasisQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHash", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class CountOfQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String hash;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EmphasisQueries f194820c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountOfQuery(EmphasisQueries emphasisQueries, String hash, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(hash, "hash");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194820c = emphasisQueries;
            this.hash = hash;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167636i(CountOfQuery countOfQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, countOfQuery.hash);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194820c.getDriver().mo42649q0(1958921511, "SELECT COUNT(*) FROM emphasis WHERE hash = ?", mapper, 1, new Function1() { // from class: tables.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EmphasisQueries.CountOfQuery.m167636i(this.f195237b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194820c.getDriver().mo42646U1(new String[]{"emphasis"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194820c.getDriver().mo42651v1(new String[]{"emphasis"}, listener);
        }

        public String toString() {
            return "Emphasis.sq:countOf";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u00112\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Ltables/EmphasisQueries$GetQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "hash", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/EmphasisQueries;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHash", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String hash;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EmphasisQueries f194822c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetQuery(EmphasisQueries emphasisQueries, String hash, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(hash, "hash");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194822c = emphasisQueries;
            this.hash = hash;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167638i(GetQuery getQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, getQuery.hash);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194822c.getDriver().mo42649q0(-634709577, "SELECT `emphasis`.`hash`, `emphasis`.`response`, `emphasis`.`_id` FROM emphasis WHERE hash = ?", mapper, 1, new Function1() { // from class: tables.w0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EmphasisQueries.GetQuery.m167638i(this.f195241b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194822c.getDriver().mo42646U1(new String[]{"emphasis"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194822c.getDriver().mo42651v1(new String[]{"emphasis"}, listener);
        }

        public String toString() {
            return "Emphasis.sq:get";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmphasisQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Unit m167605F(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("emphasis");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final long m167606H(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m167607J(String str, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m167608K(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("emphasis");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Object m167609N(Function3 function3, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        return function3.invoke(string, string2, l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Emphasis m167610O(String hash_, String response, long j3) {
        Intrinsics.m151744j(hash_, "hash_");
        Intrinsics.m151744j(response, "response");
        return new Emphasis(hash_, response, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Object m167611R(Function3 function3, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        Long l2 = cursor.getLong(2);
        Intrinsics.m151741g(l2);
        return function3.invoke(string, string2, l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final Emphasis m167612S(String hash, String response, long j3) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(response, "response");
        return new Emphasis(hash, response, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m167613U(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final Unit m167614V(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("emphasis");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m167615X(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("emphasis");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m167616Y(String str, String str2, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: E */
    public final Object m167626E(Continuation continuation) {
        EmphasisQueries$clear$1 emphasisQueries$clear$1;
        EmphasisQueries emphasisQueries;
        if (continuation instanceof EmphasisQueries$clear$1) {
            emphasisQueries$clear$1 = (EmphasisQueries$clear$1) continuation;
            int i3 = emphasisQueries$clear$1.f194826o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisQueries$clear$1.f194826o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisQueries$clear$1 = new EmphasisQueries$clear$1(this, continuation);
            }
        } else {
            emphasisQueries$clear$1 = new EmphasisQueries$clear$1(this, continuation);
        }
        Object obj = emphasisQueries$clear$1.f194824m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisQueries$clear$1.f194826o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(-74044306), "DELETE FROM emphasis", 0, null, 8, null);
            emphasisQueries$clear$1.f194823l = this;
            emphasisQueries$clear$1.f194826o = 1;
            if (queryResultM42652a.mo42628d(emphasisQueries$clear$1) == objF) {
                return objF;
            }
            emphasisQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisQueries = (EmphasisQueries) emphasisQueries$clear$1.f194823l;
            ResultKt.m150695b(obj);
        }
        emphasisQueries.m42578n(-74044306, new Function1() { // from class: tables.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EmphasisQueries.m167605F((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: G */
    public final Query m167627G(String hash) {
        Intrinsics.m151744j(hash, "hash");
        return new CountOfQuery(this, hash, new Function1() { // from class: tables.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(EmphasisQueries.m167606H((SqlCursor) obj));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public final Object m167628I(final String str, Continuation continuation) {
        EmphasisQueries$delete$1 emphasisQueries$delete$1;
        EmphasisQueries emphasisQueries;
        if (continuation instanceof EmphasisQueries$delete$1) {
            emphasisQueries$delete$1 = (EmphasisQueries$delete$1) continuation;
            int i3 = emphasisQueries$delete$1.f194830o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisQueries$delete$1.f194830o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisQueries$delete$1 = new EmphasisQueries$delete$1(this, continuation);
            }
        } else {
            emphasisQueries$delete$1 = new EmphasisQueries$delete$1(this, continuation);
        }
        Object obj = emphasisQueries$delete$1.f194828m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisQueries$delete$1.f194830o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(2021970858), "DELETE FROM emphasis WHERE hash = ?", 1, new Function1() { // from class: tables.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EmphasisQueries.m167607J(str, (SqlPreparedStatement) obj2);
                }
            });
            emphasisQueries$delete$1.f194827l = this;
            emphasisQueries$delete$1.f194830o = 1;
            if (queryResultMo42647V1.mo42628d(emphasisQueries$delete$1) == objF) {
                return objF;
            }
            emphasisQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisQueries = (EmphasisQueries) emphasisQueries$delete$1.f194827l;
            ResultKt.m150695b(obj);
        }
        emphasisQueries.m42578n(2021970858, new Function1() { // from class: tables.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EmphasisQueries.m167608K((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: L */
    public final Query m167629L(String hash) {
        Intrinsics.m151744j(hash, "hash");
        return m167630M(hash, new Function3() { // from class: tables.n0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return EmphasisQueries.m167610O((String) obj, (String) obj2, ((Long) obj3).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public final Query m167630M(String hash, final Function3 mapper) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetQuery(this, hash, new Function1() { // from class: tables.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmphasisQueries.m167609N(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    public final Query m167631P() {
        return m167632Q(new Function3() { // from class: tables.o0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return EmphasisQueries.m167612S((String) obj, (String) obj2, ((Long) obj3).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public final Query m167632Q(final Function3 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1880308134, new String[]{"emphasis"}, getDriver(), "Emphasis.sq", "getForEditing", "SELECT `emphasis`.`hash`, `emphasis`.`response`, `emphasis`.`_id` FROM emphasis WHERE response LIKE '%|%'", new Function1() { // from class: tables.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmphasisQueries.m167611R(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public final Object m167633T(final String str, final String str2, Continuation continuation) {
        EmphasisQueries$insert$1 emphasisQueries$insert$1;
        EmphasisQueries emphasisQueries;
        if (continuation instanceof EmphasisQueries$insert$1) {
            emphasisQueries$insert$1 = (EmphasisQueries$insert$1) continuation;
            int i3 = emphasisQueries$insert$1.f194834o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisQueries$insert$1.f194834o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisQueries$insert$1 = new EmphasisQueries$insert$1(this, continuation);
            }
        } else {
            emphasisQueries$insert$1 = new EmphasisQueries$insert$1(this, continuation);
        }
        Object obj = emphasisQueries$insert$1.f194832m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisQueries$insert$1.f194834o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-2121330504), "INSERT INTO emphasis (hash, response) VALUES (?, ?)", 2, new Function1() { // from class: tables.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EmphasisQueries.m167613U(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            emphasisQueries$insert$1.f194831l = this;
            emphasisQueries$insert$1.f194834o = 1;
            if (queryResultMo42647V1.mo42628d(emphasisQueries$insert$1) == objF) {
                return objF;
            }
            emphasisQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisQueries = (EmphasisQueries) emphasisQueries$insert$1.f194831l;
            ResultKt.m150695b(obj);
        }
        emphasisQueries.m42578n(-2121330504, new Function1() { // from class: tables.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EmphasisQueries.m167614V((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: W */
    public final Object m167634W(final String str, final String str2, Continuation continuation) {
        EmphasisQueries$update$1 emphasisQueries$update$1;
        EmphasisQueries emphasisQueries;
        if (continuation instanceof EmphasisQueries$update$1) {
            emphasisQueries$update$1 = (EmphasisQueries$update$1) continuation;
            int i3 = emphasisQueries$update$1.f194838o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                emphasisQueries$update$1.f194838o = i3 - Integer.MIN_VALUE;
            } else {
                emphasisQueries$update$1 = new EmphasisQueries$update$1(this, continuation);
            }
        } else {
            emphasisQueries$update$1 = new EmphasisQueries$update$1(this, continuation);
        }
        Object obj = emphasisQueries$update$1.f194836m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = emphasisQueries$update$1.f194838o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1776384312), "UPDATE emphasis SET response = ? WHERE hash = ?", 2, new Function1() { // from class: tables.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EmphasisQueries.m167616Y(str, str2, (SqlPreparedStatement) obj2);
                }
            });
            emphasisQueries$update$1.f194835l = this;
            emphasisQueries$update$1.f194838o = 1;
            if (queryResultMo42647V1.mo42628d(emphasisQueries$update$1) == objF) {
                return objF;
            }
            emphasisQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            emphasisQueries = (EmphasisQueries) emphasisQueries$update$1.f194835l;
            ResultKt.m150695b(obj);
        }
        emphasisQueries.m42578n(-1776384312, new Function1() { // from class: tables.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return EmphasisQueries.m167615X((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }
}
