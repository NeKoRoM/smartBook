package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteOrder;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Ljava/nio/ByteOrder;", "nioOrder", "Lio/ktor/utils/io/core/ByteOrder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteOrder;)Lio/ktor/utils/io/core/ByteOrder;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteOrderJVMKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final ByteOrder m148818b(ByteOrder byteOrder) {
        return byteOrder == ByteOrder.BIG_ENDIAN ? ByteOrder.f170108f : ByteOrder.f170109g;
    }
}
