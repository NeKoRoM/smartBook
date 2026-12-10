package io.ktor.network.util;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "DefaultByteBufferPool", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "DefaultDatagramByteBufferPool", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PoolsKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f169059a = new io.ktor.utils.p391io.pool.DirectByteBufferPool(4096, 4096);

    /* JADX INFO: renamed from: b */
    private static final ObjectPool f169060b = new io.ktor.utils.p391io.pool.DirectByteBufferPool(C13781a.f101803n, Settings.DEFAULT_INITIAL_WINDOW_SIZE);

    /* JADX INFO: renamed from: a */
    public static final ObjectPool m148020a() {
        return f169059a;
    }

    /* JADX INFO: renamed from: b */
    public static final ObjectPool m148021b() {
        return f169060b;
    }
}
