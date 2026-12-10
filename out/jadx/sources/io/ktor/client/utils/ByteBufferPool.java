package io.ktor.client.utils;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.util.InternalAPI;
import io.ktor.utils.p391io.pool.DefaultPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@InternalAPI
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/client/utils/ByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "l", "()Ljava/nio/ByteBuffer;", C13467f5.f100128o, CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteBufferPool extends DefaultPool<ByteBuffer> {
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
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4096);
        Intrinsics.m151741g(byteBufferAllocate);
        return byteBufferAllocate;
    }
}
