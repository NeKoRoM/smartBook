package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C22534u1 implements InterfaceC22476t1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CoroutineDispatcher f159059a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22599v1 f159060b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ArrayList f159061c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Object f159062d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u1$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.aab.AdBlockerControllerImpl$detectAdBlocker$2", m151441f = "AdBlockerControllerImpl.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f159063b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u1$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes6.dex */
        static final class C28398a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C22534u1 f159065b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C28398a(C22534u1 c22534u1) {
                super(1);
                this.f159065b = c22534u1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C22534u1.m141270a(this.f159065b);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u1$a$b */
        /* JADX INFO: loaded from: classes8.dex */
        static final class b implements InterfaceC22725x1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ CancellableContinuation<Unit> f159066a;

            b(CancellableContinuationImpl cancellableContinuationImpl) {
                this.f159066a = cancellableContinuationImpl;
            }

            @Override // com.yandex.mobile.ads.impl.InterfaceC22725x1
            /* JADX INFO: renamed from: a */
            public final void mo141272a() {
                if (this.f159066a.isActive()) {
                    CancellableContinuation<Unit> cancellableContinuation = this.f159066a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(Unit.f175455a));
                }
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C22534u1.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C22534u1.this.new a((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f159063b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C22534u1 c22534u1 = C22534u1.this;
                this.f159063b = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                cancellableContinuationImpl.m158328C();
                cancellableContinuationImpl.mo158298O(new C28398a(c22534u1));
                C22534u1.m141271a(c22534u1, new b(cancellableContinuationImpl));
                Object objM158345v = cancellableContinuationImpl.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(this);
                }
                if (objM158345v == objF) {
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

    public C22534u1(@NotNull Context context, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull C22599v1 adBlockerDetector) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.m151744j(adBlockerDetector, "adBlockerDetector");
        this.f159059a = coroutineDispatcher;
        this.f159060b = adBlockerDetector;
        this.f159061c = new ArrayList();
        this.f159062d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static final void m141270a(C22534u1 c22534u1) {
        List listO1;
        synchronized (c22534u1.f159062d) {
            listO1 = CollectionsKt.m151137o1(c22534u1.f159061c);
            c22534u1.f159061c.clear();
            Unit unit = Unit.f175455a;
        }
        Iterator it = listO1.iterator();
        while (it.hasNext()) {
            c22534u1.f159060b.m141813a((InterfaceC22725x1) it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m141271a(C22534u1 c22534u1, InterfaceC22725x1 interfaceC22725x1) {
        synchronized (c22534u1.f159062d) {
            c22534u1.f159061c.add(interfaceC22725x1);
            c22534u1.f159060b.m141814b(interfaceC22725x1);
            Unit unit = Unit.f175455a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22476t1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo140928a(@NotNull Continuation<? super Unit> continuation) {
        Object objM158288g = BuildersKt.m158288g(this.f159059a, new a(null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
