package io.ktor.utils.p391io.internal;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.pool.DefaultPool;
import io.ktor.utils.p391io.pool.DirectByteBufferPool;
import io.ktor.utils.p391io.pool.NoPoolImpl;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0002\"\u0014\u0010\b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0002\" \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\" \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0007\u0010\r\" \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0005\u0010\r¨\u0006\u0014"}, m150671d2 = {"", "a", "I", "()I", "BUFFER_SIZE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "BUFFER_POOL_SIZE", "c", "BUFFER_OBJECT_POOL_SIZE", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "BufferPool", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "e", "BufferObjectPool", "f", "BufferObjectNoPool", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ObjectPoolKt {

    /* JADX INFO: renamed from: a */
    private static final int f170191a;

    /* JADX INFO: renamed from: b */
    private static final int f170192b;

    /* JADX INFO: renamed from: c */
    private static final int f170193c;

    /* JADX INFO: renamed from: d */
    private static final ObjectPool f170194d;

    /* JADX INFO: renamed from: e */
    private static final ObjectPool f170195e;

    /* JADX INFO: renamed from: f */
    private static final ObjectPool f170196f;

    static {
        int iM149117a = UtilsKt.m149117a("BufferSize", 4096);
        f170191a = iM149117a;
        int iM149117a2 = UtilsKt.m149117a("BufferPoolSize", C13781a.f101803n);
        f170192b = iM149117a2;
        final int iM149117a3 = UtilsKt.m149117a("BufferObjectPoolSize", 1024);
        f170193c = iM149117a3;
        f170194d = new DirectByteBufferPool(iM149117a2, iM149117a);
        f170195e = new DefaultPool<ReadWriteBufferState.Initial>(iM149117a3) { // from class: io.ktor.utils.io.internal.ObjectPoolKt$BufferObjectPool$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.p391io.pool.DefaultPool
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo148845c(ReadWriteBufferState.Initial instance) {
                Intrinsics.m151744j(instance, "instance");
                ObjectPoolKt.m149063d().mo148996J0(instance.f170200a);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.p391io.pool.DefaultPool
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public ReadWriteBufferState.Initial mo146819e() {
                return new ReadWriteBufferState.Initial((ByteBuffer) ObjectPoolKt.m149063d().mo147450E1(), 0, 2, null);
            }
        };
        f170196f = new NoPoolImpl<ReadWriteBufferState.Initial>() { // from class: io.ktor.utils.io.internal.ObjectPoolKt$BufferObjectNoPool$1
            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ReadWriteBufferState.Initial mo147450E1() {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(ObjectPoolKt.m149060a());
                Intrinsics.m151743i(byteBufferAllocateDirect, "allocateDirect(BUFFER_SIZE)");
                return new ReadWriteBufferState.Initial(byteBufferAllocateDirect, 0, 2, null);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final int m149060a() {
        return f170191a;
    }

    /* JADX INFO: renamed from: b */
    public static final ObjectPool m149061b() {
        return f170196f;
    }

    /* JADX INFO: renamed from: c */
    public static final ObjectPool m149062c() {
        return f170195e;
    }

    /* JADX INFO: renamed from: d */
    public static final ObjectPool m149063d() {
        return f170194d;
    }
}
