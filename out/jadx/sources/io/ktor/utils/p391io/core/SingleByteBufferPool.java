package io.ktor.utils.p391io.core;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.SingleInstancePool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/utils/io/core/SingleByteBufferPool;", "Lio/ktor/utils/io/pool/SingleInstancePool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Ljava/nio/ByteBuffer;", C13467f5.f100128o, "Lkotlin/Function1;", "", "release", "<init>", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "c", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "f", "Ljava/nio/ByteBuffer;", "getInstance", "()Ljava/nio/ByteBuffer;", "g", "Lkotlin/jvm/functions/Function1;", "getRelease", "()Lkotlin/jvm/functions/Function1;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class SingleByteBufferPool extends SingleInstancePool<ChunkBuffer> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ByteBuffer instance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 release;

    public SingleByteBufferPool(ByteBuffer instance, Function1 release) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(release, "release");
        this.instance = instance;
        this.release = release;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.SingleInstancePool
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo148957a(ChunkBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        this.release.invoke(this.instance);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.SingleInstancePool
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ChunkBuffer mo148958b() {
        return BufferUtilsJvmKt.m148803a(this.instance, this);
    }
}
