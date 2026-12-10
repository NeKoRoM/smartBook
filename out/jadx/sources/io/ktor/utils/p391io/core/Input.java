package io.ktor.utils.p391io.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.MalformedUTF8InputException;
import io.ktor.utils.p391io.core.internal.UTF8Kt;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b3\b&\u0018\u0000 \"2\u00060\u0001j\u0002`\u0002:\u0002\u008c\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0014\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ+\u0010\u001d\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J \u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0082\u0010¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020%2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010+J\"\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0082\u0010¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020%2\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u0010'J\"\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H\u0082\u0010¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u0010\u0018J\u0017\u00107\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b7\u0010'J-\u0010<\u001a\u00020\u00112\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011H$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020%H$¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020@2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020%¢\u0006\u0004\bE\u0010?J\u000f\u0010F\u001a\u00020%H\u0016¢\u0006\u0004\bF\u0010?J\u0011\u0010G\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\bG\u00100J\u0011\u0010H\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\bH\u00100J\u0017\u0010J\u001a\u00020%2\u0006\u0010I\u001a\u00020\u0003H\u0000¢\u0006\u0004\bJ\u0010'J\u0017\u0010K\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0003H\u0000¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u000b¢\u0006\u0004\bM\u0010\rJ\u0015\u0010N\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\bR\u0010SJ'\u0010W\u001a\u00020\u00112\u0006\u00109\u001a\u00020T2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u0011H\u0000¢\u0006\u0004\bW\u0010XJ-\u0010Y\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\bY\u0010\u0015J!\u0010[\u001a\u00020Z2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u0011H\u0000¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\u0003H\u0000¢\u0006\u0004\b_\u0010`J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001e\u0010`J\u0017\u0010a\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0003H\u0000¢\u0006\u0004\ba\u0010'J\u0011\u0010b\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\bb\u00100J\u000f\u0010c\u001a\u00020%H\u0004¢\u0006\u0004\bc\u0010?J\u0019\u0010d\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\u0011H\u0001¢\u0006\u0004\bd\u0010^J\u0017\u0010e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\be\u0010`R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\bJ\u0010f\u001a\u0004\bg\u0010hR$\u0010l\u001a\u00020\u00032\u0006\u0010i\u001a\u00020\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u0010j\"\u0004\bk\u0010'R1\u0010s\u001a\u0002088\u0000@\u0000X\u0081\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0018\n\u0004\b\u0017\u0010m\u0012\u0004\br\u0010?\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010z\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bt\u0010u\u0012\u0004\by\u0010?\u001a\u0004\bv\u0010w\"\u0004\bx\u0010QR(\u0010~\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b>\u0010u\u0012\u0004\b}\u0010?\u001a\u0004\b{\u0010w\"\u0004\b|\u0010QR6\u0010\u0085\u0001\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020\u00058\u0000@@X\u0081\u000e¢\u0006\u001d\n\u0004\bN\u0010{\u0012\u0005\b\u0084\u0001\u0010?\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0086\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010CR\u0013\u0010\u0088\u0001\u001a\u00020@8F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010BR\u001c\u0010\u0004\u001a\u00020\u00038@X\u0081\u0004¢\u0006\u000e\u0012\u0005\b\u008a\u0001\u0010?\u001a\u0005\b\u0089\u0001\u00100R\u0013\u0010\u0006\u001a\u00020\u00058F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0081\u0001\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u008d\u0001"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "", "remaining", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "<init>", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "", "y0", "()B", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "", "min", AppLovinMediationProvider.MAX, "s0", "(Ljava/lang/Appendable;II)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/Void;", "h0", "(II)Ljava/lang/Void;", "copied", "j0", "F0", C13832nb.f102296q, "skipped", CampaignEx.JSON_KEY_AD_K, "(JJ)J", "j", "(II)I", "current", "", "u", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "size", "overrun", "v", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;II)V", "empty", TtmlNode.TAG_P, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "m", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "chunk", "c", "minSize", "r0", "(ILio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "i0", "a", "Lio/ktor/utils/io/bits/Memory;", "destination", "offset", "length", "s", "(Ljava/nio/ByteBuffer;II)I", "g", "()V", "", "e", "()Z", "Z", "(I)Z", "release", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "U0", "M0", "chain", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "V0", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Z", "readByte", "h", "(I)I", "l", "(I)V", "i", "(J)J", "", "off", "len", "w0", "([CII)I", "z0", "", "B0", "(II)Ljava/lang/String;", "l0", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", CampaignEx.JSON_KEY_AD_Q, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "t", "r", "b0", "k0", "G0", "Lio/ktor/utils/io/pool/ObjectPool;", "W", "()Lio/ktor/utils/io/pool/ObjectPool;", "newHead", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "L0", "_head", "Ljava/nio/ByteBuffer;", "K", "()Ljava/nio/ByteBuffer;", "setHeadMemory-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "getHeadMemory-SK3TCg8$annotations", "headMemory", "f", "I", "Q", "()I", "H0", "getHeadPosition$annotations", "headPosition", "J", "setHeadEndExclusive", "getHeadEndExclusive$annotations", "headEndExclusive", "newValue", "getTailRemaining", "()J", "K0", "(J)V", "getTailRemaining$annotations", "tailRemaining", "noMoreChunksAvailable", "w", "endOfInput", "x", "getHead$annotations", "Y", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class Input implements Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ChunkBuffer _head;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ByteBuffer headMemory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int headPosition;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int headEndExclusive;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long tailRemaining;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean noMoreChunksAvailable;

    public Input(ChunkBuffer head, long j3, ObjectPool pool) {
        Intrinsics.m151744j(head, "head");
        Intrinsics.m151744j(pool, "pool");
        this.pool = pool;
        this._head = head;
        this.headMemory = head.getMemory();
        this.headPosition = head.getReadPosition();
        int writePosition = head.getWritePosition();
        this.headEndExclusive = writePosition;
        this.tailRemaining = j3 - ((long) (writePosition - this.headPosition));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Input(ChunkBuffer chunkBuffer, long j3, ObjectPool objectPool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        chunkBuffer = (i3 & 1) != 0 ? ChunkBuffer.INSTANCE.m148993a() : chunkBuffer;
        this(chunkBuffer, (i3 & 2) != 0 ? BuffersKt.m148811e(chunkBuffer) : j3, (i3 & 4) != 0 ? ChunkBuffer.INSTANCE.m148995c() : objectPool);
    }

    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ String m148850D0(Input input, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readText");
        }
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return input.m148868B0(i3, i4);
    }

    /* JADX INFO: renamed from: F0 */
    private final int m148851F0(Appendable out, int min, int max) throws Throwable {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChunkBuffer chunkBufferM149031c;
        int i4;
        boolean z6 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(this, 1);
        if (chunkBufferM149030b == null) {
            i4 = 0;
        } else {
            int i5 = 1;
            int i6 = 0;
            do {
                try {
                    int writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                    if (writePosition >= i5) {
                        try {
                            ByteBuffer memory = chunkBufferM149030b.getMemory();
                            int readPosition = chunkBufferM149030b.getReadPosition();
                            int writePosition2 = chunkBufferM149030b.getWritePosition();
                            int i7 = readPosition;
                            int i8 = 0;
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                if (i7 < writePosition2) {
                                    byte b3 = memory.get(i7);
                                    int i11 = b3 & 255;
                                    i3 = -1;
                                    if ((b3 & 128) == 0) {
                                        if (i8 != 0) {
                                            UTF8Kt.m149026j(i8);
                                            throw new KotlinNothingValueException();
                                        }
                                        char c3 = (char) i11;
                                        if (i6 == max) {
                                            z5 = false;
                                        } else {
                                            out.append(c3);
                                            i6++;
                                            z5 = true;
                                        }
                                        if (!z5) {
                                            try {
                                                chunkBufferM149030b.m148757c(i7 - readPosition);
                                                z6 = true;
                                            } catch (Throwable th) {
                                                th = th;
                                                z6 = true;
                                                chunkBufferM149030b.getWritePosition();
                                                chunkBufferM149030b.getReadPosition();
                                                throw th;
                                            }
                                        }
                                        z6 = true;
                                        i7++;
                                        th = th;
                                        z6 = true;
                                        chunkBufferM149030b.getWritePosition();
                                        chunkBufferM149030b.getReadPosition();
                                        throw th;
                                    }
                                    if (i8 == 0) {
                                        int i12 = 128;
                                        i9 = i11;
                                        for (int i13 = 1; i13 < 7 && (i9 & i12) != 0; i13++) {
                                            i9 &= ~i12;
                                            i12 >>= 1;
                                            i8++;
                                        }
                                        int i14 = i8 - 1;
                                        if (i8 > writePosition2 - i7) {
                                            chunkBufferM149030b.m148757c(i7 - readPosition);
                                            i3 = i8;
                                            z6 = true;
                                        } else {
                                            i10 = i8;
                                            i8 = i14;
                                            z6 = true;
                                            i7++;
                                        }
                                    } else {
                                        i9 = (i9 << 6) | (b3 & Ascii.DEL);
                                        i8--;
                                        if (i8 == 0) {
                                            if (!UTF8Kt.m149023g(i9)) {
                                                if (!UTF8Kt.m149024h(i9)) {
                                                    z6 = true;
                                                    UTF8Kt.m149027k(i9);
                                                    throw new KotlinNothingValueException();
                                                }
                                                char cM149022f = (char) UTF8Kt.m149022f(i9);
                                                if (i6 == max) {
                                                    z2 = false;
                                                } else {
                                                    out.append(cM149022f);
                                                    i6++;
                                                    z2 = true;
                                                }
                                                if (z2) {
                                                    char cM149025i = (char) UTF8Kt.m149025i(i9);
                                                    if (i6 == max) {
                                                        z3 = false;
                                                    } else {
                                                        out.append(cM149025i);
                                                        i6++;
                                                        z3 = true;
                                                    }
                                                    if (!z3) {
                                                    }
                                                }
                                                z6 = true;
                                                chunkBufferM149030b.m148757c(((i7 - readPosition) - i10) + 1);
                                                chunkBufferM149030b.getWritePosition();
                                                chunkBufferM149030b.getReadPosition();
                                                throw th;
                                            }
                                            char c4 = (char) i9;
                                            if (i6 == max) {
                                                z4 = false;
                                            } else {
                                                out.append(c4);
                                                i6++;
                                                z4 = true;
                                            }
                                            if (!z4) {
                                                chunkBufferM149030b.m148757c(((i7 - readPosition) - i10) + 1);
                                                z6 = true;
                                            }
                                            z6 = true;
                                            i9 = 0;
                                        } else {
                                            z6 = true;
                                        }
                                        i7++;
                                    }
                                } else {
                                    chunkBufferM149030b.m148757c(writePosition2 - readPosition);
                                    i3 = 0;
                                }
                                i5 = i3 == 0 ? 1 : i3 > 0 ? i3 : 0;
                                writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferM149031c = UnsafeKt.m149031c(this, chunkBufferM149030b);
                        } catch (Throwable th3) {
                            th = th3;
                            z6 = false;
                            if (z6) {
                                UnsafeKt.m149029a(this, chunkBufferM149030b);
                            }
                            throw th;
                        }
                    } else if (writePosition < i5 || chunkBufferM149030b.getCapacity() - chunkBufferM149030b.getLimit() < 8) {
                        UnsafeKt.m149029a(this, chunkBufferM149030b);
                        chunkBufferM149031c = UnsafeKt.m149030b(this, i5);
                    } else {
                        chunkBufferM149031c = chunkBufferM149030b;
                    }
                    if (chunkBufferM149031c == null) {
                        z6 = false;
                        break;
                    }
                    chunkBufferM149030b = chunkBufferM149031c;
                } catch (Throwable th4) {
                    th = th4;
                }
            } while (i5 > 0);
            if (z6) {
                UnsafeKt.m149029a(this, chunkBufferM149030b);
            }
            i4 = i6;
        }
        if (i4 >= min) {
            return i4;
        }
        m148859j0(min, i4);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: L0 */
    private final void m148852L0(ChunkBuffer chunkBuffer) {
        this._head = chunkBuffer;
        this.headMemory = chunkBuffer.getMemory();
        this.headPosition = chunkBuffer.getReadPosition();
        this.headEndExclusive = chunkBuffer.getWritePosition();
    }

    /* JADX INFO: renamed from: a */
    private final void m148853a(ChunkBuffer head) {
        if (head.getWritePosition() - head.getReadPosition() == 0) {
            m148869G0(head);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m148854c(ChunkBuffer chunk) {
        ChunkBuffer chunkBufferM148809c = BuffersKt.m148809c(this._head);
        if (chunkBufferM148809c != ChunkBuffer.INSTANCE.m148993a()) {
            chunkBufferM148809c.m148989I(chunk);
            m148873K0(this.tailRemaining + BuffersKt.m148811e(chunk));
            return;
        }
        m148852L0(chunk);
        if (this.tailRemaining != 0) {
            throw new IllegalStateException("It should be no tail remaining bytes if current tail is EmptyBuffer");
        }
        ChunkBuffer chunkBufferM148984D = chunk.m148984D();
        m148873K0(chunkBufferM148984D != null ? BuffersKt.m148811e(chunkBufferM148984D) : 0L);
    }

    /* JADX INFO: renamed from: d */
    private final Void m148855d(int min) throws EOFException {
        throw new EOFException("at least " + min + " characters required but no bytes available");
    }

    /* JADX INFO: renamed from: h0 */
    private final Void m148856h0(int min, int max) {
        throw new IllegalArgumentException("min should be less or equal to max but min = " + min + ", max = " + max);
    }

    /* JADX INFO: renamed from: i0 */
    private final Void m148857i0(int minSize) {
        throw new IllegalStateException("minSize of " + minSize + " is too big (should be less than 8)");
    }

    /* JADX INFO: renamed from: j */
    private final int m148858j(int n2, int skipped) {
        while (n2 != 0) {
            ChunkBuffer chunkBufferM148886k0 = m148886k0(1);
            if (chunkBufferM148886k0 == null) {
                return skipped;
            }
            int iMin = Math.min(chunkBufferM148886k0.getWritePosition() - chunkBufferM148886k0.getReadPosition(), n2);
            chunkBufferM148886k0.m148757c(iMin);
            this.headPosition += iMin;
            m148853a(chunkBufferM148886k0);
            n2 -= iMin;
            skipped += iMin;
        }
        return skipped;
    }

    /* JADX INFO: renamed from: j0 */
    private final Void m148859j0(int min, int copied) throws MalformedUTF8InputException {
        throw new MalformedUTF8InputException("Premature end of stream: expected at least " + min + " chars but had only " + copied);
    }

    /* JADX INFO: renamed from: k */
    private final long m148860k(long n2, long skipped) {
        ChunkBuffer chunkBufferM148886k0;
        while (n2 != 0 && (chunkBufferM148886k0 = m148886k0(1)) != null) {
            int iMin = (int) Math.min(chunkBufferM148886k0.getWritePosition() - chunkBufferM148886k0.getReadPosition(), n2);
            chunkBufferM148886k0.m148757c(iMin);
            this.headPosition += iMin;
            m148853a(chunkBufferM148886k0);
            long j3 = iMin;
            n2 -= j3;
            skipped += j3;
        }
        return skipped;
    }

    /* JADX INFO: renamed from: m */
    private final ChunkBuffer m148861m() {
        if (this.noMoreChunksAvailable) {
            return null;
        }
        ChunkBuffer chunkBufferMo148834r = mo148834r();
        if (chunkBufferMo148834r == null) {
            this.noMoreChunksAvailable = true;
            return null;
        }
        m148854c(chunkBufferMo148834r);
        return chunkBufferMo148834r;
    }

    /* JADX INFO: renamed from: p */
    private final ChunkBuffer m148862p(ChunkBuffer current, ChunkBuffer empty) {
        while (current != empty) {
            ChunkBuffer chunkBufferM148982B = current.m148982B();
            current.m148987G(this.pool);
            if (chunkBufferM148982B == null) {
                m148852L0(empty);
                m148873K0(0L);
                current = empty;
            } else {
                if (chunkBufferM148982B.getWritePosition() > chunkBufferM148982B.getReadPosition()) {
                    m148852L0(chunkBufferM148982B);
                    m148873K0(this.tailRemaining - ((long) (chunkBufferM148982B.getWritePosition() - chunkBufferM148982B.getReadPosition())));
                    return chunkBufferM148982B;
                }
                current = chunkBufferM148982B;
            }
        }
        return m148861m();
    }

    /* JADX INFO: renamed from: r0 */
    private final ChunkBuffer m148863r0(int minSize, ChunkBuffer head) {
        while (true) {
            int headEndExclusive = getHeadEndExclusive() - getHeadPosition();
            if (headEndExclusive >= minSize) {
                return head;
            }
            ChunkBuffer chunkBufferM148984D = head.m148984D();
            if (chunkBufferM148984D == null && (chunkBufferM148984D = m148861m()) == null) {
                return null;
            }
            if (headEndExclusive == 0) {
                if (head != ChunkBuffer.INSTANCE.m148993a()) {
                    m148869G0(head);
                }
                head = chunkBufferM148984D;
            } else {
                int iM148778a = BufferAppendKt.m148778a(head, chunkBufferM148984D, minSize - headEndExclusive);
                this.headEndExclusive = head.getWritePosition();
                m148873K0(this.tailRemaining - ((long) iM148778a));
                if (chunkBufferM148984D.getWritePosition() > chunkBufferM148984D.getReadPosition()) {
                    chunkBufferM148984D.m148771q(iM148778a);
                } else {
                    head.m148989I(null);
                    head.m148989I(chunkBufferM148984D.m148982B());
                    chunkBufferM148984D.m148987G(this.pool);
                }
                if (head.getWritePosition() - head.getReadPosition() >= minSize) {
                    return head;
                }
                if (minSize > 8) {
                    m148857i0(minSize);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    private final int m148864s0(Appendable out, int min, int max) throws Throwable {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (max == 0 && min == 0) {
            return 0;
        }
        if (m148892w()) {
            if (min == 0) {
                return 0;
            }
            m148855d(min);
            throw new KotlinNothingValueException();
        }
        if (max < min) {
            m148856h0(min, max);
            throw new KotlinNothingValueException();
        }
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(this, 1);
        if (chunkBufferM149030b == null) {
            i3 = 0;
        } else {
            i3 = 0;
            boolean z6 = false;
            do {
                try {
                    ByteBuffer memory = chunkBufferM149030b.getMemory();
                    int readPosition = chunkBufferM149030b.getReadPosition();
                    int writePosition = chunkBufferM149030b.getWritePosition();
                    int i4 = readPosition;
                    while (true) {
                        if (i4 >= writePosition) {
                            chunkBufferM149030b.m148757c(writePosition - readPosition);
                            z2 = true;
                            break;
                        }
                        byte b3 = memory.get(i4);
                        int i5 = b3 & 255;
                        if ((b3 & 128) != 128) {
                            char c3 = (char) i5;
                            if (i3 == max) {
                                z4 = false;
                            } else {
                                out.append(c3);
                                i3++;
                                z4 = true;
                            }
                            if (z4) {
                                i4++;
                            }
                        }
                        chunkBufferM149030b.m148757c(i4 - readPosition);
                        z2 = false;
                        break;
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        if (i3 != max) {
                            z6 = true;
                        }
                        z3 = false;
                    }
                    if (!z3) {
                        UnsafeKt.m149029a(this, chunkBufferM149030b);
                        break;
                    }
                    try {
                        chunkBufferM149030b = UnsafeKt.m149031c(this, chunkBufferM149030b);
                    } catch (Throwable th) {
                        th = th;
                        if (z5) {
                            UnsafeKt.m149029a(this, chunkBufferM149030b);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z5 = true;
                }
            } while (chunkBufferM149030b != null);
            z5 = z6;
        }
        if (z5) {
            return i3 + m148851F0(out, min - i3, max - i3);
        }
        if (i3 >= min) {
            return i3;
        }
        m148859j0(min, i3);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: u */
    private final void m148865u(ChunkBuffer current) {
        if (this.noMoreChunksAvailable && current.m148984D() == null) {
            this.headPosition = current.getReadPosition();
            this.headEndExclusive = current.getWritePosition();
            m148873K0(0L);
            return;
        }
        int writePosition = current.getWritePosition() - current.getReadPosition();
        int iMin = Math.min(writePosition, 8 - (current.getCapacity() - current.getLimit()));
        if (writePosition > iMin) {
            m148866v(current, writePosition, iMin);
        } else {
            ChunkBuffer chunkBuffer = (ChunkBuffer) this.pool.mo147450E1();
            chunkBuffer.m148770p(8);
            chunkBuffer.m148989I(current.m148982B());
            BufferAppendKt.m148778a(chunkBuffer, current, writePosition);
            m148852L0(chunkBuffer);
        }
        current.m148987G(this.pool);
    }

    /* JADX INFO: renamed from: v */
    private final void m148866v(ChunkBuffer current, int size, int overrun) {
        ChunkBuffer chunkBuffer = (ChunkBuffer) this.pool.mo147450E1();
        ChunkBuffer chunkBuffer2 = (ChunkBuffer) this.pool.mo147450E1();
        chunkBuffer.m148770p(8);
        chunkBuffer2.m148770p(8);
        chunkBuffer.m148989I(chunkBuffer2);
        chunkBuffer2.m148989I(current.m148982B());
        BufferAppendKt.m148778a(chunkBuffer, current, size - overrun);
        BufferAppendKt.m148778a(chunkBuffer2, current, overrun);
        m148852L0(chunkBuffer);
        m148873K0(BuffersKt.m148811e(chunkBuffer2));
    }

    /* JADX INFO: renamed from: y0 */
    private final byte m148867y0() throws EOFException {
        int i3 = this.headPosition;
        if (i3 < this.headEndExclusive) {
            byte b3 = this.headMemory.get(i3);
            this.headPosition = i3;
            ChunkBuffer chunkBuffer = this._head;
            chunkBuffer.m148758d(i3);
            m148889n(chunkBuffer);
            return b3;
        }
        ChunkBuffer chunkBufferM148886k0 = m148886k0(1);
        if (chunkBufferM148886k0 == null) {
            StringsKt.m148962a(1);
            throw new KotlinNothingValueException();
        }
        byte bM148766l = chunkBufferM148886k0.m148766l();
        UnsafeKt.m149029a(this, chunkBufferM148886k0);
        return bM148766l;
    }

    /* JADX INFO: renamed from: B0 */
    public final String m148868B0(int min, int max) throws Throwable {
        if (min == 0 && (max == 0 || m148892w())) {
            return "";
        }
        long jM148879Y = m148879Y();
        if (jM148879Y > 0 && max >= jM148879Y) {
            return StringsKt.m148971j(this, (int) jM148879Y, null, 2, null);
        }
        StringBuilder sb = new StringBuilder(RangesKt.m151907h(RangesKt.m151903d(min, 16), max));
        m148864s0(sb, min, max);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: G0 */
    public final ChunkBuffer m148869G0(ChunkBuffer head) {
        Intrinsics.m151744j(head, "head");
        ChunkBuffer chunkBufferM148982B = head.m148982B();
        if (chunkBufferM148982B == null) {
            chunkBufferM148982B = ChunkBuffer.INSTANCE.m148993a();
        }
        m148852L0(chunkBufferM148982B);
        m148873K0(this.tailRemaining - ((long) (chunkBufferM148982B.getWritePosition() - chunkBufferM148982B.getReadPosition())));
        head.m148987G(this.pool);
        return chunkBufferM148982B;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m148870H0(int i3) {
        this.headPosition = i3;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final int getHeadEndExclusive() {
        return this.headEndExclusive;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final ByteBuffer getHeadMemory() {
        return this.headMemory;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m148873K0(long j3) {
        if (j3 >= 0) {
            this.tailRemaining = j3;
            return;
        }
        throw new IllegalArgumentException(("tailRemaining shouldn't be negative: " + j3).toString());
    }

    /* JADX INFO: renamed from: M0 */
    public final ChunkBuffer m148874M0() {
        ChunkBuffer chunkBufferM148894x = m148894x();
        ChunkBuffer chunkBufferM148984D = chunkBufferM148894x.m148984D();
        ChunkBuffer chunkBufferM148993a = ChunkBuffer.INSTANCE.m148993a();
        if (chunkBufferM148894x == chunkBufferM148993a) {
            return null;
        }
        if (chunkBufferM148984D == null) {
            m148852L0(chunkBufferM148993a);
            m148873K0(0L);
        } else {
            m148852L0(chunkBufferM148984D);
            m148873K0(this.tailRemaining - ((long) (chunkBufferM148984D.getWritePosition() - chunkBufferM148984D.getReadPosition())));
        }
        chunkBufferM148894x.m148989I(null);
        return chunkBufferM148894x;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int getHeadPosition() {
        return this.headPosition;
    }

    /* JADX INFO: renamed from: U0 */
    public final ChunkBuffer m148876U0() {
        ChunkBuffer chunkBufferM148894x = m148894x();
        ChunkBuffer chunkBufferM148993a = ChunkBuffer.INSTANCE.m148993a();
        if (chunkBufferM148894x == chunkBufferM148993a) {
            return null;
        }
        m148852L0(chunkBufferM148993a);
        m148873K0(0L);
        return chunkBufferM148894x;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m148877V0(ChunkBuffer chain) {
        Intrinsics.m151744j(chain, "chain");
        ChunkBuffer chunkBufferM148809c = BuffersKt.m148809c(m148894x());
        int writePosition = chain.getWritePosition() - chain.getReadPosition();
        if (writePosition == 0 || chunkBufferM148809c.getLimit() - chunkBufferM148809c.getWritePosition() < writePosition) {
            return false;
        }
        BufferAppendKt.m148778a(chunkBufferM148809c, chain, writePosition);
        if (m148894x() == chunkBufferM148809c) {
            this.headEndExclusive = chunkBufferM148809c.getWritePosition();
            return true;
        }
        m148873K0(this.tailRemaining + ((long) writePosition));
        return true;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final ObjectPool getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: Y */
    public final long m148879Y() {
        return ((long) (getHeadEndExclusive() - getHeadPosition())) + this.tailRemaining;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m148880Z(int n2) {
        return ((long) (getHeadEndExclusive() - getHeadPosition())) + this.tailRemaining >= ((long) n2);
    }

    /* JADX INFO: renamed from: b */
    public final void m148881b(ChunkBuffer chain) {
        Intrinsics.m151744j(chain, "chain");
        ChunkBuffer.Companion companion = ChunkBuffer.INSTANCE;
        if (chain == companion.m148993a()) {
            return;
        }
        long jM148811e = BuffersKt.m148811e(chain);
        if (this._head == companion.m148993a()) {
            m148852L0(chain);
            m148873K0(jM148811e - ((long) (getHeadEndExclusive() - getHeadPosition())));
        } else {
            BuffersKt.m148809c(this._head).m148989I(chain);
            m148873K0(this.tailRemaining + jM148811e);
        }
    }

    /* JADX INFO: renamed from: b0 */
    protected final void m148882b0() {
        if (this.noMoreChunksAvailable) {
            return;
        }
        this.noMoreChunksAvailable = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        release();
        if (!this.noMoreChunksAvailable) {
            this.noMoreChunksAvailable = true;
        }
        mo148833g();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m148883e() {
        return (this.headPosition == this.headEndExclusive && this.tailRemaining == 0) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo148833g();

    /* JADX INFO: renamed from: h */
    public final int m148884h(int n2) {
        if (n2 >= 0) {
            return m148858j(n2, 0);
        }
        throw new IllegalArgumentException(("Negative discard is not allowed: " + n2).toString());
    }

    /* JADX INFO: renamed from: i */
    public final long m148885i(long n2) {
        if (n2 <= 0) {
            return 0L;
        }
        return m148860k(n2, 0L);
    }

    /* JADX INFO: renamed from: k0 */
    public final ChunkBuffer m148886k0(int minSize) {
        ChunkBuffer chunkBufferM148894x = m148894x();
        return this.headEndExclusive - this.headPosition >= minSize ? chunkBufferM148894x : m148863r0(minSize, chunkBufferM148894x);
    }

    /* JADX INFO: renamed from: l */
    public final void m148887l(int n2) throws EOFException {
        if (m148884h(n2) == n2) {
            return;
        }
        throw new EOFException("Unable to discard " + n2 + " bytes due to end of packet");
    }

    /* JADX INFO: renamed from: l0 */
    public final ChunkBuffer m148888l0(int minSize) {
        return m148863r0(minSize, m148894x());
    }

    /* JADX INFO: renamed from: n */
    public final ChunkBuffer m148889n(ChunkBuffer current) {
        Intrinsics.m151744j(current, "current");
        return m148862p(current, ChunkBuffer.INSTANCE.m148993a());
    }

    /* JADX INFO: renamed from: q */
    public final ChunkBuffer m148890q(ChunkBuffer current) {
        Intrinsics.m151744j(current, "current");
        return m148889n(current);
    }

    /* JADX INFO: renamed from: r */
    protected ChunkBuffer mo148834r() {
        ChunkBuffer chunkBuffer = (ChunkBuffer) this.pool.mo147450E1();
        try {
            chunkBuffer.m148770p(8);
            int iMo148835s = mo148835s(chunkBuffer.getMemory(), chunkBuffer.getWritePosition(), chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
            if (iMo148835s == 0) {
                this.noMoreChunksAvailable = true;
                if (chunkBuffer.getWritePosition() <= chunkBuffer.getReadPosition()) {
                    chunkBuffer.m148987G(this.pool);
                    return null;
                }
            }
            chunkBuffer.m148755a(iMo148835s);
            return chunkBuffer;
        } catch (Throwable th) {
            chunkBuffer.m148987G(this.pool);
            throw th;
        }
    }

    public final byte readByte() {
        int i3 = this.headPosition;
        int i4 = i3 + 1;
        if (i4 >= this.headEndExclusive) {
            return m148867y0();
        }
        this.headPosition = i4;
        return this.headMemory.get(i3);
    }

    public final void release() {
        ChunkBuffer chunkBufferM148894x = m148894x();
        ChunkBuffer chunkBufferM148993a = ChunkBuffer.INSTANCE.m148993a();
        if (chunkBufferM148894x != chunkBufferM148993a) {
            m148852L0(chunkBufferM148993a);
            m148873K0(0L);
            BuffersKt.m148810d(chunkBufferM148894x, this.pool);
        }
    }

    /* JADX INFO: renamed from: s */
    protected abstract int mo148835s(ByteBuffer destination, int offset, int length);

    /* JADX INFO: renamed from: t */
    public final void m148891t(ChunkBuffer current) {
        Intrinsics.m151744j(current, "current");
        ChunkBuffer chunkBufferM148984D = current.m148984D();
        if (chunkBufferM148984D == null) {
            m148865u(current);
            return;
        }
        int writePosition = current.getWritePosition() - current.getReadPosition();
        int iMin = Math.min(writePosition, 8 - (current.getCapacity() - current.getLimit()));
        if (chunkBufferM148984D.getStartGap() < iMin) {
            m148865u(current);
            return;
        }
        BufferKt.m148787f(chunkBufferM148984D, iMin);
        if (writePosition > iMin) {
            current.m148767m();
            this.headEndExclusive = current.getWritePosition();
            m148873K0(this.tailRemaining + ((long) iMin));
        } else {
            m148852L0(chunkBufferM148984D);
            m148873K0(this.tailRemaining - ((long) ((chunkBufferM148984D.getWritePosition() - chunkBufferM148984D.getReadPosition()) - iMin)));
            current.m148982B();
            current.m148987G(this.pool);
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m148892w() {
        return getHeadEndExclusive() - getHeadPosition() == 0 && this.tailRemaining == 0 && (this.noMoreChunksAvailable || m148861m() == null);
    }

    /* JADX INFO: renamed from: w0 */
    public final int m148893w0(final char[] destination, final int off, int len) {
        Intrinsics.m151744j(destination, "destination");
        if (m148892w()) {
            return -1;
        }
        return m148895z0(new Appendable(off, destination) { // from class: io.ktor.utils.io.core.Input$readAvailableCharacters$out$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private int idx;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ char[] f170130c;

            {
                this.f170130c = destination;
                this.idx = off;
            }

            @Override // java.lang.Appendable
            public Appendable append(char value) {
                char[] cArr = this.f170130c;
                int i3 = this.idx;
                this.idx = i3 + 1;
                cArr[i3] = value;
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence value) {
                if (value instanceof String) {
                    String str = (String) value;
                    StringsJVMKt.m148961a(str, this.f170130c, this.idx);
                    this.idx += str.length();
                } else if (value != null) {
                    int length = value.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        char[] cArr = this.f170130c;
                        int i4 = this.idx;
                        this.idx = i4 + 1;
                        cArr[i4] = value.charAt(i3);
                    }
                }
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence value, int startIndex, int endIndex) {
                throw new UnsupportedOperationException();
            }
        }, 0, len);
    }

    /* JADX INFO: renamed from: x */
    public final ChunkBuffer m148894x() {
        ChunkBuffer chunkBuffer = this._head;
        chunkBuffer.m148758d(this.headPosition);
        return chunkBuffer;
    }

    /* JADX INFO: renamed from: z0 */
    public final int m148895z0(Appendable out, int min, int max) throws IOException {
        Intrinsics.m151744j(out, "out");
        if (max < m148879Y()) {
            return m148864s0(out, min, max);
        }
        String strM148971j = StringsKt.m148971j(this, (int) m148879Y(), null, 2, null);
        out.append(strM148971j);
        return strM148971j.length();
    }
}
