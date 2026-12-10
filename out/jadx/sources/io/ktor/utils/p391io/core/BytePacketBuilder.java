package io.ktor.utils.p391io.core;

import com.json.C13832nb;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028@X\u0081\u0004¢\u0006\f\u0012\u0004\b+\u0010\t\u001a\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006-"}, m150671d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", "m", "()V", "Lio/ktor/utils/io/bits/Memory;", "source", "", "offset", "length", C13832nb.f102296q, "(Ljava/nio/ByteBuffer;II)V", "", "value", "j0", "(C)Lio/ktor/utils/io/core/BytePacketBuilder;", "", "k0", "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/BytePacketBuilder;", "startIndex", "endIndex", "l0", "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "r0", "()Lio/ktor/utils/io/core/ByteReadPacket;", "", "toString", "()Ljava/lang/String;", "s0", "()I", "size", "", "y0", "()Z", "isEmpty", "w0", "()Lio/ktor/utils/io/pool/ObjectPool;", "get_pool$annotations", "_pool", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BytePacketBuilder extends Output {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BytePacketBuilder(ObjectPool pool) {
        super(pool);
        Intrinsics.m151744j(pool, "pool");
    }

    public /* synthetic */ BytePacketBuilder(ObjectPool objectPool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? ChunkBuffer.INSTANCE.m148995c() : objectPool);
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public BytePacketBuilder append(char value) {
        Output outputAppend = super.append(value);
        Intrinsics.m151742h(outputAppend, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return (BytePacketBuilder) outputAppend;
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public BytePacketBuilder append(CharSequence value) {
        Output outputAppend = super.append(value);
        Intrinsics.m151742h(outputAppend, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return (BytePacketBuilder) outputAppend;
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public BytePacketBuilder append(CharSequence value, int startIndex, int endIndex) {
        Output outputAppend = super.append(value, startIndex, endIndex);
        Intrinsics.m151742h(outputAppend, "null cannot be cast to non-null type io.ktor.utils.io.core.BytePacketBuilder");
        return (BytePacketBuilder) outputAppend;
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: m */
    protected final void mo148825m() {
    }

    @Override // io.ktor.utils.p391io.core.Output
    /* JADX INFO: renamed from: n */
    protected final void mo148826n(ByteBuffer source, int offset, int length) {
        Intrinsics.m151744j(source, "source");
    }

    /* JADX INFO: renamed from: r0 */
    public final ByteReadPacket m148827r0() {
        int iM148828s0 = m148828s0();
        ChunkBuffer chunkBufferM148921J = m148921J();
        return chunkBufferM148921J == null ? ByteReadPacket.INSTANCE.m148836a() : new ByteReadPacket(chunkBufferM148921J, iM148828s0, getPool());
    }

    /* JADX INFO: renamed from: s0 */
    public final int m148828s0() {
        return m148937v();
    }

    public String toString() {
        return "BytePacketBuilder(" + m148828s0() + " bytes written)";
    }

    /* JADX INFO: renamed from: w0 */
    public final ObjectPool m148829w0() {
        return getPool();
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m148830y0() {
        return m148937v() == 0;
    }
}
