package io.ktor.utils.p391io.core;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.ChunkBufferKt;
import io.ktor.utils.p391io.core.internal.NumbersKt;
import io.ktor.utils.p391io.core.internal.UTF8Kt;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b%\b&\u0018\u00002\u00060\u0001j\u0002`\u00022\u00060\u0003j\u0002`\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011H$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH$¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\fJ\u0011\u0010+\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b+\u0010\u000eJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u0010.J\u0015\u00100\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b0\u0010\u0018J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u00103J\u0019\u00105\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J)\u00109\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u0001042\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0006H\u0000¢\u0006\u0004\b@\u0010.J\u001d\u0010A\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020;2\u0006\u0010'\u001a\u00020\u0011¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020;2\u0006\u0010'\u001a\u00020C¢\u0006\u0004\bD\u0010EJ)\u0010J\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u0011¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\n¢\u0006\u0004\bL\u0010\fJ\u0017\u0010M\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0011H\u0001¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\nH\u0001¢\u0006\u0004\bO\u0010\fJ\u000f\u0010P\u001a\u00020\nH\u0000¢\u0006\u0004\bP\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\bO\u0010Q\u001a\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010TR+\u0010]\u001a\u00020#8\u0000@\u0000X\u0080\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010c\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010f\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR\u0016\u0010g\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010^R\u0016\u0010h\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010^R\u0014\u0010i\u001a\u00020\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010`R\u0014\u0010\u000f\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u000e\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006k"}, m150671d2 = {"Lio/ktor/utils/io/core/Output;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", TtmlNode.TAG_P, "()V", CampaignEx.JSON_KEY_AD_K, "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "newTail", "", "chainedSizeDelta", "i", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;I)V", "", "v", "Q", "(B)V", "", "c", "j", "(C)V", "tail", "foreignStolen", "h0", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "i0", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "Lio/ktor/utils/io/bits/Memory;", "source", "offset", "length", C13832nb.f102296q, "(Ljava/nio/ByteBuffer;II)V", "m", "flush", "J", "buffer", "l", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "h", "K", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "value", "(C)Lio/ktor/utils/io/core/Output;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/Output;", "startIndex", "endIndex", "e", "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "Y", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "chunkBuffer", "W", "Z", "(Lio/ktor/utils/io/core/ByteReadPacket;I)V", "", "b0", "(Lio/ktor/utils/io/core/ByteReadPacket;J)V", "", "csq", "start", TtmlNode.END, "g", "([CII)Ljava/lang/Appendable;", "release", "w", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Lio/ktor/utils/io/pool/ObjectPool;", "r", "()Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "_head", "_tail", "f", "Ljava/nio/ByteBuffer;", "t", "()Ljava/nio/ByteBuffer;", "setTailMemory-3GNKZMM$ktor_io", "(Ljava/nio/ByteBuffer;)V", "tailMemory", "I", "u", "()I", "x", "(I)V", "tailPosition", "s", "setTailEndExclusive$ktor_io", "tailEndExclusive", "tailInitialPosition", "chainedSize", "_size", CampaignEx.JSON_KEY_AD_Q, "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class Output implements Appendable, Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ChunkBuffer _head;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ChunkBuffer _tail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ByteBuffer tailMemory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int tailPosition;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int tailEndExclusive;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int tailInitialPosition;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int chainedSize;

    public Output(ObjectPool pool) {
        Intrinsics.m151744j(pool, "pool");
        this.pool = pool;
        this.tailMemory = Memory.INSTANCE.m148720a();
    }

    /* JADX INFO: renamed from: Q */
    private final void m148914Q(byte v2) throws InsufficientSpaceException {
        m148919k().m148776v(v2);
        this.tailPosition++;
    }

    /* JADX INFO: renamed from: h0 */
    private final void m148915h0(ChunkBuffer tail, ChunkBuffer foreignStolen, ObjectPool pool) {
        tail.m148756b(this.tailPosition);
        int writePosition = tail.getWritePosition() - tail.getReadPosition();
        int writePosition2 = foreignStolen.getWritePosition() - foreignStolen.getReadPosition();
        int iM148955a = PacketJVMKt.m148955a();
        if (writePosition2 >= iM148955a || writePosition2 > (tail.getCapacity() - tail.getLimit()) + (tail.getLimit() - tail.getWritePosition())) {
            writePosition2 = -1;
        }
        if (writePosition >= iM148955a || writePosition > foreignStolen.getStartGap() || !ChunkBufferKt.m149005a(foreignStolen)) {
            writePosition = -1;
        }
        if (writePosition2 == -1 && writePosition == -1) {
            m148930h(foreignStolen);
            return;
        }
        if (writePosition == -1 || writePosition2 <= writePosition) {
            BufferAppendKt.m148778a(tail, foreignStolen, (tail.getLimit() - tail.getWritePosition()) + (tail.getCapacity() - tail.getLimit()));
            m148927b();
            ChunkBuffer chunkBufferM148982B = foreignStolen.m148982B();
            if (chunkBufferM148982B != null) {
                m148930h(chunkBufferM148982B);
            }
            foreignStolen.m148987G(pool);
            return;
        }
        if (writePosition2 == -1 || writePosition < writePosition2) {
            m148917i0(foreignStolen, tail);
            return;
        }
        throw new IllegalStateException("prep = " + writePosition + ", app = " + writePosition2);
    }

    /* JADX INFO: renamed from: i */
    private final void m148916i(ChunkBuffer head, ChunkBuffer newTail, int chainedSizeDelta) {
        ChunkBuffer chunkBuffer = this._tail;
        if (chunkBuffer == null) {
            this._head = head;
            this.chainedSize = 0;
        } else {
            chunkBuffer.m148989I(head);
            int i3 = this.tailPosition;
            chunkBuffer.m148756b(i3);
            this.chainedSize += i3 - this.tailInitialPosition;
        }
        this._tail = newTail;
        this.chainedSize += chainedSizeDelta;
        this.tailMemory = newTail.getMemory();
        this.tailPosition = newTail.getWritePosition();
        this.tailInitialPosition = newTail.getReadPosition();
        this.tailEndExclusive = newTail.getLimit();
    }

    /* JADX INFO: renamed from: i0 */
    private final void m148917i0(ChunkBuffer foreignStolen, ChunkBuffer tail) {
        BufferAppendKt.m148780c(foreignStolen, tail);
        ChunkBuffer chunkBuffer = this._head;
        if (chunkBuffer == null) {
            throw new IllegalStateException("head should't be null since it is already handled in the fast-path");
        }
        if (chunkBuffer == tail) {
            this._head = foreignStolen;
        } else {
            while (true) {
                ChunkBuffer chunkBufferM148984D = chunkBuffer.m148984D();
                Intrinsics.m151741g(chunkBufferM148984D);
                if (chunkBufferM148984D == tail) {
                    break;
                } else {
                    chunkBuffer = chunkBufferM148984D;
                }
            }
            chunkBuffer.m148989I(foreignStolen);
        }
        tail.m148987G(this.pool);
        this._tail = BuffersKt.m148809c(foreignStolen);
    }

    /* JADX INFO: renamed from: j */
    private final void m148918j(char c3) {
        int i3 = 3;
        ChunkBuffer chunkBufferM148938w = m148938w(3);
        try {
            ByteBuffer memory = chunkBufferM148938w.getMemory();
            int writePosition = chunkBufferM148938w.getWritePosition();
            if (c3 >= 0 && c3 < 128) {
                memory.put(writePosition, (byte) c3);
                i3 = 1;
            } else if (128 <= c3 && c3 < 2048) {
                memory.put(writePosition, (byte) (((c3 >> 6) & 31) | PsExtractor.AUDIO_STREAM));
                memory.put(writePosition + 1, (byte) ((c3 & '?') | 128));
                i3 = 2;
            } else if (2048 <= c3 && c3 < 0) {
                memory.put(writePosition, (byte) (((c3 >> '\f') & 15) | 224));
                memory.put(writePosition + 1, (byte) (((c3 >> 6) & 63) | 128));
                memory.put(writePosition + 2, (byte) ((c3 & '?') | 128));
            } else {
                if (0 > c3 || c3 >= 0) {
                    UTF8Kt.m149027k(c3);
                    throw new KotlinNothingValueException();
                }
                memory.put(writePosition, (byte) (((c3 >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                memory.put(writePosition + 1, (byte) (((c3 >> '\f') & 63) | 128));
                memory.put(writePosition + 2, (byte) (((c3 >> 6) & 63) | 128));
                memory.put(writePosition + 3, (byte) ((c3 & '?') | 128));
                i3 = 4;
            }
            chunkBufferM148938w.m148755a(i3);
            if (i3 < 0) {
                throw new IllegalStateException("The returned value shouldn't be negative");
            }
            m148927b();
        } catch (Throwable th) {
            m148927b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    private final ChunkBuffer m148919k() {
        ChunkBuffer chunkBuffer = (ChunkBuffer) this.pool.mo147450E1();
        chunkBuffer.m148770p(8);
        m148931l(chunkBuffer);
        return chunkBuffer;
    }

    /* JADX INFO: renamed from: p */
    private final void m148920p() {
        ChunkBuffer chunkBufferM148921J = m148921J();
        if (chunkBufferM148921J == null) {
            return;
        }
        ChunkBuffer chunkBufferM148984D = chunkBufferM148921J;
        do {
            try {
                mo148826n(chunkBufferM148984D.getMemory(), chunkBufferM148984D.getReadPosition(), chunkBufferM148984D.getWritePosition() - chunkBufferM148984D.getReadPosition());
                chunkBufferM148984D = chunkBufferM148984D.m148984D();
            } finally {
                BuffersKt.m148810d(chunkBufferM148921J, this.pool);
            }
        } while (chunkBufferM148984D != null);
    }

    /* JADX INFO: renamed from: J */
    public final ChunkBuffer m148921J() {
        ChunkBuffer chunkBuffer = this._head;
        if (chunkBuffer == null) {
            return null;
        }
        ChunkBuffer chunkBuffer2 = this._tail;
        if (chunkBuffer2 != null) {
            chunkBuffer2.m148756b(this.tailPosition);
        }
        this._head = null;
        this._tail = null;
        this.tailPosition = 0;
        this.tailEndExclusive = 0;
        this.tailInitialPosition = 0;
        this.chainedSize = 0;
        this.tailMemory = Memory.INSTANCE.m148720a();
        return chunkBuffer;
    }

    /* JADX INFO: renamed from: K */
    public final void m148922K(byte v2) throws InsufficientSpaceException {
        int i3 = this.tailPosition;
        if (i3 >= this.tailEndExclusive) {
            m148914Q(v2);
        } else {
            this.tailPosition = i3 + 1;
            this.tailMemory.put(i3, v2);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m148923W(ChunkBuffer chunkBuffer) {
        Intrinsics.m151744j(chunkBuffer, "chunkBuffer");
        ChunkBuffer chunkBuffer2 = this._tail;
        if (chunkBuffer2 == null) {
            m148930h(chunkBuffer);
        } else {
            m148915h0(chunkBuffer2, chunkBuffer, this.pool);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m148924Y(ByteReadPacket packet) {
        Intrinsics.m151744j(packet, "packet");
        ChunkBuffer chunkBufferM148876U0 = packet.m148876U0();
        if (chunkBufferM148876U0 == null) {
            packet.release();
            return;
        }
        ChunkBuffer chunkBuffer = this._tail;
        if (chunkBuffer == null) {
            m148930h(chunkBufferM148876U0);
        } else {
            m148915h0(chunkBuffer, chunkBufferM148876U0, packet.getPool());
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m148925Z(ByteReadPacket p2, int n2) throws EOFException {
        Intrinsics.m151744j(p2, "p");
        while (n2 > 0) {
            int headEndExclusive = p2.getHeadEndExclusive() - p2.getHeadPosition();
            if (headEndExclusive > n2) {
                ChunkBuffer chunkBufferM148886k0 = p2.m148886k0(1);
                if (chunkBufferM148886k0 == null) {
                    StringsKt.m148962a(1);
                    throw new KotlinNothingValueException();
                }
                int readPosition = chunkBufferM148886k0.getReadPosition();
                try {
                    OutputKt.m148941a(this, chunkBufferM148886k0, n2);
                    int readPosition2 = chunkBufferM148886k0.getReadPosition();
                    if (readPosition2 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition2 == chunkBufferM148886k0.getWritePosition()) {
                        p2.m148889n(chunkBufferM148886k0);
                        return;
                    } else {
                        p2.m148870H0(readPosition2);
                        return;
                    }
                } catch (Throwable th) {
                    int readPosition3 = chunkBufferM148886k0.getReadPosition();
                    if (readPosition3 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition3 == chunkBufferM148886k0.getWritePosition()) {
                        p2.m148889n(chunkBufferM148886k0);
                    } else {
                        p2.m148870H0(readPosition3);
                    }
                    throw th;
                }
            }
            n2 -= headEndExclusive;
            ChunkBuffer chunkBufferM148874M0 = p2.m148874M0();
            if (chunkBufferM148874M0 == null) {
                throw new EOFException("Unexpected end of packet");
            }
            m148931l(chunkBufferM148874M0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m148926a() {
        ChunkBuffer chunkBufferM148932q = m148932q();
        if (chunkBufferM148932q != ChunkBuffer.INSTANCE.m148993a()) {
            if (chunkBufferM148932q.m148984D() != null) {
                throw new IllegalStateException("Check failed.");
            }
            chunkBufferM148932q.m148774t();
            chunkBufferM148932q.m148770p(8);
            int writePosition = chunkBufferM148932q.getWritePosition();
            this.tailPosition = writePosition;
            this.tailInitialPosition = writePosition;
            this.tailEndExclusive = chunkBufferM148932q.getLimit();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m148927b() {
        ChunkBuffer chunkBuffer = this._tail;
        if (chunkBuffer != null) {
            this.tailPosition = chunkBuffer.getWritePosition();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m148928b0(ByteReadPacket p2, long n2) throws EOFException {
        Intrinsics.m151744j(p2, "p");
        while (n2 > 0) {
            long headEndExclusive = p2.getHeadEndExclusive() - p2.getHeadPosition();
            if (headEndExclusive > n2) {
                ChunkBuffer chunkBufferM148886k0 = p2.m148886k0(1);
                if (chunkBufferM148886k0 == null) {
                    StringsKt.m148962a(1);
                    throw new KotlinNothingValueException();
                }
                int readPosition = chunkBufferM148886k0.getReadPosition();
                try {
                    OutputKt.m148941a(this, chunkBufferM148886k0, (int) n2);
                    int readPosition2 = chunkBufferM148886k0.getReadPosition();
                    if (readPosition2 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition2 == chunkBufferM148886k0.getWritePosition()) {
                        p2.m148889n(chunkBufferM148886k0);
                        return;
                    } else {
                        p2.m148870H0(readPosition2);
                        return;
                    }
                } catch (Throwable th) {
                    int readPosition3 = chunkBufferM148886k0.getReadPosition();
                    if (readPosition3 < readPosition) {
                        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                    if (readPosition3 == chunkBufferM148886k0.getWritePosition()) {
                        p2.m148889n(chunkBufferM148886k0);
                    } else {
                        p2.m148870H0(readPosition3);
                    }
                    throw th;
                }
            }
            n2 -= headEndExclusive;
            ChunkBuffer chunkBufferM148874M0 = p2.m148874M0();
            if (chunkBufferM148874M0 == null) {
                throw new EOFException("Unexpected end of packet");
            }
            m148931l(chunkBufferM148874M0);
        }
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Output append(char value) {
        int i3 = this.tailPosition;
        int i4 = 3;
        if (this.tailEndExclusive - i3 < 3) {
            m148918j(value);
            return this;
        }
        ByteBuffer byteBuffer = this.tailMemory;
        if (value >= 0 && value < 128) {
            byteBuffer.put(i3, (byte) value);
            i4 = 1;
        } else if (128 <= value && value < 2048) {
            byteBuffer.put(i3, (byte) (((value >> 6) & 31) | PsExtractor.AUDIO_STREAM));
            byteBuffer.put(i3 + 1, (byte) ((value & '?') | 128));
            i4 = 2;
        } else if (2048 <= value && value < 0) {
            byteBuffer.put(i3, (byte) (((value >> '\f') & 15) | 224));
            byteBuffer.put(i3 + 1, (byte) (((value >> 6) & 63) | 128));
            byteBuffer.put(i3 + 2, (byte) ((value & '?') | 128));
        } else {
            if (0 > value || value >= 0) {
                UTF8Kt.m149027k(value);
                throw new KotlinNothingValueException();
            }
            byteBuffer.put(i3, (byte) (((value >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
            byteBuffer.put(i3 + 1, (byte) (((value >> '\f') & 63) | 128));
            byteBuffer.put(i3 + 2, (byte) (((value >> 6) & 63) | 128));
            byteBuffer.put(i3 + 3, (byte) ((value & '?') | 128));
            i4 = 4;
        }
        this.tailPosition = i3 + i4;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            flush();
        } finally {
            mo148825m();
        }
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Output append(CharSequence value) {
        if (value == null) {
            append("null", 0, 4);
        } else {
            append(value, 0, value.length());
        }
        return this;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Output append(CharSequence value, int startIndex, int endIndex) {
        if (value == null) {
            return append("null", startIndex, endIndex);
        }
        StringsKt.m148972k(this, value, startIndex, endIndex, Charsets.UTF_8);
        return this;
    }

    public final void flush() {
        m148920p();
    }

    /* JADX INFO: renamed from: g */
    public final Appendable m148929g(char[] csq, int start, int end) {
        Intrinsics.m151744j(csq, "csq");
        StringsKt.m148973l(this, csq, start, end, Charsets.UTF_8);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m148930h(ChunkBuffer head) {
        Intrinsics.m151744j(head, "head");
        ChunkBuffer chunkBufferM148809c = BuffersKt.m148809c(head);
        long jM148811e = BuffersKt.m148811e(head) - ((long) (chunkBufferM148809c.getWritePosition() - chunkBufferM148809c.getReadPosition()));
        if (jM148811e < 2147483647L) {
            m148916i(head, chunkBufferM148809c, (int) jM148811e);
        } else {
            NumbersKt.m149016a(jM148811e, "total size increase");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m148931l(ChunkBuffer buffer) {
        Intrinsics.m151744j(buffer, "buffer");
        if (buffer.m148984D() != null) {
            throw new IllegalStateException("It should be a single buffer chunk.");
        }
        m148916i(buffer, buffer, 0);
    }

    /* JADX INFO: renamed from: m */
    protected abstract void mo148825m();

    /* JADX INFO: renamed from: n */
    protected abstract void mo148826n(ByteBuffer source, int offset, int length);

    /* JADX INFO: renamed from: q */
    public final ChunkBuffer m148932q() {
        ChunkBuffer chunkBuffer = this._head;
        return chunkBuffer == null ? ChunkBuffer.INSTANCE.m148993a() : chunkBuffer;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final ObjectPool getPool() {
        return this.pool;
    }

    public final void release() {
        close();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final int getTailEndExclusive() {
        return this.tailEndExclusive;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ByteBuffer getTailMemory() {
        return this.tailMemory;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getTailPosition() {
        return this.tailPosition;
    }

    /* JADX INFO: renamed from: v */
    protected final int m148937v() {
        return this.chainedSize + (this.tailPosition - this.tailInitialPosition);
    }

    /* JADX INFO: renamed from: w */
    public final ChunkBuffer m148938w(int n2) {
        ChunkBuffer chunkBuffer;
        if (getTailEndExclusive() - getTailPosition() < n2 || (chunkBuffer = this._tail) == null) {
            return m148919k();
        }
        chunkBuffer.m148756b(this.tailPosition);
        return chunkBuffer;
    }

    /* JADX INFO: renamed from: x */
    public final void m148939x(int i3) {
        this.tailPosition = i3;
    }
}
