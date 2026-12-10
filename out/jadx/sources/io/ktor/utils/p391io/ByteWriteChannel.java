package io.ktor.utils.p391io;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.ByteReadPacket;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u000eH¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u000eH¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J<\u0010\u001a\u001a\u00020\u00072'\u0010\u0019\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015¢\u0006\u0002\b\u0018H§@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH¦@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H¦@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&H¦@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H¦@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H&¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u000204H¦@ø\u0001\u0000¢\u0006\u0004\b5\u00106J1\u0010;\u001a\u00020\u00072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0004H¦@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010.8&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006D"}, m150671d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "", "", "src", "", "offset", "length", "", "K", "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "g", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "Lkotlin/Function1;", "block", "j", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lio/ktor/utils/io/WriterSuspendSession;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "visitor", "H", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "i", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", "J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "s", "h", "(SLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "E", "(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "f", "(Ljava/lang/Throwable;)Z", "flush", "()V", "Lio/ktor/utils/io/core/Buffer;", "Q", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/bits/Memory;", "memory", "startIndex", "endIndex", "M", "(Ljava/nio/ByteBuffer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()Z", "isClosedForWrite", "autoFlush", C13832nb.f102296q, "()Ljava/lang/Throwable;", "closedCause", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface ByteWriteChannel {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m148622a(ByteWriteChannel byteWriteChannel, int i3, Function1 function1, Continuation continuation, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
            }
            if ((i4 & 1) != 0) {
                i3 = 1;
            }
            return byteWriteChannel.mo148457j(i3, function1, continuation);
        }
    }

    /* JADX INFO: renamed from: E */
    Object mo148416E(byte b3, Continuation continuation);

    /* JADX INFO: renamed from: H */
    Object mo148419H(Function2 function2, Continuation continuation);

    /* JADX INFO: renamed from: J */
    Object mo148421J(long j3, Continuation continuation);

    /* JADX INFO: renamed from: K */
    Object mo148423K(byte[] bArr, int i3, int i4, Continuation continuation);

    /* JADX INFO: renamed from: M */
    Object mo148426M(ByteBuffer byteBuffer, int i3, int i4, Continuation continuation);

    /* JADX INFO: renamed from: Q */
    Object mo148433Q(Buffer buffer, Continuation continuation);

    /* JADX INFO: renamed from: S */
    Object mo148435S(int i3, Continuation continuation);

    /* JADX INFO: renamed from: f */
    boolean mo148451f(Throwable cause);

    void flush();

    /* JADX INFO: renamed from: g */
    Object mo148452g(ByteBuffer byteBuffer, Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo148453h(short s2, Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo148455i(ByteReadPacket byteReadPacket, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo148457j(int i3, Function1 function1, Continuation continuation);

    /* JADX INFO: renamed from: k */
    Object mo148459k(Function1 function1, Continuation continuation);

    /* JADX INFO: renamed from: l */
    boolean mo148461l();

    /* JADX INFO: renamed from: n */
    Throwable mo148463n();

    /* JADX INFO: renamed from: o */
    boolean mo148464o();
}
