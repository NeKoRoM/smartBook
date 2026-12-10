package io.ktor.network.sockets;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ReaderScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingImpl$1", m151441f = "CIOWriter.kt", m151442l = {C24020c9.f164484K, IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
final class CIOWriterKt$attachForWritingImpl$1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168502l;

    /* JADX INFO: renamed from: m */
    Object f168503m;

    /* JADX INFO: renamed from: n */
    Object f168504n;

    /* JADX INFO: renamed from: o */
    Object f168505o;

    /* JADX INFO: renamed from: p */
    Object f168506p;

    /* JADX INFO: renamed from: q */
    Object f168507q;

    /* JADX INFO: renamed from: r */
    int f168508r;

    /* JADX INFO: renamed from: s */
    private /* synthetic */ Object f168509s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ SocketOptions.TCPClientSocketOptions f168510t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ByteBuffer f168511u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ ByteChannel f168512v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ Selectable f168513w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ ObjectPool f168514x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ WritableByteChannel f168515y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ SelectorManager f168516z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOWriterKt$attachForWritingImpl$1(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteBuffer byteBuffer, ByteChannel byteChannel, Selectable selectable, ObjectPool objectPool, WritableByteChannel writableByteChannel, SelectorManager selectorManager, Continuation continuation) {
        super(2, continuation);
        this.f168510t = tCPClientSocketOptions;
        this.f168511u = byteBuffer;
        this.f168512v = byteChannel;
        this.f168513w = selectable;
        this.f168514x = objectPool;
        this.f168515y = writableByteChannel;
        this.f168516z = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CIOWriterKt$attachForWritingImpl$1 cIOWriterKt$attachForWritingImpl$1 = new CIOWriterKt$attachForWritingImpl$1(this.f168510t, this.f168511u, this.f168512v, this.f168513w, this.f168514x, this.f168515y, this.f168516z, continuation);
        cIOWriterKt$attachForWritingImpl$1.f168509s = obj;
        return cIOWriterKt$attachForWritingImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((CIOWriterKt$attachForWritingImpl$1) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fe A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:73:0x0185, B:74:0x0189, B:46:0x00f6, B:30:0x009a, B:33:0x00ba, B:36:0x00c5, B:45:0x00f1, B:48:0x00fe, B:51:0x011a, B:53:0x0122, B:56:0x013e, B:58:0x0144, B:61:0x014a, B:75:0x0193, B:76:0x0196, B:15:0x0058, B:20:0x0064, B:23:0x0072, B:25:0x0076, B:28:0x0082, B:8:0x0030, B:68:0x0179, B:70:0x017f, B:63:0x0155, B:65:0x015d, B:72:0x0183), top: B:91:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:73:0x0185, B:74:0x0189, B:46:0x00f6, B:30:0x009a, B:33:0x00ba, B:36:0x00c5, B:45:0x00f1, B:48:0x00fe, B:51:0x011a, B:53:0x0122, B:56:0x013e, B:58:0x0144, B:61:0x014a, B:75:0x0193, B:76:0x0196, B:15:0x0058, B:20:0x0064, B:23:0x0072, B:25:0x0076, B:28:0x0082, B:8:0x0030, B:68:0x0179, B:70:0x017f, B:63:0x0155, B:65:0x015d, B:72:0x0183), top: B:91:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0144 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:73:0x0185, B:74:0x0189, B:46:0x00f6, B:30:0x009a, B:33:0x00ba, B:36:0x00c5, B:45:0x00f1, B:48:0x00fe, B:51:0x011a, B:53:0x0122, B:56:0x013e, B:58:0x0144, B:61:0x014a, B:75:0x0193, B:76:0x0196, B:15:0x0058, B:20:0x0064, B:23:0x0072, B:25:0x0076, B:28:0x0082, B:8:0x0030, B:68:0x0179, B:70:0x017f, B:63:0x0155, B:65:0x015d, B:72:0x0183), top: B:91:0x000c, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00f1 -> B:46:0x00f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0146 -> B:51:0x011a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x015b -> B:68:0x0179). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0176 -> B:68:0x0179). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt$attachForWritingImpl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
