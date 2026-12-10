package com.kursx.smartbook.shared;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/shared/Result$Success;", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.UseCase$invoke$2", m151441f = "UseCase.kt", m151442l = {14}, m151443m = "invokeSuspend")
final class UseCase$invoke$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result.Success<? extends R>>, Object> {

    /* JADX INFO: renamed from: l */
    int f118034l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UseCase f118035m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f118036n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UseCase$invoke$2(UseCase useCase, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f118035m = useCase;
        this.f118036n = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UseCase$invoke$2(this.f118035m, this.f118036n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118034l;
        if (i3 == 0) {
            kotlin.ResultKt.m150695b(obj);
            UseCase useCase = this.f118035m;
            Object obj2 = this.f118036n;
            this.f118034l = 1;
            obj = useCase.m108574a(obj2, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
        }
        return new Result.Success(obj);
    }
}
