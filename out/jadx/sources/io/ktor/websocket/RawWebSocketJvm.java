package io.ktor.websocket;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u00101\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u001a\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u0015\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0019078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, m150671d2 = {"Lio/ktor/websocket/RawWebSocketJvm;", "Lio/ktor/websocket/WebSocketSession;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", "maxFrameSize", "", "masking", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JZLkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/pool/ObjectPool;)V", "", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CompletableJob;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CompletableJob;", "socketJob", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/websocket/Frame;", "c", "Lkotlinx/coroutines/channels/Channel;", "filtered", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "<set-?>", "f", "Lkotlin/properties/ReadWriteProperty;", "J", "()J", "h0", "(J)V", "g", "getMasking", "()Z", "setMasking", "(Z)V", "Lio/ktor/websocket/WebSocketWriter;", "h", "Lio/ktor/websocket/WebSocketWriter;", "()Lio/ktor/websocket/WebSocketWriter;", "writer", "Lio/ktor/websocket/WebSocketReader;", "i", "Lio/ktor/websocket/WebSocketReader;", "()Lio/ktor/websocket/WebSocketReader;", "reader", "Lkotlinx/coroutines/channels/ReceiveChannel;", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RawWebSocketJvm implements WebSocketSession {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f170531j = {Reflection.m151771f(new MutablePropertyReference1Impl(RawWebSocketJvm.class, "maxFrameSize", "getMaxFrameSize()J", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(RawWebSocketJvm.class, "masking", "getMasking()Z", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CompletableJob socketJob;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Channel filtered;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReadWriteProperty maxFrameSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReadWriteProperty masking;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WebSocketWriter writer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final WebSocketReader reader;

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketJvm$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.websocket.RawWebSocketJvm$1", m151441f = "RawWebSocketJvm.kt", m151442l = {67, 68, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
    static final class C247591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f170539l;

        /* JADX INFO: renamed from: m */
        int f170540m;

        C247591(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RawWebSocketJvm.this.new C247591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247591) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0058 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0059  */
        /* JADX WARN: Code duplicated, block: B:34:0x0064 A[Catch: all -> 0x002f, CancellationException -> 0x0031, FrameTooBigException -> 0x0033, TRY_LEAVE, TryCatch #3 {all -> 0x002f, blocks: (B:15:0x002a, B:28:0x004e, B:32:0x005c, B:34:0x0064, B:24:0x0039, B:27:0x0040), top: B:50:0x000a, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x007a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0078 -> B:16:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 214
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketJvm.C247591.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public RawWebSocketJvm(ByteReadChannel input, ByteWriteChannel output, long j3, boolean z2, CoroutineContext coroutineContext, ObjectPool pool) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(output, "output");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(pool, "pool");
        CompletableJob completableJobM158522a = JobKt.m158522a((Job) coroutineContext.get(Job.INSTANCE));
        this.socketJob = completableJobM158522a;
        this.filtered = ChannelKt.m158891b(0, null, null, 6, null);
        this.coroutineContext = coroutineContext.plus(completableJobM158522a).plus(new CoroutineName("raw-ws"));
        Delegates delegates = Delegates.f175996a;
        final Long lValueOf = Long.valueOf(j3);
        this.maxFrameSize = new ObservableProperty<Long>(lValueOf) { // from class: io.ktor.websocket.RawWebSocketJvm$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty property, Object oldValue, Object newValue) {
                Intrinsics.m151744j(property, "property");
                long jLongValue = ((Number) newValue).longValue();
                ((Number) oldValue).longValue();
                this.getReader().m149334h0(jLongValue);
            }
        };
        final Boolean boolValueOf = Boolean.valueOf(z2);
        this.masking = new ObservableProperty<Boolean>(boolValueOf) { // from class: io.ktor.websocket.RawWebSocketJvm$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty property, Object oldValue, Object newValue) {
                Intrinsics.m151744j(property, "property");
                boolean zBooleanValue = ((Boolean) newValue).booleanValue();
                ((Boolean) oldValue).booleanValue();
                this.getWriter().m149346f(zBooleanValue);
            }
        };
        this.writer = new WebSocketWriter(output, getCoroutineContext(), z2, pool);
        this.reader = new WebSocketReader(input, getCoroutineContext(), j3, pool);
        BuildersKt__Builders_commonKt.m158294d(this, null, null, new C247591(null), 3, null);
        completableJobM158522a.mo158363b();
    }

    public /* synthetic */ RawWebSocketJvm(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j3, boolean z2, CoroutineContext coroutineContext, ObjectPool objectPool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteReadChannel, byteWriteChannel, (i3 & 4) != 0 ? 2147483647L : j3, (i3 & 8) != 0 ? false : z2, coroutineContext, (i3 & 32) != 0 ? ByteBufferPoolKt.m148174a() : objectPool);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: J */
    public long getMaxFrameSize() {
        return ((Number) this.maxFrameSize.getValue(this, f170531j[0])).longValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final WebSocketReader getReader() {
        return this.reader;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final WebSocketWriter getWriter() {
        return this.writer;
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
        this.maxFrameSize.setValue(this, f170531j[0], Long.valueOf(j3));
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: l */
    public SendChannel mo146641l() {
        return this.writer.m149347l();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: u */
    public Object mo146642u(Continuation continuation) {
        Object objM149348u = this.writer.m149348u(continuation);
        return objM149348u == IntrinsicsKt.m151432f() ? objM149348u : Unit.f175455a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: y0 */
    public Object mo146643y0(Frame frame, Continuation continuation) {
        return WebSocketSession.DefaultImpls.m149336a(this, frame, continuation);
    }
}
