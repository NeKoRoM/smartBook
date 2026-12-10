package com.yandex.mobile.ads.impl;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ic */
/* JADX INFO: loaded from: classes3.dex */
public final class C21784ic {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final Object f153713g = new Object();

    /* JADX INFO: renamed from: h */
    @Nullable
    private static volatile C21784ic f153714h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f153715i = 0;

    /* JADX INFO: renamed from: a */
    private final long f153716a;

    /* JADX INFO: renamed from: b */
    private final long f153717b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CoroutineScope f153718c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21662gc f153719d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21723hc f153720e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final AtomicBoolean f153721f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ic$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.core.anr.AnrTracker$startTracking$1", m151441f = "AnrTracker.kt", m151442l = {22, 23}, m151443m = "invokeSuspend")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f153722b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C21784ic.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C21784ic.this.new a((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x003b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0049 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0047 -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x003b
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r6.f153722b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.m150695b(r7)
                goto L33
            L1b:
                kotlin.ResultKt.m150695b(r7)
            L1e:
                com.yandex.mobile.ads.impl.ic r7 = com.yandex.mobile.ads.impl.C21784ic.this
                com.yandex.mobile.ads.impl.gc r7 = com.yandex.mobile.ads.impl.C21784ic.m137413a(r7)
                com.yandex.mobile.ads.impl.ic r1 = com.yandex.mobile.ads.impl.C21784ic.this
                long r4 = com.yandex.mobile.ads.impl.C21784ic.m137417c(r1)
                r6.f153722b = r3
                java.lang.Object r7 = r7.m136636a(r4, r6)
                if (r7 != r0) goto L33
                return r0
            L33:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L4a
                com.yandex.mobile.ads.impl.ic r7 = com.yandex.mobile.ads.impl.C21784ic.this
                long r4 = com.yandex.mobile.ads.impl.C21784ic.m137415b(r7)
                r6.f153722b = r2
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.m158438b(r4, r6)
                if (r7 != r0) goto L1e
                return r0
            L4a:
                com.yandex.mobile.ads.impl.ic r7 = com.yandex.mobile.ads.impl.C21784ic.this
                com.yandex.mobile.ads.impl.C21784ic.m137420f(r7)
                com.yandex.mobile.ads.impl.ic r7 = com.yandex.mobile.ads.impl.C21784ic.this
                java.util.concurrent.atomic.AtomicBoolean r7 = com.yandex.mobile.ads.impl.C21784ic.m137418d(r7)
                r0 = 0
                r7.set(r0)
                kotlin.Unit r7 = kotlin.Unit.f175455a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.C21784ic.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private C21784ic(long j3, long j4, CoroutineScope coroutineScope, C21662gc c21662gc, C21723hc c21723hc) {
        this.f153716a = j3;
        this.f153717b = j4;
        this.f153718c = coroutineScope;
        this.f153719d = c21662gc;
        this.f153720e = c21723hc;
        this.f153721f = new AtomicBoolean(false);
    }

    public /* synthetic */ C21784ic(long j3, long j4, CoroutineScope coroutineScope, C21662gc c21662gc, C21723hc c21723hc, int i3) {
        this(j3, j4, coroutineScope, c21662gc, c21723hc);
    }

    /* JADX INFO: renamed from: f */
    public static final void m137420f(C21784ic c21784ic) {
        c21784ic.getClass();
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        Intrinsics.m151741g(stackTrace);
        if (iv1.m137600b(stackTrace)) {
            c21784ic.f153720e.m136946a(stackTrace);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m137421c() {
        if (this.f153721f.getAndSet(true)) {
            return;
        }
        BuildersKt__Builders_commonKt.m158294d(this.f153718c, null, null, new a(null), 3, null);
    }
}
