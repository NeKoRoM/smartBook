package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR!\u0010\u0012\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000b\u0012\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/client/engine/HttpClientJvmEngine;", "Lio/ktor/client/engine/HttpClientEngine;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/CoroutineContext;", "clientContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "c", "Lkotlin/Lazy;", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "_dispatcher", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext$annotations", "coroutineContext", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class HttpClientJvmEngine implements HttpClientEngine {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext clientContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy _dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy coroutineContext;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final ExecutorCoroutineDispatcher m146160c() {
        return (ExecutorCoroutineDispatcher) this._dispatcher.getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineContext.Element element = this.clientContext.get(Job.INSTANCE);
        Intrinsics.m151742h(element, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        CompletableJob completableJob = (CompletableJob) element;
        completableJob.mo158363b();
        completableJob.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.HttpClientJvmEngine.close.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                HttpClientJvmEngine.this.m146160c().close();
            }
        });
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.coroutineContext.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: p0 */
    public Set mo146136p0() {
        return HttpClientEngine.DefaultImpls.m146143g(this);
    }
}
