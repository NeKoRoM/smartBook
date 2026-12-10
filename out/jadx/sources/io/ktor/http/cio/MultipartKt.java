package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelJVMKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.LookAheadSession;
import io.ktor.utils.p391io.charsets.CharsetJVMKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aA\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0087@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aY\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\u001d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00192\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u0014*\u00020\u00022\u0006\u0010 \u001a\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u0014*\u00020\u00022\u0006\u0010 \u001a\u00020\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010\"\u001a\u001b\u0010&\u001a\u00020%*\u00020$2\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'\u001a%\u0010*\u001a\u00020\u0014*\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010,\u001a\u00020%*\u00020$2\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010'\u001a\u001b\u0010.\u001a\u00020%*\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0002¢\u0006\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "boundaryPrefixed", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/core/BytePacketBuilder;", "output", "", "limit", TtmlNode.TAG_P, "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/core/BytePacketBuilder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlin/Pair;", "Lio/ktor/http/cio/HttpHeadersMap;", "l", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headers", "m", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/http/cio/HttpHeadersMap;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "name", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "writeFully", "j", "(Ljava/lang/String;Ljava/nio/ByteBuffer;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delimiter", "r", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "Lio/ktor/utils/io/LookAheadSession;", "", "u", "(Lio/ktor/utils/io/LookAheadSession;Ljava/nio/ByteBuffer;)I", "prefix", "prefixSkip", "s", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)Z", "t", "sub", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I", "a", "Ljava/nio/ByteBuffer;", "CrLf", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "BoundaryTrailingBuffer", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MultipartKt {

    /* JADX INFO: renamed from: a */
    private static final ByteBuffer f168192a;

    /* JADX INFO: renamed from: b */
    private static final ByteBuffer f168193b;

    static {
        byte[] bArrM148731g;
        Charset charset = Charsets.UTF_8;
        if (Intrinsics.m151739e(charset, charset)) {
            bArrM148731g = StringsKt.m157978x("\r\n");
        } else {
            CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
            Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
            bArrM148731g = CharsetJVMKt.m148731g(charsetEncoderNewEncoder, "\r\n", 0, 2);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrM148731g);
        Intrinsics.m151741g(byteBufferWrap);
        f168192a = byteBufferWrap;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Segment.SIZE);
        Intrinsics.m151741g(byteBufferAllocate);
        f168193b = byteBufferAllocate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:13:0x0044, B:27:0x00c3, B:29:0x00cb, B:40:0x012b, B:20:0x0077), top: B:47:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x012b A[Catch: all -> 0x0053, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:13:0x0044, B:27:0x00c3, B:29:0x00cb, B:40:0x012b, B:20:0x0077), top: B:47:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e7 -> B:33:0x00f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public static final java.lang.Object m147395j(java.lang.String r20, java.nio.ByteBuffer r21, io.ktor.utils.p391io.ByteReadChannel r22, kotlin.jvm.functions.Function2 r23, long r24, kotlin.coroutines.Continuation r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.m147395j(java.lang.String, java.nio.ByteBuffer, io.ktor.utils.io.ByteReadChannel, kotlin.jvm.functions.Function2, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    private static final int m147396k(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iPosition = byteBuffer2.position();
        int iRemaining = byteBuffer2.remaining();
        byte b3 = byteBuffer2.get(iPosition);
        int iLimit = byteBuffer.limit();
        for (int iPosition2 = byteBuffer.position(); iPosition2 < iLimit; iPosition2++) {
            if (byteBuffer.get(iPosition2) == b3) {
                int i3 = 1;
                while (true) {
                    if (i3 < iRemaining) {
                        int i4 = iPosition2 + i3;
                        if (i4 != iLimit) {
                            if (byteBuffer.get(i4) != byteBuffer2.get(iPosition + i3)) {
                                break;
                            }
                            i3++;
                        }
                    }
                    return iPosition2 - byteBuffer.position();
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v1, types: [io.ktor.http.cio.HttpHeadersMap] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX INFO: renamed from: l */
    public static final Object m147397l(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j3, Continuation continuation) throws Throwable {
        MultipartKt$parsePart$1 multipartKt$parsePart$1;
        ?? r8;
        if (continuation instanceof MultipartKt$parsePart$1) {
            multipartKt$parsePart$1 = (MultipartKt$parsePart$1) continuation;
            int i3 = multipartKt$parsePart$1.f168219q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePart$1.f168219q = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePart$1 = new MultipartKt$parsePart$1(continuation);
            }
        } else {
            multipartKt$parsePart$1 = new MultipartKt$parsePart$1(continuation);
        }
        MultipartKt$parsePart$1 multipartKt$parsePart$2 = multipartKt$parsePart$1;
        Object objM147400o = multipartKt$parsePart$2.f168218p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = multipartKt$parsePart$2.f168219q;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    j3 = multipartKt$parsePart$2.f168217o;
                    byteWriteChannel = (ByteWriteChannel) multipartKt$parsePart$2.f168216n;
                    byteReadChannel = (ByteReadChannel) multipartKt$parsePart$2.f168215m;
                    ByteBuffer byteBuffer2 = (ByteBuffer) multipartKt$parsePart$2.f168214l;
                    ResultKt.m150695b(objM147400o);
                    r8 = byteBuffer2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    HttpHeadersMap httpHeadersMap = (HttpHeadersMap) multipartKt$parsePart$2.f168214l;
                    ResultKt.m150695b(objM147400o);
                    byteBuffer = httpHeadersMap;
                }
                return new Pair(byteBuffer, Boxing.m151438f(((Number) objM147400o).longValue()));
            }
            ResultKt.m150695b(objM147400o);
            multipartKt$parsePart$2.f168214l = byteBuffer;
            multipartKt$parsePart$2.f168215m = byteReadChannel;
            multipartKt$parsePart$2.f168216n = byteWriteChannel;
            multipartKt$parsePart$2.f168217o = j3;
            multipartKt$parsePart$2.f168219q = 1;
            objM147400o = m147400o(byteReadChannel, multipartKt$parsePart$2);
            r8 = byteBuffer;
            if (objM147400o == objF) {
                return objF;
            }
            ?? r2 = r8;
            ByteWriteChannel byteWriteChannel2 = byteWriteChannel;
            long j4 = j3;
            HttpHeadersMap httpHeadersMap2 = (HttpHeadersMap) objM147400o;
            multipartKt$parsePart$2.f168214l = httpHeadersMap2;
            multipartKt$parsePart$2.f168215m = null;
            multipartKt$parsePart$2.f168216n = null;
            multipartKt$parsePart$2.f168219q = 2;
            objM147400o = m147398m(r2, byteReadChannel, byteWriteChannel2, httpHeadersMap2, j4, multipartKt$parsePart$2);
            byteBuffer = httpHeadersMap2;
            if (objM147400o == objF) {
                return objF;
            }
            return new Pair(byteBuffer, Boxing.m151438f(((Number) objM147400o).longValue()));
        } catch (Throwable th) {
            byteBuffer.m147351h();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m */
    public static final Object m147398m(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j3, Continuation continuation) throws Throwable {
        MultipartKt$parsePartBodyImpl$1 multipartKt$parsePartBodyImpl$1;
        long jLongValue;
        if (continuation instanceof MultipartKt$parsePartBodyImpl$1) {
            multipartKt$parsePartBodyImpl$1 = (MultipartKt$parsePartBodyImpl$1) continuation;
            int i3 = multipartKt$parsePartBodyImpl$1.f168222n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartBodyImpl$1.f168222n = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartBodyImpl$1 = new MultipartKt$parsePartBodyImpl$1(continuation);
            }
        } else {
            multipartKt$parsePartBodyImpl$1 = new MultipartKt$parsePartBodyImpl$1(continuation);
        }
        MultipartKt$parsePartBodyImpl$1 multipartKt$parsePartBodyImpl$2 = multipartKt$parsePartBodyImpl$1;
        Object objM147395j = multipartKt$parsePartBodyImpl$2.f168221m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = multipartKt$parsePartBodyImpl$2.f168222n;
        if (i4 == 0) {
            ResultKt.m150695b(objM147395j);
            CharSequence charSequenceM147346c = httpHeadersMap.m147346c("Content-Length");
            Long lM151438f = charSequenceM147346c != null ? Boxing.m151438f(CharsKt.m147461i(charSequenceM147346c)) : null;
            if (lM151438f == null) {
                MultipartKt$parsePartBodyImpl$size$1 multipartKt$parsePartBodyImpl$size$1 = new MultipartKt$parsePartBodyImpl$size$1(byteWriteChannel, null);
                multipartKt$parsePartBodyImpl$2.f168220l = byteWriteChannel;
                multipartKt$parsePartBodyImpl$2.f168222n = 2;
                objM147395j = m147395j("part", byteBuffer, byteReadChannel, multipartKt$parsePartBodyImpl$size$1, j3, multipartKt$parsePartBodyImpl$2);
                if (objM147395j == objF) {
                    return objF;
                }
                jLongValue = ((Number) objM147395j).longValue();
            } else {
                if (lM151438f.longValue() > j3) {
                    throw new IOException("Multipart part content length limit of " + j3 + " exceeded (actual size is " + lM151438f + ')');
                }
                long jLongValue2 = lM151438f.longValue();
                multipartKt$parsePartBodyImpl$2.f168220l = byteWriteChannel;
                multipartKt$parsePartBodyImpl$2.f168222n = 1;
                objM147395j = ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannel, jLongValue2, multipartKt$parsePartBodyImpl$2);
                if (objM147395j == objF) {
                    return objF;
                }
                jLongValue = ((Number) objM147395j).longValue();
            }
        } else if (i4 == 1) {
            byteWriteChannel = (ByteWriteChannel) multipartKt$parsePartBodyImpl$2.f168220l;
            ResultKt.m150695b(objM147395j);
            jLongValue = ((Number) objM147395j).longValue();
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteWriteChannel = (ByteWriteChannel) multipartKt$parsePartBodyImpl$2.f168220l;
            ResultKt.m150695b(objM147395j);
            jLongValue = ((Number) objM147395j).longValue();
        }
        byteWriteChannel.flush();
        return Boxing.m151438f(jLongValue);
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Object m147399n(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return m147398m(byteBuffer, byteReadChannel, byteWriteChannel, httpHeadersMap, j3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: o */
    public static final Object m147400o(ByteReadChannel byteReadChannel, Continuation continuation) throws Throwable {
        MultipartKt$parsePartHeadersImpl$1 multipartKt$parsePartHeadersImpl$1;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof MultipartKt$parsePartHeadersImpl$1) {
            multipartKt$parsePartHeadersImpl$1 = (MultipartKt$parsePartHeadersImpl$1) continuation;
            int i3 = multipartKt$parsePartHeadersImpl$1.f168228n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartHeadersImpl$1.f168228n = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuation);
            }
        } else {
            multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuation);
        }
        MultipartKt$parsePartHeadersImpl$1 multipartKt$parsePartHeadersImpl$2 = multipartKt$parsePartHeadersImpl$1;
        Object obj = multipartKt$parsePartHeadersImpl$2.f168227m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = multipartKt$parsePartHeadersImpl$2.f168228n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            try {
                multipartKt$parsePartHeadersImpl$2.f168226l = charArrayBuilder2;
                multipartKt$parsePartHeadersImpl$2.f168228n = 1;
                Object objM147370i = HttpParserKt.m147370i(byteReadChannel, charArrayBuilder2, null, multipartKt$parsePartHeadersImpl$2, 4, null);
                if (objM147370i == objF) {
                    return objF;
                }
                obj = objM147370i;
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.m147445o();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charArrayBuilder = (CharArrayBuilder) multipartKt$parsePartHeadersImpl$2.f168226l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.m147445o();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Object m147401p(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, BytePacketBuilder bytePacketBuilder, long j3, Continuation continuation) {
        return m147395j("preamble/prologue", byteBuffer, byteReadChannel, new MultipartKt$parsePreambleImpl$2(bytePacketBuilder, null), j3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final Object m147402q(ByteBuffer byteBuffer, ByteReadChannel byteReadChannel, Continuation continuation) {
        MultipartKt$skipBoundary$1 multipartKt$skipBoundary$1;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof MultipartKt$skipBoundary$1) {
            multipartKt$skipBoundary$1 = (MultipartKt$skipBoundary$1) continuation;
            int i3 = multipartKt$skipBoundary$1.f168234n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$skipBoundary$1.f168234n = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$skipBoundary$1 = new MultipartKt$skipBoundary$1(continuation);
            }
        } else {
            multipartKt$skipBoundary$1 = new MultipartKt$skipBoundary$1(continuation);
        }
        Object objM147403r = multipartKt$skipBoundary$1.f168233m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = multipartKt$skipBoundary$1.f168234n;
        if (i4 != 0) {
            if (i4 == 1) {
                byteReadChannel = (ByteReadChannel) multipartKt$skipBoundary$1.f168232l;
                ResultKt.m150695b(objM147403r);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) multipartKt$skipBoundary$1.f168232l;
                ResultKt.m150695b(objM147403r);
            }
            return Boxing.m151433a(booleanRef.f175962b);
        }
        ResultKt.m150695b(objM147403r);
        multipartKt$skipBoundary$1.f168232l = byteReadChannel;
        multipartKt$skipBoundary$1.f168234n = 1;
        objM147403r = m147403r(byteReadChannel, byteBuffer, multipartKt$skipBoundary$1);
        if (objM147403r == objF) {
            return objF;
        }
        if (!((Boolean) objM147403r).booleanValue()) {
            return Boxing.m151433a(true);
        }
        booleanRef = new Ref.BooleanRef();
        MultipartKt$skipBoundary$2 multipartKt$skipBoundary$2 = new MultipartKt$skipBoundary$2(booleanRef, null);
        multipartKt$skipBoundary$1.f168232l = booleanRef;
        multipartKt$skipBoundary$1.f168234n = 2;
        if (byteReadChannel.mo148469s(multipartKt$skipBoundary$2, multipartKt$skipBoundary$1) == objF) {
            return objF;
        }
        return Boxing.m151433a(booleanRef.f175962b);
    }

    /* JADX INFO: renamed from: r */
    public static final Object m147403r(ByteReadChannel byteReadChannel, final ByteBuffer byteBuffer, Continuation continuation) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (byteBuffer.remaining() <= 8192) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            byteReadChannel.mo148476y(new Function1<LookAheadSession, Unit>() { // from class: io.ktor.http.cio.MultipartKt$skipDelimiterOrEof$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m147411b(LookAheadSession lookAhead) {
                    Intrinsics.m151744j(lookAhead, "$this$lookAhead");
                    booleanRef.f175962b = MultipartKt.m147406u(lookAhead, byteBuffer) == byteBuffer.remaining();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m147411b((LookAheadSession) obj);
                    return Unit.f175455a;
                }
            });
            return booleanRef.f175962b ? Boxing.m151433a(true) : m147407v(byteReadChannel, byteBuffer, continuation);
        }
        throw new IllegalArgumentException(("Delimiter of " + byteBuffer.remaining() + " bytes is too long: at most 8192 bytes could be checked").toString());
    }

    /* JADX INFO: renamed from: s */
    private static final boolean m147404s(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i3) {
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining() - i3);
        if (iMin <= 0) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int iPosition2 = byteBuffer2.position() + i3;
        for (int i4 = 0; i4 < iMin; i4++) {
            if (byteBuffer.get(iPosition + i4) != byteBuffer2.get(iPosition2 + i4)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private static final int m147405t(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferMo148443a = lookAheadSession.mo148443a(0, 1);
        if (byteBufferMo148443a == null) {
            return 0;
        }
        int iM147396k = m147396k(byteBufferMo148443a, byteBuffer);
        if (iM147396k != 0) {
            return -1;
        }
        int iMin = Math.min(byteBufferMo148443a.remaining() - iM147396k, byteBuffer.remaining());
        int iRemaining = byteBuffer.remaining() - iMin;
        if (iRemaining > 0) {
            ByteBuffer byteBufferMo148443a2 = lookAheadSession.mo148443a(iM147396k + iMin, iRemaining);
            if (byteBufferMo148443a2 == null) {
                return iMin;
            }
            if (!m147404s(byteBufferMo148443a2, byteBuffer, iMin)) {
                return -1;
            }
        }
        return byteBuffer.remaining();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final int m147406u(LookAheadSession lookAheadSession, ByteBuffer byteBuffer) throws IOException {
        int iM147405t = m147405t(lookAheadSession, byteBuffer);
        if (iM147405t == -1) {
            throw new IOException("Failed to skip delimiter: actual bytes differ from delimiter bytes");
        }
        if (iM147405t < byteBuffer.remaining()) {
            return iM147405t;
        }
        lookAheadSession.mo148449e(byteBuffer.remaining());
        return byteBuffer.remaining();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public static final Object m147407v(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation continuation) {
        MultipartKt$trySkipDelimiterSuspend$1 multipartKt$trySkipDelimiterSuspend$1;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof MultipartKt$trySkipDelimiterSuspend$1) {
            multipartKt$trySkipDelimiterSuspend$1 = (MultipartKt$trySkipDelimiterSuspend$1) continuation;
            int i3 = multipartKt$trySkipDelimiterSuspend$1.f168242n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$trySkipDelimiterSuspend$1.f168242n = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$trySkipDelimiterSuspend$1 = new MultipartKt$trySkipDelimiterSuspend$1(continuation);
            }
        } else {
            multipartKt$trySkipDelimiterSuspend$1 = new MultipartKt$trySkipDelimiterSuspend$1(continuation);
        }
        Object obj = multipartKt$trySkipDelimiterSuspend$1.f168241m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = multipartKt$trySkipDelimiterSuspend$1.f168242n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.f175962b = true;
            Function2 multipartKt$trySkipDelimiterSuspend$2 = new MultipartKt$trySkipDelimiterSuspend$2(byteBuffer, booleanRef2, null);
            multipartKt$trySkipDelimiterSuspend$1.f168240l = booleanRef2;
            multipartKt$trySkipDelimiterSuspend$1.f168242n = 1;
            if (byteReadChannel.mo148469s(multipartKt$trySkipDelimiterSuspend$2, multipartKt$trySkipDelimiterSuspend$1) == objF) {
                return objF;
            }
            booleanRef = booleanRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) multipartKt$trySkipDelimiterSuspend$1.f168240l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151433a(booleanRef.f175962b);
    }
}
