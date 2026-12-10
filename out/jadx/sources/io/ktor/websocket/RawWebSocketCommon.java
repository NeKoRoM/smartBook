package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00018J\u0013\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001d048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, m150671d2 = {"Lio/ktor/websocket/RawWebSocketCommon;", "Lio/ktor/websocket/WebSocketSession;", "", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "c", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "()J", "h0", "(J)V", "maxFrameSize", "", "f", "Z", "g", "()Z", "setMasking", "(Z)V", "masking", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/websocket/Frame;", "Lkotlinx/coroutines/channels/Channel;", "_incoming", "", "h", "_outgoing", "", "i", "I", "lastOpcode", "Lkotlin/coroutines/CoroutineContext;", "j", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlinx/coroutines/Job;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/coroutines/Job;", "writerJob", "Lkotlinx/coroutines/channels/ReceiveChannel;", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "FlushRequest", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RawWebSocketCommon implements WebSocketSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ByteReadChannel input;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteWriteChannel output;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long maxFrameSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean masking;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Channel _incoming;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Channel _outgoing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int lastOpcode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Job writerJob;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/websocket/RawWebSocketCommon$FlushRequest;", "", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CompletableJob;", "done", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    static final class FlushRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final CompletableJob done;

        public FlushRequest(Job job) {
            this.done = JobKt.m158522a(job);
        }

        /* JADX INFO: renamed from: a */
        public final Object m149274a(Continuation continuation) {
            Object objMo148636r0 = this.done.mo148636r0(continuation);
            return objMo148636r0 == IntrinsicsKt.m151432f() ? objMo148636r0 : Unit.f175455a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m149275b() {
            return this.done.mo158363b();
        }
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: J, reason: from getter */
    public long getMaxFrameSize() {
        return this.maxFrameSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getMasking() {
        return this.masking;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h */
    public ReceiveChannel mo146639h() {
        return this._incoming;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h0 */
    public void mo146640h0(long j3) {
        this.maxFrameSize = j3;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: l */
    public SendChannel mo146641l() {
        return this._outgoing;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, io.ktor.websocket.RawWebSocketCommon$FlushRequest] */
    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: u */
    public Object mo146642u(Continuation continuation) {
        RawWebSocketCommon$flush$1 rawWebSocketCommon$flush$1;
        FlushRequest flushRequest;
        RawWebSocketCommon rawWebSocketCommon;
        FlushRequest flushRequest2;
        Job job;
        if (continuation instanceof RawWebSocketCommon$flush$1) {
            rawWebSocketCommon$flush$1 = (RawWebSocketCommon$flush$1) continuation;
            int i3 = rawWebSocketCommon$flush$1.f170507q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rawWebSocketCommon$flush$1.f170507q = i3 - Integer.MIN_VALUE;
            } else {
                rawWebSocketCommon$flush$1 = new RawWebSocketCommon$flush$1(this, continuation);
            }
        } else {
            rawWebSocketCommon$flush$1 = new RawWebSocketCommon$flush$1(this, continuation);
        }
        Object obj = rawWebSocketCommon$flush$1.f170505o;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = rawWebSocketCommon$flush$1.f170507q;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                flushRequest = new FlushRequest((Job) getCoroutineContext().get(Job.INSTANCE));
                try {
                    Channel channel = this._outgoing;
                    rawWebSocketCommon$flush$1.f170502l = this;
                    rawWebSocketCommon$flush$1.f170503m = flushRequest;
                    rawWebSocketCommon$flush$1.f170504n = flushRequest;
                    rawWebSocketCommon$flush$1.f170507q = 1;
                    if (channel.mo147631H(flushRequest, rawWebSocketCommon$flush$1) == objF) {
                        return objF;
                    }
                } catch (ClosedSendChannelException unused) {
                    rawWebSocketCommon = this;
                    flushRequest2 = flushRequest;
                    flushRequest.m149275b();
                    job = rawWebSocketCommon.writerJob;
                    rawWebSocketCommon$flush$1.f170502l = flushRequest2;
                    rawWebSocketCommon$flush$1.f170503m = null;
                    rawWebSocketCommon$flush$1.f170504n = null;
                    rawWebSocketCommon$flush$1.f170507q = 2;
                    if (job.mo148636r0(rawWebSocketCommon$flush$1) == objF) {
                        return objF;
                    }
                    flushRequest = flushRequest2;
                }
                flushRequest2 = flushRequest;
                rawWebSocketCommon$flush$1.f170502l = null;
                rawWebSocketCommon$flush$1.f170503m = null;
                rawWebSocketCommon$flush$1.f170504n = null;
                rawWebSocketCommon$flush$1.f170507q = 3;
                if (flushRequest2.m149274a(rawWebSocketCommon$flush$1) == objF) {
                    return objF;
                }
            } else if (r2 == 1) {
                flushRequest = (FlushRequest) rawWebSocketCommon$flush$1.f170504n;
                flushRequest2 = (FlushRequest) rawWebSocketCommon$flush$1.f170503m;
                rawWebSocketCommon = (RawWebSocketCommon) rawWebSocketCommon$flush$1.f170502l;
                try {
                    ResultKt.m150695b(obj);
                } catch (ClosedSendChannelException unused2) {
                    flushRequest.m149275b();
                    job = rawWebSocketCommon.writerJob;
                    rawWebSocketCommon$flush$1.f170502l = flushRequest2;
                    rawWebSocketCommon$flush$1.f170503m = null;
                    rawWebSocketCommon$flush$1.f170504n = null;
                    rawWebSocketCommon$flush$1.f170507q = 2;
                    if (job.mo148636r0(rawWebSocketCommon$flush$1) == objF) {
                        return objF;
                    }
                    flushRequest = flushRequest2;
                    flushRequest2 = flushRequest;
                }
                rawWebSocketCommon$flush$1.f170502l = null;
                rawWebSocketCommon$flush$1.f170503m = null;
                rawWebSocketCommon$flush$1.f170504n = null;
                rawWebSocketCommon$flush$1.f170507q = 3;
                if (flushRequest2.m149274a(rawWebSocketCommon$flush$1) == objF) {
                    return objF;
                }
            } else if (r2 == 2) {
                flushRequest = (FlushRequest) rawWebSocketCommon$flush$1.f170502l;
                ResultKt.m150695b(obj);
                flushRequest2 = flushRequest;
                rawWebSocketCommon$flush$1.f170502l = null;
                rawWebSocketCommon$flush$1.f170503m = null;
                rawWebSocketCommon$flush$1.f170504n = null;
                rawWebSocketCommon$flush$1.f170507q = 3;
                if (flushRequest2.m149274a(rawWebSocketCommon$flush$1) == objF) {
                    return objF;
                }
            } else {
                if (r2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            r2.m149275b();
            throw th;
        }
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: y0 */
    public Object mo146643y0(Frame frame, Continuation continuation) {
        return WebSocketSession.DefaultImpls.m149336a(this, frame, continuation);
    }
}
