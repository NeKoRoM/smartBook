package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lio/ktor/websocket/WebSocketExtension;", "", "ConfigType", "", "Lio/ktor/websocket/WebSocketExtensionHeader;", "negotiatedProtocols", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)Z", "Lio/ktor/websocket/Frame;", "frame", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/websocket/Frame;)Lio/ktor/websocket/Frame;", "c", "a", "()Ljava/util/List;", "protocols", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface WebSocketExtension<ConfigType> {
    /* JADX INFO: renamed from: a */
    List mo149302a();

    /* JADX INFO: renamed from: b */
    Frame mo149303b(Frame frame);

    /* JADX INFO: renamed from: c */
    Frame mo149304c(Frame frame);

    /* JADX INFO: renamed from: d */
    boolean mo149305d(List negotiatedProtocols);
}
