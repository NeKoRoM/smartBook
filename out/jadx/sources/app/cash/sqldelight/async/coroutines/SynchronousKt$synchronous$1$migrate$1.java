package app.cash.sqldelight.async.coroutines;

import app.cash.sqldelight.p011db.AfterVersion;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import java.util.Arrays;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.SynchronousKt$synchronous$1$migrate$1", m151441f = "Synchronous.kt", m151442l = {24}, m151443m = "invokeSuspend")
final class SynchronousKt$synchronous$1$migrate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f49516l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SqlSchema f49517m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SqlDriver f49518n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f49519o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f49520p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ AfterVersion[] f49521q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SynchronousKt$synchronous$1$migrate$1(SqlSchema sqlSchema, SqlDriver sqlDriver, long j3, long j4, AfterVersion[] afterVersionArr, Continuation continuation) {
        super(2, continuation);
        this.f49517m = sqlSchema;
        this.f49518n = sqlDriver;
        this.f49519o = j3;
        this.f49520p = j4;
        this.f49521q = afterVersionArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SynchronousKt$synchronous$1$migrate$1(this.f49517m, this.f49518n, this.f49519o, this.f49520p, this.f49521q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SynchronousKt$synchronous$1$migrate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f49516l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SqlSchema sqlSchema = this.f49517m;
            SqlDriver sqlDriver = this.f49518n;
            long j3 = this.f49519o;
            long j4 = this.f49520p;
            AfterVersion[] afterVersionArr = this.f49521q;
            Function1 getter = ((QueryResult.AsyncValue) sqlSchema.mo42618a(sqlDriver, j3, j4, (AfterVersion[]) Arrays.copyOf(afterVersionArr, afterVersionArr.length))).getGetter();
            this.f49516l = 1;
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
