package com.yandex.mobile.ads.impl;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv */
/* JADX INFO: loaded from: classes.dex */
public final class C21695gv implements InterfaceC21628fv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yn0 f152959a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xg0 f152960b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final zg0 f152961c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final CoroutineDispatcher f152962d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv$a */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.data.repo.DebugPanelReportRepositoryImpl$getReport$2", m151441f = "DebugPanelReportRepositoryImpl.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super yg0>, Object> {
        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C21695gv.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C21695gv.this.new a((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            C22908zu c22908zuMo143276a = C21695gv.this.f152959a.mo143276a();
            C21296av c21296avM143626d = c22908zuMo143276a.m143626d();
            if (c21296avM143626d == null) {
                return yg0.C22837b.f161425a;
            }
            return C21695gv.this.f152961c.m143557a(C21695gv.this.f152960b.m142770a(new C21570ev(c22908zuMo143276a.m143623a(), c22908zuMo143276a.m143628f(), c22908zuMo143276a.m143627e(), c22908zuMo143276a.m143624b(), c21296avM143626d.m134101b(), c21296avM143626d.m134100a())));
        }
    }

    public C21695gv(@NotNull yn0 localDataSource, @NotNull xg0 inspectorReportMapper, @NotNull zg0 reportStorage, @NotNull CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(localDataSource, "localDataSource");
        Intrinsics.m151744j(inspectorReportMapper, "inspectorReportMapper");
        Intrinsics.m151744j(reportStorage, "reportStorage");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.f152959a = localDataSource;
        this.f152960b = inspectorReportMapper;
        this.f152961c = reportStorage;
        this.f152962d = ioDispatcher;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21628fv
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo136466a(@NotNull Continuation<? super yg0> continuation) {
        return BuildersKt.m158288g(this.f152962d, new a(null), continuation);
    }
}
