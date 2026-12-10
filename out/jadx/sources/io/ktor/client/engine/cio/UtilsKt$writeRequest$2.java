package io.ktor.client.engine.cio;

import com.json.InterfaceC13347c3;
import com.unity3d.services.UnityAdsConstants;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.cio.ChunkedTransferEncodingKt;
import io.ktor.http.cio.RequestResponseBuilder;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.ReaderJob;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt$writeRequest$2", m151441f = "utils.kt", m151442l = {77, 93}, m151443m = "invokeSuspend")
final class UtilsKt$writeRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f166671l;

    /* JADX INFO: renamed from: m */
    Object f166672m;

    /* JADX INFO: renamed from: n */
    int f166673n;

    /* JADX INFO: renamed from: o */
    int f166674o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpRequestData f166675p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ boolean f166676q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteWriteChannel f166677r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f166678s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ CoroutineContext f166679t;

    /* JADX INFO: renamed from: io.ktor.client.engine.cio.UtilsKt$writeRequest$2$2 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.engine.cio.UtilsKt$writeRequest$2$2", m151441f = "utils.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "invokeSuspend")
    static final class C247152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f166681l;

        /* JADX INFO: renamed from: m */
        int f166682m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ OutgoingContent f166683n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ByteWriteChannel f166684o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ ReaderJob f166685p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ ByteWriteChannel f166686q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ boolean f166687r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C247152(OutgoingContent outgoingContent, ByteWriteChannel byteWriteChannel, ReaderJob readerJob, ByteWriteChannel byteWriteChannel2, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f166683n = outgoingContent;
            this.f166684o = byteWriteChannel;
            this.f166685p = readerJob;
            this.f166686q = byteWriteChannel2;
            this.f166687r = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C247152(this.f166683n, this.f166684o, this.f166685p, this.f166686q, this.f166687r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247152) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0075  */
        /* JADX WARN: Code duplicated, block: B:38:0x0079  */
        /* JADX WARN: Code duplicated, block: B:41:0x007e  */
        /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:69:0x00ee A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:76:0x0101  */
        /* JADX WARN: Code duplicated, block: B:79:0x0105  */
        /* JADX WARN: Code duplicated, block: B:82:0x010a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            ByteWriteChannel byteWriteChannelMo148638y;
            Throwable thM146831a;
            Throwable th2;
            Unit unit;
            Unit unit2;
            ByteWriteChannel byteWriteChannelMo148638y2;
            Throwable thMo148463n;
            Throwable thM146831a2;
            ReaderJob readerJob;
            ReaderJob readerJob2;
            ByteWriteChannel byteWriteChannelMo148638y3;
            Throwable thMo148463n2;
            Throwable thM146831a3;
            Object objF = IntrinsicsKt.m151432f();
            try {
                switch (this.f166682m) {
                    case 0:
                        ResultKt.m150695b(obj);
                        OutgoingContent outgoingContent = this.f166683n;
                        if (outgoingContent instanceof OutgoingContent.NoContent) {
                            unit = Unit.f175455a;
                            this.f166684o.flush();
                            ReaderJob readerJob3 = this.f166685p;
                            if (readerJob3 != null && (byteWriteChannelMo148638y2 = readerJob3.mo148638y()) != null) {
                                Boxing.m151433a(ByteWriteChannelKt.m148623a(byteWriteChannelMo148638y2));
                            }
                            ReaderJob readerJob4 = this.f166685p;
                            if (readerJob4 != null) {
                                this.f166681l = unit;
                                this.f166682m = 1;
                                if (readerJob4.mo148636r0(this) == objF) {
                                    return objF;
                                }
                                unit2 = unit;
                                unit = unit2;
                            }
                            thMo148463n = this.f166686q.mo148463n();
                            if (thMo148463n != null && (thM146831a2 = ExceptionUtilsJvmKt.m146831a(thMo148463n)) != null) {
                                th2 = thM146831a2 instanceof CancellationException ? null : thM146831a2;
                                if (th2 != null) {
                                    throw th2;
                                }
                            }
                            if (this.f166687r) {
                                ByteWriteChannelKt.m148623a(this.f166686q);
                            }
                            return unit;
                        }
                        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
                            ByteWriteChannel byteWriteChannel = this.f166684o;
                            byte[] bytes = ((OutgoingContent.ByteArrayContent) outgoingContent).getBytes();
                            this.f166682m = 2;
                            if (ByteWriteChannelKt.m148624b(byteWriteChannel, bytes, this) == objF) {
                                return objF;
                            }
                        } else if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
                            ByteReadChannel byteReadChannelMo146131d = ((OutgoingContent.ReadChannelContent) outgoingContent).mo146131d();
                            ByteWriteChannel byteWriteChannel2 = this.f166684o;
                            this.f166682m = 3;
                            if (ByteReadChannelKt.m148615c(byteReadChannelMo146131d, byteWriteChannel2, 0L, this, 2, null) == objF) {
                                return objF;
                            }
                        } else if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
                            ByteWriteChannel byteWriteChannel3 = this.f166684o;
                            this.f166682m = 4;
                            if (((OutgoingContent.WriteChannelContent) outgoingContent).mo146788d(byteWriteChannel3, this) == objF) {
                                return objF;
                            }
                        } else if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
                            throw new UnsupportedContentTypeException(this.f166683n);
                        }
                        this.f166684o.flush();
                        readerJob = this.f166685p;
                        if (readerJob != null && (byteWriteChannelMo148638y3 = readerJob.mo148638y()) != null) {
                            Boxing.m151433a(ByteWriteChannelKt.m148623a(byteWriteChannelMo148638y3));
                        }
                        readerJob2 = this.f166685p;
                        if (readerJob2 != null) {
                            this.f166682m = 5;
                            if (readerJob2.mo148636r0(this) == objF) {
                                return objF;
                            }
                        }
                        thMo148463n2 = this.f166686q.mo148463n();
                        if (thMo148463n2 != null && (thM146831a3 = ExceptionUtilsJvmKt.m146831a(thMo148463n2)) != null) {
                            th2 = thM146831a3 instanceof CancellationException ? null : thM146831a3;
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        if (this.f166687r) {
                            ByteWriteChannelKt.m148623a(this.f166686q);
                        }
                        return Unit.f175455a;
                    case 1:
                        unit2 = (Unit) this.f166681l;
                        ResultKt.m150695b(obj);
                        unit = unit2;
                        thMo148463n = this.f166686q.mo148463n();
                        if (thMo148463n != null) {
                            if (thM146831a2 instanceof CancellationException) {
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        if (this.f166687r) {
                            ByteWriteChannelKt.m148623a(this.f166686q);
                        }
                        return unit;
                    case 2:
                    case 3:
                    case 4:
                        ResultKt.m150695b(obj);
                        this.f166684o.flush();
                        readerJob = this.f166685p;
                        if (readerJob != null) {
                            Boxing.m151433a(ByteWriteChannelKt.m148623a(byteWriteChannelMo148638y3));
                        }
                        readerJob2 = this.f166685p;
                        if (readerJob2 != null) {
                            this.f166682m = 5;
                            if (readerJob2.mo148636r0(this) == objF) {
                                return objF;
                            }
                        }
                        thMo148463n2 = this.f166686q.mo148463n();
                        if (thMo148463n2 != null) {
                            if (thM146831a3 instanceof CancellationException) {
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        if (this.f166687r) {
                            ByteWriteChannelKt.m148623a(this.f166686q);
                        }
                        return Unit.f175455a;
                    case 5:
                        ResultKt.m150695b(obj);
                        thMo148463n2 = this.f166686q.mo148463n();
                        if (thMo148463n2 != null) {
                            if (thM146831a3 instanceof CancellationException) {
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        if (this.f166687r) {
                            ByteWriteChannelKt.m148623a(this.f166686q);
                        }
                        return Unit.f175455a;
                    case 6:
                        th = (Throwable) this.f166681l;
                        ResultKt.m150695b(obj);
                        th = th;
                        Throwable thMo148463n3 = this.f166686q.mo148463n();
                        if (thMo148463n3 != null && (thM146831a = ExceptionUtilsJvmKt.m146831a(thMo148463n3)) != null) {
                            th2 = thM146831a instanceof CancellationException ? null : thM146831a;
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        if (this.f166687r) {
                            ByteWriteChannelKt.m148623a(this.f166686q);
                        }
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                try {
                    this.f166684o.mo148451f(th3);
                    throw th3;
                } catch (Throwable th4) {
                    th = th4;
                    this.f166684o.flush();
                    ReaderJob readerJob5 = this.f166685p;
                    if (readerJob5 != null && (byteWriteChannelMo148638y = readerJob5.mo148638y()) != null) {
                        Boxing.m151433a(ByteWriteChannelKt.m148623a(byteWriteChannelMo148638y));
                    }
                    ReaderJob readerJob6 = this.f166685p;
                    if (readerJob6 != null) {
                        this.f166681l = th;
                        this.f166682m = 6;
                        if (readerJob6.mo148636r0(this) == objF) {
                            return objF;
                        }
                        th = th;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UtilsKt$writeRequest$2(HttpRequestData httpRequestData, boolean z2, ByteWriteChannel byteWriteChannel, boolean z3, CoroutineContext coroutineContext, Continuation continuation) {
        super(2, continuation);
        this.f166675p = httpRequestData;
        this.f166676q = z2;
        this.f166677r = byteWriteChannel;
        this.f166678s = z3;
        this.f166679t = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UtilsKt$writeRequest$2(this.f166675p, this.f166676q, this.f166677r, this.f166678s, this.f166679t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UtilsKt$writeRequest$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0188  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final RequestResponseBuilder requestResponseBuilder;
        Url urlM147184b;
        OutgoingContent outgoingContent;
        int i3;
        ReaderJob readerJob;
        OutgoingContent outgoingContent2;
        Object objM147320e;
        OutgoingContent outgoingContent3;
        ByteWriteChannel byteWriteChannelMo148638y;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f166674o;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    i3 = this.f166673n;
                    outgoingContent = (OutgoingContent) this.f166672m;
                    requestResponseBuilder = (RequestResponseBuilder) this.f166671l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    outgoingContent3 = (OutgoingContent) this.f166671l;
                    ResultKt.m150695b(obj);
                    objM147320e = obj;
                }
                outgoingContent2 = outgoingContent3;
                readerJob = (ReaderJob) objM147320e;
                if (readerJob != null || (byteWriteChannelMo148638y = readerJob.mo148638y()) == null) {
                    byteWriteChannelMo148638y = this.f166677r;
                }
                BuildersKt__Builders_commonKt.m158294d(CoroutineScopeKt.m158407a(this.f166679t.plus(new CoroutineName("Request body writer"))), null, null, new C247152(outgoingContent2, byteWriteChannelMo148638y, readerJob, this.f166677r, this.f166678s, null), 3, null);
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            requestResponseBuilder = new RequestResponseBuilder();
            HttpMethod method = this.f166675p.getMethod();
            Url url = this.f166675p.getUrl();
            Headers headers = this.f166675p.getHeaders();
            OutgoingContent body = this.f166675p.getBody();
            HttpHeaders httpHeaders = HttpHeaders.f167841a;
            String string = headers.get(httpHeaders.m147009j());
            if (string == null) {
                Long contentLength = body.getContentLength();
                string = contentLength != null ? contentLength.toString() : null;
            }
            String str = headers.get(httpHeaders.m146994C());
            String str2 = body.getHeaders().get(httpHeaders.m146994C());
            int i5 = (string == null || Intrinsics.m151739e(str2, "chunked") || Intrinsics.m151739e(str, "chunked")) ? 1 : 0;
            if (url.getPathSegments().isEmpty()) {
                URLBuilder uRLBuilderM147247a = URLUtilsKt.m147247a(url);
                URLBuilderKt.m147220k(uRLBuilderM147247a, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                urlM147184b = uRLBuilderM147247a.m147184b();
            } else {
                urlM147184b = url;
            }
            requestResponseBuilder.m147417e(method, this.f166676q ? urlM147184b.getUrlString() : URLUtilsKt.m147254h(urlM147184b), HttpProtocolVersion.INSTANCE.m147046b().toString());
            if (!headers.contains(httpHeaders.m147015p())) {
                requestResponseBuilder.m147415c(httpHeaders.m147015p(), url.getProtocol().getDefaultPort() == url.m147268j() ? url.getHost() : URLUtilsKt.m147255i(url));
            }
            if (string != null) {
                HttpMethod.Companion companion = HttpMethod.INSTANCE;
                if ((!Intrinsics.m151739e(method, companion.m147041b()) && !Intrinsics.m151739e(method, companion.m147042c())) || !(body instanceof OutgoingContent.NoContent)) {
                    requestResponseBuilder.m147415c(httpHeaders.m147009j(), string);
                }
            }
            io.ktor.client.engine.UtilsKt.m146172d(headers, body, new Function2<String, String, Unit>() { // from class: io.ktor.client.engine.cio.UtilsKt$writeRequest$2.1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m146249b(String key, String value) throws InsufficientSpaceException {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(value, "value");
                    if (Intrinsics.m151739e(key, HttpHeaders.f167841a.m147009j())) {
                        return;
                    }
                    requestResponseBuilder.m147415c(key, value);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws InsufficientSpaceException {
                    m146249b((String) obj2, (String) obj3);
                    return Unit.f175455a;
                }
            });
            if (i5 != 0 && str == null && str2 == null && !(body instanceof OutgoingContent.NoContent)) {
                requestResponseBuilder.m147415c(httpHeaders.m146994C(), "chunked");
            }
            requestResponseBuilder.m147414b();
            ByteWriteChannel byteWriteChannel = this.f166677r;
            ByteReadPacket byteReadPacketM147413a = requestResponseBuilder.m147413a();
            this.f166671l = requestResponseBuilder;
            this.f166672m = body;
            this.f166673n = i5;
            this.f166674o = 1;
            if (byteWriteChannel.mo148455i(byteReadPacketM147413a, this) == objF) {
                return objF;
            }
            outgoingContent = body;
            i3 = i5;
            this.f166677r.flush();
            requestResponseBuilder.m147416d();
            if (outgoingContent instanceof OutgoingContent.NoContent) {
                if (this.f166678s) {
                    ByteWriteChannelKt.m148623a(this.f166677r);
                }
                return Unit.f175455a;
            }
            if (i3 != 0) {
                ByteWriteChannel byteWriteChannel2 = this.f166677r;
                CoroutineContext coroutineContext = this.f166679t;
                this.f166671l = outgoingContent;
                this.f166672m = null;
                this.f166674o = 2;
                objM147320e = ChunkedTransferEncodingKt.m147320e(byteWriteChannel2, coroutineContext, this);
                if (objM147320e == objF) {
                    return objF;
                }
                outgoingContent3 = outgoingContent;
                outgoingContent2 = outgoingContent3;
                readerJob = (ReaderJob) objM147320e;
            } else {
                readerJob = null;
                outgoingContent2 = outgoingContent;
            }
            if (readerJob != null) {
                byteWriteChannelMo148638y = this.f166677r;
            } else {
                byteWriteChannelMo148638y = this.f166677r;
            }
            BuildersKt__Builders_commonKt.m158294d(CoroutineScopeKt.m158407a(this.f166679t.plus(new CoroutineName("Request body writer"))), null, null, new C247152(outgoingContent2, byteWriteChannelMo148638y, readerJob, this.f166677r, this.f166678s, null), 3, null);
            return Unit.f175455a;
        } catch (Throwable th) {
            try {
                if (this.f166678s) {
                    ByteWriteChannelKt.m148623a(this.f166677r);
                }
                throw th;
            } catch (Throwable th2) {
                requestResponseBuilder.m147416d();
                throw th2;
            }
        }
    }
}
