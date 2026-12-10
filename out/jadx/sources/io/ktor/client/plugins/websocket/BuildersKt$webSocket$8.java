package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLProtocol;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class BuildersKt$webSocket$8 extends Lambda implements Function1<HttpRequestBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f167310g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f167311h;

    /* JADX INFO: renamed from: b */
    public final void m146624b(HttpRequestBuilder webSocket) {
        Intrinsics.m151744j(webSocket, "$this$webSocket");
        webSocket.getUrl().m147207y(URLProtocol.INSTANCE.m147243d());
        webSocket.getUrl().m147206x(UtilsKt.m146771a(webSocket));
        URLParserKt.m147231j(webSocket.getUrl(), this.f167310g);
        this.f167311h.invoke(webSocket);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146624b((HttpRequestBuilder) obj);
        return Unit.f175455a;
    }
}
