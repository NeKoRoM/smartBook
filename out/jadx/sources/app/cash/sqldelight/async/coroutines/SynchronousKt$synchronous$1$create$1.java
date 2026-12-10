package app.cash.sqldelight.async.coroutines;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.SynchronousKt$synchronous$1$create$1", m151441f = "Synchronous.kt", m151442l = {14}, m151443m = "invokeSuspend")
final class SynchronousKt$synchronous$1$create$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f49513l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SqlSchema f49514m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SqlDriver f49515n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SynchronousKt$synchronous$1$create$1(SqlSchema sqlSchema, SqlDriver sqlDriver, Continuation continuation) {
        super(2, continuation);
        this.f49514m = sqlSchema;
        this.f49515n = sqlDriver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SynchronousKt$synchronous$1$create$1(this.f49514m, this.f49515n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SynchronousKt$synchronous$1$create$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f49513l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 getter = ((QueryResult.AsyncValue) this.f49514m.mo42619b(this.f49515n)).getGetter();
            this.f49513l = 1;
            if (QueryResult.AsyncValue.m42629a(getter, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
