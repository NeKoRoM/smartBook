package io.ktor.client.plugins;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "body"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", m151441f = "DefaultTransform.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
final class DefaultTransformKt$defaultTransformers$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166726l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166727m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166728n;

    DefaultTransformKt$defaultTransformers$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        DefaultTransformKt$defaultTransformers$1 defaultTransformKt$defaultTransformers$1 = new DefaultTransformKt$defaultTransformers$1(continuation);
        defaultTransformKt$defaultTransformers$1.f166727m = pipelineContext;
        defaultTransformKt$defaultTransformers$1.f166728n = obj;
        return defaultTransformKt$defaultTransformers$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OutgoingContent outgoingContentM146291a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166726l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final PipelineContext pipelineContext = (PipelineContext) this.f166727m;
            final Object obj2 = this.f166728n;
            HeadersBuilder headers = ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders();
            HttpHeaders httpHeaders = HttpHeaders.f167841a;
            if (headers.m148149j(httpHeaders.m147002c()) == null) {
                ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().mo147284f(httpHeaders.m147002c(), "*/*");
            }
            final ContentType contentTypeM147032e = HttpMessagePropertiesKt.m147032e((HttpMessageBuilder) pipelineContext.getContext());
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if (contentTypeM147032e == null) {
                    contentTypeM147032e = ContentType.Text.f167696a.m146875a();
                }
                outgoingContentM146291a = new TextContent(str, contentTypeM147032e, null, 4, null);
            } else if (obj2 instanceof byte[]) {
                outgoingContentM146291a = new OutgoingContent.ByteArrayContent(contentTypeM147032e, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    private final ContentType contentType;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    private final long contentLength;

                    /* JADX INFO: renamed from: c */
                    final /* synthetic */ Object f166731c;

                    {
                        this.f166731c = obj2;
                        this.contentType = contentTypeM147032e == null ? ContentType.Application.f167649a.m146872a() : contentTypeM147032e;
                        this.contentLength = ((byte[]) obj2).length;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a */
                    public Long getContentLength() {
                        return Long.valueOf(this.contentLength);
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public ContentType getContentType() {
                        return this.contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                    /* JADX INFO: renamed from: d */
                    public byte[] getBytes() {
                        return (byte[]) this.f166731c;
                    }
                };
            } else if (obj2 instanceof ByteReadChannel) {
                outgoingContentM146291a = new OutgoingContent.ReadChannelContent(pipelineContext, contentTypeM147032e, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    private final Long contentLength;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    private final ContentType contentType;

                    /* JADX INFO: renamed from: c */
                    final /* synthetic */ Object f166734c;

                    {
                        this.f166734c = obj2;
                        String strM148149j = ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().m148149j(HttpHeaders.f167841a.m147009j());
                        this.contentLength = strM148149j != null ? Long.valueOf(Long.parseLong(strM148149j)) : null;
                        this.contentType = contentTypeM147032e == null ? ContentType.Application.f167649a.m146872a() : contentTypeM147032e;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public Long getContentLength() {
                        return this.contentLength;
                    }

                    @Override // io.ktor.http.content.OutgoingContent
                    /* JADX INFO: renamed from: b, reason: from getter */
                    public ContentType getContentType() {
                        return this.contentType;
                    }

                    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                    /* JADX INFO: renamed from: d */
                    public ByteReadChannel mo146131d() {
                        return (ByteReadChannel) this.f166734c;
                    }
                };
            } else {
                outgoingContentM146291a = obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.m146291a(contentTypeM147032e, (HttpRequestBuilder) pipelineContext.getContext(), obj2);
            }
            if ((outgoingContentM146291a != null ? outgoingContentM146291a.getContentType() : null) != null) {
                ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().m148151l(httpHeaders.m147010k());
                this.f166727m = null;
                this.f166726l = 1;
                if (pipelineContext.mo148233f(outgoingContentM146291a, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
