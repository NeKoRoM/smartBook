package tables;

import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Ltables/RewordReferenceQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", "word", "", "part_of_speech", "", "t", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RewordReferenceQueries extends SuspendingTransacterImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewordReferenceQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m167991u(String str, long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42653c(1, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m167992v(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("reword_reference");
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m167993t(final String str, final long j3, Continuation continuation) {
        RewordReferenceQueries$insert$1 rewordReferenceQueries$insert$1;
        RewordReferenceQueries rewordReferenceQueries;
        if (continuation instanceof RewordReferenceQueries$insert$1) {
            rewordReferenceQueries$insert$1 = (RewordReferenceQueries$insert$1) continuation;
            int i3 = rewordReferenceQueries$insert$1.f195065o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rewordReferenceQueries$insert$1.f195065o = i3 - Integer.MIN_VALUE;
            } else {
                rewordReferenceQueries$insert$1 = new RewordReferenceQueries$insert$1(this, continuation);
            }
        } else {
            rewordReferenceQueries$insert$1 = new RewordReferenceQueries$insert$1(this, continuation);
        }
        Object obj = rewordReferenceQueries$insert$1.f195063m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rewordReferenceQueries$insert$1.f195065o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(539968640), "INSERT OR REPLACE INTO `reword_reference`(`word`,`part_of_speech`) VALUES (?,?)", 2, new Function1() { // from class: tables.o5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RewordReferenceQueries.m167991u(str, j3, (SqlPreparedStatement) obj2);
                }
            });
            rewordReferenceQueries$insert$1.f195062l = this;
            rewordReferenceQueries$insert$1.f195065o = 1;
            if (queryResultMo42647V1.mo42628d(rewordReferenceQueries$insert$1) == objF) {
                return objF;
            }
            rewordReferenceQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rewordReferenceQueries = (RewordReferenceQueries) rewordReferenceQueries$insert$1.f195062l;
            ResultKt.m150695b(obj);
        }
        rewordReferenceQueries.m42578n(539968640, new Function1() { // from class: tables.p5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RewordReferenceQueries.m167992v((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }
}
