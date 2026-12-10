package io.ktor.network.sockets;

import com.json.InterfaceC13347c3;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.WriterScope;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", m151441f = "CIOReader.kt", m151442l = {96, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 96, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "invokeSuspend")
final class CIOReaderKt$attachForReadingDirectImpl$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168441l;

    /* JADX INFO: renamed from: m */
    Object f168442m;

    /* JADX INFO: renamed from: n */
    Object f168443n;

    /* JADX INFO: renamed from: o */
    Object f168444o;

    /* JADX INFO: renamed from: p */
    Object f168445p;

    /* JADX INFO: renamed from: q */
    int f168446q;

    /* JADX INFO: renamed from: r */
    private /* synthetic */ Object f168447r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Selectable f168448s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ SocketOptions.TCPClientSocketOptions f168449t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ByteChannel f168450u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ ReadableByteChannel f168451v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ SelectorManager f168452w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOReaderKt$attachForReadingDirectImpl$1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation continuation) {
        super(2, continuation);
        this.f168448s = selectable;
        this.f168449t = tCPClientSocketOptions;
        this.f168450u = byteChannel;
        this.f168451v = readableByteChannel;
        this.f168452w = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CIOReaderKt$attachForReadingDirectImpl$1 cIOReaderKt$attachForReadingDirectImpl$1 = new CIOReaderKt$attachForReadingDirectImpl$1(this.f168448s, this.f168449t, this.f168450u, this.f168451v, this.f168452w, continuation);
        cIOReaderKt$attachForReadingDirectImpl$1.f168447r = obj;
        return cIOReaderKt$attachForReadingDirectImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((CIOReaderKt$attachForReadingDirectImpl$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012c A[Catch: all -> 0x0086, PHI: r1 r4 r5 r6 r7
      0x012c: PHI (r1v15 io.ktor.network.selector.SelectorManager) = (r1v13 io.ktor.network.selector.SelectorManager), (r1v16 io.ktor.network.selector.SelectorManager) binds: [B:56:0x015a, B:48:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r4v15 io.ktor.network.selector.Selectable) = (r4v13 io.ktor.network.selector.Selectable), (r4v16 io.ktor.network.selector.Selectable) binds: [B:56:0x015a, B:48:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r5v16 java.nio.channels.ReadableByteChannel) = (r5v14 java.nio.channels.ReadableByteChannel), (r5v17 java.nio.channels.ReadableByteChannel) binds: [B:56:0x015a, B:48:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r6v14 io.ktor.utils.io.ByteChannel) = (r6v12 io.ktor.utils.io.ByteChannel), (r6v15 io.ktor.utils.io.ByteChannel) binds: [B:56:0x015a, B:48:0x0129] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r7v15 io.ktor.network.util.Timeout) = (r7v13 io.ktor.network.util.Timeout), (r7v16 io.ktor.network.util.Timeout) binds: [B:56:0x015a, B:48:0x0129] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0086, blocks: (B:77:0x01be, B:37:0x00f3, B:39:0x00fb, B:41:0x0105, B:44:0x011b, B:46:0x0123, B:48:0x0129, B:49:0x012c, B:52:0x0140, B:55:0x0154, B:58:0x015d, B:81:0x01ca, B:82:0x01cd, B:84:0x01d5, B:93:0x01fc, B:78:0x01c4, B:79:0x01c7, B:18:0x0081, B:23:0x009d, B:26:0x00b6, B:29:0x00c2, B:31:0x00ce, B:34:0x00da, B:7:0x002b, B:74:0x01b4, B:68:0x0188, B:71:0x019e, B:76:0x01bc, B:59:0x0160, B:63:0x0177, B:65:0x017f, B:67:0x0185, B:12:0x004b, B:15:0x0068), top: B:103:0x0008, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0153 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0123 -> B:37:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0127 -> B:37:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x015a -> B:49:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x015c -> B:37:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x017f -> B:76:0x01bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0183 -> B:76:0x01bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01b1 -> B:74:0x01b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
