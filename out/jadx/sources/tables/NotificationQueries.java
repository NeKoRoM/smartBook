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
import com.kursx.smartbook.p211db.model.BaseEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J±\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0091\u0001\u0010\u0013\u001a\u008c\u0001\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ>\u0010\u001e\u001a\u00020\u001d2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0010H\u0086@¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Ltables/NotificationQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function6;", "", "Lkotlin/ParameterName;", "name", "title", "description", "image", "link", "", BaseEntity.f107935ID, "receive_date", "mapper", "Lapp/cash/sqldelight/Query;", "z", "(Lkotlin/jvm/functions/Function6;)Lapp/cash/sqldelight/Query;", "Ltables/Notification;", "y", "()Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/ExecutableQuery;", "I", "()Lapp/cash/sqldelight/ExecutableQuery;", "", "F", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "C", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NotificationQueries extends SuspendingTransacterImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Object m167715A(Function6 function6, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        String string3 = cursor.getString(2);
        String string4 = cursor.getString(3);
        Long l2 = cursor.getLong(4);
        Intrinsics.m151741g(l2);
        String string5 = cursor.getString(5);
        Intrinsics.m151741g(string5);
        return function6.invoke(string, string2, string3, string4, l2, string5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final Notification m167716B(String str, String description, String str2, String str3, long j3, String receive_date) {
        Intrinsics.m151744j(description, "description");
        Intrinsics.m151744j(receive_date, "receive_date");
        return new Notification(str, description, str2, str3, j3, receive_date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Unit m167717D(long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42653c(0, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m167718E(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("notification");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m167719G(String str, String str2, String str3, String str4, String str5, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        execute.mo42654f(2, str3);
        execute.mo42654f(3, str4);
        execute.mo42654f(4, str5);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m167720H(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("notification");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final long m167721J(SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        Long l2 = cursor.getLong(0);
        Intrinsics.m151741g(l2);
        return l2.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public final Object m167729C(final long j3, Continuation continuation) {
        NotificationQueries$delete$1 notificationQueries$delete$1;
        NotificationQueries notificationQueries;
        if (continuation instanceof NotificationQueries$delete$1) {
            notificationQueries$delete$1 = (NotificationQueries$delete$1) continuation;
            int i3 = notificationQueries$delete$1.f194899o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notificationQueries$delete$1.f194899o = i3 - Integer.MIN_VALUE;
            } else {
                notificationQueries$delete$1 = new NotificationQueries$delete$1(this, continuation);
            }
        } else {
            notificationQueries$delete$1 = new NotificationQueries$delete$1(this, continuation);
        }
        Object obj = notificationQueries$delete$1.f194897m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notificationQueries$delete$1.f194899o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-785689127), "DELETE FROM notification WHERE _id >= ?", 1, new Function1() { // from class: tables.x1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NotificationQueries.m167717D(j3, (SqlPreparedStatement) obj2);
                }
            });
            notificationQueries$delete$1.f194896l = this;
            notificationQueries$delete$1.f194899o = 1;
            if (queryResultMo42647V1.mo42628d(notificationQueries$delete$1) == objF) {
                return objF;
            }
            notificationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notificationQueries = (NotificationQueries) notificationQueries$delete$1.f194896l;
            ResultKt.m150695b(obj);
        }
        notificationQueries.m42578n(-785689127, new Function1() { // from class: tables.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NotificationQueries.m167718E((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: F */
    public final Object m167730F(final String str, final String str2, final String str3, final String str4, final String str5, Continuation continuation) {
        NotificationQueries$insert$1 notificationQueries$insert$1;
        NotificationQueries notificationQueries;
        if (continuation instanceof NotificationQueries$insert$1) {
            notificationQueries$insert$1 = (NotificationQueries$insert$1) continuation;
            int i3 = notificationQueries$insert$1.f194903o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                notificationQueries$insert$1.f194903o = i3 - Integer.MIN_VALUE;
            } else {
                notificationQueries$insert$1 = new NotificationQueries$insert$1(this, continuation);
            }
        } else {
            notificationQueries$insert$1 = new NotificationQueries$insert$1(this, continuation);
        }
        Object obj = notificationQueries$insert$1.f194901m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = notificationQueries$insert$1.f194903o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-634023193), "INSERT INTO notification (title, description, image, link, receive_date) VALUES(?, ?, ?, ?, ?)", 5, new Function1() { // from class: tables.b2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NotificationQueries.m167719G(str, str2, str3, str4, str5, (SqlPreparedStatement) obj2);
                }
            });
            notificationQueries$insert$1.f194900l = this;
            notificationQueries$insert$1.f194903o = 1;
            if (queryResultMo42647V1.mo42628d(notificationQueries$insert$1) == objF) {
                return objF;
            }
            notificationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notificationQueries = (NotificationQueries) notificationQueries$insert$1.f194900l;
            ResultKt.m150695b(obj);
        }
        notificationQueries.m42578n(-634023193, new Function1() { // from class: tables.c2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NotificationQueries.m167720H((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: I */
    public final ExecutableQuery m167731I() {
        return QueryKt.m42590a(-2007560104, getDriver(), "Notification.sq", "lastInsertRowid", "SELECT last_insert_rowid()", new Function1() { // from class: tables.z1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(NotificationQueries.m167721J((SqlCursor) obj));
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final Query m167732y() {
        return m167733z(new Function6() { // from class: tables.a2
            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return NotificationQueries.m167716B((String) obj, (String) obj2, (String) obj3, (String) obj4, ((Long) obj5).longValue(), (String) obj6);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public final Query m167733z(final Function6 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return QueryKt.m42591b(1508132915, new String[]{"notification"}, getDriver(), "Notification.sq", "all", "SELECT `notification`.`title`, `notification`.`description`, `notification`.`image`, `notification`.`link`, `notification`.`_id`, `notification`.`receive_date` FROM notification", new Function1() { // from class: tables.d2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationQueries.m167715A(mapper, (SqlCursor) obj);
            }
        });
    }
}
