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
final class BuildersKt$webSocket$5 extends Lambda implements Function1<HttpRequestBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpMethod f167304g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f167305h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Integer f167306i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f167307j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function1 f167308k;

    /* JADX INFO: renamed from: b */
    public final void m146622b(HttpRequestBuilder webSocket) {
        Intrinsics.m151744j(webSocket, "$this$webSocket");
        webSocket.m146732n(this.f167304g);
        HttpRequestKt.m146747c(webSocket, "ws", this.f167305h, this.f167306i, this.f167307j, null, 16, null);
        this.f167308k.invoke(webSocket);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146622b((HttpRequestBuilder) obj);
        return Unit.f175455a;
    }
}
