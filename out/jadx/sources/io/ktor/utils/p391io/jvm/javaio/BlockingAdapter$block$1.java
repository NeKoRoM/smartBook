package io.ktor.utils.p391io.jvm.javaio;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.BlockingAdapter$block$1", m151441f = "Blocking.kt", m151442l = {186}, m151443m = "invokeSuspend")
final class BlockingAdapter$block$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f170253l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BlockingAdapter f170254m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingAdapter$block$1(BlockingAdapter blockingAdapter, Continuation continuation) {
        super(1, continuation);
        this.f170254m = blockingAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new BlockingAdapter$block$1(this.f170254m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((BlockingAdapter$block$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170253l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BlockingAdapter blockingAdapter = this.f170254m;
            this.f170253l = 1;
            if (blockingAdapter.mo149141j(this) == objF) {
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
