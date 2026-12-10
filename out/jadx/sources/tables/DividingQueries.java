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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J¬\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2u\u0010\u0013\u001aq\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\bH\u0086@¢\u0006\u0004\b!\u0010\"J \u0010#\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0086@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Ltables/DividingQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "bookId", "", "chapter", "type", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "book_id", "indexes", BaseEntity.f107935ID, "mapper", "Lapp/cash/sqldelight/Query;", "L", "(JLjava/lang/String;JLkotlin/jvm/functions/Function5;)Lapp/cash/sqldelight/Query;", "Ltables/Dividing;", "K", "(JLjava/lang/String;J)Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/ExecutableQuery;", "R", "()Lapp/cash/sqldelight/ExecutableQuery;", "", "O", "(JLjava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "H", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetByQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DividingQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\"\u0004\b\u0001\u0010\u00142\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00150\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d¨\u0006#"}, m150671d2 = {"Ltables/DividingQueries$GetByQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "bookId", "", "chapter", "type", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/DividingQueries;JLjava/lang/String;JLkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getBookId", "()J", "c", "Ljava/lang/String;", "getChapter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getType", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class GetByQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long bookId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String chapter;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final long type;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ DividingQueries f194799e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetByQuery(DividingQueries dividingQueries, long j3, String chapter, long j4, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(chapter, "chapter");
            Intrinsics.m151744j(mapper, "mapper");
            this.f194799e = dividingQueries;
            this.bookId = j3;
            this.chapter = chapter;
            this.type = j4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m167597i(GetByQuery getByQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42653c(0, Long.valueOf(getByQuery.bookId));
            executeQuery.mo42654f(1, getByQuery.chapter);
            executeQuery.mo42653c(2, Long.valueOf(getByQuery.type));
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f194799e.getDriver().mo42649q0(360402996, "SELECT `dividing`.`book_id`, `dividing`.`chapter`, `dividing`.`indexes`, `dividing`.`type`, `dividing`.`_id` FROM dividing WHERE book_id = ? AND chapter = ? AND type = ?", mapper, 3, new Function1() { // from class: tables.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DividingQueries.GetByQuery.m167597i(this.f195150b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194799e.getDriver().mo42646U1(new String[]{"dividing"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f194799e.getDriver().mo42651v1(new String[]{"dividing"}, listener);
        }

        public String toString() {
            return "Dividing.sq:getBy";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividingQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Unit m167570D(long j3, long j4, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42653c(1, Long.valueOf(j4));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m167571E(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("dividing");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m167572G(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("dividing");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m167573I(long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m167574J(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("dividing");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Object m167575M(Function5 function5, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        String string = cursor.getString(1);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(2);
        Intrinsics.m151741g(string2);
        Long l3 = cursor.getLong(3);
        Intrinsics.m151741g(l3);
        Long l4 = cursor.getLong(4);
        Intrinsics.m151741g(l4);
        return function5.mo15299w(l2, string, string2, l3, l4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Dividing m167576N(long j3, String chapter_, String indexes, long j4, long j5) {
        Intrinsics.m151744j(chapter_, "chapter_");
        Intrinsics.m151744j(indexes, "indexes");
        return new Dividing(j3, chapter_, indexes, j4, j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m167577P(long j3, String str, String str2, long j4, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        execute.mo42654f(1, str);
        execute.mo42654f(2, str2);
        execute.mo42653c(3, Long.valueOf(j4));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m167578Q(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("dividing");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final long m167579S(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public final Object m167589C(final long j3, final long j4, Continuation continuation) {
        DividingQueries$delete$1 dividingQueries$delete$1;
        DividingQueries dividingQueries;
        if (continuation instanceof DividingQueries$delete$1) {
            dividingQueries$delete$1 = (DividingQueries$delete$1) continuation;
            int i3 = dividingQueries$delete$1.f194803o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingQueries$delete$1.f194803o = i3 - Integer.MIN_VALUE;
            } else {
                dividingQueries$delete$1 = new DividingQueries$delete$1(this, continuation);
            }
        } else {
            dividingQueries$delete$1 = new DividingQueries$delete$1(this, continuation);
        }
        Object obj = dividingQueries$delete$1.f194801m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingQueries$delete$1.f194803o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1798501212), "DELETE FROM dividing WHERE book_id = ? AND type = ?", 2, new Function1() { // from class: tables.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DividingQueries.m167570D(j3, j4, (SqlPreparedStatement) obj2);
                }
            });
            dividingQueries$delete$1.f194800l = this;
            dividingQueries$delete$1.f194803o = 1;
            if (queryResultMo42647V1.mo42628d(dividingQueries$delete$1) == objF) {
                return objF;
            }
            dividingQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingQueries = (DividingQueries) dividingQueries$delete$1.f194800l;
            ResultKt.m150695b(obj);
        }
        dividingQueries.m42578n(-1798501212, new Function1() { // from class: tables.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DividingQueries.m167571E((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m167590F(Continuation continuation) {
        DividingQueries$deleteAll$1 dividingQueries$deleteAll$1;
        DividingQueries dividingQueries;
        if (continuation instanceof DividingQueries$deleteAll$1) {
            dividingQueries$deleteAll$1 = (DividingQueries$deleteAll$1) continuation;
            int i3 = dividingQueries$deleteAll$1.f194807o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingQueries$deleteAll$1.f194807o = i3 - Integer.MIN_VALUE;
            } else {
                dividingQueries$deleteAll$1 = new DividingQueries$deleteAll$1(this, continuation);
            }
        } else {
            dividingQueries$deleteAll$1 = new DividingQueries$deleteAll$1(this, continuation);
        }
        Object obj = dividingQueries$deleteAll$1.f194805m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingQueries$deleteAll$1.f194807o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(567476829), "DELETE FROM dividing", 0, null, 8, null);
            dividingQueries$deleteAll$1.f194804l = this;
            dividingQueries$deleteAll$1.f194807o = 1;
            if (queryResultM42652a.mo42628d(dividingQueries$deleteAll$1) == objF) {
                return objF;
            }
            dividingQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingQueries = (DividingQueries) dividingQueries$deleteAll$1.f194804l;
            ResultKt.m150695b(obj);
        }
        dividingQueries.m42578n(567476829, new Function1() { // from class: tables.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DividingQueries.m167572G((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m167591H(final long j3, Continuation continuation) {
        DividingQueries$deleteById$1 dividingQueries$deleteById$1;
        DividingQueries dividingQueries;
        if (continuation instanceof DividingQueries$deleteById$1) {
            dividingQueries$deleteById$1 = (DividingQueries$deleteById$1) continuation;
            int i3 = dividingQueries$deleteById$1.f194811o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingQueries$deleteById$1.f194811o = i3 - Integer.MIN_VALUE;
            } else {
                dividingQueries$deleteById$1 = new DividingQueries$deleteById$1(this, continuation);
            }
        } else {
            dividingQueries$deleteById$1 = new DividingQueries$deleteById$1(this, continuation);
        }
        Object obj = dividingQueries$deleteById$1.f194809m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingQueries$deleteById$1.f194811o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(411953814), "DELETE FROM dividing WHERE _id = ?", 1, new Function1() { // from class: tables.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DividingQueries.m167573I(j3, (SqlPreparedStatement) obj2);
                }
            });
            dividingQueries$deleteById$1.f194808l = this;
            dividingQueries$deleteById$1.f194811o = 1;
            if (queryResultMo42647V1.mo42628d(dividingQueries$deleteById$1) == objF) {
                return objF;
            }
            dividingQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingQueries = (DividingQueries) dividingQueries$deleteById$1.f194808l;
            ResultKt.m150695b(obj);
        }
        dividingQueries.m42578n(411953814, new Function1() { // from class: tables.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DividingQueries.m167574J((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: K */
    public final Query m167592K(long bookId, String chapter, long type) {
        Intrinsics.m151744j(chapter, "chapter");
        return m167593L(bookId, chapter, type, new Function5() { // from class: tables.y
            @Override // kotlin.jvm.functions.Function5
            /* JADX INFO: renamed from: w */
            public final Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return DividingQueries.m167576N(((Long) obj).longValue(), (String) obj2, (String) obj3, ((Long) obj4).longValue(), ((Long) obj5).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public final Query m167593L(long bookId, String chapter, long type, final Function5 mapper) {
        Intrinsics.m151744j(chapter, "chapter");
        Intrinsics.m151744j(mapper, "mapper");
        return new GetByQuery(this, bookId, chapter, type, new Function1() { // from class: tables.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DividingQueries.m167575M(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: O */
    public final Object m167594O(final long j3, final String str, final String str2, final long j4, Continuation continuation) {
        DividingQueries$insert$1 dividingQueries$insert$1;
        DividingQueries dividingQueries;
        if (continuation instanceof DividingQueries$insert$1) {
            dividingQueries$insert$1 = (DividingQueries$insert$1) continuation;
            int i3 = dividingQueries$insert$1.f194815o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dividingQueries$insert$1.f194815o = i3 - Integer.MIN_VALUE;
            } else {
                dividingQueries$insert$1 = new DividingQueries$insert$1(this, continuation);
            }
        } else {
            dividingQueries$insert$1 = new DividingQueries$insert$1(this, continuation);
        }
        Object obj = dividingQueries$insert$1.f194813m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dividingQueries$insert$1.f194815o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1646835278), "INSERT OR REPLACE INTO dividing (book_id, chapter, indexes, type) VALUES (?, ?, ?, ?)", 4, new Function1() { // from class: tables.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DividingQueries.m167577P(j3, str, str2, j4, (SqlPreparedStatement) obj2);
                }
            });
            dividingQueries$insert$1.f194812l = this;
            dividingQueries$insert$1.f194815o = 1;
            if (queryResultMo42647V1.mo42628d(dividingQueries$insert$1) == objF) {
                return objF;
            }
            dividingQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dividingQueries = (DividingQueries) dividingQueries$insert$1.f194812l;
            ResultKt.m150695b(obj);
        }
        dividingQueries.m42578n(-1646835278, new Function1() { // from class: tables.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DividingQueries.m167578Q((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: R */
    public final ExecutableQuery m167595R() {
        return QueryKt.m42590a(914279917, getDriver(), "Dividing.sq", "lastInsertRowid", "SELECT last_insert_rowid()", new Function1() { // from class: tables.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(DividingQueries.m167579S((SqlCursor) obj));
            }
        });
    }
}
