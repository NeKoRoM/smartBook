package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.CoroutinesKt;
import io.ktor.utils.p391io.charsets.CharsetJVMKt;
import io.ktor.utils.p391io.pool.DefaultPool;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001b\u001a\u00020\u0018*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0082@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u001e\u0010\"\u001a\f\u0012\b\u0012\u00060\u001ej\u0002`\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$\"\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$*\n\u0010(\"\u00020'2\u00020'*\n\u0010)\"\u00020\u000e2\u00020\u000e\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "c", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "contentLength", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "output", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/http/cio/EncoderJob;", "e", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Lio/ktor/utils/io/ByteReadChannel;)V", "Lio/ktor/utils/io/bits/Memory;", "memory", "", "startIndex", "endIndex", "g", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "ChunkSizeBufferPool", "", "[B", "CrLf", "LastChunkBytes", "Lio/ktor/utils/io/WriterJob;", "DecoderJob", "EncoderJob", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChunkedTransferEncodingKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f168105a = new DefaultPool<StringBuilder>() { // from class: io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.p391io.pool.DefaultPool
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public StringBuilder mo146818b(StringBuilder instance) {
            Intrinsics.m151744j(instance, "instance");
            StringsKt.m157945i(instance);
            return instance;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.p391io.pool.DefaultPool
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public StringBuilder mo146819e() {
            return new StringBuilder(128);
        }
    };

    /* JADX INFO: renamed from: b */
    private static final byte[] f168106b;

    /* JADX INFO: renamed from: c */
    private static final byte[] f168107c;

    static {
        byte[] bArrM148731g;
        byte[] bArrM148731g2;
        Charset charset = Charsets.UTF_8;
        if (Intrinsics.m151739e(charset, charset)) {
            bArrM148731g = StringsKt.m157978x("\r\n");
        } else {
            CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
            Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
            bArrM148731g = CharsetJVMKt.m148731g(charsetEncoderNewEncoder, "\r\n", 0, 2);
        }
        f168106b = bArrM148731g;
        if (Intrinsics.m151739e(charset, charset)) {
            bArrM148731g2 = StringsKt.m157978x("0\r\n\r\n");
        } else {
            CharsetEncoder charsetEncoderNewEncoder2 = charset.newEncoder();
            Intrinsics.m151743i(charsetEncoderNewEncoder2, "charset.newEncoder()");
            bArrM148731g2 = CharsetJVMKt.m148731g(charsetEncoderNewEncoder2, "0\r\n\r\n", 0, 5);
        }
        f168107c = bArrM148731g2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0119 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0135 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013d A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:50:0x00f0, B:52:0x00f8, B:31:0x009c, B:33:0x00a4, B:35:0x00aa, B:37:0x00b0, B:43:0x00c3, B:46:0x00d6, B:47:0x00da, B:40:0x00bb, B:63:0x0135, B:64:0x013c, B:65:0x013d, B:66:0x0144, B:59:0x0111, B:60:0x0118, B:61:0x0119, B:62:0x0134, B:21:0x005d, B:24:0x0071), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Appendable, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Appendable, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [io.ktor.utils.io.pool.ObjectPool] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r11v1, types: [io.ktor.utils.io.pool.ObjectPool] */
    /* JADX WARN: Type inference failed for: r9v0, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ed -> B:50:0x00f0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m147317b(io.ktor.utils.p391io.ByteReadChannel r10, io.ktor.utils.p391io.ByteWriteChannel r11, long r12, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.m147317b(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final Object m147318c(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) {
        Object objM147317b = m147317b(byteReadChannel, byteWriteChannel, -1L, continuation);
        return objM147317b == IntrinsicsKt.m151432f() ? objM147317b : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #7 {all -> 0x005d, blocks: (B:23:0x0058, B:71:0x015a, B:41:0x00b4, B:43:0x00ba, B:74:0x015f), top: B:93:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3 A[Catch: all -> 0x00db, TRY_LEAVE, TryCatch #6 {all -> 0x00db, blocks: (B:47:0x00cf, B:49:0x00d3), top: B:97:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$3, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$3, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v13, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$3] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$3, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.core.Buffer] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v6, types: [io.ktor.utils.io.core.Buffer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$3, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0132 -> B:29:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m147319d(io.ktor.utils.p391io.ByteWriteChannel r18, io.ktor.utils.p391io.ByteReadChannel r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.m147319d(io.ktor.utils.io.ByteWriteChannel, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public static final Object m147320e(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, Continuation continuation) {
        return CoroutinesKt.m148657c(GlobalScope.f180758b, coroutineContext, false, new ChunkedTransferEncodingKt$encodeChunked$2(byteWriteChannel, null));
    }

    /* JADX INFO: renamed from: f */
    private static final void m147321f(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable thMo148463n = byteReadChannel instanceof ByteChannel ? byteReadChannel.mo148463n() : null;
        if (thMo148463n != null) {
            throw thMo148463n;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m147322g(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, int i3, int i4, Continuation continuation) {
        ChunkedTransferEncodingKt$writeChunk$1 chunkedTransferEncodingKt$writeChunk$1;
        int i5;
        ByteWriteChannel byteWriteChannel2;
        int i6;
        ByteBuffer byteBuffer2;
        int i7;
        ByteWriteChannel byteWriteChannel3;
        byte[] bArr;
        if (continuation instanceof ChunkedTransferEncodingKt$writeChunk$1) {
            chunkedTransferEncodingKt$writeChunk$1 = (ChunkedTransferEncodingKt$writeChunk$1) continuation;
            int i8 = chunkedTransferEncodingKt$writeChunk$1.f168134r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                chunkedTransferEncodingKt$writeChunk$1.f168134r = i8 - Integer.MIN_VALUE;
            } else {
                chunkedTransferEncodingKt$writeChunk$1 = new ChunkedTransferEncodingKt$writeChunk$1(continuation);
            }
        } else {
            chunkedTransferEncodingKt$writeChunk$1 = new ChunkedTransferEncodingKt$writeChunk$1(continuation);
        }
        Object obj = chunkedTransferEncodingKt$writeChunk$1.f168133q;
        Object objF = IntrinsicsKt.m151432f();
        int i9 = chunkedTransferEncodingKt$writeChunk$1.f168134r;
        if (i9 != 0) {
            if (i9 == 1) {
                int i10 = chunkedTransferEncodingKt$writeChunk$1.f168132p;
                i4 = chunkedTransferEncodingKt$writeChunk$1.f168131o;
                i3 = chunkedTransferEncodingKt$writeChunk$1.f168130n;
                byteBuffer = (ByteBuffer) chunkedTransferEncodingKt$writeChunk$1.f168129m;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) chunkedTransferEncodingKt$writeChunk$1.f168128l;
                ResultKt.m150695b(obj);
                i5 = i10;
                byteWriteChannel = byteWriteChannel4;
            } else if (i9 == 2) {
                i6 = chunkedTransferEncodingKt$writeChunk$1.f168132p;
                i7 = chunkedTransferEncodingKt$writeChunk$1.f168131o;
                i3 = chunkedTransferEncodingKt$writeChunk$1.f168130n;
                byteBuffer2 = (ByteBuffer) chunkedTransferEncodingKt$writeChunk$1.f168129m;
                byteWriteChannel2 = (ByteWriteChannel) chunkedTransferEncodingKt$writeChunk$1.f168128l;
                ResultKt.m150695b(obj);
                chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel2;
                chunkedTransferEncodingKt$writeChunk$1.f168129m = null;
                chunkedTransferEncodingKt$writeChunk$1.f168130n = i6;
                chunkedTransferEncodingKt$writeChunk$1.f168134r = 3;
                if (byteWriteChannel2.mo148426M(byteBuffer2, i3, i7, chunkedTransferEncodingKt$writeChunk$1) == objF) {
                    return objF;
                }
                byteWriteChannel3 = byteWriteChannel2;
                bArr = f168106b;
                chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel3;
                chunkedTransferEncodingKt$writeChunk$1.f168130n = i6;
                chunkedTransferEncodingKt$writeChunk$1.f168134r = 4;
                if (ByteWriteChannelKt.m148624b(byteWriteChannel3, bArr, chunkedTransferEncodingKt$writeChunk$1) == objF) {
                    return objF;
                }
            } else if (i9 == 3) {
                i6 = chunkedTransferEncodingKt$writeChunk$1.f168130n;
                byteWriteChannel3 = (ByteWriteChannel) chunkedTransferEncodingKt$writeChunk$1.f168128l;
                ResultKt.m150695b(obj);
                bArr = f168106b;
                chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel3;
                chunkedTransferEncodingKt$writeChunk$1.f168130n = i6;
                chunkedTransferEncodingKt$writeChunk$1.f168134r = 4;
                if (ByteWriteChannelKt.m148624b(byteWriteChannel3, bArr, chunkedTransferEncodingKt$writeChunk$1) == objF) {
                    return objF;
                }
            } else {
                if (i9 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = chunkedTransferEncodingKt$writeChunk$1.f168130n;
                byteWriteChannel3 = (ByteWriteChannel) chunkedTransferEncodingKt$writeChunk$1.f168128l;
                ResultKt.m150695b(obj);
            }
            byteWriteChannel3.flush();
            return Boxing.m151437e(i6);
        }
        ResultKt.m150695b(obj);
        i5 = i4 - i3;
        chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel;
        chunkedTransferEncodingKt$writeChunk$1.f168129m = byteBuffer;
        chunkedTransferEncodingKt$writeChunk$1.f168130n = i3;
        chunkedTransferEncodingKt$writeChunk$1.f168131o = i4;
        chunkedTransferEncodingKt$writeChunk$1.f168132p = i5;
        chunkedTransferEncodingKt$writeChunk$1.f168134r = 1;
        if (CharsKt.m147464l(byteWriteChannel, i5, chunkedTransferEncodingKt$writeChunk$1) == objF) {
            return objF;
        }
        chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel;
        chunkedTransferEncodingKt$writeChunk$1.f168129m = byteBuffer;
        chunkedTransferEncodingKt$writeChunk$1.f168130n = i3;
        chunkedTransferEncodingKt$writeChunk$1.f168131o = i4;
        chunkedTransferEncodingKt$writeChunk$1.f168132p = i5;
        chunkedTransferEncodingKt$writeChunk$1.f168134r = 2;
        if (byteWriteChannel.mo148453h((short) 3338, chunkedTransferEncodingKt$writeChunk$1) == objF) {
            return objF;
        }
        byteWriteChannel2 = byteWriteChannel;
        i6 = i5;
        int i11 = i4;
        byteBuffer2 = byteBuffer;
        i7 = i11;
        chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel2;
        chunkedTransferEncodingKt$writeChunk$1.f168129m = null;
        chunkedTransferEncodingKt$writeChunk$1.f168130n = i6;
        chunkedTransferEncodingKt$writeChunk$1.f168134r = 3;
        if (byteWriteChannel2.mo148426M(byteBuffer2, i3, i7, chunkedTransferEncodingKt$writeChunk$1) == objF) {
            return objF;
        }
        byteWriteChannel3 = byteWriteChannel2;
        bArr = f168106b;
        chunkedTransferEncodingKt$writeChunk$1.f168128l = byteWriteChannel3;
        chunkedTransferEncodingKt$writeChunk$1.f168130n = i6;
        chunkedTransferEncodingKt$writeChunk$1.f168134r = 4;
        if (ByteWriteChannelKt.m148624b(byteWriteChannel3, bArr, chunkedTransferEncodingKt$writeChunk$1) == objF) {
            return objF;
        }
        byteWriteChannel3.flush();
        return Boxing.m151437e(i6);
    }
}
