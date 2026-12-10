package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\r\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0017R\u0011\u0010)\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b!\u0010&R\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010*¨\u0006,"}, m150671d2 = {"Lio/ktor/websocket/Serializer;", "", "<init>", "()V", "Lio/ktor/websocket/Frame;", "frame", "Ljava/nio/ByteBuffer;", "buffer", "", "mask", "", "h", "(Lio/ktor/websocket/Frame;Ljava/nio/ByteBuffer;Z)V", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/websocket/Frame;Z)I", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Z", "e", "(Z)I", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "i", "(Z)V", "a", "(Lio/ktor/websocket/Frame;)V", "g", "(Ljava/nio/ByteBuffer;)V", "Ljava/util/concurrent/ArrayBlockingQueue;", "Ljava/util/concurrent/ArrayBlockingQueue;", "messages", "Ljava/nio/ByteBuffer;", "frameBody", "c", "maskBuffer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getMasking", "()Z", "j", "masking", "hasOutstandingBytes", "()I", "remainingCapacity", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Serializer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayBlockingQueue messages = new ArrayBlockingQueue(1024);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ByteBuffer frameBody;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ByteBuffer maskBuffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean masking;

    /* JADX INFO: renamed from: b */
    private final int m149285b(Frame f3, boolean mask) {
        int i3;
        int iRemaining = f3.getBuffer().remaining();
        if (iRemaining < 126) {
            i3 = 2;
        } else {
            i3 = iRemaining <= 32767 ? 4 : 10;
        }
        return i3 + m149286e(mask);
    }

    /* JADX INFO: renamed from: e */
    private final int m149286e(boolean mask) {
        return mask ? 4 : 0;
    }

    /* JADX INFO: renamed from: f */
    private final ByteBuffer m149287f(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.maskBuffer;
        if (byteBuffer2 == null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferM148128b = NIOKt.m148128b(byteBuffer, 0, 1, null);
        UtilsKt.m149300a(byteBufferM148128b, byteBuffer2);
        return byteBufferM148128b == null ? byteBuffer : byteBufferM148128b;
    }

    /* JADX INFO: renamed from: h */
    private final void m149288h(Frame frame, ByteBuffer buffer, boolean mask) {
        ByteBuffer byteBufferDuplicate;
        int iRemaining = frame.getBuffer().remaining();
        if (iRemaining >= 126) {
            iRemaining = iRemaining <= 65535 ? WebSocketProtocol.PAYLOAD_SHORT : 127;
        }
        buffer.put((byte) ((frame.getFin() ? 128 : 0) | (frame.getRsv1() ? 64 : 0) | (frame.getRsv2() ? 32 : 0) | (frame.getRsv3() ? 16 : 0) | frame.getFrameType().getOpcode()));
        buffer.put((byte) ((mask ? 128 : 0) | iRemaining));
        if (iRemaining == 126) {
            buffer.putShort((short) frame.getBuffer().remaining());
        } else if (iRemaining == 127) {
            buffer.putLong(frame.getBuffer().remaining());
        }
        ByteBuffer byteBuffer = this.maskBuffer;
        if (byteBuffer == null || (byteBufferDuplicate = byteBuffer.duplicate()) == null) {
            return;
        }
        NIOKt.m148130d(byteBufferDuplicate, buffer, 0, 2, null);
    }

    /* JADX INFO: renamed from: i */
    private final void m149289i(boolean mask) {
        if (!mask) {
            this.maskBuffer = null;
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(Random.INSTANCE.mo151840i());
        byteBufferAllocate.clear();
        this.maskBuffer = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: k */
    private final boolean m149290k(ByteBuffer buffer) {
        ByteBuffer byteBuffer = this.frameBody;
        if (byteBuffer == null) {
            return true;
        }
        NIOKt.m148130d(byteBuffer, buffer, 0, 2, null);
        if (byteBuffer.hasRemaining()) {
            return false;
        }
        this.frameBody = null;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m149291a(Frame f3) throws InterruptedException {
        Intrinsics.m151744j(f3, "f");
        this.messages.put(f3);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m149292c() {
        return (this.messages.isEmpty() && this.frameBody == null) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final int m149293d() {
        return this.messages.remainingCapacity();
    }

    /* JADX INFO: renamed from: g */
    public final void m149294g(ByteBuffer buffer) {
        Frame frame;
        Intrinsics.m151744j(buffer, "buffer");
        while (m149290k(buffer) && (frame = (Frame) this.messages.peek()) != null) {
            boolean z2 = this.masking;
            m149289i(z2);
            if (buffer.remaining() < m149285b(frame, z2)) {
                return;
            }
            m149288h(frame, buffer, z2);
            this.messages.remove();
            this.frameBody = m149287f(frame.getBuffer());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m149295j(boolean z2) {
        this.masking = z2;
    }
}
