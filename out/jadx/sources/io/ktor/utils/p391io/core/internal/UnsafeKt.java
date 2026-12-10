package io.ktor.utils.p391io.core.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.Output;
import io.ktor.utils.p391io.core.PacketJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\b*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u00020\b*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "builder", "", "e", "(Lio/ktor/utils/io/core/ByteReadPacket;Lio/ktor/utils/io/core/BytePacketBuilder;)I", "Lio/ktor/utils/io/core/Input;", "minSize", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Input;I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "current", "", "a", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "c", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/core/Output;", "capacity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/Output;ILio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "", "[B", "EmptyByteArray", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UnsafeKt {

    /* JADX INFO: renamed from: a */
    public static final byte[] f170168a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static final void m149029a(Input input, ChunkBuffer current) {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(current, "current");
        if (current == input) {
            return;
        }
        if (current.getWritePosition() <= current.getReadPosition()) {
            input.m148889n(current);
        } else if (current.getCapacity() - current.getLimit() < 8) {
            input.m148891t(current);
        } else {
            input.m148870H0(current.getReadPosition());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ChunkBuffer m149030b(Input input, int i3) {
        Intrinsics.m151744j(input, "<this>");
        return input.m148888l0(i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final ChunkBuffer m149031c(Input input, ChunkBuffer current) {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(current, "current");
        if (current != input) {
            return input.m148890q(current);
        }
        if (input.m148883e()) {
            return (ChunkBuffer) input;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final ChunkBuffer m149032d(Output output, int i3, ChunkBuffer chunkBuffer) {
        Intrinsics.m151744j(output, "<this>");
        if (chunkBuffer != null) {
            output.m148927b();
        }
        return output.m148938w(i3);
    }

    /* JADX INFO: renamed from: e */
    public static final int m149033e(ByteReadPacket byteReadPacket, BytePacketBuilder builder) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        Intrinsics.m151744j(builder, "builder");
        int iM148828s0 = builder.m148828s0();
        ChunkBuffer chunkBufferM148921J = builder.m148921J();
        if (chunkBufferM148921J == null) {
            return 0;
        }
        if (iM148828s0 <= PacketJVMKt.m148955a() && chunkBufferM148921J.m148984D() == null && byteReadPacket.m148877V0(chunkBufferM148921J)) {
            builder.m148926a();
            return iM148828s0;
        }
        byteReadPacket.m148881b(chunkBufferM148921J);
        return iM148828s0;
    }
}
