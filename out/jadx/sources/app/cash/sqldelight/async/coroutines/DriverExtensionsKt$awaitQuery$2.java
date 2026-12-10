package app.cash.sqldelight.async.coroutines;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"R", "Lapp/cash/sqldelight/db/SqlCursor;", "it", "Lapp/cash/sqldelight/db/QueryResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lapp/cash/sqldelight/db/SqlCursor;)Lapp/cash/sqldelight/db/QueryResult;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class DriverExtensionsKt$awaitQuery$2 extends Lambda implements Function1<SqlCursor, QueryResult<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f49492g;

    /* JADX INFO: renamed from: app.cash.sqldelight.async.coroutines.DriverExtensionsKt$awaitQuery$2$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "R"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.DriverExtensionsKt$awaitQuery$2$1", m151441f = "DriverExtensions.kt", m151442l = {15}, m151443m = "invokeSuspend")
    static final class C37161 extends SuspendLambda implements Function1<Continuation<Object>, Object> {

        /* JADX INFO: renamed from: l */
        int f49493l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Function2 f49494m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SqlCursor f49495n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C37161(Function2 function2, SqlCursor sqlCursor, Continuation continuation) {
            super(1, continuation);
            this.f49494m = function2;
            this.f49495n = sqlCursor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C37161(this.f49494m, this.f49495n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C37161) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f49493l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function2 function2 = this.f49494m;
                SqlCursor sqlCursor = this.f49495n;
                this.f49493l = 1;
                obj = function2.invoke(sqlCursor, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final QueryResult invoke(SqlCursor it) {
        Intrinsics.m151744j(it, "it");
        return QueryResult.AsyncValue.m42630b(QueryResult.AsyncValue.m42631c(new C37161(this.f49492g, it, null)));
    }
}
