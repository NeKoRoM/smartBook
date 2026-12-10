package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.jvm.javaio.ReadingKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/HttpClient;)V", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "", "body", "Lio/ktor/http/content/OutgoingContent;", "a", "(Lio/ktor/http/ContentType;Lio/ktor/client/request/HttpRequestBuilder;Ljava/lang/Object;)Lio/ktor/http/content/OutgoingContent;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DefaultTransformersJvmKt {
    /* JADX INFO: renamed from: a */
    public static final OutgoingContent m146291a(final ContentType contentType, final HttpRequestBuilder context, final Object body) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(body, "body");
        if (body instanceof InputStream) {
            return new OutgoingContent.ReadChannelContent(context, contentType, body) { // from class: io.ktor.client.plugins.DefaultTransformersJvmKt$platformRequestDefaultTransform$1

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                private final Long contentLength;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private final ContentType contentType;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ Object f166746c;

                {
                    this.f166746c = body;
                    String strM148149j = context.getHeaders().m148149j(HttpHeaders.f167841a.m147009j());
                    this.contentLength = strM148149j != null ? Long.valueOf(Long.parseLong(strM148149j)) : null;
                    this.contentType = contentType == null ? ContentType.Application.f167649a.m146872a() : contentType;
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
                    return ReadingKt.m149167e((InputStream) this.f166746c, null, null, 3, null);
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m146292b(HttpClient httpClient) {
        Intrinsics.m151744j(httpClient, "<this>");
        httpClient.getResponsePipeline().m148260l(HttpResponsePipeline.INSTANCE.m146808a(), new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(null));
    }
}
