package io.ktor.utils.p391io.core;

import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.Allocator;
import io.ktor.utils.p391io.bits.DefaultAllocator;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.DefaultPool;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/utils/io/core/DefaultBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "", "bufferSize", "capacity", "Lio/ktor/utils/io/bits/Allocator;", "allocator", "<init>", "(IILio/ktor/utils/io/bits/Allocator;)V", "m", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", C13467f5.f100128o, "", "l", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "j", "I", "Lio/ktor/utils/io/bits/Allocator;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DefaultBufferPool extends DefaultPool<ChunkBuffer> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int bufferSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Allocator allocator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBufferPool(int i3, int i4, Allocator allocator) {
        super(i4);
        Intrinsics.m151744j(allocator, "allocator");
        this.bufferSize = i3;
        this.allocator = allocator;
    }

    public /* synthetic */ DefaultBufferPool(int i3, int i4, Allocator allocator, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 4096 : i3, (i5 & 2) != 0 ? 1000 : i4, (i5 & 4) != 0 ? DefaultAllocator.f170091a : allocator);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ChunkBuffer mo146818b(ChunkBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        ChunkBuffer chunkBuffer = (ChunkBuffer) super.mo146818b(instance);
        chunkBuffer.m148991K();
        chunkBuffer.mo148772r();
        return chunkBuffer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo148845c(ChunkBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        this.allocator.mo148706a(instance.getMemory());
        super.mo148845c(instance);
        instance.m148990J();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ChunkBuffer mo146819e() {
        return new ChunkBuffer(this.allocator.mo148707b(this.bufferSize), null, this, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.p391io.pool.DefaultPool
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo148016j(ChunkBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
        super.mo148016j(instance);
        if (instance.getMemory().limit() != this.bufferSize) {
            StringBuilder sb = new StringBuilder();
            sb.append("Buffer size mismatch. Expected: ");
            sb.append(this.bufferSize);
            sb.append(", actual: ");
            sb.append(instance.getMemory().limit());
            throw new IllegalStateException(sb.toString().toString());
        }
        if (instance == ChunkBuffer.INSTANCE.m148993a()) {
            throw new IllegalStateException("ChunkBuffer.Empty couldn't be recycled");
        }
        if (instance == Buffer.INSTANCE.m148777a()) {
            throw new IllegalStateException("Empty instance couldn't be recycled");
        }
        if (instance.m148986F() != 0) {
            throw new IllegalStateException("Unable to clear buffer: it is still in use.");
        }
        if (instance.m148984D() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a part of a chain.");
        }
        if (instance.getOrigin() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a view or another buffer.");
        }
    }
}
