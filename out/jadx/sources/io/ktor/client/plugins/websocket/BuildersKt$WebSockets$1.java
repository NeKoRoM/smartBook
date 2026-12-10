package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/plugins/websocket/WebSockets$Config;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/websocket/WebSockets$Config;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class BuildersKt$WebSockets$1 extends Lambda implements Function1<WebSockets.Config, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f167297g;

    /* JADX INFO: renamed from: b */
    public final void m146620b(WebSockets.Config install) {
        Intrinsics.m151744j(install, "$this$install");
        this.f167297g.invoke(install);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146620b((WebSockets.Config) obj);
        return Unit.f175455a;
    }
}
