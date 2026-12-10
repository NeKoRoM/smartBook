package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.sockets.Connection;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(¨\u0006."}, m150671d2 = {"Lio/ktor/client/engine/cio/ConnectionPipeline;", "Lkotlinx/coroutines/CoroutineScope;", "", "keepAliveTime", "", "pipelineMaxSize", "Lio/ktor/network/sockets/Connection;", "connection", "", "overProxy", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/client/engine/cio/RequestTask;", "tasks", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "<init>", "(JILio/ktor/network/sockets/Connection;ZLkotlinx/coroutines/channels/Channel;Lkotlin/coroutines/CoroutineContext;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", "c", "Lio/ktor/utils/io/ByteReadChannel;", "networkInput", "Lio/ktor/utils/io/ByteWriteChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/utils/io/ByteWriteChannel;", "networkOutput", "Lkotlinx/coroutines/sync/Semaphore;", "f", "Lkotlinx/coroutines/sync/Semaphore;", "requestLimit", "Lio/ktor/client/engine/cio/ConnectionResponseTask;", "g", "Lkotlinx/coroutines/channels/Channel;", "responseChannel", "Lkotlinx/coroutines/Job;", "h", "Lkotlinx/coroutines/Job;", "e", "()Lkotlinx/coroutines/Job;", "pipelineContext", "i", "responseHandler", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConnectionPipeline implements CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteReadChannel networkInput;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ByteWriteChannel networkOutput;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Semaphore requestLimit;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Channel responseChannel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Job pipelineContext;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Job responseHandler;

    public ConnectionPipeline(long j3, int i3, Connection connection, boolean z2, Channel tasks, CoroutineContext parentContext) {
        Intrinsics.m151744j(connection, "connection");
        Intrinsics.m151744j(tasks, "tasks");
        Intrinsics.m151744j(parentContext, "parentContext");
        this.coroutineContext = parentContext.plus(JobKt__JobKt.m158541b(null, 1, null));
        this.networkInput = connection.getInput();
        this.networkOutput = connection.getOutput();
        this.requestLimit = SemaphoreKt.m159761b(i3, 0, 2, null);
        this.responseChannel = ChannelKt.m158891b(Integer.MAX_VALUE, null, null, 6, null);
        CoroutineStart coroutineStart = CoroutineStart.LAZY;
        Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(this, null, coroutineStart, new ConnectionPipeline$pipelineContext$1(j3, this, z2, tasks, null), 1, null);
        this.pipelineContext = jobM158294d;
        Job jobM158294d2 = BuildersKt__Builders_commonKt.m158294d(this, null, coroutineStart, new ConnectionPipeline$responseHandler$1(this, connection, null), 1, null);
        this.responseHandler = jobM158294d2;
        jobM158294d.start();
        jobM158294d2.start();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Job getPipelineContext() {
        return this.pipelineContext;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }
}
