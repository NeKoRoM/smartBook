package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0011\u0010\u0019\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lio/ktor/websocket/SimpleFrameCollector;", "", "<init>", "()V", "", "length", "Ljava/nio/ByteBuffer;", "bb", "", "c", "(ILjava/nio/ByteBuffer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;)V", "maskKey", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Integer;)Ljava/nio/ByteBuffer;", "a", "I", "remaining", "Ljava/nio/ByteBuffer;", "buffer", "kotlin.jvm.PlatformType", "maskBuffer", "", "()Z", "hasRemaining", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SimpleFrameCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int remaining;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ByteBuffer buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteBuffer maskBuffer = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a */
    public final boolean m149296a() {
        return this.remaining > 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m149297b(ByteBuffer bb) {
        Intrinsics.m151744j(bb, "bb");
        int i3 = this.remaining;
        ByteBuffer byteBuffer = this.buffer;
        Intrinsics.m151741g(byteBuffer);
        this.remaining = i3 - NIOKt.m148129c(bb, byteBuffer, this.remaining);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: c */
    public final void m149298c(int length, ByteBuffer bb) {
        Intrinsics.m151744j(bb, "bb");
        if (this.remaining != 0) {
            throw new IllegalStateException("remaining should be 0");
        }
        this.remaining = length;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer != null) {
            Intrinsics.m151741g(byteBuffer);
            if (byteBuffer.capacity() < length) {
                this.buffer = ByteBuffer.allocate(length);
            }
        } else {
            this.buffer = ByteBuffer.allocate(length);
        }
        ByteBuffer byteBuffer2 = this.buffer;
        Intrinsics.m151741g(byteBuffer2);
        byteBuffer2.clear();
        m149297b(bb);
    }

    /* JADX INFO: renamed from: d */
    public final ByteBuffer m149299d(Integer maskKey) {
        ByteBuffer byteBuffer = this.buffer;
        Intrinsics.m151741g(byteBuffer);
        byteBuffer.flip();
        ByteBuffer view = byteBuffer.slice();
        if (maskKey != null) {
            this.maskBuffer.clear();
            this.maskBuffer.asIntBuffer().put(maskKey.intValue());
            this.maskBuffer.clear();
            Intrinsics.m151743i(view, "view");
            ByteBuffer maskBuffer = this.maskBuffer;
            Intrinsics.m151743i(maskBuffer, "maskBuffer");
            UtilsKt.m149300a(view, maskBuffer);
        }
        this.buffer = null;
        ByteBuffer byteBufferAsReadOnlyBuffer = view.asReadOnlyBuffer();
        Intrinsics.m151743i(byteBufferAsReadOnlyBuffer, "buffer!!.run {\n        f….asReadOnlyBuffer()\n    }");
        return byteBufferAsReadOnlyBuffer;
    }
}
