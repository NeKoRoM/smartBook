package com.kursx.smartbook;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.kursx.smartbook.shared.LoggerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.Migrations$migration6$1", m151441f = "Migrations.kt", m151442l = {162, 165, 166, 167, 168, 169, 170, 171}, m151443m = "invokeSuspend")
final class Migrations$migration6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105515l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SqlDriver f105516m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Migrations f105517n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Migrations$migration6$1(SqlDriver sqlDriver, Migrations migrations, Continuation continuation) {
        super(2, continuation);
        this.f105516m = sqlDriver;
        this.f105517n = migrations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final QueryResult m100041k(SqlCursor sqlCursor) {
        return sqlCursor.next();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m100042o(SqlPreparedStatement sqlPreparedStatement) {
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Migrations$migration6$1(this.f105516m, this.f105517n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Migrations$migration6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[Catch: all -> 0x0017, TRY_ENTER, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:9:0x001a, B:40:0x00d3, B:10:0x001f, B:37:0x00c0, B:11:0x0024, B:34:0x00ad, B:12:0x0029, B:31:0x009a, B:13:0x002d, B:28:0x0087, B:14:0x0031, B:25:0x0074, B:22:0x0062), top: B:46:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Migrations migrations;
        SqlDriver sqlDriver;
        Migrations migrations2;
        SqlDriver sqlDriver2;
        Migrations migrations3;
        SqlDriver sqlDriver3;
        Migrations migrations4;
        SqlDriver sqlDriver4;
        Migrations migrations5;
        SqlDriver sqlDriver5;
        Migrations migrations6;
        SqlDriver sqlDriver6;
        Migrations migrations7;
        SqlDriver sqlDriver7;
        Object objF = IntrinsicsKt.m151432f();
        try {
            switch (this.f105515l) {
                case 0:
                    ResultKt.m150695b(obj);
                    QueryResult queryResultMo42649q0 = this.f105516m.mo42649q0(null, "PRAGMA index_info(reading_time_book_index_v2)", new Function1() { // from class: com.kursx.smartbook.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Migrations$migration6$1.m100041k((SqlCursor) obj2);
                        }
                    }, 0, new Function1() { // from class: com.kursx.smartbook.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Migrations$migration6$1.m100042o((SqlPreparedStatement) obj2);
                        }
                    });
                    this.f105515l = 1;
                    obj = queryResultMo42649q0.mo42628d(this);
                    if (obj == objF) {
                        return objF;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        migrations = this.f105517n;
                        sqlDriver = this.f105516m;
                        Intrinsics.m151741g(sqlDriver);
                        this.f105515l = 2;
                        if (migrations.m100037x(sqlDriver, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", this) == objF) {
                            return objF;
                        }
                        migrations2 = this.f105517n;
                        sqlDriver2 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver2);
                        this.f105515l = 3;
                        if (migrations2.m100037x(sqlDriver2, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", this) == objF) {
                            return objF;
                        }
                        migrations3 = this.f105517n;
                        sqlDriver3 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver3);
                        this.f105515l = 4;
                        if (migrations3.m100037x(sqlDriver3, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", this) == objF) {
                            return objF;
                        }
                        migrations4 = this.f105517n;
                        sqlDriver4 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver4);
                        this.f105515l = 5;
                        if (migrations4.m100037x(sqlDriver4, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", this) == objF) {
                            return objF;
                        }
                        migrations5 = this.f105517n;
                        sqlDriver5 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver5);
                        this.f105515l = 6;
                        if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                            return objF;
                        }
                        migrations6 = this.f105517n;
                        sqlDriver6 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver6);
                        this.f105515l = 7;
                        if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                            return objF;
                        }
                        migrations7 = this.f105517n;
                        sqlDriver7 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver7);
                        this.f105515l = 8;
                        if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                case 1:
                    ResultKt.m150695b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        migrations = this.f105517n;
                        sqlDriver = this.f105516m;
                        Intrinsics.m151741g(sqlDriver);
                        this.f105515l = 2;
                        if (migrations.m100037x(sqlDriver, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", this) == objF) {
                            return objF;
                        }
                        migrations2 = this.f105517n;
                        sqlDriver2 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver2);
                        this.f105515l = 3;
                        if (migrations2.m100037x(sqlDriver2, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", this) == objF) {
                            return objF;
                        }
                        migrations3 = this.f105517n;
                        sqlDriver3 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver3);
                        this.f105515l = 4;
                        if (migrations3.m100037x(sqlDriver3, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", this) == objF) {
                            return objF;
                        }
                        migrations4 = this.f105517n;
                        sqlDriver4 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver4);
                        this.f105515l = 5;
                        if (migrations4.m100037x(sqlDriver4, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", this) == objF) {
                            return objF;
                        }
                        migrations5 = this.f105517n;
                        sqlDriver5 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver5);
                        this.f105515l = 6;
                        if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                            return objF;
                        }
                        migrations6 = this.f105517n;
                        sqlDriver6 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver6);
                        this.f105515l = 7;
                        if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                            return objF;
                        }
                        migrations7 = this.f105517n;
                        sqlDriver7 = this.f105516m;
                        Intrinsics.m151741g(sqlDriver7);
                        this.f105515l = 8;
                        if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                case 2:
                    ResultKt.m150695b(obj);
                    migrations2 = this.f105517n;
                    sqlDriver2 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver2);
                    this.f105515l = 3;
                    if (migrations2.m100037x(sqlDriver2, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", this) == objF) {
                        return objF;
                    }
                    migrations3 = this.f105517n;
                    sqlDriver3 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver3);
                    this.f105515l = 4;
                    if (migrations3.m100037x(sqlDriver3, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", this) == objF) {
                        return objF;
                    }
                    migrations4 = this.f105517n;
                    sqlDriver4 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver4);
                    this.f105515l = 5;
                    if (migrations4.m100037x(sqlDriver4, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", this) == objF) {
                        return objF;
                    }
                    migrations5 = this.f105517n;
                    sqlDriver5 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver5);
                    this.f105515l = 6;
                    if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                        return objF;
                    }
                    migrations6 = this.f105517n;
                    sqlDriver6 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver6);
                    this.f105515l = 7;
                    if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                        return objF;
                    }
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 3:
                    ResultKt.m150695b(obj);
                    migrations3 = this.f105517n;
                    sqlDriver3 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver3);
                    this.f105515l = 4;
                    if (migrations3.m100037x(sqlDriver3, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", this) == objF) {
                        return objF;
                    }
                    migrations4 = this.f105517n;
                    sqlDriver4 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver4);
                    this.f105515l = 5;
                    if (migrations4.m100037x(sqlDriver4, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", this) == objF) {
                        return objF;
                    }
                    migrations5 = this.f105517n;
                    sqlDriver5 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver5);
                    this.f105515l = 6;
                    if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                        return objF;
                    }
                    migrations6 = this.f105517n;
                    sqlDriver6 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver6);
                    this.f105515l = 7;
                    if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                        return objF;
                    }
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 4:
                    ResultKt.m150695b(obj);
                    migrations4 = this.f105517n;
                    sqlDriver4 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver4);
                    this.f105515l = 5;
                    if (migrations4.m100037x(sqlDriver4, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", this) == objF) {
                        return objF;
                    }
                    migrations5 = this.f105517n;
                    sqlDriver5 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver5);
                    this.f105515l = 6;
                    if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                        return objF;
                    }
                    migrations6 = this.f105517n;
                    sqlDriver6 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver6);
                    this.f105515l = 7;
                    if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                        return objF;
                    }
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 5:
                    ResultKt.m150695b(obj);
                    migrations5 = this.f105517n;
                    sqlDriver5 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver5);
                    this.f105515l = 6;
                    if (migrations5.m100037x(sqlDriver5, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", this) == objF) {
                        return objF;
                    }
                    migrations6 = this.f105517n;
                    sqlDriver6 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver6);
                    this.f105515l = 7;
                    if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                        return objF;
                    }
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 6:
                    ResultKt.m150695b(obj);
                    migrations6 = this.f105517n;
                    sqlDriver6 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver6);
                    this.f105515l = 7;
                    if (migrations6.m100037x(sqlDriver6, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", this) == objF) {
                        return objF;
                    }
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 7:
                    ResultKt.m150695b(obj);
                    migrations7 = this.f105517n;
                    sqlDriver7 = this.f105516m;
                    Intrinsics.m151741g(sqlDriver7);
                    this.f105515l = 8;
                    if (migrations7.m100037x(sqlDriver7, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 8:
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            LoggerKt.m108356c(th, null, 2, null);
        }
    }
}
