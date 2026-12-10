package io.ktor.utils.p391io.pool;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/pool/ByteBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Ljava/nio/ByteBuffer;", "", "capacity", "bufferSize", "<init>", "(II)V", "l", "()Ljava/nio/ByteBuffer;", C13467f5.f100128o, CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "", "m", "(Ljava/nio/ByteBuffer;)V", "j", "I", "getBufferSize", "()I", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteBufferPool extends DefaultPool<ByteBuffer> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int bufferSize;

    public ByteBufferPool(int i3, int i4) {
        super(i3);
        this.bufferSize = i4;
    }

    public /* synthetic */ ByteBufferPool(int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 2000 : i3, (i5 & 2) != 0 ? 4096 : i4);
    }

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
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.bufferSize);
        Intrinsics.m151741g(byteBufferAllocate);
        return byteBufferAllocate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo148016j(ByteBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        if (instance.capacity() != this.bufferSize) {
            throw new IllegalStateException("Check failed.");
        }
        if (instance.isDirect()) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
