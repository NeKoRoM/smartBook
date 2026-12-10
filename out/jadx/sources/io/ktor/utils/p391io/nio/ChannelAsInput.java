package io.ktor.utils.p391io.nio;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.MemoryJvmKt;
import io.ktor.utils.p391io.core.Input;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J-\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/nio/ChannelAsInput;", "Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/bits/Memory;", "destination", "", "offset", "length", "s", "(Ljava/nio/ByteBuffer;II)I", "", "g", "()V", "Ljava/nio/channels/ReadableByteChannel;", CampaignEx.JSON_KEY_AD_K, "Ljava/nio/channels/ReadableByteChannel;", "channel", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class ChannelAsInput extends Input {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReadableByteChannel channel;

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: g */
    protected void mo148833g() throws IOException {
        this.channel.close();
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: s */
    protected int mo148835s(ByteBuffer destination, int offset, int length) {
        Intrinsics.m151744j(destination, "destination");
        return RangesKt.m151903d(this.channel.read(MemoryJvmKt.m148724d(destination, offset, length)), 0);
    }
}
