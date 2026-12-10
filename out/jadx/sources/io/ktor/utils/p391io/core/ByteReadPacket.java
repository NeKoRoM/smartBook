package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/Input;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "", "remaining", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "<init>", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "X0", "()Lio/ktor/utils/io/core/ByteReadPacket;", "r", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/bits/Memory;", "destination", "", "offset", "length", "s", "(Ljava/nio/ByteBuffer;II)I", "", "g", "()V", "", "toString", "()Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteReadPacket extends Input {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    private static final ByteReadPacket f170113l;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "Empty", "Lio/ktor/utils/io/core/ByteReadPacket;", "a", "()Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ByteReadPacket m148836a() {
            return ByteReadPacket.f170113l;
        }
    }

    static {
        ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
        f170113l = new ByteReadPacket(companion.m148993a(), 0L, companion.m148994b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteReadPacket(ChunkBuffer head, long j3, ObjectPool pool) {
        super(head, j3, pool);
        Intrinsics.m151744j(head, "head");
        Intrinsics.m151744j(pool, "pool");
        m148882b0();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ByteReadPacket(ChunkBuffer head, ObjectPool pool) {
        this(head, BuffersKt.m148811e(head), pool);
        Intrinsics.m151744j(head, "head");
        Intrinsics.m151744j(pool, "pool");
    }

    /* JADX INFO: renamed from: X0 */
    public final ByteReadPacket m148832X0() {
        return new ByteReadPacket(BuffersKt.m148807a(m148894x()), m148879Y(), getPool());
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: g */
    protected final void mo148833g() {
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: r */
    protected final ChunkBuffer mo148834r() {
        return null;
    }

    @Override // io.ktor.utils.p391io.core.Input
    /* JADX INFO: renamed from: s */
    protected final int mo148835s(ByteBuffer destination, int offset, int length) {
        Intrinsics.m151744j(destination, "destination");
        return 0;
    }

    public String toString() {
        return "ByteReadPacket(" + m148879Y() + " bytes remaining)";
    }
}
