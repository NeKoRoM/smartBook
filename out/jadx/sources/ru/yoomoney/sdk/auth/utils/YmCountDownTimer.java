package ru.yoomoney.sdk.auth.utils;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B6\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u0000J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015J*\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/utils/YmCountDownTimer;", "", "onTick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "millisUntilFinish", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "job", "Lkotlinx/coroutines/Job;", "safeDuration", "safeStepValue", "pauseTimer", "resumeTimer", "scope", "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "startTimer", IronSourceConstants.EVENTS_DURATION, "stepValue", "stopTimer", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YmCountDownTimer {

    @Nullable
    private Job job;

    @NotNull
    private final Function0<Unit> onFinish;

    @NotNull
    private final Function1<Long, Unit> onTick;
    private long safeDuration;
    private long safeStepValue;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.YmCountDownTimer$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.utils.YmCountDownTimer$startTimer$1", m151441f = "YmCountDownTimer.kt", m151442l = {37}, m151443m = "invokeSuspend")
    public static final class C26867a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f189593a;

        /* JADX INFO: renamed from: b */
        public int f189594b;

        /* JADX INFO: renamed from: c */
        public YmCountDownTimer f189595c;

        /* JADX INFO: renamed from: d */
        public long f189596d;

        /* JADX INFO: renamed from: e */
        public long f189597e;

        /* JADX INFO: renamed from: f */
        public int f189598f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f189599g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ YmCountDownTimer f189600h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f189601i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f189602j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26867a(int i3, YmCountDownTimer ymCountDownTimer, long j3, long j4, Continuation<? super C26867a> continuation) {
            super(2, continuation);
            this.f189599g = i3;
            this.f189600h = ymCountDownTimer;
            this.f189601i = j3;
            this.f189602j = j4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C26867a(this.f189599g, this.f189600h, this.f189601i, this.f189602j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26867a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0036  */
        /* JADX WARN: Code duplicated, block: B:12:0x005f A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005d -> B:13:0x0060). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r13.f189598f
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                int r1 = r13.f189594b
                long r3 = r13.f189597e
                long r5 = r13.f189596d
                int r7 = r13.f189593a
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer r8 = r13.f189595c
                kotlin.ResultKt.m150695b(r14)
                goto L60
            L19:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L21:
                kotlin.ResultKt.m150695b(r14)
                int r14 = r13.f189599g
                int r14 = r14 + r2
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer r1 = r13.f189600h
                long r3 = r13.f189601i
                long r5 = r13.f189602j
                r7 = 0
                r7 = r14
                r8 = r1
                r1 = 0
                r11 = r3
                r3 = r5
                r5 = r11
            L34:
                if (r1 >= r7) goto L62
                long r9 = (long) r1
                long r9 = r9 * r3
                long r9 = r5 - r9
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer.access$setSafeDuration$p(r8, r9)
                kotlin.jvm.functions.Function1 r14 = ru.yoomoney.sdk.auth.utils.YmCountDownTimer.access$getOnTick$p(r8)
                long r9 = ru.yoomoney.sdk.auth.utils.YmCountDownTimer.access$getSafeDuration$p(r8)
                java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.m151438f(r9)
                r14.invoke(r9)
                r13.f189595c = r8
                r13.f189593a = r7
                r13.f189596d = r5
                r13.f189597e = r3
                r13.f189594b = r1
                r13.f189598f = r2
                java.lang.Object r14 = kotlinx.coroutines.DelayKt.m158438b(r3, r13)
                if (r14 != r0) goto L60
                return r0
            L60:
                int r1 = r1 + r2
                goto L34
            L62:
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer r14 = r13.f189600h
                kotlin.jvm.functions.Function0 r14 = ru.yoomoney.sdk.auth.utils.YmCountDownTimer.access$getOnFinish$p(r14)
                r14.invoke()
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer r14 = r13.f189600h
                r0 = 0
                ru.yoomoney.sdk.auth.utils.YmCountDownTimer.access$setJob$p(r14, r0)
                kotlin.Unit r14 = kotlin.Unit.f175455a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.utils.YmCountDownTimer.C26867a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public YmCountDownTimer(@NotNull Function1<? super Long, Unit> onTick, @NotNull Function0<Unit> onFinish) {
        Intrinsics.m151744j(onTick, "onTick");
        Intrinsics.m151744j(onFinish, "onFinish");
        this.onTick = onTick;
        this.onFinish = onFinish;
    }

    public static /* synthetic */ YmCountDownTimer resumeTimer$default(YmCountDownTimer ymCountDownTimer, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            coroutineDispatcher = Dispatchers.m158455c();
        }
        return ymCountDownTimer.resumeTimer(coroutineScope, coroutineDispatcher);
    }

    public static /* synthetic */ YmCountDownTimer startTimer$default(YmCountDownTimer ymCountDownTimer, long j3, CoroutineScope coroutineScope, long j4, CoroutineDispatcher coroutineDispatcher, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j4 = 1000;
        }
        long j5 = j4;
        if ((i3 & 8) != 0) {
            coroutineDispatcher = Dispatchers.m158455c();
        }
        return ymCountDownTimer.startTimer(j3, coroutineScope, j5, coroutineDispatcher);
    }

    @NotNull
    public final YmCountDownTimer pauseTimer() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.job = null;
        return this;
    }

    @NotNull
    public final YmCountDownTimer resumeTimer(@NotNull CoroutineScope scope, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(dispatcher, "dispatcher");
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.job = null;
        startTimer(this.safeDuration, scope, this.safeStepValue, dispatcher);
        return this;
    }

    @NotNull
    public final YmCountDownTimer startTimer(long duration, @NotNull CoroutineScope scope, long stepValue, @NotNull CoroutineDispatcher dispatcher) {
        Job job;
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(dispatcher, "dispatcher");
        this.safeStepValue = stepValue;
        int i3 = (int) (duration / stepValue);
        Job job2 = this.job;
        if (job2 != null && job2.isActive() && (job = this.job) != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.job = BuildersKt__Builders_commonKt.m158294d(scope, dispatcher, null, new C26867a(i3, this, duration, stepValue, null), 2, null);
        return this;
    }

    @NotNull
    public final YmCountDownTimer stopTimer() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.job = null;
        this.safeDuration = 0L;
        this.safeStepValue = 0L;
        return this;
    }
}
