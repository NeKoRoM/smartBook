package io.ktor.websocket;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001jB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010&J!\u0010+\u001a\u00020\u00112\u0010\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(H\u0016¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u00010\t008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0014058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020!098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020!098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010HR\u0014\u0010K\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010AR\u001a\u0010Q\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR*\u0010X\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bS\u0010U\"\u0004\bV\u0010WR*\u0010\u0006\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR\"\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020!0`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010aR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020!0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010cR\u001e\u0010f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010eR$\u0010i\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bh\u0010W\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006k"}, m150671d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "raw", "", "pingInterval", "timeoutMillis", "<init>", "(Lio/ktor/websocket/WebSocketSession;JJ)V", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/websocket/Frame$Ping;", "ponger", "Lkotlinx/coroutines/Job;", "r", "(Lkotlinx/coroutines/channels/SendChannel;)Lkotlinx/coroutines/Job;", "t", "()Lkotlinx/coroutines/Job;", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/websocket/CloseReason;", "reason", "", "exception", "v", "(Lio/ktor/websocket/CloseReason;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "x", "()Z", "s", "()V", "Lio/ktor/utils/io/core/BytePacketBuilder;", "packet", "Lio/ktor/websocket/Frame;", "frame", "j", "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "(Lio/ktor/websocket/Frame;)Lio/ktor/websocket/Frame;", CampaignEx.JSON_KEY_AD_Q, "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "z0", "(Ljava/util/List;)V", "u", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/websocket/WebSocketSession;", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/websocket/Frame$Pong;", "c", "Lkotlinx/atomicfu/AtomicRef;", "pinger", "Lkotlinx/coroutines/CompletableDeferred;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CompletableDeferred;", "closeReasonRef", "Lkotlinx/coroutines/channels/Channel;", "f", "Lkotlinx/coroutines/channels/Channel;", "filtered", "g", "outgoingToBeProcessed", "Lkotlinx/atomicfu/AtomicBoolean;", "h", "Lkotlinx/atomicfu/AtomicBoolean;", "closed", "Lkotlinx/coroutines/CompletableJob;", "i", "Lkotlinx/coroutines/CompletableJob;", "context", "", "Ljava/util/List;", "_extensions", CampaignEx.JSON_KEY_AD_K, C14170v8.h.f104169d0, "Lkotlin/coroutines/CoroutineContext;", "l", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "newValue", "m", "J", "()J", "setPingIntervalMillis", "(J)V", "pingIntervalMillis", C13832nb.f102296q, "setTimeoutMillis", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/Deferred;", "getCloseReason", "()Lkotlinx/coroutines/Deferred;", "closeReason", "Lkotlinx/coroutines/channels/ReceiveChannel;", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "()Ljava/util/List;", "extensions", "value", "h0", "maxFrameSize", "Companion", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {

    /* JADX INFO: renamed from: q */
    private static final Frame.Pong f170378q = new Frame.Pong(new byte[0], NonDisposableHandle.f170468b);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WebSocketSession raw;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef pinger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CompletableDeferred closeReasonRef;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Channel filtered;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Channel outgoingToBeProcessed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CompletableJob context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List _extensions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AtomicBoolean started;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long pingIntervalMillis;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long timeoutMillis;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Deferred closeReason;

    public DefaultWebSocketSessionImpl(WebSocketSession raw, long j3, long j4) {
        Intrinsics.m151744j(raw, "raw");
        this.raw = raw;
        this.pinger = AtomicFU.m158223g(null);
        CompletableDeferred completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
        this.closeReasonRef = completableDeferredM158361b;
        this.filtered = ChannelKt.m158891b(8, null, null, 6, null);
        this.outgoingToBeProcessed = ChannelKt.m158891b(8, null, null, 6, null);
        this.closed = AtomicFU.m158217a(false);
        CompletableJob completableJobM158522a = JobKt.m158522a((Job) raw.getCoroutineContext().get(Job.INSTANCE));
        this.context = completableJobM158522a;
        this._extensions = new ArrayList();
        this.started = AtomicFU.m158217a(false);
        this.coroutineContext = raw.getCoroutineContext().plus(completableJobM158522a).plus(new CoroutineName("ws-default"));
        this.pingIntervalMillis = j3;
        this.timeoutMillis = j4;
        this.closeReason = completableDeferredM158361b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m149215j(BytePacketBuilder bytePacketBuilder, Frame frame, Continuation continuation) throws FrameTooBigException {
        DefaultWebSocketSessionImpl$checkMaxFrameSize$1 defaultWebSocketSessionImpl$checkMaxFrameSize$1;
        int i3;
        if (continuation instanceof DefaultWebSocketSessionImpl$checkMaxFrameSize$1) {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = (DefaultWebSocketSessionImpl$checkMaxFrameSize$1) continuation;
            int i4 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170395o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170395o = i4 - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(this, continuation);
            }
        } else {
            defaultWebSocketSessionImpl$checkMaxFrameSize$1 = new DefaultWebSocketSessionImpl$checkMaxFrameSize$1(this, continuation);
        }
        Object obj = defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170393m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170395o;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            int length = frame.getData().length + (bytePacketBuilder != null ? bytePacketBuilder.m148828s0() : 0);
            if (length <= getMaxFrameSize()) {
                return Unit.f175455a;
            }
            if (bytePacketBuilder != null) {
                bytePacketBuilder.release();
            }
            CloseReason closeReason = new CloseReason(CloseReason.Codes.TOO_BIG, "Frame is too big: " + length + ". Max size is " + getMaxFrameSize());
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170392l = length;
            defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170395o = 1;
            if (WebSocketSessionKt.m149337a(this, closeReason, defaultWebSocketSessionImpl$checkMaxFrameSize$1) == objF) {
                return objF;
            }
            i3 = length;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = defaultWebSocketSessionImpl$checkMaxFrameSize$1.f170392l;
            ResultKt.m150695b(obj);
        }
        throw new FrameTooBigException(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d9 -> B:19:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: o */
    public final java.lang.Object m149216o(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.m149216o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final Frame m149217p(Frame frame) {
        Iterator it = get_extensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).mo149304c(frame);
        }
        return frame;
    }

    /* JADX INFO: renamed from: q */
    private final Frame m149218q(Frame frame) {
        Iterator it = get_extensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).mo149303b(frame);
        }
        return frame;
    }

    /* JADX INFO: renamed from: r */
    private final Job m149219r(SendChannel ponger) {
        return BuildersKt__Builders_commonKt.m158294d(this, DefaultWebSocketSessionKt.f170425b.plus(Dispatchers.m158456d()), null, new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this, ponger, null), 2, null);
    }

    /* JADX INFO: renamed from: s */
    private final void m149220s() {
        long pingIntervalMillis = getPingIntervalMillis();
        SendChannel sendChannelM149265a = (!this.closed.m158215b() && pingIntervalMillis > 0) ? PingPongKt.m149265a(this, this.raw.mo146641l(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null)) : null;
        SendChannel sendChannel = (SendChannel) this.pinger.m158238b(sendChannelM149265a);
        if (sendChannel != null) {
            SendChannel.DefaultImpls.m158990a(sendChannel, null, 1, null);
        }
        if (sendChannelM149265a != null) {
            ChannelResult.m158902k(sendChannelM149265a.mo147629A(f170378q));
        }
        if (!this.closed.m158215b() || sendChannelM149265a == null) {
            return;
        }
        m149220s();
    }

    /* JADX INFO: renamed from: t */
    private final Job m149221t() {
        return BuildersKt.m158284c(this, DefaultWebSocketSessionKt.f170426c.plus(Dispatchers.m158456d()), CoroutineStart.UNDISPATCHED, new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m149222v(CloseReason closeReason, Throwable th, Continuation continuation) throws Throwable {
        DefaultWebSocketSessionImpl$sendCloseSequence$1 defaultWebSocketSessionImpl$sendCloseSequence$1;
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
        if (continuation instanceof DefaultWebSocketSessionImpl$sendCloseSequence$1) {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = (DefaultWebSocketSessionImpl$sendCloseSequence$1) continuation;
            int i3 = defaultWebSocketSessionImpl$sendCloseSequence$1.f170423q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultWebSocketSessionImpl$sendCloseSequence$1.f170423q = i3 - Integer.MIN_VALUE;
            } else {
                defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuation);
            }
        } else {
            defaultWebSocketSessionImpl$sendCloseSequence$1 = new DefaultWebSocketSessionImpl$sendCloseSequence$1(this, continuation);
        }
        Object obj = defaultWebSocketSessionImpl$sendCloseSequence$1.f170421o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = defaultWebSocketSessionImpl$sendCloseSequence$1.f170423q;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeReason = (CloseReason) defaultWebSocketSessionImpl$sendCloseSequence$1.f170420n;
            th = (Throwable) defaultWebSocketSessionImpl$sendCloseSequence$1.f170419m;
            defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) defaultWebSocketSessionImpl$sendCloseSequence$1.f170418l;
            try {
                ResultKt.m150695b(obj);
                defaultWebSocketSessionImpl.closeReasonRef.mo158355w(closeReason);
                if (th != null) {
                    defaultWebSocketSessionImpl.outgoingToBeProcessed.mo147634f(th);
                    defaultWebSocketSessionImpl.filtered.mo147634f(th);
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                defaultWebSocketSessionImpl.closeReasonRef.mo158355w(closeReason);
                if (th != null) {
                    defaultWebSocketSessionImpl.outgoingToBeProcessed.mo147634f(th);
                    defaultWebSocketSessionImpl.filtered.mo147634f(th);
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        if (!m149224x()) {
            return Unit.f175455a;
        }
        DefaultWebSocketSessionKt.m149233e().mo165246i("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + th);
        this.context.mo158363b();
        if (closeReason == null) {
            closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
        }
        try {
            m149220s();
            if (closeReason.getCode() != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                SendChannel sendChannelMo146641l = this.raw.mo146641l();
                Frame.Close close = new Frame.Close(closeReason);
                defaultWebSocketSessionImpl$sendCloseSequence$1.f170418l = this;
                defaultWebSocketSessionImpl$sendCloseSequence$1.f170419m = th;
                defaultWebSocketSessionImpl$sendCloseSequence$1.f170420n = closeReason;
                defaultWebSocketSessionImpl$sendCloseSequence$1.f170423q = 1;
                if (sendChannelMo146641l.mo147631H(close, defaultWebSocketSessionImpl$sendCloseSequence$1) == objF) {
                    return objF;
                }
            }
            defaultWebSocketSessionImpl = this;
            defaultWebSocketSessionImpl.closeReasonRef.mo158355w(closeReason);
            if (th != null) {
                defaultWebSocketSessionImpl.outgoingToBeProcessed.mo147634f(th);
                defaultWebSocketSessionImpl.filtered.mo147634f(th);
            }
            return Unit.f175455a;
        } catch (Throwable th3) {
            th = th3;
            defaultWebSocketSessionImpl = this;
            defaultWebSocketSessionImpl.closeReasonRef.mo158355w(closeReason);
            if (th != null) {
                defaultWebSocketSessionImpl.outgoingToBeProcessed.mo147634f(th);
                defaultWebSocketSessionImpl.filtered.mo147634f(th);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    static /* synthetic */ Object m149223w(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.m149222v(closeReason, th, continuation);
    }

    /* JADX INFO: renamed from: x */
    private final boolean m149224x() {
        return this.closed.m158214a(false, true);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: J */
    public long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h */
    public ReceiveChannel mo146639h() {
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h0 */
    public void mo146640h0(long j3) {
        this.raw.mo146640h0(j3);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public List get_extensions() {
        return this._extensions;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: l */
    public SendChannel mo146641l() {
        return this.outgoingToBeProcessed;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: u */
    public Object mo146642u(Continuation continuation) {
        Object objMo146642u = this.raw.mo146642u(continuation);
        return objMo146642u == IntrinsicsKt.m151432f() ? objMo146642u : Unit.f175455a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: y0 */
    public Object mo146643y0(Frame frame, Continuation continuation) {
        return DefaultWebSocketSession.DefaultImpls.m149206a(this, frame, continuation);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    /* JADX INFO: renamed from: z0 */
    public void mo146644z0(List negotiatedExtensions) {
        Intrinsics.m151744j(negotiatedExtensions, "negotiatedExtensions");
        if (!this.started.m158214a(false, true)) {
            throw new IllegalStateException(("WebSocket session " + this + " is already started.").toString());
        }
        DefaultWebSocketSessionKt.m149233e().mo165246i("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + CollectionsKt.m151091E0(negotiatedExtensions, null, null, null, 0, null, null, 63, null));
        this._extensions.addAll(negotiatedExtensions);
        m149220s();
        m149219r(PingPongKt.m149266b(this, mo146641l()));
        m149221t();
    }
}
