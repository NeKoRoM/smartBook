package io.ktor.utils.p391io.core;

import com.unity3d.services.UnityAdsConstants;
import io.ktor.utils.p391io.utils.AtomicKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0017\u0010\u0004\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003*\n\u0010\u0006\"\u00020\u00052\u00020\u0005¨\u0006\u0007"}, m150671d2 = {"", "a", "I", "()I", "PACKET_MAX_COPY_SIZE", "Ljava/io/EOFException;", "EOFException", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PacketJVMKt {

    /* JADX INFO: renamed from: a */
    private static final int f170141a = AtomicKt.m149198a("max.copy.size", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);

    /* JADX INFO: renamed from: a */
    public static final int m148955a() {
        return f170141a;
    }
}
