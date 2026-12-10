package io.ktor.util.cio;

import com.json.mediationsdk.metadata.C13781a;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "KtorDefaultPool", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteBufferPoolKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f169252a = new io.ktor.utils.p391io.pool.ByteBufferPool(C13781a.f101803n, 4098);

    /* JADX INFO: renamed from: a */
    public static final ObjectPool m148174a() {
        return f169252a;
    }
}
