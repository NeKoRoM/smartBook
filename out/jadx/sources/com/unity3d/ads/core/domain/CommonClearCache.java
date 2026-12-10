package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/CommonClearCache;", "Lcom/unity3d/ads/core/domain/ClearCache;", "cacheRepository", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lcom/unity3d/ads/core/data/repository/CacheRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CommonClearCache implements ClearCache {

    @NotNull
    private final CacheRepository cacheRepository;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonClearCache$invoke$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonClearCache", m151441f = "CommonClearCache.kt", m151442l = {18, 19}, m151443m = "invoke")
    static final class C185321 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185321(Continuation<? super C185321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonClearCache.this.invoke(this);
        }
    }

    public CommonClearCache(@NotNull CacheRepository cacheRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.m151744j(cacheRepository, "cacheRepository");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.ClearCache
    @Nullable
    public Object invoke(@NotNull Continuation<? super Unit> continuation) {
        C185321 c185321;
        CommonClearCache commonClearCache;
        long j3;
        CommonClearCache commonClearCache2;
        long j4;
        long j5;
        if (continuation instanceof C185321) {
            c185321 = (C185321) continuation;
            int i3 = c185321.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185321.label = i3 - Integer.MIN_VALUE;
            } else {
                c185321 = new C185321(continuation);
            }
        } else {
            c185321 = new C185321(continuation);
        }
        Object cacheSize = c185321.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185321.label;
        if (i4 != 0) {
            if (i4 == 1) {
                j3 = c185321.J$0;
                commonClearCache = (CommonClearCache) c185321.L$0;
                ResultKt.m150695b(cacheSize);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = c185321.J$1;
                j4 = c185321.J$0;
                commonClearCache2 = (CommonClearCache) c185321.L$0;
                ResultKt.m150695b(cacheSize);
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(commonClearCache2.sendDiagnosticEvent, "native_initialize_clear_cache_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j4))), null, MapsKt.m151196g(TuplesKt.m150704a("size_kb", Boxing.m151437e((int) (j5 / ((long) 1024))))), null, 20, null);
            return Unit.f175455a;
        }
        ResultKt.m150695b(cacheSize);
        long jM158198a = TimeSource.Monotonic.f180624a.m158198a();
        CacheRepository cacheRepository = this.cacheRepository;
        c185321.L$0 = this;
        c185321.J$0 = jM158198a;
        c185321.label = 1;
        cacheSize = cacheRepository.getCacheSize(c185321);
        if (cacheSize == objF) {
            return objF;
        }
        commonClearCache = this;
        j3 = jM158198a;
        long jLongValue = ((Number) cacheSize).longValue();
        CacheRepository cacheRepository2 = commonClearCache.cacheRepository;
        c185321.L$0 = commonClearCache;
        c185321.J$0 = j3;
        c185321.J$1 = jLongValue;
        c185321.label = 2;
        if (cacheRepository2.clearCache(c185321) == objF) {
            return objF;
        }
        commonClearCache2 = commonClearCache;
        j4 = j3;
        j5 = jLongValue;
        SendDiagnosticEvent.DefaultImpls.invoke$default(commonClearCache2.sendDiagnosticEvent, "native_initialize_clear_cache_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j4))), null, MapsKt.m151196g(TuplesKt.m150704a("size_kb", Boxing.m151437e((int) (j5 / ((long) 1024))))), null, 20, null);
        return Unit.f175455a;
    }
}
