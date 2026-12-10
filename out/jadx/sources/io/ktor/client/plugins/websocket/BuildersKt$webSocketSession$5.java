package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.HttpMethod;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class BuildersKt$webSocketSession$5 extends Lambda implements Function1<HttpRequestBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpMethod f167321g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f167322h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Integer f167323i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f167324j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function1 f167325k;

    /* JADX INFO: renamed from: b */
    public final void m146627b(HttpRequestBuilder webSocketSession) {
        Intrinsics.m151744j(webSocketSession, "$this$webSocketSession");
        webSocketSession.m146732n(this.f167321g);
        HttpRequestKt.m146747c(webSocketSession, "ws", this.f167322h, this.f167323i, this.f167324j, null, 16, null);
        this.f167325k.invoke(webSocketSession);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146627b((HttpRequestBuilder) obj);
        return Unit.f175455a;
    }
}
