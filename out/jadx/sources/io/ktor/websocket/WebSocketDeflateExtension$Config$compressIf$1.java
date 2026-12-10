package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lio/ktor/websocket/Frame;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/websocket/Frame;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class WebSocketDeflateExtension$Config$compressIf$1 extends Lambda implements Function1<Frame, Boolean> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f170567g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f170568h;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(Frame it) {
        Intrinsics.m151744j(it, "it");
        return Boolean.valueOf(((Boolean) this.f170567g.invoke(it)).booleanValue() && ((Boolean) this.f170568h.invoke(it)).booleanValue());
    }
}
