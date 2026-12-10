package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLParserKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class BuildersKt$webSocketSession$8 extends Lambda implements Function1<HttpRequestBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f167327g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f167328h;

    /* JADX INFO: renamed from: b */
    public final void m146629b(HttpRequestBuilder webSocketSession) {
        Intrinsics.m151744j(webSocketSession, "$this$webSocketSession");
        URLParserKt.m147231j(webSocketSession.getUrl(), this.f167327g);
        this.f167328h.invoke(webSocketSession);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146629b((HttpRequestBuilder) obj);
        return Unit.f175455a;
    }
}
