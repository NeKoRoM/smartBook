package io.ktor.utils.p391io;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\bf\u0018\u0000 T2\u00020\u0001:\u0001UJ+\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH¦@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\bJ\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001cH¦@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001aJ\u0013\u0010\u001f\u001a\u00020\u001eH¦@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001aJ\u0013\u0010!\u001a\u00020 H¦@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001aJ\u0013\u0010#\u001a\u00020\"H¦@ø\u0001\u0000¢\u0006\u0004\b#\u0010\u001aJ.\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010$2\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0002\b'H'¢\u0006\u0004\b)\u0010*JB\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010$2'\u0010(\u001a#\b\u0001\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000-\u0012\u0006\u0012\u0004\u0018\u00010\u00010+¢\u0006\u0002\b'H§@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J1\u00104\u001a\u000203\"\f\b\u0000\u0010\n*\u000600j\u0002`12\u0006\u00102\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u001d\u0010$\u001a\u0004\u0018\u0001062\u0006\u0010\u0016\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0014J1\u00109\u001a\u00020\u000f2\b\b\u0002\u00107\u001a\u00020\u00042\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0%H¦@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u0002032\b\u0010<\u001a\u0004\u0018\u00010;H&¢\u0006\u0004\b=\u0010>J\u001b\u0010@\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0004\b@\u0010\u0018JG\u0010D\u001a\u00020\u00152\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\u00152\b\b\u0002\u0010\u0005\u001a\u00020\u00152\b\b\u0002\u00107\u001a\u00020\u00152\b\b\u0002\u0010?\u001a\u00020\u0015H¦@ø\u0001\u0001ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0016\u0010P\u001a\u0004\u0018\u00010;8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006V"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "", "dst", "", "offset", "length", "F", "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "A", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "z", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "v", "size", "Lio/ktor/utils/io/core/ByteReadPacket;", CampaignEx.JSON_KEY_AD_Q, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "B", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "", "I", "", "w", "", "C", "", "u", "R", "Lkotlin/Function1;", "Lio/ktor/utils/io/LookAheadSession;", "Lkotlin/ExtensionFunctionType;", "visitor", "y", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "Lkotlin/coroutines/Continuation;", "s", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "", "D", "(Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "min", "consumer", "N", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "m", "(Ljava/lang/Throwable;)Z", AppLovinMediationProvider.MAX, "r", "Lio/ktor/utils/io/bits/Memory;", "destination", "destinationOffset", "x", "(Ljava/nio/ByteBuffer;JJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "()I", "availableForRead", "U", "()Z", "isClosedForRead", "o", "isClosedForWrite", C13832nb.f102296q, "()Ljava/lang/Throwable;", "closedCause", "O", "()J", "totalBytesRead", "a", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface ByteReadChannel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f169957a;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/ByteReadChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "a", "()Lio/ktor/utils/io/ByteReadChannel;", "Empty", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f169957a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Lazy Empty = LazyKt.m150666b(new Function0<ByteChannel>() { // from class: io.ktor.utils.io.ByteReadChannel$Companion$Empty$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ByteChannel invoke() {
                ByteChannel byteChannelM148489c = ByteChannelKt.m148489c(false, 1, null);
                ByteWriteChannelKt.m148623a(byteChannelM148489c);
                return byteChannelM148489c;
            }
        });

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ByteReadChannel m148605a() {
            return (ByteReadChannel) Empty.getValue();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m148607a(ByteReadChannel byteReadChannel, long j3, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readRemaining");
            }
            if ((i3 & 1) != 0) {
                j3 = Long.MAX_VALUE;
            }
            return byteReadChannel.mo148413B(j3, continuation);
        }
    }

    /* JADX INFO: renamed from: A */
    Object mo148412A(ChunkBuffer chunkBuffer, Continuation continuation);

    /* JADX INFO: renamed from: B */
    Object mo148413B(long j3, Continuation continuation);

    /* JADX INFO: renamed from: C */
    Object mo148414C(Continuation continuation);

    /* JADX INFO: renamed from: D */
    Object mo148415D(Appendable appendable, int i3, Continuation continuation);

    /* JADX INFO: renamed from: F */
    Object mo148417F(byte[] bArr, int i3, int i4, Continuation continuation);

    /* JADX INFO: renamed from: G */
    Object mo148418G(Continuation continuation);

    /* JADX INFO: renamed from: I */
    Object mo148420I(Continuation continuation);

    /* JADX INFO: renamed from: N */
    Object mo148428N(int i3, Function1 function1, Continuation continuation);

    /* JADX INFO: renamed from: O */
    long mo148430O();

    /* JADX INFO: renamed from: R */
    Object mo148434R(int i3, Continuation continuation);

    /* JADX INFO: renamed from: U */
    boolean mo148439U();

    /* JADX INFO: renamed from: m */
    boolean mo148462m(Throwable cause);

    /* JADX INFO: renamed from: n */
    Throwable mo148463n();

    /* JADX INFO: renamed from: o */
    boolean mo148464o();

    /* JADX INFO: renamed from: p */
    int mo148465p();

    /* JADX INFO: renamed from: q */
    Object mo148466q(int i3, Continuation continuation);

    /* JADX INFO: renamed from: r */
    Object mo148467r(long j3, Continuation continuation);

    /* JADX INFO: renamed from: s */
    Object mo148469s(Function2 function2, Continuation continuation);

    /* JADX INFO: renamed from: t */
    Object mo148471t(Continuation continuation);

    /* JADX INFO: renamed from: u */
    Object mo148472u(Continuation continuation);

    /* JADX INFO: renamed from: v */
    Object mo148473v(byte[] bArr, int i3, int i4, Continuation continuation);

    /* JADX INFO: renamed from: w */
    Object mo148474w(Continuation continuation);

    /* JADX INFO: renamed from: x */
    Object mo148475x(ByteBuffer byteBuffer, long j3, long j4, long j5, long j6, Continuation continuation);

    /* JADX INFO: renamed from: y */
    Object mo148476y(Function1 visitor);

    /* JADX INFO: renamed from: z */
    Object mo148477z(ByteBuffer byteBuffer, Continuation continuation);
}
