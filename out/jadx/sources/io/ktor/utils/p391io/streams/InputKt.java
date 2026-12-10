package io.ktor.utils.p391io.streams;

import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Ljava/io/InputStream;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "Lio/ktor/utils/io/core/Input;", "a", "(Ljava/io/InputStream;Lio/ktor/utils/io/pool/ObjectPool;)Lio/ktor/utils/io/core/Input;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputKt {
    /* JADX INFO: renamed from: a */
    public static final Input m149195a(InputStream inputStream, ObjectPool pool) {
        Intrinsics.m151744j(inputStream, "<this>");
        Intrinsics.m151744j(pool, "pool");
        return new InputStreamAsInput(inputStream, pool);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Input m149196b(InputStream inputStream, ObjectPool objectPool, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            objectPool = ChunkBuffer.INSTANCE.m148995c();
        }
        return m149195a(inputStream, objectPool);
    }
}
