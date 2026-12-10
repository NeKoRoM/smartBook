package io.ktor.network.sockets;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", m151441f = "CIOReader.kt", m151442l = {44, 44, IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
final class CIOReaderKt$attachForReadingImpl$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: A */
    final /* synthetic */ SelectorManager f168455A;

    /* JADX INFO: renamed from: l */
    Object f168456l;

    /* JADX INFO: renamed from: m */
    Object f168457m;

    /* JADX INFO: renamed from: n */
    Object f168458n;

    /* JADX INFO: renamed from: o */
    Object f168459o;

    /* JADX INFO: renamed from: p */
    Object f168460p;

    /* JADX INFO: renamed from: q */
    Object f168461q;

    /* JADX INFO: renamed from: r */
    Object f168462r;

    /* JADX INFO: renamed from: s */
    int f168463s;

    /* JADX INFO: renamed from: t */
    private /* synthetic */ Object f168464t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ SocketOptions.TCPClientSocketOptions f168465u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ ByteChannel f168466v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ Selectable f168467w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ ByteBuffer f168468x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ ObjectPool f168469y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ ReadableByteChannel f168470z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOReaderKt$attachForReadingImpl$1(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation continuation) {
        super(2, continuation);
        this.f168465u = tCPClientSocketOptions;
        this.f168466v = byteChannel;
        this.f168467w = selectable;
        this.f168468x = byteBuffer;
        this.f168469y = objectPool;
        this.f168470z = readableByteChannel;
        this.f168455A = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CIOReaderKt$attachForReadingImpl$1 cIOReaderKt$attachForReadingImpl$1 = new CIOReaderKt$attachForReadingImpl$1(this.f168465u, this.f168466v, this.f168467w, this.f168468x, this.f168469y, this.f168470z, this.f168455A, continuation);
        cIOReaderKt$attachForReadingImpl$1.f168464t = obj;
        return cIOReaderKt$attachForReadingImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((CIOReaderKt$attachForReadingImpl$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f7 A[Catch: all -> 0x004d, PHI: r2 r7 r8 r9 r10 r11 r12 r13
      0x00f7: PHI (r2v22 io.ktor.network.selector.SelectorManager) = (r2v19 io.ktor.network.selector.SelectorManager), (r2v29 io.ktor.network.selector.SelectorManager) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r7v3 io.ktor.network.selector.Selectable) = (r7v2 io.ktor.network.selector.Selectable), (r7v12 io.ktor.network.selector.Selectable) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r8v3 io.ktor.utils.io.ByteChannel) = (r8v2 io.ktor.utils.io.ByteChannel), (r8v10 io.ktor.utils.io.ByteChannel) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r9v2 java.nio.ByteBuffer) = (r9v1 java.nio.ByteBuffer), (r9v6 java.nio.ByteBuffer) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r10v1 java.nio.channels.ReadableByteChannel) = (r10v0 java.nio.channels.ReadableByteChannel), (r10v5 java.nio.channels.ReadableByteChannel) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r11v4 io.ktor.network.util.Timeout) = (r11v2 io.ktor.network.util.Timeout), (r11v9 io.ktor.network.util.Timeout) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r12v2 kotlin.jvm.internal.Ref$IntRef) = (r12v1 kotlin.jvm.internal.Ref$IntRef), (r12v6 kotlin.jvm.internal.Ref$IntRef) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r13v2 io.ktor.network.util.Timeout) = (r13v1 io.ktor.network.util.Timeout), (r13v7 io.ktor.network.util.Timeout) binds: [B:49:0x0122, B:42:0x00ef] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x004d, blocks: (B:43:0x00f7, B:45:0x00ff, B:48:0x0120, B:50:0x0124, B:15:0x0048), top: B:80:0x0048, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:43:0x00f7, B:45:0x00ff, B:48:0x0120, B:50:0x0124, B:15:0x0048), top: B:80:0x0048, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0124 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:43:0x00f7, B:45:0x00ff, B:48:0x0120, B:50:0x0124, B:15:0x0048), top: B:80:0x0048, outer: #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e8 -> B:33:0x00bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0122 -> B:43:0x00f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x018a -> B:68:0x018d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
