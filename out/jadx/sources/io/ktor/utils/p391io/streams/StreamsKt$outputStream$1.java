package io.ktor.utils.p391io.streams;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.OutputKt;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"io/ktor/utils/io/streams/StreamsKt$outputStream$1", "Ljava/io/OutputStream;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "write", "(I)V", "", "off", "len", "([BII)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StreamsKt$outputStream$1 extends OutputStream {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ BytePacketBuilder f170355b;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream
    public void write(int b3) throws InsufficientSpaceException {
        this.f170355b.m148922K((byte) b3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b3, int off, int len) {
        Intrinsics.m151744j(b3, "b");
        OutputKt.m148942b(this.f170355b, b3, off, len);
    }
}
