package io.ktor.websocket;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.bits.DefaultAllocator;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.ByteReadPacketExtensionsKt;
import io.ktor.utils.p391io.core.StringsKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u000b\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0011\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "", "maskKey", "a", "(Lio/ktor/utils/io/core/ByteReadPacket;I)Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/websocket/Frame;", "frame", "", "masking", "", "c", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/websocket/Frame;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "", "maxFrameSize", "lastOpcode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteReadChannel;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RawWebSocketCommonKt {
    /* JADX INFO: renamed from: a */
    private static final ByteReadPacket m149276a(ByteReadPacket byteReadPacket, int i3) {
        DefaultAllocator defaultAllocator = DefaultAllocator.f170091a;
        ByteBuffer byteBufferM148708c = defaultAllocator.m148708c(4);
        try {
            byteBufferM148708c.putInt(0, i3);
            BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
            try {
                int iM148879Y = (int) byteReadPacket.m148879Y();
                for (int i4 = 0; i4 < iM148879Y; i4++) {
                    bytePacketBuilder.m148922K((byte) (byteReadPacket.readByte() ^ byteBufferM148708c.get(i4 % 4)));
                }
                ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
                defaultAllocator.mo148706a(byteBufferM148708c);
                return byteReadPacketM148827r0;
            } catch (Throwable th) {
                bytePacketBuilder.release();
                throw th;
            }
        } catch (Throwable th2) {
            defaultAllocator.mo148706a(byteBufferM148708c);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00da  */
    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0122  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:53:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:75:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01b2, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static final Object m149277b(ByteReadChannel byteReadChannel, long j3, int i3, Continuation continuation) throws FrameTooBigException {
        RawWebSocketCommonKt$readFrame$1 rawWebSocketCommonKt$readFrame$1;
        long j4;
        int i4;
        Object objMo148474w;
        byte bByteValue;
        Object objMo148474w2;
        ByteReadChannel byteReadChannel2;
        int i5;
        long j5;
        byte bByteValue2;
        int i6;
        long jShortValue;
        ByteReadChannel byteReadChannel3;
        long j6;
        boolean z2;
        int iIntValue;
        byte b3;
        int i7;
        Object objMo148471t;
        byte b4;
        long j7;
        ByteReadChannel byteReadChannel4;
        int i8;
        byte b5;
        ByteReadPacket byteReadPacketM149276a;
        int i9;
        FrameType frameTypeM149264a;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ByteReadChannel byteReadChannel5 = byteReadChannel;
        if (continuation instanceof RawWebSocketCommonKt$readFrame$1) {
            rawWebSocketCommonKt$readFrame$1 = (RawWebSocketCommonKt$readFrame$1) continuation;
            int i10 = rawWebSocketCommonKt$readFrame$1.f170522t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rawWebSocketCommonKt$readFrame$1.f170522t = i10 - Integer.MIN_VALUE;
            } else {
                rawWebSocketCommonKt$readFrame$1 = new RawWebSocketCommonKt$readFrame$1(continuation);
            }
        } else {
            rawWebSocketCommonKt$readFrame$1 = new RawWebSocketCommonKt$readFrame$1(continuation);
        }
        Object objMo148420I = rawWebSocketCommonKt$readFrame$1.f170521s;
        Object objF = IntrinsicsKt.m151432f();
        switch (rawWebSocketCommonKt$readFrame$1.f170522t) {
            case 0:
                ResultKt.m150695b(objMo148420I);
                rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel5;
                j4 = j3;
                rawWebSocketCommonKt$readFrame$1.f170515m = j4;
                i4 = i3;
                rawWebSocketCommonKt$readFrame$1.f170517o = i4;
                rawWebSocketCommonKt$readFrame$1.f170522t = 1;
                objMo148474w = byteReadChannel5.mo148474w(rawWebSocketCommonKt$readFrame$1);
                if (objMo148474w == objF) {
                    return objF;
                }
                bByteValue = ((Number) objMo148474w).byteValue();
                rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel5;
                rawWebSocketCommonKt$readFrame$1.f170515m = j4;
                rawWebSocketCommonKt$readFrame$1.f170517o = i4;
                rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                rawWebSocketCommonKt$readFrame$1.f170522t = 2;
                objMo148474w2 = byteReadChannel5.mo148474w(rawWebSocketCommonKt$readFrame$1);
                if (objMo148474w2 == objF) {
                    return objF;
                }
                byteReadChannel2 = byteReadChannel5;
                long j8 = j4;
                i5 = i4;
                objMo148420I = objMo148474w2;
                j5 = j8;
                bByteValue2 = ((Number) objMo148420I).byteValue();
                i6 = bByteValue2 & Ascii.DEL;
                if (i6 == 126) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 3;
                    objMo148420I = byteReadChannel2.mo148420I(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((long) ((Number) objMo148420I).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                } else if (i6 != 127) {
                    jShortValue = i6;
                } else {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 4;
                    objMo148420I = byteReadChannel2.mo148418G(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((Number) objMo148420I).longValue();
                }
                byteReadChannel3 = byteReadChannel2;
                j6 = j5;
                if ((bByteValue2 & 128) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel3;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j6;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170516n = jShortValue;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 5;
                    objMo148471t = byteReadChannel3.mo148471t(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148471t == objF) {
                        return objF;
                    }
                    objMo148420I = objMo148471t;
                    b4 = bByteValue;
                    i7 = i5;
                    j7 = jShortValue;
                    byteReadChannel4 = byteReadChannel3;
                    long j9 = j7;
                    b3 = b4;
                    iIntValue = ((Number) objMo148420I).intValue();
                    byteReadChannel3 = byteReadChannel4;
                    jShortValue = j9;
                } else {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = -1;
                    int i11 = i5;
                    b3 = bByteValue;
                    i7 = i11;
                }
                if (jShortValue <= 2147483647L || jShortValue > j6) {
                    throw new FrameTooBigException(jShortValue);
                }
                rawWebSocketCommonKt$readFrame$1.f170514l = null;
                rawWebSocketCommonKt$readFrame$1.f170517o = i7;
                rawWebSocketCommonKt$readFrame$1.f170519q = b3;
                rawWebSocketCommonKt$readFrame$1.f170518p = iIntValue;
                rawWebSocketCommonKt$readFrame$1.f170522t = 6;
                objMo148420I = byteReadChannel3.mo148466q((int) jShortValue, rawWebSocketCommonKt$readFrame$1);
                if (objMo148420I == objF) {
                    return objF;
                }
                i8 = i7;
                b5 = b3;
                byteReadPacketM149276a = (ByteReadPacket) objMo148420I;
                if (iIntValue != -1) {
                    byteReadPacketM149276a = m149276a(byteReadPacketM149276a, iIntValue);
                }
                i9 = b5 & Ascii.f52489SI;
                if (i9 != 0) {
                    i8 = i9;
                }
                frameTypeM149264a = FrameType.INSTANCE.m149264a(i8);
                if (frameTypeM149264a != null) {
                    throw new IllegalStateException("Unsupported opcode: " + i8);
                }
                Frame.Companion companion = Frame.INSTANCE;
                if ((b5 & 128) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                byte[] bArrM148965d = StringsKt.m148965d(byteReadPacketM149276a, 0, 1, null);
                if ((b5 & 64) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((b5 & 32) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((b5 & Ascii.DLE) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                return companion.m149241a(z3, frameTypeM149264a, bArrM148965d, z4, z5, z6);
            case 1:
                int i12 = rawWebSocketCommonKt$readFrame$1.f170517o;
                j4 = rawWebSocketCommonKt$readFrame$1.f170515m;
                ByteReadChannel byteReadChannel6 = (ByteReadChannel) rawWebSocketCommonKt$readFrame$1.f170514l;
                ResultKt.m150695b(objMo148420I);
                i4 = i12;
                byteReadChannel5 = byteReadChannel6;
                objMo148474w = objMo148420I;
                bByteValue = ((Number) objMo148474w).byteValue();
                rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel5;
                rawWebSocketCommonKt$readFrame$1.f170515m = j4;
                rawWebSocketCommonKt$readFrame$1.f170517o = i4;
                rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                rawWebSocketCommonKt$readFrame$1.f170522t = 2;
                objMo148474w2 = byteReadChannel5.mo148474w(rawWebSocketCommonKt$readFrame$1);
                if (objMo148474w2 == objF) {
                    return objF;
                }
                byteReadChannel2 = byteReadChannel5;
                long j10 = j4;
                i5 = i4;
                objMo148420I = objMo148474w2;
                j5 = j10;
                bByteValue2 = ((Number) objMo148420I).byteValue();
                i6 = bByteValue2 & Ascii.DEL;
                if (i6 == 126) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 3;
                    objMo148420I = byteReadChannel2.mo148420I(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((long) ((Number) objMo148420I).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                } else if (i6 != 127) {
                    jShortValue = i6;
                } else {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 4;
                    objMo148420I = byteReadChannel2.mo148418G(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((Number) objMo148420I).longValue();
                }
                byteReadChannel3 = byteReadChannel2;
                j6 = j5;
                if ((bByteValue2 & 128) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel3;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j6;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170516n = jShortValue;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 5;
                    objMo148471t = byteReadChannel3.mo148471t(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148471t == objF) {
                        return objF;
                    }
                    objMo148420I = objMo148471t;
                    b4 = bByteValue;
                    i7 = i5;
                    j7 = jShortValue;
                    byteReadChannel4 = byteReadChannel3;
                    long j11 = j7;
                    b3 = b4;
                    iIntValue = ((Number) objMo148420I).intValue();
                    byteReadChannel3 = byteReadChannel4;
                    jShortValue = j11;
                } else {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = -1;
                    int i13 = i5;
                    b3 = bByteValue;
                    i7 = i13;
                }
                if (jShortValue <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(jShortValue);
            case 2:
                byte b6 = rawWebSocketCommonKt$readFrame$1.f170519q;
                int i14 = rawWebSocketCommonKt$readFrame$1.f170517o;
                long j12 = rawWebSocketCommonKt$readFrame$1.f170515m;
                ByteReadChannel byteReadChannel7 = (ByteReadChannel) rawWebSocketCommonKt$readFrame$1.f170514l;
                ResultKt.m150695b(objMo148420I);
                byteReadChannel2 = byteReadChannel7;
                j5 = j12;
                i5 = i14;
                bByteValue = b6;
                bByteValue2 = ((Number) objMo148420I).byteValue();
                i6 = bByteValue2 & Ascii.DEL;
                if (i6 == 126) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 3;
                    objMo148420I = byteReadChannel2.mo148420I(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((long) ((Number) objMo148420I).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                } else if (i6 != 127) {
                    jShortValue = i6;
                } else {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel2;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j5;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170520r = bByteValue2;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 4;
                    objMo148420I = byteReadChannel2.mo148418G(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148420I == objF) {
                        return objF;
                    }
                    jShortValue = ((Number) objMo148420I).longValue();
                }
                byteReadChannel3 = byteReadChannel2;
                j6 = j5;
                if ((bByteValue2 & 128) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel3;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j6;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170516n = jShortValue;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 5;
                    objMo148471t = byteReadChannel3.mo148471t(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148471t == objF) {
                        return objF;
                    }
                    objMo148420I = objMo148471t;
                    b4 = bByteValue;
                    i7 = i5;
                    j7 = jShortValue;
                    byteReadChannel4 = byteReadChannel3;
                    long j13 = j7;
                    b3 = b4;
                    iIntValue = ((Number) objMo148420I).intValue();
                    byteReadChannel3 = byteReadChannel4;
                    jShortValue = j13;
                } else {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = -1;
                    int i15 = i5;
                    b3 = bByteValue;
                    i7 = i15;
                }
                if (jShortValue <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(jShortValue);
            case 3:
                bByteValue2 = rawWebSocketCommonKt$readFrame$1.f170520r;
                bByteValue = rawWebSocketCommonKt$readFrame$1.f170519q;
                i5 = rawWebSocketCommonKt$readFrame$1.f170517o;
                j5 = rawWebSocketCommonKt$readFrame$1.f170515m;
                byteReadChannel2 = (ByteReadChannel) rawWebSocketCommonKt$readFrame$1.f170514l;
                ResultKt.m150695b(objMo148420I);
                jShortValue = ((long) ((Number) objMo148420I).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                byteReadChannel3 = byteReadChannel2;
                j6 = j5;
                if ((bByteValue2 & 128) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel3;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j6;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170516n = jShortValue;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 5;
                    objMo148471t = byteReadChannel3.mo148471t(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148471t == objF) {
                        return objF;
                    }
                    objMo148420I = objMo148471t;
                    b4 = bByteValue;
                    i7 = i5;
                    j7 = jShortValue;
                    byteReadChannel4 = byteReadChannel3;
                    long j14 = j7;
                    b3 = b4;
                    iIntValue = ((Number) objMo148420I).intValue();
                    byteReadChannel3 = byteReadChannel4;
                    jShortValue = j14;
                } else {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = -1;
                    int i16 = i5;
                    b3 = bByteValue;
                    i7 = i16;
                }
                if (jShortValue <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(jShortValue);
            case 4:
                bByteValue2 = rawWebSocketCommonKt$readFrame$1.f170520r;
                bByteValue = rawWebSocketCommonKt$readFrame$1.f170519q;
                i5 = rawWebSocketCommonKt$readFrame$1.f170517o;
                j5 = rawWebSocketCommonKt$readFrame$1.f170515m;
                byteReadChannel2 = (ByteReadChannel) rawWebSocketCommonKt$readFrame$1.f170514l;
                ResultKt.m150695b(objMo148420I);
                jShortValue = ((Number) objMo148420I).longValue();
                byteReadChannel3 = byteReadChannel2;
                j6 = j5;
                if ((bByteValue2 & 128) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    rawWebSocketCommonKt$readFrame$1.f170514l = byteReadChannel3;
                    rawWebSocketCommonKt$readFrame$1.f170515m = j6;
                    rawWebSocketCommonKt$readFrame$1.f170517o = i5;
                    rawWebSocketCommonKt$readFrame$1.f170519q = bByteValue;
                    rawWebSocketCommonKt$readFrame$1.f170516n = jShortValue;
                    rawWebSocketCommonKt$readFrame$1.f170522t = 5;
                    objMo148471t = byteReadChannel3.mo148471t(rawWebSocketCommonKt$readFrame$1);
                    if (objMo148471t == objF) {
                        return objF;
                    }
                    objMo148420I = objMo148471t;
                    b4 = bByteValue;
                    i7 = i5;
                    j7 = jShortValue;
                    byteReadChannel4 = byteReadChannel3;
                    long j15 = j7;
                    b3 = b4;
                    iIntValue = ((Number) objMo148420I).intValue();
                    byteReadChannel3 = byteReadChannel4;
                    jShortValue = j15;
                } else {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = -1;
                    int i17 = i5;
                    b3 = bByteValue;
                    i7 = i17;
                }
                if (jShortValue <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(jShortValue);
            case 5:
                j7 = rawWebSocketCommonKt$readFrame$1.f170516n;
                b4 = rawWebSocketCommonKt$readFrame$1.f170519q;
                i7 = rawWebSocketCommonKt$readFrame$1.f170517o;
                j6 = rawWebSocketCommonKt$readFrame$1.f170515m;
                byteReadChannel4 = (ByteReadChannel) rawWebSocketCommonKt$readFrame$1.f170514l;
                ResultKt.m150695b(objMo148420I);
                long j16 = j7;
                b3 = b4;
                iIntValue = ((Number) objMo148420I).intValue();
                byteReadChannel3 = byteReadChannel4;
                jShortValue = j16;
                if (jShortValue <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(jShortValue);
            case 6:
                iIntValue = rawWebSocketCommonKt$readFrame$1.f170518p;
                b5 = rawWebSocketCommonKt$readFrame$1.f170519q;
                i8 = rawWebSocketCommonKt$readFrame$1.f170517o;
                ResultKt.m150695b(objMo148420I);
                byteReadPacketM149276a = (ByteReadPacket) objMo148420I;
                if (iIntValue != -1) {
                    byteReadPacketM149276a = m149276a(byteReadPacketM149276a, iIntValue);
                }
                i9 = b5 & Ascii.f52489SI;
                if (i9 != 0) {
                    i8 = i9;
                }
                frameTypeM149264a = FrameType.INSTANCE.m149264a(i8);
                if (frameTypeM149264a != null) {
                    throw new IllegalStateException("Unsupported opcode: " + i8);
                }
                Frame.Companion companion2 = Frame.INSTANCE;
                if ((b5 & 128) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                byte[] bArrM148965d2 = StringsKt.m148965d(byteReadPacketM149276a, 0, 1, null);
                if ((b5 & 64) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((b5 & 32) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((b5 & Ascii.DLE) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                return companion2.m149241a(z3, frameTypeM149264a, bArrM148965d2, z4, z5, z6);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0129 A[PHI: r2 r5 r12
      0x0129: PHI (r2v22 io.ktor.websocket.Frame) = (r2v19 io.ktor.websocket.Frame), (r2v23 io.ktor.websocket.Frame) binds: [B:51:0x00fd, B:57:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r5v10 io.ktor.utils.io.ByteWriteChannel) = (r5v7 io.ktor.utils.io.ByteWriteChannel), (r5v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:51:0x00fd, B:57:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r12v9 boolean) = (r12v6 boolean), (r12v14 boolean) binds: [B:51:0x00fd, B:57:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m149278c(ByteWriteChannel byteWriteChannel, Frame frame, boolean z2, Continuation continuation) {
        RawWebSocketCommonKt$writeFrame$1 rawWebSocketCommonKt$writeFrame$1;
        Frame frame2;
        int i3;
        boolean z3;
        int i4;
        int i5;
        ByteWriteChannel byteWriteChannel2;
        int i6;
        Frame frame3;
        boolean z4;
        boolean z5;
        Frame frame4;
        ByteWriteChannel byteWriteChannel3;
        ByteReadPacket byteReadPacketM148837a;
        int iMo151840i;
        ByteWriteChannel byteWriteChannel4;
        if (continuation instanceof RawWebSocketCommonKt$writeFrame$1) {
            rawWebSocketCommonKt$writeFrame$1 = (RawWebSocketCommonKt$writeFrame$1) continuation;
            int i7 = rawWebSocketCommonKt$writeFrame$1.f170530r;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                rawWebSocketCommonKt$writeFrame$1.f170530r = i7 - Integer.MIN_VALUE;
            } else {
                rawWebSocketCommonKt$writeFrame$1 = new RawWebSocketCommonKt$writeFrame$1(continuation);
            }
        } else {
            rawWebSocketCommonKt$writeFrame$1 = new RawWebSocketCommonKt$writeFrame$1(continuation);
        }
        Object obj = rawWebSocketCommonKt$writeFrame$1.f170529q;
        Object objF = IntrinsicsKt.m151432f();
        switch (rawWebSocketCommonKt$writeFrame$1.f170530r) {
            case 0:
                ResultKt.m150695b(obj);
                int length = frame.getData().length;
                byte opcode = (byte) ((frame.getFin() ? 128 : 0) | (frame.getRsv1() ? 64 : 0) | (frame.getRsv2() ? 32 : 0) | (frame.getRsv3() ? 16 : 0) | frame.getFrameType().getOpcode());
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z2;
                rawWebSocketCommonKt$writeFrame$1.f170527o = length;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 1;
                if (byteWriteChannel.mo148416E(opcode, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                frame2 = frame;
                i3 = length;
                z3 = z2;
                if (i3 < 126) {
                    i4 = i3;
                } else if (i3 <= 65535) {
                    i4 = WebSocketProtocol.PAYLOAD_SHORT;
                } else {
                    i4 = 127;
                }
                i5 = z3 ? 128 : 0;
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame2;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z3;
                rawWebSocketCommonKt$writeFrame$1.f170527o = i3;
                rawWebSocketCommonKt$writeFrame$1.f170528p = i4;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 2;
                if (byteWriteChannel.mo148416E((byte) (i5 | i4), rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                byteWriteChannel2 = byteWriteChannel;
                i6 = i4;
                frame3 = frame2;
                z4 = z3;
                if (i6 != 126) {
                    if (i6 != 127) {
                        final byte[] data = frame3.getData();
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data, 0, data.length);
                        Intrinsics.m151743i(byteBufferWrap, "wrap(array, offset, length)");
                        byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m149279b(ByteBuffer it) {
                                Intrinsics.m151744j(it, "it");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m149279b((ByteBuffer) obj2);
                                return Unit.f175455a;
                            }
                        });
                        if (z4) {
                            iMo151840i = Random.INSTANCE.mo151840i();
                            rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                            rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                            rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                            rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                            if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                                return objF;
                            }
                            byteWriteChannel4 = byteWriteChannel2;
                            byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                            byteWriteChannel2 = byteWriteChannel4;
                        } else if (z4) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                        rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                        rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                        rawWebSocketCommonKt$writeFrame$1.f170530r = 4;
                        if (byteWriteChannel2.mo148421J(i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                            return objF;
                        }
                    }
                    rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                    if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 3;
                if (byteWriteChannel2.mo148453h((short) i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                z5 = z4;
                frame4 = frame3;
                byteWriteChannel3 = byteWriteChannel2;
                frame3 = frame4;
                byteWriteChannel2 = byteWriteChannel3;
                z4 = z5;
                final byte[] data2 = frame3.getData();
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(data2, 0, data2.length);
                Intrinsics.m151743i(byteBufferWrap2, "wrap(array, offset, length)");
                byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap2, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m149279b(ByteBuffer it) {
                        Intrinsics.m151744j(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m149279b((ByteBuffer) obj2);
                        return Unit.f175455a;
                    }
                });
                if (z4) {
                    iMo151840i = Random.INSTANCE.mo151840i();
                    rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                    rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                    if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    byteWriteChannel4 = byteWriteChannel2;
                    byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                    byteWriteChannel2 = byteWriteChannel4;
                } else if (z4) {
                    throw new NoWhenBranchMatchedException();
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 1:
                int i8 = rawWebSocketCommonKt$writeFrame$1.f170527o;
                boolean z6 = rawWebSocketCommonKt$writeFrame$1.f170526n;
                Frame frame5 = (Frame) rawWebSocketCommonKt$writeFrame$1.f170525m;
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) rawWebSocketCommonKt$writeFrame$1.f170524l;
                ResultKt.m150695b(obj);
                z3 = z6;
                frame2 = frame5;
                i3 = i8;
                byteWriteChannel = byteWriteChannel5;
                if (i3 < 126) {
                    i4 = i3;
                } else if (i3 <= 65535) {
                    i4 = WebSocketProtocol.PAYLOAD_SHORT;
                } else {
                    i4 = 127;
                }
                if (z3) {
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame2;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z3;
                rawWebSocketCommonKt$writeFrame$1.f170527o = i3;
                rawWebSocketCommonKt$writeFrame$1.f170528p = i4;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 2;
                if (byteWriteChannel.mo148416E((byte) (i5 | i4), rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                byteWriteChannel2 = byteWriteChannel;
                i6 = i4;
                frame3 = frame2;
                z4 = z3;
                if (i6 != 126) {
                    if (i6 != 127) {
                        final byte[] data3 = frame3.getData();
                        ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(data3, 0, data3.length);
                        Intrinsics.m151743i(byteBufferWrap3, "wrap(array, offset, length)");
                        byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap3, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m149279b(ByteBuffer it) {
                                Intrinsics.m151744j(it, "it");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m149279b((ByteBuffer) obj2);
                                return Unit.f175455a;
                            }
                        });
                        if (z4) {
                            iMo151840i = Random.INSTANCE.mo151840i();
                            rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                            rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                            rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                            rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                            if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                                return objF;
                            }
                            byteWriteChannel4 = byteWriteChannel2;
                            byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                            byteWriteChannel2 = byteWriteChannel4;
                        } else if (z4) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                        rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                        rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                        rawWebSocketCommonKt$writeFrame$1.f170530r = 4;
                        if (byteWriteChannel2.mo148421J(i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                            return objF;
                        }
                    }
                    rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                    if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 3;
                if (byteWriteChannel2.mo148453h((short) i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                z5 = z4;
                frame4 = frame3;
                byteWriteChannel3 = byteWriteChannel2;
                frame3 = frame4;
                byteWriteChannel2 = byteWriteChannel3;
                z4 = z5;
                final byte[] data4 = frame3.getData();
                ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(data4, 0, data4.length);
                Intrinsics.m151743i(byteBufferWrap4, "wrap(array, offset, length)");
                byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap4, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m149279b(ByteBuffer it) {
                        Intrinsics.m151744j(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m149279b((ByteBuffer) obj2);
                        return Unit.f175455a;
                    }
                });
                if (z4) {
                    iMo151840i = Random.INSTANCE.mo151840i();
                    rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                    rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                    if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    byteWriteChannel4 = byteWriteChannel2;
                    byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                    byteWriteChannel2 = byteWriteChannel4;
                } else if (z4) {
                    throw new NoWhenBranchMatchedException();
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 2:
                i6 = rawWebSocketCommonKt$writeFrame$1.f170528p;
                i3 = rawWebSocketCommonKt$writeFrame$1.f170527o;
                z4 = rawWebSocketCommonKt$writeFrame$1.f170526n;
                frame3 = (Frame) rawWebSocketCommonKt$writeFrame$1.f170525m;
                byteWriteChannel2 = (ByteWriteChannel) rawWebSocketCommonKt$writeFrame$1.f170524l;
                ResultKt.m150695b(obj);
                if (i6 != 126) {
                    if (i6 != 127) {
                        final byte[] data5 = frame3.getData();
                        ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(data5, 0, data5.length);
                        Intrinsics.m151743i(byteBufferWrap5, "wrap(array, offset, length)");
                        byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap5, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m149279b(ByteBuffer it) {
                                Intrinsics.m151744j(it, "it");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m149279b((ByteBuffer) obj2);
                                return Unit.f175455a;
                            }
                        });
                        if (z4) {
                            iMo151840i = Random.INSTANCE.mo151840i();
                            rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                            rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                            rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                            rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                            if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                                return objF;
                            }
                            byteWriteChannel4 = byteWriteChannel2;
                            byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                            byteWriteChannel2 = byteWriteChannel4;
                        } else if (z4) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                        rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                        rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                        rawWebSocketCommonKt$writeFrame$1.f170530r = 4;
                        if (byteWriteChannel2.mo148421J(i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                            return objF;
                        }
                    }
                    rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                    if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                rawWebSocketCommonKt$writeFrame$1.f170525m = frame3;
                rawWebSocketCommonKt$writeFrame$1.f170526n = z4;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 3;
                if (byteWriteChannel2.mo148453h((short) i3, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                z5 = z4;
                frame4 = frame3;
                byteWriteChannel3 = byteWriteChannel2;
                frame3 = frame4;
                byteWriteChannel2 = byteWriteChannel3;
                z4 = z5;
                final byte[] data6 = frame3.getData();
                ByteBuffer byteBufferWrap6 = ByteBuffer.wrap(data6, 0, data6.length);
                Intrinsics.m151743i(byteBufferWrap6, "wrap(array, offset, length)");
                byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap6, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m149279b(ByteBuffer it) {
                        Intrinsics.m151744j(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m149279b((ByteBuffer) obj2);
                        return Unit.f175455a;
                    }
                });
                if (z4) {
                    iMo151840i = Random.INSTANCE.mo151840i();
                    rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                    rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                    if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    byteWriteChannel4 = byteWriteChannel2;
                    byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                    byteWriteChannel2 = byteWriteChannel4;
                } else if (z4) {
                    throw new NoWhenBranchMatchedException();
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 3:
            case 4:
                z5 = rawWebSocketCommonKt$writeFrame$1.f170526n;
                frame4 = (Frame) rawWebSocketCommonKt$writeFrame$1.f170525m;
                byteWriteChannel3 = (ByteWriteChannel) rawWebSocketCommonKt$writeFrame$1.f170524l;
                ResultKt.m150695b(obj);
                frame3 = frame4;
                byteWriteChannel2 = byteWriteChannel3;
                z4 = z5;
                final byte[] data7 = frame3.getData();
                ByteBuffer byteBufferWrap7 = ByteBuffer.wrap(data7, 0, data7.length);
                Intrinsics.m151743i(byteBufferWrap7, "wrap(array, offset, length)");
                byteReadPacketM148837a = ByteReadPacketExtensionsKt.m148837a(byteBufferWrap7, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m149279b(ByteBuffer it) {
                        Intrinsics.m151744j(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m149279b((ByteBuffer) obj2);
                        return Unit.f175455a;
                    }
                });
                if (z4) {
                    iMo151840i = Random.INSTANCE.mo151840i();
                    rawWebSocketCommonKt$writeFrame$1.f170524l = byteWriteChannel2;
                    rawWebSocketCommonKt$writeFrame$1.f170525m = byteReadPacketM148837a;
                    rawWebSocketCommonKt$writeFrame$1.f170527o = iMo151840i;
                    rawWebSocketCommonKt$writeFrame$1.f170530r = 5;
                    if (byteWriteChannel2.mo148435S(iMo151840i, rawWebSocketCommonKt$writeFrame$1) == objF) {
                        return objF;
                    }
                    byteWriteChannel4 = byteWriteChannel2;
                    byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                    byteWriteChannel2 = byteWriteChannel4;
                } else if (z4) {
                    throw new NoWhenBranchMatchedException();
                }
                rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 5:
                iMo151840i = rawWebSocketCommonKt$writeFrame$1.f170527o;
                byteReadPacketM148837a = (ByteReadPacket) rawWebSocketCommonKt$writeFrame$1.f170525m;
                byteWriteChannel4 = (ByteWriteChannel) rawWebSocketCommonKt$writeFrame$1.f170524l;
                ResultKt.m150695b(obj);
                byteReadPacketM148837a = m149276a(byteReadPacketM148837a, iMo151840i);
                byteWriteChannel2 = byteWriteChannel4;
                rawWebSocketCommonKt$writeFrame$1.f170524l = null;
                rawWebSocketCommonKt$writeFrame$1.f170525m = null;
                rawWebSocketCommonKt$writeFrame$1.f170530r = 6;
                if (byteWriteChannel2.mo148455i(byteReadPacketM148837a, rawWebSocketCommonKt$writeFrame$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 6:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
