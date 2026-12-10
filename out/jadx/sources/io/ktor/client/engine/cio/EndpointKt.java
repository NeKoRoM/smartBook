package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.plugins.HttpTimeout;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.URLProtocolKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lkotlin/coroutines/CoroutineContext;", "callContext", "Lio/ktor/client/request/HttpRequestData;", "request", "", "timeout", "", "c", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/client/request/HttpRequestData;J)V", "Lio/ktor/client/engine/cio/CIOEngineConfig;", "engineConfig", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/request/HttpRequestData;Lio/ktor/client/engine/cio/CIOEngineConfig;)J", "ktor-client-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EndpointKt {
    /* JADX INFO: renamed from: b */
    public static final long m146229b(HttpRequestData request, CIOEngineConfig engineConfig) {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(engineConfig, "engineConfig");
        boolean zM147246b = URLProtocolKt.m147246b(request.getUrl().getProtocol());
        if (request.m146739c(HttpTimeout.INSTANCE) != null || zM147246b || HttpRequestKt.m146745a(request)) {
            return Long.MAX_VALUE;
        }
        return engineConfig.getRequestTimeout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m146230c(CoroutineContext coroutineContext, HttpRequestData httpRequestData, long j3) {
        if (j3 == Long.MAX_VALUE || j3 == 0) {
            return;
        }
        final Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(GlobalScope.f180758b, null, null, new EndpointKt$setupTimeout$timeoutJob$1(j3, coroutineContext, httpRequestData, null), 3, null);
        JobKt.m158535n(coroutineContext).mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.cio.EndpointKt$setupTimeout$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                Job.DefaultImpls.m158513a(jobM158294d, null, 1, null);
            }
        });
    }
}
