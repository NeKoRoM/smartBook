package io.ktor.utils.p391io.core;

import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "DefaultChunkedBufferPool", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferFactoryKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f170105a = new DefaultBufferPool(0, 0, null, 7, null);

    /* JADX INFO: renamed from: a */
    public static final ObjectPool m148781a() {
        return f170105a;
    }
}
