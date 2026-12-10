package io.ktor.network.tls;

import com.json.C13864o6;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/network/tls/TLSRecord;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake$input$1", m151441f = "TLSClientHandshake.kt", m151442l = {C13864o6.f102389f, 88}, m151443m = "invokeSuspend")
final class TLSClientHandshake$input$1 extends SuspendLambda implements Function2<ProducerScope<? super TLSRecord>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168808l;

    /* JADX INFO: renamed from: m */
    int f168809m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f168810n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteReadChannel f168811o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TLSClientHandshake f168812p;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f168813a;

        static {
            int[] iArr = new int[TLSRecordType.values().length];
            try {
                iArr[TLSRecordType.Alert.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TLSRecordType.ChangeCipherSpec.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f168813a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$input$1(ByteReadChannel byteReadChannel, TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(2, continuation);
        this.f168811o = byteReadChannel;
        this.f168812p = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TLSClientHandshake$input$1 tLSClientHandshake$input$1 = new TLSClientHandshake$input$1(this.f168811o, this.f168812p, continuation);
        tLSClientHandshake$input$1.f168810n = obj;
        return tLSClientHandshake$input$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((TLSClientHandshake$input$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004a A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090 A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TRY_LEAVE, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[Catch: all -> 0x0019, ClosedReceiveChannelException -> 0x0113, TRY_ENTER, TRY_LEAVE, TryCatch #3 {ClosedReceiveChannelException -> 0x0113, all -> 0x0019, blocks: (B:7:0x0015, B:17:0x0037, B:20:0x0046, B:22:0x004a, B:23:0x0054, B:26:0x0068, B:30:0x0088, B:33:0x0090, B:34:0x00ab, B:35:0x00ac, B:36:0x00b3, B:37:0x00b4, B:39:0x00cc, B:42:0x00d8, B:14:0x002a), top: B:56:0x0009 }] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0100: INVOKE (r0 I:kotlinx.coroutines.channels.SendChannel) = (r5 I:kotlinx.coroutines.channels.ProducerScope) INTERFACE call: kotlinx.coroutines.channels.ProducerScope.y():kotlinx.coroutines.channels.SendChannel A[Catch: all -> 0x0111, MD:():kotlinx.coroutines.channels.SendChannel (m), TRY_ENTER], block:B:44:0x0100 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0113: INVOKE (r15 I:kotlinx.coroutines.channels.SendChannel) = (r5 I:kotlinx.coroutines.channels.ProducerScope) INTERFACE call: kotlinx.coroutines.channels.ProducerScope.y():kotlinx.coroutines.channels.SendChannel A[Catch: all -> 0x0111, MD:():kotlinx.coroutines.channels.SendChannel (m), TRY_ENTER], block:B:48:0x0113 */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlinx.coroutines.channels.ProducerScope] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.channels.ProducerScope] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0083 -> B:17:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x008e -> B:17:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:30:0x0088
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.tls.TLSClientHandshake$input$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
