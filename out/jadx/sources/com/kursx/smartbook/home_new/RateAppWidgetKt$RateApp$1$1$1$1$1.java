package com.kursx.smartbook.home_new;

import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home_new.RateAppWidgetKt$RateApp$1$1$1$1$1", m151441f = "RateAppWidget.kt", m151442l = {79}, m151443m = "invokeSuspend")
final class RateAppWidgetKt$RateApp$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110471l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f110472m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutableIntState f110473n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RateAppWidgetKt$RateApp$1$1$1$1$1(Function1 function1, MutableIntState mutableIntState, Continuation continuation) {
        super(2, continuation);
        this.f110472m = function1;
        this.f110473n = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RateAppWidgetKt$RateApp$1$1$1$1$1(this.f110472m, this.f110473n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RateAppWidgetKt$RateApp$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110471l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long jM158179s = DurationKt.m158179s(1, DurationUnit.SECONDS);
            this.f110471l = 1;
            if (DelayKt.m158439c(jM158179s, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f110472m.invoke(Boxing.m151437e(RateAppWidgetKt.m103582e(this.f110473n)));
        return Unit.f175455a;
    }
}
