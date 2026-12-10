package io.ktor.network.util;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.pool.DefaultPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/util/DirectByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "l", "()Ljava/nio/ByteBuffer;", C13467f5.f100128o, CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "", "m", "(Ljava/nio/ByteBuffer;)V", "", "j", "I", "bufferSize", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DirectByteBufferPool extends DefaultPool<ByteBuffer> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int bufferSize;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo146818b(ByteBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        instance.clear();
        instance.order(ByteOrder.BIG_ENDIAN);
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo146819e() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.bufferSize);
        Intrinsics.m151743i(byteBufferAllocateDirect, "allocateDirect(bufferSize)");
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo148016j(ByteBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        if (!instance.isDirect()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (instance.capacity() != this.bufferSize) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
