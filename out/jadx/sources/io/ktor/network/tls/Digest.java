package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p391io.core.ByteBuffersKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.PreviewKt;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0088\u0001\u0004\u0092\u0001\u00020\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m150671d2 = {"Lio/ktor/network/tls/Digest;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "state", "c", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "", "j", "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/utils/io/core/ByteReadPacket;)V", "", "hashName", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/lang/String;)[B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/BytePacketBuilder;)V", "h", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Ljava/lang/String;", "", "g", "(Lio/ktor/utils/io/core/BytePacketBuilder;)I", "", "other", "", "e", "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/lang/Object;)Z", "Lio/ktor/utils/io/core/BytePacketBuilder;", "getState", "()Lio/ktor/utils/io/core/BytePacketBuilder;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmInline
public final class Digest implements Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BytePacketBuilder state;

    private /* synthetic */ Digest(BytePacketBuilder bytePacketBuilder) {
        this.state = bytePacketBuilder;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Digest m147777a(BytePacketBuilder bytePacketBuilder) {
        return new Digest(bytePacketBuilder);
    }

    /* JADX INFO: renamed from: b */
    public static void m147778b(BytePacketBuilder bytePacketBuilder) {
        bytePacketBuilder.release();
    }

    /* JADX INFO: renamed from: c */
    public static BytePacketBuilder m147779c(BytePacketBuilder state) {
        Intrinsics.m151744j(state, "state");
        return state;
    }

    /* JADX INFO: renamed from: d */
    public static final byte[] m147780d(BytePacketBuilder bytePacketBuilder, String hashName) {
        byte[] bArrDigest;
        Intrinsics.m151744j(hashName, "hashName");
        synchronized (bytePacketBuilder) {
            ByteReadPacket byteReadPacketM148956a = PreviewKt.m148956a(bytePacketBuilder);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(hashName);
                Intrinsics.m151741g(messageDigest);
                ByteBuffer byteBuffer = (ByteBuffer) PoolsKt.m148020a().mo147450E1();
                while (!byteReadPacketM148956a.m148892w() && ByteBuffersKt.m148814b(byteReadPacketM148956a, byteBuffer) != -1) {
                    try {
                        byteBuffer.flip();
                        messageDigest.update(byteBuffer);
                        byteBuffer.clear();
                    } catch (Throwable th) {
                        PoolsKt.m148020a().mo148996J0(byteBuffer);
                        throw th;
                    }
                }
                bArrDigest = messageDigest.digest();
                PoolsKt.m148020a().mo148996J0(byteBuffer);
                byteReadPacketM148956a.release();
            } catch (Throwable th2) {
                byteReadPacketM148956a.release();
                throw th2;
            }
        }
        Intrinsics.m151743i(bArrDigest, "synchronized(state) {\n  …        }\n        }\n    }");
        return bArrDigest;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m147781e(BytePacketBuilder bytePacketBuilder, Object obj) {
        return (obj instanceof Digest) && Intrinsics.m151739e(bytePacketBuilder, ((Digest) obj).getState());
    }

    /* JADX INFO: renamed from: g */
    public static int m147782g(BytePacketBuilder bytePacketBuilder) {
        return bytePacketBuilder.hashCode();
    }

    /* JADX INFO: renamed from: h */
    public static String m147783h(BytePacketBuilder bytePacketBuilder) {
        return "Digest(state=" + bytePacketBuilder + ')';
    }

    /* JADX INFO: renamed from: j */
    public static final void m147784j(BytePacketBuilder bytePacketBuilder, ByteReadPacket packet) {
        Intrinsics.m151744j(packet, "packet");
        synchronized (bytePacketBuilder) {
            if (packet.m148892w()) {
                return;
            }
            bytePacketBuilder.m148924Y(packet.m148832X0());
            Unit unit = Unit.f175455a;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m147778b(this.state);
    }

    public boolean equals(Object obj) {
        return m147781e(this.state, obj);
    }

    public int hashCode() {
        return m147782g(this.state);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ BytePacketBuilder getState() {
        return this.state;
    }

    public String toString() {
        return m147783h(this.state);
    }
}
