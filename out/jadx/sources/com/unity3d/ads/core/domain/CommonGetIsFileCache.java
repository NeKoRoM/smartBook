package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/CommonGetIsFileCache;", "Lcom/unity3d/ads/core/domain/GetIsFileCache;", "cacheRepository", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lcom/unity3d/ads/core/data/repository/CacheRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CommonGetIsFileCache implements GetIsFileCache {

    @NotNull
    private final CacheRepository cacheRepository;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonGetIsFileCache$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonGetIsFileCache", m151441f = "CommonGetIsFileCache.kt", m151442l = {22}, m151443m = "invoke")
    static final class C185341 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C185341(Continuation<? super C185341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGetIsFileCache.this.invoke(null, this);
        }
    }

    public CommonGetIsFileCache(@NotNull CacheRepository cacheRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.m151744j(cacheRepository, "cacheRepository");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetIsFileCache
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C185341 c185341;
        CommonGetIsFileCache commonGetIsFileCache;
        long j3;
        if (continuation instanceof C185341) {
            c185341 = (C185341) continuation;
            int i3 = c185341.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185341.label = i3 - Integer.MIN_VALUE;
            } else {
                c185341 = new C185341(continuation);
            }
        } else {
            c185341 = new C185341(continuation);
        }
        Object objDoesFileExist = c185341.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185341.label;
        if (i4 == 0) {
            ResultKt.m150695b(objDoesFileExist);
            long jM158198a = TimeSource.Monotonic.f180624a.m158198a();
            String strI1 = StringsKt.m158032i1(StringsKt.m158024e1(str, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, 2, null), ".", null, 2, null);
            CacheRepository cacheRepository = this.cacheRepository;
            c185341.L$0 = this;
            c185341.L$1 = str;
            c185341.J$0 = jM158198a;
            c185341.label = 1;
            objDoesFileExist = cacheRepository.doesFileExist(strI1, c185341);
            if (objDoesFileExist == objF) {
                return objF;
            }
            commonGetIsFileCache = this;
            j3 = jM158198a;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c185341.J$0;
            str = (String) c185341.L$1;
            commonGetIsFileCache = (CommonGetIsFileCache) c185341.L$0;
            ResultKt.m150695b(objDoesFileExist);
        }
        boolean zBooleanValue = ((Boolean) objDoesFileExist).booleanValue();
        SendDiagnosticEvent.DefaultImpls.invoke$default(commonGetIsFileCache.sendDiagnosticEvent, zBooleanValue ? "native_show_is_file_cached_success_time" : "native_show_is_file_cached_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3))), MapsKt.m151196g(TuplesKt.m150704a("url", str)), null, null, 24, null);
        return Boxing.m151433a(zBooleanValue);
    }
}
