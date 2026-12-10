package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.Metadata;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"\u001e\u0010\u000b\u001a\u00060\u0006j\u0002`\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, m150671d2 = {"Lio/ktor/util/AttributeKey;", "", "Lio/ktor/websocket/WebSocketExtension;", "a", "Lio/ktor/util/AttributeKey;", "REQUEST_EXTENSIONS_KEY", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/slf4j/Logger;", "()Lorg/slf4j/Logger;", "LOGGER", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketsKt {

    /* JADX INFO: renamed from: a */
    private static final AttributeKey f167366a = new AttributeKey("Websocket extensions");

    /* JADX INFO: renamed from: b */
    private static final Logger f167367b = KtorSimpleLoggerJvmKt.m148224a("io.ktor.client.plugins.websocket.WebSockets");

    /* JADX INFO: renamed from: b */
    public static final Logger m146661b() {
        return f167367b;
    }
}
