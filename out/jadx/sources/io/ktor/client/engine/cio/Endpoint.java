package io.ktor.client.engine.cio;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.client.network.sockets.TimeoutExceptionsCommonKt;
import io.ktor.client.plugins.HttpTimeout;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.network.sockets.Connection;
import io.ktor.network.sockets.InetSocketAddress;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import java.io.Closeable;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003BU\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b&\u0010#J+\u0010+\u001a\u00060)j\u0002`*2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0-2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102J#\u00103\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b3\u0010!J\u000f\u00104\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006["}, m150671d2 = {"Lio/ktor/client/engine/cio/Endpoint;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "", "host", "", "port", "Ljava/net/Proxy;", "Lio/ktor/client/engine/ProxyConfig;", "proxy", "", "secure", "Lio/ktor/client/engine/cio/CIOEngineConfig;", "config", "Lio/ktor/client/engine/cio/ConnectionFactory;", "connectionFactory", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/Function0;", "", "onDone", "<init>", "(Ljava/lang/String;ILjava/net/Proxy;ZLio/ktor/client/engine/cio/CIOEngineConfig;Lio/ktor/client/engine/cio/ConnectionFactory;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)V", "Lio/ktor/client/engine/cio/RequestTask;", "task", "v", "(Lio/ktor/client/engine/cio/RequestTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequestData;", "request", "callContext", "Lio/ktor/client/request/HttpResponseData;", "t", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestData", "Lio/ktor/network/sockets/Connection;", TtmlNode.TAG_P, "connectAttempts", "timeoutFails", "Ljava/lang/Exception;", "Lkotlin/Exception;", "s", "(IILio/ktor/client/request/HttpRequestData;)Ljava/lang/Exception;", "Lkotlin/Pair;", "", "x", "(Lio/ktor/client/request/HttpRequestData;)Lkotlin/Pair;", "w", "()V", "r", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/net/Proxy;", "f", "Z", "g", "Lio/ktor/client/engine/cio/CIOEngineConfig;", "h", "Lio/ktor/client/engine/cio/ConnectionFactory;", "i", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "j", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/util/date/GMTDate;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/atomicfu/AtomicRef;", "lastActivity", "Lkotlinx/atomicfu/AtomicInt;", "l", "Lkotlinx/atomicfu/AtomicInt;", "connections", "Lkotlinx/coroutines/channels/Channel;", "m", "Lkotlinx/coroutines/channels/Channel;", "deliveryPoint", C13832nb.f102296q, "J", "maxEndpointIdleTime", "Lkotlinx/coroutines/Job;", "o", "Lkotlinx/coroutines/Job;", "timeout", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Endpoint implements CoroutineScope, Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String host;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int port;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Proxy proxy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean secure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CIOEngineConfig config;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ConnectionFactory connectionFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Function0 onDone;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AtomicRef lastActivity;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AtomicInt connections;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Channel deliveryPoint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long maxEndpointIdleTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Job timeout;

    public Endpoint(String host, int i3, Proxy proxy, boolean z2, CIOEngineConfig config, ConnectionFactory connectionFactory, CoroutineContext coroutineContext, Function0 onDone) {
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(connectionFactory, "connectionFactory");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(onDone, "onDone");
        this.host = host;
        this.port = i3;
        this.proxy = proxy;
        this.secure = z2;
        this.config = config;
        this.connectionFactory = connectionFactory;
        this.coroutineContext = coroutineContext;
        this.onDone = onDone;
        this.lastActivity = AtomicFU.m158223g(DateJvmKt.m148200c(null, 1, null));
        this.connections = AtomicFU.m158219c(0);
        this.deliveryPoint = ChannelKt.m158891b(0, null, null, 7, null);
        this.maxEndpointIdleTime = ((long) 2) * config.getCom.ironsource.nb.r java.lang.String().getConnectTimeout();
        this.timeout = BuildersKt__Builders_commonKt.m158294d(this, getCoroutineContext().plus(new CoroutineName("Endpoint timeout(" + host + ':' + i3 + ')')), null, new Endpoint$timeout$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1 A[Catch: all -> 0x0092, TRY_ENTER, TryCatch #0 {all -> 0x0092, blocks: (B:27:0x0085, B:36:0x00e1, B:38:0x0109, B:42:0x0123, B:43:0x012b, B:32:0x00a2), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0109 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:27:0x0085, B:36:0x00e1, B:38:0x0109, B:42:0x0123, B:43:0x012b, B:32:0x00a2), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:27:0x0085, B:36:0x00e1, B:38:0x0109, B:42:0x0123, B:43:0x012b, B:32:0x00a2), top: B:90:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x014b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #2 {all -> 0x0163, blocks: (B:47:0x0151, B:49:0x0155), top: B:94:0x0151 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [io.ktor.client.engine.cio.Endpoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.ktor.client.engine.cio.Endpoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x014b -> B:94:0x0151). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: p */
    public final java.lang.Object m146211p(io.ktor.client.request.HttpRequestData r23, kotlin.coroutines.Continuation r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.cio.Endpoint.m146211p(io.ktor.client.request.HttpRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m146212q(HttpRequestData httpRequestData, Continuation continuation) throws Exception {
        Endpoint$createPipeline$1 endpoint$createPipeline$1;
        final Endpoint endpoint;
        if (continuation instanceof Endpoint$createPipeline$1) {
            endpoint$createPipeline$1 = (Endpoint$createPipeline$1) continuation;
            int i3 = endpoint$createPipeline$1.f166608o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                endpoint$createPipeline$1.f166608o = i3 - Integer.MIN_VALUE;
            } else {
                endpoint$createPipeline$1 = new Endpoint$createPipeline$1(this, continuation);
            }
        } else {
            endpoint$createPipeline$1 = new Endpoint$createPipeline$1(this, continuation);
        }
        Object objM146211p = endpoint$createPipeline$1.f166606m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = endpoint$createPipeline$1.f166608o;
        if (i4 == 0) {
            ResultKt.m150695b(objM146211p);
            endpoint$createPipeline$1.f166605l = this;
            endpoint$createPipeline$1.f166608o = 1;
            objM146211p = m146211p(httpRequestData, endpoint$createPipeline$1);
            if (objM146211p == objF) {
                return objF;
            }
            endpoint = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            endpoint = (Endpoint) endpoint$createPipeline$1.f166605l;
            ResultKt.m150695b(objM146211p);
        }
        new ConnectionPipeline(endpoint.config.getCom.ironsource.nb.r java.lang.String().getKeepAliveTime(), endpoint.config.getCom.ironsource.nb.r java.lang.String().getPipelineMaxSize(), (Connection) objM146211p, endpoint.proxy != null, endpoint.deliveryPoint, endpoint.getCoroutineContext()).getPipelineContext().mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.cio.Endpoint$createPipeline$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                this.f166609g.m146216w();
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s */
    private final Exception m146213s(int connectAttempts, int timeoutFails, HttpRequestData request) {
        return timeoutFails == connectAttempts ? HttpTimeoutKt.m146437b(request, null, 2, null) : new FailToConnectException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: t */
    public final Object m146214t(HttpRequestData httpRequestData, CoroutineContext coroutineContext, Continuation continuation) throws Throwable {
        Endpoint$makeDedicatedRequest$1 endpoint$makeDedicatedRequest$1;
        CoroutineContext coroutineContext2;
        Object objM146211p;
        final Endpoint endpoint;
        CoroutineContext coroutineContext3;
        ByteReadChannel byteReadChannel;
        ByteWriteChannel byteWriteChannel;
        GMTDate gMTDate;
        HttpRequestData httpRequestData2 = httpRequestData;
        if (continuation instanceof Endpoint$makeDedicatedRequest$1) {
            endpoint$makeDedicatedRequest$1 = (Endpoint$makeDedicatedRequest$1) continuation;
            int i3 = endpoint$makeDedicatedRequest$1.f166622s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                endpoint$makeDedicatedRequest$1.f166622s = i3 - Integer.MIN_VALUE;
            } else {
                endpoint$makeDedicatedRequest$1 = new Endpoint$makeDedicatedRequest$1(this, continuation);
            }
        } else {
            endpoint$makeDedicatedRequest$1 = new Endpoint$makeDedicatedRequest$1(this, continuation);
        }
        Object objM146240c = endpoint$makeDedicatedRequest$1.f166620q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = endpoint$makeDedicatedRequest$1.f166622s;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        GMTDate gMTDate2 = (GMTDate) endpoint$makeDedicatedRequest$1.f166619p;
                        ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) endpoint$makeDedicatedRequest$1.f166618o;
                        ByteReadChannel byteReadChannel2 = (ByteReadChannel) endpoint$makeDedicatedRequest$1.f166617n;
                        CoroutineContext coroutineContext4 = (CoroutineContext) endpoint$makeDedicatedRequest$1.f166616m;
                        HttpRequestData httpRequestData3 = (HttpRequestData) endpoint$makeDedicatedRequest$1.f166615l;
                        try {
                            ResultKt.m150695b(objM146240c);
                            coroutineContext3 = coroutineContext4;
                            byteReadChannel = byteReadChannel2;
                            gMTDate = gMTDate2;
                            httpRequestData2 = httpRequestData3;
                            byteWriteChannel = byteWriteChannel2;
                            endpoint$makeDedicatedRequest$1.f166615l = httpRequestData2;
                            endpoint$makeDedicatedRequest$1.f166616m = null;
                            endpoint$makeDedicatedRequest$1.f166617n = null;
                            endpoint$makeDedicatedRequest$1.f166618o = null;
                            endpoint$makeDedicatedRequest$1.f166619p = null;
                            endpoint$makeDedicatedRequest$1.f166622s = 3;
                            objM146240c = UtilsKt.m146240c(gMTDate, httpRequestData2, byteReadChannel, byteWriteChannel, coroutineContext3, endpoint$makeDedicatedRequest$1);
                            if (objM146240c == objF) {
                                return objF;
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpRequestData2 = httpRequestData3;
                        }
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(objM146240c);
                    }
                    return objM146240c;
                }
                CoroutineContext coroutineContext5 = (CoroutineContext) endpoint$makeDedicatedRequest$1.f166617n;
                HttpRequestData httpRequestData4 = (HttpRequestData) endpoint$makeDedicatedRequest$1.f166616m;
                endpoint = (Endpoint) endpoint$makeDedicatedRequest$1.f166615l;
                try {
                    ResultKt.m150695b(objM146240c);
                    objM146211p = objM146240c;
                    coroutineContext2 = coroutineContext5;
                    httpRequestData2 = httpRequestData4;
                } catch (Throwable th2) {
                    th = th2;
                    httpRequestData2 = httpRequestData4;
                }
                throw ExceptionsKt.m146233a(th, httpRequestData2);
            }
            ResultKt.m150695b(objM146240c);
            endpoint$makeDedicatedRequest$1.f166615l = this;
            endpoint$makeDedicatedRequest$1.f166616m = httpRequestData2;
            coroutineContext2 = coroutineContext;
            endpoint$makeDedicatedRequest$1.f166617n = coroutineContext2;
            endpoint$makeDedicatedRequest$1.f166622s = 1;
            objM146211p = m146211p(httpRequestData2, endpoint$makeDedicatedRequest$1);
            if (objM146211p == objF) {
                return objF;
            }
            endpoint = this;
            final Connection connection = (Connection) objM146211p;
            final ByteReadChannel byteReadChannelM146250a = TimeoutExceptionsCommonKt.m146250a(endpoint, connection.getInput(), httpRequestData2);
            final ByteWriteChannel byteWriteChannelM146251b = TimeoutExceptionsCommonKt.m146251b(endpoint, connection.getOutput(), httpRequestData2);
            ByteWriteChannel byteWriteChannelM146238a = UtilsKt.m146238a(byteWriteChannelM146251b, coroutineContext2, endpoint.config.getCom.ironsource.nb.r java.lang.String().getAllowHalfClose());
            CoroutineContext.Element element = coroutineContext2.get(Job.INSTANCE);
            Intrinsics.m151741g(element);
            ((Job) element).mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.cio.Endpoint$makeDedicatedRequest$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th3) {
                    Throwable thM146831a = th3 != null ? ExceptionUtilsJvmKt.m146831a(th3) : null;
                    try {
                        byteReadChannelM146250a.mo148462m(thM146831a);
                        byteWriteChannelM146251b.mo148451f(thM146831a);
                        connection.getSocket().close();
                        endpoint.m146216w();
                    } catch (Throwable unused) {
                    }
                }
            });
            EndpointKt.m146230c(coroutineContext2, httpRequestData2, EndpointKt.m146229b(httpRequestData2, endpoint.config));
            GMTDate gMTDateM148200c = DateJvmKt.m148200c(null, 1, null);
            boolean z2 = endpoint.proxy != null;
            endpoint$makeDedicatedRequest$1.f166615l = httpRequestData2;
            endpoint$makeDedicatedRequest$1.f166616m = coroutineContext2;
            endpoint$makeDedicatedRequest$1.f166617n = byteReadChannelM146250a;
            endpoint$makeDedicatedRequest$1.f166618o = byteWriteChannelM146251b;
            endpoint$makeDedicatedRequest$1.f166619p = gMTDateM148200c;
            endpoint$makeDedicatedRequest$1.f166622s = 2;
            if (UtilsKt.m146245h(httpRequestData2, byteWriteChannelM146238a, coroutineContext2, z2, (16 & 16) != 0, endpoint$makeDedicatedRequest$1) == objF) {
                return objF;
            }
            coroutineContext3 = coroutineContext2;
            byteReadChannel = byteReadChannelM146250a;
            byteWriteChannel = byteWriteChannelM146251b;
            gMTDate = gMTDateM148200c;
            endpoint$makeDedicatedRequest$1.f166615l = httpRequestData2;
            endpoint$makeDedicatedRequest$1.f166616m = null;
            endpoint$makeDedicatedRequest$1.f166617n = null;
            endpoint$makeDedicatedRequest$1.f166618o = null;
            endpoint$makeDedicatedRequest$1.f166619p = null;
            endpoint$makeDedicatedRequest$1.f166622s = 3;
            objM146240c = UtilsKt.m146240c(gMTDate, httpRequestData2, byteReadChannel, byteWriteChannel, coroutineContext3, endpoint$makeDedicatedRequest$1);
            if (objM146240c == objF) {
                return objF;
            }
            return objM146240c;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m146215v(RequestTask requestTask, Continuation continuation) {
        Endpoint$makePipelineRequest$1 endpoint$makePipelineRequest$1;
        Endpoint endpoint;
        if (continuation instanceof Endpoint$makePipelineRequest$1) {
            endpoint$makePipelineRequest$1 = (Endpoint$makePipelineRequest$1) continuation;
            int i3 = endpoint$makePipelineRequest$1.f166631p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                endpoint$makePipelineRequest$1.f166631p = i3 - Integer.MIN_VALUE;
            } else {
                endpoint$makePipelineRequest$1 = new Endpoint$makePipelineRequest$1(this, continuation);
            }
        } else {
            endpoint$makePipelineRequest$1 = new Endpoint$makePipelineRequest$1(this, continuation);
        }
        Object obj = endpoint$makePipelineRequest$1.f166629n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = endpoint$makePipelineRequest$1.f166631p;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    requestTask = (RequestTask) endpoint$makePipelineRequest$1.f166628m;
                    endpoint = (Endpoint) endpoint$makePipelineRequest$1.f166627l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            if (ChannelResult.m158902k(this.deliveryPoint.mo147629A(requestTask))) {
                return Unit.f175455a;
            }
            if (this.connections.getValue() < this.config.getCom.ironsource.nb.r java.lang.String().getMaxConnectionsPerRoute()) {
                HttpRequestData request = requestTask.getRequest();
                endpoint$makePipelineRequest$1.f166627l = this;
                endpoint$makePipelineRequest$1.f166628m = requestTask;
                endpoint$makePipelineRequest$1.f166631p = 1;
                if (m146212q(request, endpoint$makePipelineRequest$1) == objF) {
                    return objF;
                }
            }
            endpoint = this;
            Channel channel = endpoint.deliveryPoint;
            endpoint$makePipelineRequest$1.f166627l = null;
            endpoint$makePipelineRequest$1.f166628m = null;
            endpoint$makePipelineRequest$1.f166631p = 2;
            if (channel.mo147631H(requestTask, endpoint$makePipelineRequest$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            requestTask.getResponse().mo158354e(th);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m146216w() {
        this.connectionFactory.m146187c(new InetSocketAddress(this.host, this.port));
        this.connections.m158227c();
    }

    /* JADX INFO: renamed from: x */
    private final Pair m146217x(HttpRequestData requestData) {
        Pair pairM150704a = TuplesKt.m150704a(Long.valueOf(this.config.getCom.ironsource.nb.r java.lang.String().getConnectTimeout()), Long.valueOf(this.config.getCom.ironsource.nb.r java.lang.String().getSocketTimeout()));
        HttpTimeout.HttpTimeoutCapabilityConfiguration httpTimeoutCapabilityConfiguration = (HttpTimeout.HttpTimeoutCapabilityConfiguration) requestData.m146739c(HttpTimeout.INSTANCE);
        if (httpTimeoutCapabilityConfiguration == null) {
            return pairM150704a;
        }
        Long l2 = httpTimeoutCapabilityConfiguration.get_socketTimeoutMillis();
        long jLongValue = l2 != null ? l2.longValue() : this.config.getCom.ironsource.nb.r java.lang.String().getSocketTimeout();
        Long l3 = httpTimeoutCapabilityConfiguration.get_connectTimeoutMillis();
        return TuplesKt.m150704a(Long.valueOf(l3 != null ? l3.longValue() : this.config.getCom.ironsource.nb.r java.lang.String().getConnectTimeout()), Long.valueOf(jLongValue));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Job.DefaultImpls.m158513a(this.timeout, null, 1, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX INFO: renamed from: r */
    public final Object m146218r(HttpRequestData httpRequestData, CoroutineContext coroutineContext, Continuation continuation) throws Throwable {
        Endpoint$execute$1 endpoint$execute$1;
        CompletableDeferred completableDeferred;
        RequestTask requestTask;
        if (continuation instanceof Endpoint$execute$1) {
            endpoint$execute$1 = (Endpoint$execute$1) continuation;
            int i3 = endpoint$execute$1.f166614p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                endpoint$execute$1.f166614p = i3 - Integer.MIN_VALUE;
            } else {
                endpoint$execute$1 = new Endpoint$execute$1(this, continuation);
            }
        } else {
            endpoint$execute$1 = new Endpoint$execute$1(this, continuation);
        }
        Object objM146214t = endpoint$execute$1.f166612n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = endpoint$execute$1.f166614p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM146214t);
                this.lastActivity.m158240d(DateJvmKt.m148200c(null, 1, null));
                if (!this.config.getPipelining() || EngineTasksKt.m146232b(httpRequestData)) {
                    endpoint$execute$1.f166614p = 1;
                    objM146214t = m146214t(httpRequestData, coroutineContext, endpoint$execute$1);
                    return objM146214t == objF ? objF : objM146214t;
                }
                CompletableDeferred completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
                RequestTask requestTask2 = new RequestTask(httpRequestData, completableDeferredM158361b, coroutineContext);
                try {
                    endpoint$execute$1.f166610l = completableDeferredM158361b;
                    endpoint$execute$1.f166611m = requestTask2;
                    endpoint$execute$1.f166614p = 2;
                    if (m146215v(requestTask2, endpoint$execute$1) == objF) {
                        return objF;
                    }
                    completableDeferred = completableDeferredM158361b;
                    requestTask = requestTask2;
                    endpoint$execute$1.f166610l = requestTask;
                    endpoint$execute$1.f166611m = null;
                    endpoint$execute$1.f166614p = 3;
                    objM146214t = completableDeferred.mo158357d(endpoint$execute$1);
                    if (objM146214t == objF) {
                        return objF;
                    }
                } catch (Throwable th) {
                    th = th;
                    httpRequestData = requestTask2;
                    httpRequestData.getResponse().mo158354e(th);
                    throw th;
                }
            } else {
                if (i4 == 1) {
                    ResultKt.m150695b(objM146214t);
                }
                if (i4 == 2) {
                    requestTask = (RequestTask) endpoint$execute$1.f166611m;
                    completableDeferred = (CompletableDeferred) endpoint$execute$1.f166610l;
                    ResultKt.m150695b(objM146214t);
                    endpoint$execute$1.f166610l = requestTask;
                    endpoint$execute$1.f166611m = null;
                    endpoint$execute$1.f166614p = 3;
                    objM146214t = completableDeferred.mo158357d(endpoint$execute$1);
                    if (objM146214t == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(objM146214t);
                }
            }
            return objM146214t;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
