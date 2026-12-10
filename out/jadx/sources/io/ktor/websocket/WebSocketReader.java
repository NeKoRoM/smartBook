package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.NIOKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00018B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u00103R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020+058F¢\u0006\u0006\u001a\u0004\b'\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, m150671d2 = {"Lio/ktor/websocket/WebSocketReader;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "byteChannel", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "maxFrameSize", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/CoroutineContext;JLio/ktor/utils/io/pool/ObjectPool;)V", "buffer", "", "g", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/ByteReadChannel;", "c", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getMaxFrameSize", "()J", "h0", "(J)V", "Lio/ktor/websocket/WebSocketReader$State;", "Lio/ktor/websocket/WebSocketReader$State;", "state", "Lio/ktor/websocket/FrameParser;", "Lio/ktor/websocket/FrameParser;", "frameParser", "Lio/ktor/websocket/SimpleFrameCollector;", "h", "Lio/ktor/websocket/SimpleFrameCollector;", "collector", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/websocket/Frame;", "i", "Lkotlinx/coroutines/channels/Channel;", "queue", "Lkotlinx/coroutines/Job;", "j", "Lkotlinx/coroutines/Job;", "getReaderJob$annotations", "()V", "readerJob", "Lkotlinx/coroutines/channels/ReceiveChannel;", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "State", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketReader implements CoroutineScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ByteReadChannel byteChannel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long maxFrameSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private State state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FrameParser frameParser;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SimpleFrameCollector collector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Channel queue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Job readerJob;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lio/ktor/websocket/WebSocketReader$State;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private enum State {
        HEADER,
        BODY,
        CLOSED
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f170593a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f170593a = iArr;
        }
    }

    public WebSocketReader(ByteReadChannel byteChannel, CoroutineContext coroutineContext, long j3, ObjectPool pool) {
        Intrinsics.m151744j(byteChannel, "byteChannel");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(pool, "pool");
        this.byteChannel = byteChannel;
        this.coroutineContext = coroutineContext;
        this.maxFrameSize = j3;
        this.state = State.HEADER;
        this.frameParser = new FrameParser();
        this.collector = new SimpleFrameCollector();
        this.queue = ChannelKt.m158891b(8, null, null, 6, null);
        this.readerJob = BuildersKt.m158284c(this, new CoroutineName("ws-reader"), CoroutineStart.ATOMIC, new WebSocketReader$readerJob$1(pool, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m149330e(Continuation continuation) {
        WebSocketReader$handleFrameIfProduced$1 webSocketReader$handleFrameIfProduced$1;
        WebSocketReader webSocketReader;
        if (continuation instanceof WebSocketReader$handleFrameIfProduced$1) {
            webSocketReader$handleFrameIfProduced$1 = (WebSocketReader$handleFrameIfProduced$1) continuation;
            int i3 = webSocketReader$handleFrameIfProduced$1.f170597o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                webSocketReader$handleFrameIfProduced$1.f170597o = i3 - Integer.MIN_VALUE;
            } else {
                webSocketReader$handleFrameIfProduced$1 = new WebSocketReader$handleFrameIfProduced$1(this, continuation);
            }
        } else {
            webSocketReader$handleFrameIfProduced$1 = new WebSocketReader$handleFrameIfProduced$1(this, continuation);
        }
        Object obj = webSocketReader$handleFrameIfProduced$1.f170595m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = webSocketReader$handleFrameIfProduced$1.f170597o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (!this.collector.m149296a()) {
                this.state = this.frameParser.m149251e() == FrameType.CLOSE ? State.CLOSED : State.HEADER;
                FrameParser frameParser = this.frameParser;
                Frame frameM149241a = Frame.INSTANCE.m149241a(frameParser.getFin(), frameParser.m149251e(), NIOKt.m148131e(this.collector.m149299d(frameParser.getMaskKey())), frameParser.getRsv1(), frameParser.getRsv2(), frameParser.getRsv3());
                Channel channel = this.queue;
                webSocketReader$handleFrameIfProduced$1.f170594l = this;
                webSocketReader$handleFrameIfProduced$1.f170597o = 1;
                if (channel.mo147631H(frameM149241a, webSocketReader$handleFrameIfProduced$1) == objF) {
                    return objF;
                }
                webSocketReader = this;
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        webSocketReader = (WebSocketReader) webSocketReader$handleFrameIfProduced$1.f170594l;
        ResultKt.m150695b(obj);
        webSocketReader.frameParser.m149247a();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m149331f(ByteBuffer byteBuffer, Continuation continuation) throws FrameTooBigException {
        WebSocketReader$parseLoop$1 webSocketReader$parseLoop$1;
        WebSocketReader webSocketReader;
        if (continuation instanceof WebSocketReader$parseLoop$1) {
            webSocketReader$parseLoop$1 = (WebSocketReader$parseLoop$1) continuation;
            int i3 = webSocketReader$parseLoop$1.f170602p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                webSocketReader$parseLoop$1.f170602p = i3 - Integer.MIN_VALUE;
            } else {
                webSocketReader$parseLoop$1 = new WebSocketReader$parseLoop$1(this, continuation);
            }
        } else {
            webSocketReader$parseLoop$1 = new WebSocketReader$parseLoop$1(this, continuation);
        }
        Object obj = webSocketReader$parseLoop$1.f170600n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = webSocketReader$parseLoop$1.f170602p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            webSocketReader = this;
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteBuffer = (ByteBuffer) webSocketReader$parseLoop$1.f170599m;
            webSocketReader = (WebSocketReader) webSocketReader$parseLoop$1.f170598l;
            ResultKt.m150695b(obj);
        }
        while (byteBuffer.hasRemaining()) {
            int i5 = WhenMappings.f170593a[webSocketReader.state.ordinal()];
            if (i5 == 1) {
                webSocketReader.frameParser.m149248b(byteBuffer);
                if (!webSocketReader.frameParser.m149249c()) {
                    return Unit.f175455a;
                }
                webSocketReader.state = State.BODY;
                if (webSocketReader.frameParser.getLength() > 2147483647L || webSocketReader.frameParser.getLength() > webSocketReader.maxFrameSize) {
                    throw new FrameTooBigException(webSocketReader.frameParser.getLength());
                }
                webSocketReader.collector.m149298c((int) webSocketReader.frameParser.getLength(), byteBuffer);
                webSocketReader$parseLoop$1.f170598l = webSocketReader;
                webSocketReader$parseLoop$1.f170599m = byteBuffer;
                webSocketReader$parseLoop$1.f170602p = 1;
                if (webSocketReader.m149330e(webSocketReader$parseLoop$1) == objF) {
                    return objF;
                }
            } else if (i5 == 2) {
                webSocketReader.collector.m149297b(byteBuffer);
                webSocketReader$parseLoop$1.f170598l = webSocketReader;
                webSocketReader$parseLoop$1.f170599m = byteBuffer;
                webSocketReader$parseLoop$1.f170602p = 2;
                if (webSocketReader.m149330e(webSocketReader$parseLoop$1) == objF) {
                    return objF;
                }
            } else if (i5 == 3) {
                return Unit.f175455a;
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0083 -> B:13:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m149332g(java.nio.ByteBuffer r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.websocket.WebSocketReader$readLoop$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = (io.ktor.websocket.WebSocketReader$readLoop$1) r0
            int r1 = r0.f170607p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f170607p = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = new io.ktor.websocket.WebSocketReader$readLoop$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f170605n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f170607p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.f170604m
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            java.lang.Object r2 = r0.f170603l
            io.ktor.websocket.WebSocketReader r2 = (io.ktor.websocket.WebSocketReader) r2
            kotlin.ResultKt.m150695b(r9)
        L33:
            r9 = r2
            goto L86
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r8 = r0.f170604m
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            java.lang.Object r2 = r0.f170603l
            io.ktor.websocket.WebSocketReader r2 = (io.ktor.websocket.WebSocketReader) r2
            kotlin.ResultKt.m150695b(r9)
            goto L68
        L49:
            kotlin.ResultKt.m150695b(r9)
            r8.clear()
            r9 = r7
        L50:
            io.ktor.websocket.WebSocketReader$State r2 = r9.state
            io.ktor.websocket.WebSocketReader$State r5 = io.ktor.websocket.WebSocketReader.State.CLOSED
            if (r2 == r5) goto L8a
            io.ktor.utils.io.ByteReadChannel r2 = r9.byteChannel
            r0.f170603l = r9
            r0.f170604m = r8
            r0.f170607p = r4
            java.lang.Object r2 = r2.mo148477z(r8, r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r6 = r2
            r2 = r9
            r9 = r6
        L68:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r5 = -1
            if (r9 != r5) goto L76
            io.ktor.websocket.WebSocketReader$State r8 = io.ktor.websocket.WebSocketReader.State.CLOSED
            r2.state = r8
            goto L8a
        L76:
            r8.flip()
            r0.f170603l = r2
            r0.f170604m = r8
            r0.f170607p = r3
            java.lang.Object r9 = r2.m149331f(r8, r0)
            if (r9 != r1) goto L33
            return r1
        L86:
            r8.compact()
            goto L50
        L8a:
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.m149332g(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: h */
    public final ReceiveChannel m149333h() {
        return this.queue;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m149334h0(long j3) {
        this.maxFrameSize = j3;
    }
}
