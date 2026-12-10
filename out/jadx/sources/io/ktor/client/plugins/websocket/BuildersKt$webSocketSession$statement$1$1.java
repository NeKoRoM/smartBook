package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLProtocol;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lio/ktor/http/URLBuilder;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/URLBuilder;Lio/ktor/http/URLBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class BuildersKt$webSocketSession$statement$1$1 extends Lambda implements Function2<URLBuilder, URLBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    public static final BuildersKt$webSocketSession$statement$1$1 f167329g = new BuildersKt$webSocketSession$statement$1$1();

    BuildersKt$webSocketSession$statement$1$1() {
        super(2);
    }

    /* JADX INFO: renamed from: b */
    public final void m146630b(URLBuilder url, URLBuilder it) {
        Intrinsics.m151744j(url, "$this$url");
        Intrinsics.m151744j(it, "it");
        url.m147207y(URLProtocol.INSTANCE.m147243d());
        url.m147206x(url.getProtocol().getDefaultPort());
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m146630b((URLBuilder) obj, (URLBuilder) obj2);
        return Unit.f175455a;
    }
}
