package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00017B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010\u0012R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u0013038F¢\u0006\u0006\u001a\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m150671d2 = {"Lio/ktor/websocket/WebSocketWriter;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "masking", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;ZLio/ktor/utils/io/pool/ObjectPool;)V", "buffer", "", "g", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()V", "Lio/ktor/websocket/Frame;", "firstMsg", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/websocket/Frame;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Z", "getMasking", "()Z", "f", "(Z)V", "Lio/ktor/utils/io/pool/ObjectPool;", "e", "()Lio/ktor/utils/io/pool/ObjectPool;", "Lkotlinx/coroutines/channels/Channel;", "", "Lkotlinx/coroutines/channels/Channel;", "queue", "Lio/ktor/websocket/Serializer;", "h", "Lio/ktor/websocket/Serializer;", "serializer", "Lkotlinx/coroutines/Job;", "i", "Lkotlinx/coroutines/Job;", "getWriteLoopJob$annotations", "writeLoopJob", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "FlushRequest", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketWriter implements CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ByteWriteChannel writeChannel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean masking;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Channel queue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Serializer serializer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Job writeLoopJob;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/websocket/WebSocketWriter$FlushRequest;", "", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CompletableJob;", "done", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class FlushRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final CompletableJob done;

        public FlushRequest(Job job) {
            this.done = JobKt.m158522a(job);
        }

        /* JADX INFO: renamed from: a */
        public final Object m149349a(Continuation continuation) {
            Object objMo148636r0 = this.done.mo148636r0(continuation);
            return objMo148636r0 == IntrinsicsKt.m151432f() ? objMo148636r0 : Unit.f175455a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m149350b() {
            return this.done.mo158363b();
        }
    }

    public WebSocketWriter(ByteWriteChannel writeChannel, CoroutineContext coroutineContext, boolean z2, ObjectPool pool) {
        Intrinsics.m151744j(writeChannel, "writeChannel");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(pool, "pool");
        this.writeChannel = writeChannel;
        this.coroutineContext = coroutineContext;
        this.masking = z2;
        this.pool = pool;
        this.queue = ChannelKt.m158891b(8, null, null, 6, null);
        this.serializer = new Serializer();
        this.writeLoopJob = BuildersKt.m158284c(this, new CoroutineName("ws-writer"), CoroutineStart.ATOMIC, new WebSocketWriter$writeLoopJob$1(this, null));
    }

    /* JADX INFO: renamed from: c */
    private final void m149342c() {
        SendChannel.DefaultImpls.m158990a(this.queue, null, 1, null);
        while (true) {
            try {
                Object objM158897f = ChannelResult.m158897f(this.queue.mo158812C());
                if (objM158897f == null) {
                    return;
                }
                if (!(objM158897f instanceof Frame.Close)) {
                    if (objM158897f instanceof Frame.Ping ? true : objM158897f instanceof Frame.Pong) {
                        continue;
                    } else if (objM158897f instanceof FlushRequest) {
                        ((FlushRequest) objM158897f).m149350b();
                    } else {
                        if (!(objM158897f instanceof Frame.Text ? true : objM158897f instanceof Frame.Binary)) {
                            throw new IllegalArgumentException("unknown message " + objM158897f);
                        }
                    }
                }
            } catch (CancellationException unused) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00f6 -> B:53:0x00f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:16:0x0055
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m149343d(io.ktor.websocket.Frame r8, java.nio.ByteBuffer r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.m149343d(io.ktor.websocket.Frame, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[Catch: all -> 0x0040, ChannelWriteException -> 0x0043, TryCatch #5 {ChannelWriteException -> 0x0043, all -> 0x0040, blocks: (B:13:0x0037, B:39:0x00a3, B:28:0x006f, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:43:0x00af, B:45:0x00b3, B:46:0x00b9, B:47:0x00cf, B:22:0x005a), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0092 A[Catch: all -> 0x0040, ChannelWriteException -> 0x0043, TryCatch #5 {ChannelWriteException -> 0x0043, all -> 0x0040, blocks: (B:13:0x0037, B:39:0x00a3, B:28:0x006f, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:43:0x00af, B:45:0x00b3, B:46:0x00b9, B:47:0x00cf, B:22:0x005a), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0040, ChannelWriteException -> 0x0043, TryCatch #5 {ChannelWriteException -> 0x0043, all -> 0x0040, blocks: (B:13:0x0037, B:39:0x00a3, B:28:0x006f, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:43:0x00af, B:45:0x00b3, B:46:0x00b9, B:47:0x00cf, B:22:0x005a), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3 A[Catch: all -> 0x0040, ChannelWriteException -> 0x0043, TryCatch #5 {ChannelWriteException -> 0x0043, all -> 0x0040, blocks: (B:13:0x0037, B:39:0x00a3, B:28:0x006f, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:43:0x00af, B:45:0x00b3, B:46:0x00b9, B:47:0x00cf, B:22:0x005a), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9 A[Catch: all -> 0x0040, ChannelWriteException -> 0x0043, TryCatch #5 {ChannelWriteException -> 0x0043, all -> 0x0040, blocks: (B:13:0x0037, B:39:0x00a3, B:28:0x006f, B:32:0x0082, B:34:0x008a, B:36:0x0092, B:43:0x00af, B:45:0x00b3, B:46:0x00b9, B:47:0x00cf, B:22:0x005a), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a0 -> B:39:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b3 -> B:42:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m149344g(java.nio.ByteBuffer r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.m149344g(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ObjectPool getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: f */
    public final void m149346f(boolean z2) {
        this.masking = z2;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: l */
    public final SendChannel m149347l() {
        return this.queue;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, io.ktor.websocket.WebSocketWriter$FlushRequest] */
    /* JADX INFO: renamed from: u */
    public final Object m149348u(Continuation continuation) {
        WebSocketWriter$flush$1 webSocketWriter$flush$1;
        FlushRequest flushRequest;
        WebSocketWriter webSocketWriter;
        FlushRequest flushRequest2;
        Job job;
        if (continuation instanceof WebSocketWriter$flush$1) {
            webSocketWriter$flush$1 = (WebSocketWriter$flush$1) continuation;
            int i3 = webSocketWriter$flush$1.f170635q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                webSocketWriter$flush$1.f170635q = i3 - Integer.MIN_VALUE;
            } else {
                webSocketWriter$flush$1 = new WebSocketWriter$flush$1(this, continuation);
            }
        } else {
            webSocketWriter$flush$1 = new WebSocketWriter$flush$1(this, continuation);
        }
        Object obj = webSocketWriter$flush$1.f170633o;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = webSocketWriter$flush$1.f170635q;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                flushRequest = new FlushRequest((Job) getCoroutineContext().get(Job.INSTANCE));
                try {
                    Channel channel = this.queue;
                    webSocketWriter$flush$1.f170630l = this;
                    webSocketWriter$flush$1.f170631m = flushRequest;
                    webSocketWriter$flush$1.f170632n = flushRequest;
                    webSocketWriter$flush$1.f170635q = 1;
                    if (channel.mo147631H(flushRequest, webSocketWriter$flush$1) == objF) {
                        return objF;
                    }
                } catch (ClosedSendChannelException unused) {
                    webSocketWriter = this;
                    flushRequest2 = flushRequest;
                    flushRequest.m149350b();
                    job = webSocketWriter.writeLoopJob;
                    webSocketWriter$flush$1.f170630l = flushRequest2;
                    webSocketWriter$flush$1.f170631m = null;
                    webSocketWriter$flush$1.f170632n = null;
                    webSocketWriter$flush$1.f170635q = 2;
                    if (job.mo148636r0(webSocketWriter$flush$1) == objF) {
                        return objF;
                    }
                    flushRequest = flushRequest2;
                }
                flushRequest2 = flushRequest;
                webSocketWriter$flush$1.f170630l = null;
                webSocketWriter$flush$1.f170631m = null;
                webSocketWriter$flush$1.f170632n = null;
                webSocketWriter$flush$1.f170635q = 3;
                if (flushRequest2.m149349a(webSocketWriter$flush$1) == objF) {
                    return objF;
                }
            } else if (r2 == 1) {
                flushRequest = (FlushRequest) webSocketWriter$flush$1.f170632n;
                flushRequest2 = (FlushRequest) webSocketWriter$flush$1.f170631m;
                webSocketWriter = (WebSocketWriter) webSocketWriter$flush$1.f170630l;
                try {
                    ResultKt.m150695b(obj);
                } catch (ClosedSendChannelException unused2) {
                    flushRequest.m149350b();
                    job = webSocketWriter.writeLoopJob;
                    webSocketWriter$flush$1.f170630l = flushRequest2;
                    webSocketWriter$flush$1.f170631m = null;
                    webSocketWriter$flush$1.f170632n = null;
                    webSocketWriter$flush$1.f170635q = 2;
                    if (job.mo148636r0(webSocketWriter$flush$1) == objF) {
                        return objF;
                    }
                    flushRequest = flushRequest2;
                    flushRequest2 = flushRequest;
                }
                webSocketWriter$flush$1.f170630l = null;
                webSocketWriter$flush$1.f170631m = null;
                webSocketWriter$flush$1.f170632n = null;
                webSocketWriter$flush$1.f170635q = 3;
                if (flushRequest2.m149349a(webSocketWriter$flush$1) == objF) {
                    return objF;
                }
            } else if (r2 == 2) {
                flushRequest = (FlushRequest) webSocketWriter$flush$1.f170630l;
                ResultKt.m150695b(obj);
                flushRequest2 = flushRequest;
                webSocketWriter$flush$1.f170630l = null;
                webSocketWriter$flush$1.f170631m = null;
                webSocketWriter$flush$1.f170632n = null;
                webSocketWriter$flush$1.f170635q = 3;
                if (flushRequest2.m149349a(webSocketWriter$flush$1) == objF) {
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
            r2.m149350b();
            throw th;
        }
    }
}
