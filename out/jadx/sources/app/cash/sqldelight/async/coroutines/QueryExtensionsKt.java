package app.cash.sqldelight.async.coroutines;

import app.cash.sqldelight.ExecutableQuery;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0005\u001a&\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/ExecutableQuery;", "", "a", "(Lapp/cash/sqldelight/ExecutableQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "sqldelight-async-extensions"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class QueryExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m42612a(final ExecutableQuery executableQuery, Continuation continuation) {
        return executableQuery.mo42580a(new Function1<SqlCursor, QueryResult<List<Object>>>() { // from class: app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsList$2

            /* JADX INFO: renamed from: app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsList$2$1 */
            /* JADX INFO: loaded from: classes14.dex */
            @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, ""}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsList$2$1", m151441f = "QueryExtensions.kt", m151442l = {14, 15}, m151443m = "invokeSuspend")
            static final class C37171 extends SuspendLambda implements Function1<Continuation<? super List<Object>>, Object> {

                /* JADX INFO: renamed from: l */
                int f49497l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ QueryResult f49498m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ List f49499n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ ExecutableQuery f49500o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ SqlCursor f49501p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C37171(QueryResult queryResult, List list, ExecutableQuery executableQuery, SqlCursor sqlCursor, Continuation continuation) {
                    super(1, continuation);
                    this.f49498m = queryResult;
                    this.f49499n = list;
                    this.f49500o = executableQuery;
                    this.f49501p = sqlCursor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C37171(this.f49498m, this.f49499n, this.f49500o, this.f49501p, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation continuation) {
                    return ((C37171) create(continuation)).invokeSuspend(Unit.f175455a);
                }

                /* JADX WARN: Code duplicated, block: B:18:0x0053 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:21:0x005c  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0051 -> B:19:0x0054). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                        int r1 = r4.f49497l
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        kotlin.ResultKt.m150695b(r5)
                        goto L54
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L1a:
                        kotlin.ResultKt.m150695b(r5)
                        goto L2c
                    L1e:
                        kotlin.ResultKt.m150695b(r5)
                        app.cash.sqldelight.db.QueryResult r5 = r4.f49498m
                        r4.f49497l = r3
                        java.lang.Object r5 = r5.mo42628d(r4)
                        if (r5 != r0) goto L2c
                        return r0
                    L2c:
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        boolean r5 = r5.booleanValue()
                        if (r5 == 0) goto L71
                        java.util.List r5 = r4.f49499n
                        app.cash.sqldelight.ExecutableQuery r1 = r4.f49500o
                        kotlin.jvm.functions.Function1 r1 = r1.getMapper()
                        app.cash.sqldelight.db.SqlCursor r3 = r4.f49501p
                        java.lang.Object r1 = r1.invoke(r3)
                        r5.add(r1)
                    L45:
                        app.cash.sqldelight.db.SqlCursor r5 = r4.f49501p
                        app.cash.sqldelight.db.QueryResult r5 = r5.next()
                        r4.f49497l = r2
                        java.lang.Object r5 = r5.mo42628d(r4)
                        if (r5 != r0) goto L54
                        return r0
                    L54:
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        boolean r5 = r5.booleanValue()
                        if (r5 == 0) goto L6e
                        java.util.List r5 = r4.f49499n
                        app.cash.sqldelight.ExecutableQuery r1 = r4.f49500o
                        kotlin.jvm.functions.Function1 r1 = r1.getMapper()
                        app.cash.sqldelight.db.SqlCursor r3 = r4.f49501p
                        java.lang.Object r1 = r1.invoke(r3)
                        r5.add(r1)
                        goto L45
                    L6e:
                        java.util.List r5 = r4.f49499n
                        return r5
                    L71:
                        java.util.List r5 = r4.f49499n
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsList$2.C37171.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final QueryResult invoke(SqlCursor cursor) {
                Intrinsics.m151744j(cursor, "cursor");
                QueryResult next = cursor.next();
                ArrayList arrayList = new ArrayList();
                if (next instanceof QueryResult.AsyncValue) {
                    return QueryResult.AsyncValue.m42630b(QueryResult.AsyncValue.m42631c(new C37171(next, arrayList, executableQuery, cursor, null)));
                }
                if (!(next instanceof QueryResult.Value)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!((Boolean) next.getValue()).booleanValue()) {
                    return QueryResult.Value.m42639b(QueryResult.Value.m42640c(arrayList));
                }
                arrayList.add(executableQuery.getMapper().invoke(cursor));
                while (((Boolean) cursor.next().getValue()).booleanValue()) {
                    arrayList.add(executableQuery.getMapper().invoke(cursor));
                }
                return QueryResult.Value.m42639b(QueryResult.Value.m42640c(arrayList));
            }
        }).mo42628d(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m42613b(ExecutableQuery executableQuery, Continuation continuation) {
        QueryExtensionsKt$awaitAsOne$1 queryExtensionsKt$awaitAsOne$1;
        if (continuation instanceof QueryExtensionsKt$awaitAsOne$1) {
            queryExtensionsKt$awaitAsOne$1 = (QueryExtensionsKt$awaitAsOne$1) continuation;
            int i3 = queryExtensionsKt$awaitAsOne$1.f49504n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                queryExtensionsKt$awaitAsOne$1.f49504n = i3 - Integer.MIN_VALUE;
            } else {
                queryExtensionsKt$awaitAsOne$1 = new QueryExtensionsKt$awaitAsOne$1(continuation);
            }
        } else {
            queryExtensionsKt$awaitAsOne$1 = new QueryExtensionsKt$awaitAsOne$1(continuation);
        }
        Object objM42614c = queryExtensionsKt$awaitAsOne$1.f49503m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = queryExtensionsKt$awaitAsOne$1.f49504n;
        if (i4 == 0) {
            ResultKt.m150695b(objM42614c);
            queryExtensionsKt$awaitAsOne$1.f49502l = executableQuery;
            queryExtensionsKt$awaitAsOne$1.f49504n = 1;
            objM42614c = m42614c(executableQuery, queryExtensionsKt$awaitAsOne$1);
            if (objM42614c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            executableQuery = (ExecutableQuery) queryExtensionsKt$awaitAsOne$1.f49502l;
            ResultKt.m150695b(objM42614c);
        }
        if (objM42614c != null) {
            return objM42614c;
        }
        throw new NullPointerException("ResultSet returned null for " + executableQuery);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m42614c(final ExecutableQuery executableQuery, Continuation continuation) {
        return executableQuery.mo42580a(new Function1<SqlCursor, QueryResult<Object>>() { // from class: app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsOneOrNull$2

            /* JADX INFO: renamed from: app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsOneOrNull$2$1 */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, ""}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.QueryExtensionsKt$awaitAsOneOrNull$2$1", m151441f = "QueryExtensions.kt", m151442l = {40, 42}, m151443m = "invokeSuspend")
            @SourceDebugExtension
            static final class C37181 extends SuspendLambda implements Function1<Continuation<Object>, Object> {

                /* JADX INFO: renamed from: l */
                Object f49506l;

                /* JADX INFO: renamed from: m */
                int f49507m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ QueryResult f49508n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ ExecutableQuery f49509o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ SqlCursor f49510p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C37181(QueryResult queryResult, ExecutableQuery executableQuery, SqlCursor sqlCursor, Continuation continuation) {
                    super(1, continuation);
                    this.f49508n = queryResult;
                    this.f49509o = executableQuery;
                    this.f49510p = sqlCursor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C37181(this.f49508n, this.f49509o, this.f49510p, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation continuation) {
                    return ((C37181) create(continuation)).invokeSuspend(Unit.f175455a);
                }

                /* JADX WARN: Code duplicated, block: B:23:0x0061 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:24:0x0062  */
                /* JADX WARN: Instruction removed from duplicated block: B:24:0x0062, please report this as an issue */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object obj2;
                    boolean zBooleanValue;
                    ExecutableQuery executableQuery;
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f49507m;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            ResultKt.m150695b(obj);
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj2 = this.f49506l;
                            ResultKt.m150695b(obj);
                        }
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        executableQuery = this.f49509o;
                        if (!zBooleanValue) {
                            return obj2;
                        }
                        throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery).toString());
                    }
                    ResultKt.m150695b(obj);
                    QueryResult queryResult = this.f49508n;
                    this.f49507m = 1;
                    obj = queryResult.mo42628d(this);
                    if (obj == objF) {
                        return objF;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    Object objInvoke = this.f49509o.getMapper().invoke(this.f49510p);
                    QueryResult next = this.f49510p.next();
                    this.f49506l = objInvoke;
                    this.f49507m = 2;
                    Object objMo42628d = next.mo42628d(this);
                    if (objMo42628d == objF) {
                        return objF;
                    }
                    obj2 = objInvoke;
                    obj = objMo42628d;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    executableQuery = this.f49509o;
                    if (!zBooleanValue) {
                        return obj2;
                    }
                    throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery).toString());
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final QueryResult invoke(SqlCursor cursor) {
                Intrinsics.m151744j(cursor, "cursor");
                QueryResult next = cursor.next();
                if (next instanceof QueryResult.AsyncValue) {
                    return QueryResult.AsyncValue.m42630b(QueryResult.AsyncValue.m42631c(new C37181(next, executableQuery, cursor, null)));
                }
                if (!(next instanceof QueryResult.Value)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!((Boolean) next.getValue()).booleanValue()) {
                    return QueryResult.Value.m42639b(QueryResult.Value.m42640c(null));
                }
                Object objInvoke = executableQuery.getMapper().invoke(cursor);
                boolean zBooleanValue = ((Boolean) cursor.next().getValue()).booleanValue();
                ExecutableQuery executableQuery2 = executableQuery;
                if (!zBooleanValue) {
                    return QueryResult.Value.m42639b(QueryResult.Value.m42640c(objInvoke));
                }
                throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery2).toString());
            }
        }).mo42628d(continuation);
    }
}
