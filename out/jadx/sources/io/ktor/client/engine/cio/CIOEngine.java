package io.ktor.client.engine.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.engine.ClientEngineClosedException;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.ProxyConfigJvmKt;
import io.ktor.client.engine.ProxyType;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.URLProtocol;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.Url;
import io.ktor.network.selector.SelectorManager;
import io.ktor.util.collections.ConcurrentMap;
import io.ktor.util.network.NetworkAddressJvmKt;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00070&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00106\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u00105R\u001c\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, m150671d2 = {"Lio/ktor/client/engine/cio/CIOEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/http/Url;", "url", "Ljava/net/Proxy;", "Lio/ktor/client/engine/ProxyConfig;", "proxy", "Lio/ktor/client/engine/cio/Endpoint;", "e", "(Lio/ktor/http/Url;Ljava/net/Proxy;)Lio/ktor/client/engine/cio/Endpoint;", "Lio/ktor/client/request/HttpRequestData;", "data", "Lio/ktor/client/request/HttpResponseData;", "Z1", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lio/ktor/client/engine/cio/CIOEngineConfig;", "f", "Lio/ktor/client/engine/cio/CIOEngineConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/client/engine/cio/CIOEngineConfig;", "config", "Lkotlinx/coroutines/CoroutineDispatcher;", "g", "Lkotlin/Lazy;", "g2", "()Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "", "Lio/ktor/client/engine/HttpClientEngineCapability;", "", "h", "Ljava/util/Set;", "p0", "()Ljava/util/Set;", "supportedCapabilities", "Lio/ktor/util/collections/ConcurrentMap;", "", "i", "Lio/ktor/util/collections/ConcurrentMap;", "endpoints", "Lio/ktor/client/engine/cio/ConnectionFactory;", "j", "Lio/ktor/client/engine/cio/ConnectionFactory;", "connectionFactory", "Lkotlin/coroutines/CoroutineContext;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/coroutines/CoroutineContext;", "requestsJob", "l", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "m", "Ljava/net/Proxy;", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOEngine extends HttpClientEngineBase {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CIOEngineConfig config;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Set supportedCapabilities;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ConcurrentMap endpoints;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ConnectionFactory connectionFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final CoroutineContext requestsJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Proxy proxy;

    /* JADX INFO: renamed from: io.ktor.client.engine.cio.CIOEngine$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.engine.cio.CIOEngine$1", m151441f = "CIOEngine.kt", m151442l = {69, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
    final class C247101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f166497l;

        /* JADX INFO: renamed from: m */
        int f166498m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Job f166499n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ SelectorManager f166500o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C247101(Job job, SelectorManager selectorManager, Continuation continuation) {
            super(2, continuation);
            this.f166499n = job;
            this.f166500o = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C247101(this.f166499n, this.f166500o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247101) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f166498m;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th = (Throwable) this.f166497l;
                            ResultKt.m150695b(obj);
                            throw th;
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                Job job = this.f166499n;
                this.f166498m = 1;
                if (job.mo148636r0(this) == objF) {
                    return objF;
                }
                this.f166500o.close();
                CoroutineContext.Element element = this.f166500o.getCoroutineContext().get(Job.INSTANCE);
                Intrinsics.m151741g(element);
                this.f166498m = 2;
                if (((Job) element).mo148636r0(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                this.f166500o.close();
                CoroutineContext.Element element2 = this.f166500o.getCoroutineContext().get(Job.INSTANCE);
                Intrinsics.m151741g(element2);
                this.f166497l = th2;
                this.f166498m = 3;
                if (((Job) element2).mo148636r0(this) == objF) {
                    return objF;
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f166501a;

        static {
            int[] iArr = new int[ProxyType.values().length];
            try {
                iArr[ProxyType.SOCKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProxyType.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f166501a = iArr;
        }
    }

    /* JADX INFO: renamed from: e */
    private final Endpoint m146178e(Url url, final Proxy proxy) {
        String host;
        int iM147268j;
        final URLProtocol protocol = url.getProtocol();
        if (proxy != null) {
            SocketAddress socketAddressM146167b = ProxyConfigJvmKt.m146167b(proxy);
            host = NetworkAddressJvmKt.m148225a(socketAddressM146167b);
            iM147268j = NetworkAddressJvmKt.m148226b(socketAddressM146167b);
        } else {
            host = url.getHost();
            iM147268j = url.m147268j();
        }
        final int i3 = iM147268j;
        final String str = host;
        final String str2 = str + ':' + i3 + ':' + protocol;
        return (Endpoint) this.endpoints.m148187b(str2, new Function0<Endpoint>() { // from class: io.ktor.client.engine.cio.CIOEngine$selectEndpoint$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Endpoint invoke() {
                boolean zM147245a = URLProtocolKt.m147245a(protocol);
                String str3 = str;
                int i4 = i3;
                Proxy proxy2 = proxy;
                CIOEngineConfig config = this.getConfig();
                ConnectionFactory connectionFactory = this.connectionFactory;
                CoroutineContext coroutineContext = this.getCoroutineContext();
                final CIOEngine cIOEngine = this;
                final String str4 = str2;
                return new Endpoint(str3, i4, proxy2, zM147245a, config, connectionFactory, coroutineContext, new Function0<Unit>() { // from class: io.ktor.client.engine.cio.CIOEngine$selectEndpoint$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168583invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168583invoke() {
                        cIOEngine.endpoints.remove(str4);
                    }
                });
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.ktor.client.engine.cio.CIOEngine$execute$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.ktor.client.engine.cio.CIOEngine$execute$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [io.ktor.client.request.HttpRequestData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.ktor.client.request.HttpRequestData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r8v7, types: [io.ktor.client.engine.cio.Endpoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [io.ktor.client.engine.cio.Endpoint] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008c -> B:32:0x008f). Please report as a decompilation issue!!! */
    @Override // io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: Z1 */
    public Object mo146134Z1(HttpRequestData httpRequestData, Continuation continuation) {
        ?? M158538q;
        CIOEngine cIOEngine;
        ?? r5;
        ?? r2;
        ?? r3;
        ?? r6;
        CIOEngine cIOEngine2;
        ?? r8;
        if (continuation instanceof CIOEngine$execute$1) {
            CIOEngine$execute$1 cIOEngine$execute$1 = (CIOEngine$execute$1) continuation;
            int i3 = cIOEngine$execute$1.f166509r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cIOEngine$execute$1.f166509r = i3 - Integer.MIN_VALUE;
                M158538q = cIOEngine$execute$1;
            } else {
                M158538q = new CIOEngine$execute$1(this, continuation);
            }
        } else {
            M158538q = new CIOEngine$execute$1(this, continuation);
        }
        Object objM146218r = M158538q.f166507p;
        Object objF = IntrinsicsKt.m151432f();
        ?? r4 = M158538q.f166509r;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    HttpRequestData httpRequestData2 = (HttpRequestData) M158538q.f166504m;
                    cIOEngine2 = (CIOEngine) M158538q.f166503l;
                    ResultKt.m150695b(objM146218r);
                    r8 = httpRequestData2;
                } else {
                    if (r4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Endpoint endpoint = (Endpoint) M158538q.f166506o;
                    CoroutineContext coroutineContext = (CoroutineContext) M158538q.f166505n;
                    HttpRequestData httpRequestData3 = (HttpRequestData) M158538q.f166504m;
                    cIOEngine = (CIOEngine) M158538q.f166503l;
                    ResultKt.m150695b(objM146218r);
                    r4 = coroutineContext;
                    r6 = httpRequestData3;
                    httpRequestData = endpoint;
                }
                M158538q = JobKt.m158538q(cIOEngine.getCoroutineContext());
                if (M158538q == 0) {
                    httpRequestData.close();
                }
                return objM146218r;
            }
            ResultKt.m150695b(objM146218r);
            M158538q.f166503l = this;
            M158538q.f166504m = httpRequestData;
            M158538q.f166509r = 1;
            objM146218r = io.ktor.client.engine.UtilsKt.m146170b(M158538q);
            if (objM146218r == objF) {
                return objF;
            }
            cIOEngine2 = this;
            r8 = httpRequestData;
            r5 = r8;
            cIOEngine = cIOEngine2;
            r2 = (CoroutineContext) objM146218r;
            r3 = M158538q;
        } catch (ClosedSendChannelException unused) {
            r3 = M158538q;
            r2 = r4;
            r5 = r6;
            if (!JobKt.m158538q(cIOEngine.getCoroutineContext())) {
                httpRequestData.close();
                r3 = M158538q;
                r2 = r4;
                r5 = r6;
            }
        } catch (Throwable th) {
            if (!JobKt.m158538q(cIOEngine.getCoroutineContext())) {
                httpRequestData.close();
            }
            throw th;
        }
        if (!JobKt.m158538q(cIOEngine.getCoroutineContext())) {
            throw new ClientEngineClosedException(null, 1, null);
        }
        ?? M146178e = cIOEngine.m146178e(r5.getUrl(), cIOEngine.proxy);
        r3.f166503l = cIOEngine;
        r3.f166504m = r5;
        r3.f166505n = r2;
        r3.f166506o = M146178e;
        r3.f166509r = 2;
        objM146218r = M146178e.m146218r(r5, r2, r3);
        r4 = r2;
        r6 = r5;
        httpRequestData = M146178e;
        if (objM146218r == objF) {
            return objF;
        }
        M158538q = JobKt.m158538q(cIOEngine.getCoroutineContext());
        if (M158538q == 0) {
            httpRequestData.close();
        }
        return objM146218r;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        Iterator it = this.endpoints.entrySet().iterator();
        while (it.hasNext()) {
            ((Endpoint) ((Map.Entry) it.next()).getValue()).close();
        }
        CoroutineContext.Element element = this.requestsJob.get(Job.INSTANCE);
        Intrinsics.m151742h(element, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        ((CompletableJob) element).mo158363b();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public CIOEngineConfig getConfig() {
        return this.config;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: g2 */
    public CoroutineDispatcher mo146135g2() {
        return (CoroutineDispatcher) this.dispatcher.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: p0, reason: from getter */
    public Set getSupportedCapabilities() {
        return this.supportedCapabilities;
    }
}
