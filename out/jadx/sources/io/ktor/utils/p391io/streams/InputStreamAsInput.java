package io.ktor.utils.p391io.streams;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/utils/io/streams/InputStreamAsInput;", "Lio/ktor/utils/io/core/Input;", "Ljava/io/InputStream;", "stream", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Ljava/io/InputStream;Lio/ktor/utils/io/pool/ObjectPool;)V", "Lio/ktor/utils/io/bits/Memory;", "destination", "", "offset", "length", "s", "(Ljava/nio/ByteBuffer;II)I", "", "g", "()V", CampaignEx.JSON_KEY_AD_K, "Ljava/io/InputStream;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputStreamAsInput extends Input {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final InputStream stream;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputStreamAsInput(InputStream stream, ObjectPool pool) {
        super(null, 0L, pool, 3, null);
        Intrinsics.m151744j(stream, "stream");
        Intrinsics.m151744j(pool, "pool");
        this.stream = stream;
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: g */
    protected void mo148833g() throws IOException {
        this.stream.close();
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: s */
    protected int mo148835s(ByteBuffer destination, int offset, int length) {
        Intrinsics.m151744j(destination, "destination");
        if (destination.hasArray() && !destination.isReadOnly()) {
            return RangesKt.m151903d(this.stream.read(destination.array(), destination.arrayOffset() + offset, length), 0);
        }
        byte[] bArr = (byte[]) ByteArraysKt.m149192a().mo147450E1();
        try {
            int i3 = this.stream.read(bArr, 0, Math.min(bArr.length, length));
            if (i3 == -1) {
                return 0;
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, i3).slice().order(ByteOrder.BIG_ENDIAN);
            Intrinsics.m151743i(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
            Memory.m148712d(Memory.m148711c(byteBufferOrder), destination, 0, i3, offset);
            return i3;
        } finally {
            ByteArraysKt.m149192a().mo148996J0(bArr);
        }
    }
}
