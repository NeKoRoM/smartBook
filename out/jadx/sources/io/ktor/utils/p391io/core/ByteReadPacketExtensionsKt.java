package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "bb", "Lkotlin/Function1;", "", "release", "Lio/ktor/utils/io/core/ByteReadPacket;", "a", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/pool/ObjectPool;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteReadPacketExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final ByteReadPacket m148837a(ByteBuffer bb, Function1 release) {
        Intrinsics.m151744j(bb, "bb");
        Intrinsics.m151744j(release, "release");
        ObjectPool objectPoolM148838b = m148838b(bb, release);
        ChunkBuffer chunkBuffer = (ChunkBuffer) objectPoolM148838b.mo147450E1();
        chunkBuffer.m148773s();
        return new ByteReadPacket(chunkBuffer, objectPoolM148838b);
    }

    /* JADX INFO: renamed from: b */
    private static final ObjectPool m148838b(ByteBuffer byteBuffer, Function1 function1) {
        return new SingleByteBufferPool(byteBuffer, function1);
    }
}
