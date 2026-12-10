package com.unity3d.ads.core.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lcom/unity3d/ads/core/utils/CommonCoroutineTimer;", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "job", "Lkotlinx/coroutines/CompletableJob;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "Lkotlinx/coroutines/Job;", "delayStartMillis", "", "repeatMillis", "action", "Lkotlin/Function0;", "", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CommonCoroutineTimer implements CoroutineTimer {

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private final CompletableJob job;

    @NotNull
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", m151441f = "CommonCoroutineTimer.kt", m151442l = {21, 24}, m151443m = "invokeSuspend")
    static final class C186131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $action;
        final /* synthetic */ long $delayStartMillis;
        final /* synthetic */ long $repeatMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C186131(long j3, Function0<Unit> function0, long j4, Continuation<? super C186131> continuation) {
            super(2, continuation);
            this.$delayStartMillis = j3;
            this.$action = function0;
            this.$repeatMillis = j4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C186131 c186131 = new C186131(this.$delayStartMillis, this.$action, this.$repeatMillis, continuation);
            c186131.L$0 = obj;
            return c186131;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C186131) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                long j3 = this.$delayStartMillis;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.m158438b(j3, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.m150695b(obj);
            }
            while (CoroutineScopeKt.m158415i(coroutineScope)) {
                this.$action.invoke();
                long j4 = this.$repeatMillis;
                this.L$0 = coroutineScope;
                this.label = 2;
                if (DelayKt.m158438b(j4, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    public CommonCoroutineTimer(@NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.m151744j(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        CompletableJob completableJobM158647b = SupervisorKt.m158647b(null, 1, null);
        this.job = completableJobM158647b;
        this.scope = CoroutineScopeKt.m158407a(dispatcher.plus(completableJobM158647b));
    }

    @Override // com.unity3d.ads.core.utils.CoroutineTimer
    @NotNull
    public Job start(long delayStartMillis, long repeatMillis, @NotNull Function0<Unit> action) {
        Intrinsics.m151744j(action, "action");
        return BuildersKt__Builders_commonKt.m158294d(this.scope, this.dispatcher, null, new C186131(delayStartMillis, action, repeatMillis, null), 2, null);
    }
}
