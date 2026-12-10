package com.unity3d.ads.core.domain;

import com.google.api.Service;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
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
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J3\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/CommonCacheFile;", "Lcom/unity3d/ads/core/domain/CacheFile;", "cacheRepository", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lcom/unity3d/ads/core/data/repository/CacheRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "Lcom/unity3d/ads/core/data/model/CacheResult;", "url", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "headers", "Lorg/json/JSONArray;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lorg/json/JSONArray;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CommonCacheFile implements CacheFile {

    @NotNull
    private final CacheRepository cacheRepository;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonCacheFile$invoke$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonCacheFile", m151441f = "CommonCacheFile.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invoke")
    static final class C185311 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C185311(Continuation<? super C185311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonCacheFile.this.invoke(null, null, null, 0, this);
        }
    }

    public CommonCacheFile(@NotNull CacheRepository cacheRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.m151744j(cacheRepository, "cacheRepository");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // com.unity3d.ads.core.domain.CacheFile
    @Nullable
    public Object invoke(@NotNull String str, @NotNull AdObject adObject, @Nullable JSONArray jSONArray, int i3, @NotNull Continuation<? super CacheResult> continuation) {
        C185311 c185311;
        long jM158198a;
        String str2;
        Object file;
        CommonCacheFile commonCacheFile;
        AdObject adObject2;
        if (continuation instanceof C185311) {
            c185311 = (C185311) continuation;
            int i4 = c185311.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c185311.label = i4 - Integer.MIN_VALUE;
            } else {
                c185311 = new C185311(continuation);
            }
        } else {
            c185311 = new C185311(continuation);
        }
        C185311 c185312 = c185311;
        Object obj = c185312.result;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = c185312.label;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            jM158198a = TimeSource.Monotonic.f180624a.m158198a();
            CacheRepository cacheRepository = this.cacheRepository;
            String iSO8859String = ProtobufExtensionsKt.toISO8859String(adObject.getOpportunityId());
            c185312.L$0 = this;
            str2 = str;
            c185312.L$1 = str2;
            c185312.L$2 = adObject;
            c185312.J$0 = jM158198a;
            c185312.label = 1;
            file = cacheRepository.getFile(str, iSO8859String, jSONArray, i3, c185312);
            if (file == objF) {
                return objF;
            }
            commonCacheFile = this;
            adObject2 = adObject;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c185312.J$0;
            AdObject adObject3 = (AdObject) c185312.L$2;
            String str3 = (String) c185312.L$1;
            commonCacheFile = (CommonCacheFile) c185312.L$0;
            ResultKt.m150695b(obj);
            jM158198a = j3;
            adObject2 = adObject3;
            file = obj;
            str2 = str3;
        }
        CacheResult cacheResult = (CacheResult) file;
        if (cacheResult instanceof CacheResult.Success) {
            CacheResult.Success success = (CacheResult.Success) cacheResult;
            commonCacheFile.sendDiagnosticEvent.invoke("native_load_cache_success_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a))), MapsKt.m151210o(TuplesKt.m150704a("cache_source", success.getSource().toString()), TuplesKt.m150704a("url", str2), TuplesKt.m150704a("protocol", success.getCachedFile().getProtocol())), MapsKt.m151196g(TuplesKt.m150704a("size_kb", Boxing.m151437e((int) (success.getCachedFile().getContentLength() / ((long) 1024))))), adObject2);
        } else if (cacheResult instanceof CacheResult.Failure) {
            CacheResult.Failure failure = (CacheResult.Failure) cacheResult;
            SendDiagnosticEvent.DefaultImpls.invoke$default(commonCacheFile.sendDiagnosticEvent, "native_load_cache_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a))), MapsKt.m151210o(TuplesKt.m150704a("cache_source", failure.getSource().toString()), TuplesKt.m150704a("url", str2), TuplesKt.m150704a("reason", failure.getError().toString())), null, adObject2, 8, null);
        }
        return cacheResult;
    }
}
