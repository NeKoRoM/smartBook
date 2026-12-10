package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "Lio/ktor/websocket/WebSocketExtensionHeader;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class WebSocketDeflateExtension$Config$configureProtocols$1 extends Lambda implements Function1<List<WebSocketExtensionHeader>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f170570g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f170571h;

    /* JADX INFO: renamed from: b */
    public final void m149316b(List it) {
        Intrinsics.m151744j(it, "it");
        this.f170570g.invoke(it);
        this.f170571h.invoke(it);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m149316b((List) obj);
        return Unit.f175455a;
    }
}
