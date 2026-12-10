package io.ktor.network.sockets;

import com.json.InterfaceC13347c3;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.LookAheadSuspendSession;
import io.ktor.utils.p391io.ReaderScope;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SocketChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", m151441f = "CIOWriter.kt", m151442l = {86}, m151443m = "invokeSuspend")
final class CIOWriterKt$attachForWritingDirectImpl$1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f168478l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f168479m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Selectable f168480n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannel f168481o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WritableByteChannel f168482p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SocketOptions.TCPClientSocketOptions f168483q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ SelectorManager f168484r;

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/LookAheadSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1$1", m151441f = "CIOWriter.kt", m151442l = {99, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "invokeSuspend")
    static final class C247291 extends SuspendLambda implements Function2<LookAheadSuspendSession, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f168485l;

        /* JADX INFO: renamed from: m */
        Object f168486m;

        /* JADX INFO: renamed from: n */
        Object f168487n;

        /* JADX INFO: renamed from: o */
        Object f168488o;

        /* JADX INFO: renamed from: p */
        Object f168489p;

        /* JADX INFO: renamed from: q */
        Object f168490q;

        /* JADX INFO: renamed from: r */
        Object f168491r;

        /* JADX INFO: renamed from: s */
        int f168492s;

        /* JADX INFO: renamed from: t */
        private /* synthetic */ Object f168493t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ SocketOptions.TCPClientSocketOptions f168494u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ ReaderScope f168495v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ ByteChannel f168496w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ WritableByteChannel f168497x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ Selectable f168498y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ SelectorManager f168499z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C247291(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ReaderScope readerScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, Continuation continuation) {
            super(2, continuation);
            this.f168494u = tCPClientSocketOptions;
            this.f168495v = readerScope;
            this.f168496w = byteChannel;
            this.f168497x = writableByteChannel;
            this.f168498y = selectable;
            this.f168499z = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C247291 c247291 = new C247291(this.f168494u, this.f168495v, this.f168496w, this.f168497x, this.f168498y, this.f168499z, continuation);
            c247291.f168493t = obj;
            return c247291;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LookAheadSuspendSession lookAheadSuspendSession, Continuation continuation) {
            return ((C247291) create(lookAheadSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
        /* JADX WARN: Code duplicated, block: B:44:0x011e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x0125  */
        /* JADX WARN: Code duplicated, block: B:49:0x0129  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ae -> B:35:0x00da). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00cf -> B:24:0x00a9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0127 -> B:40:0x00f9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x013e -> B:56:0x015e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x015b -> B:56:0x015e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1.C247291.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOWriterKt$attachForWritingDirectImpl$1(Selectable selectable, ByteChannel byteChannel, WritableByteChannel writableByteChannel, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, SelectorManager selectorManager, Continuation continuation) {
        super(2, continuation);
        this.f168480n = selectable;
        this.f168481o = byteChannel;
        this.f168482p = writableByteChannel;
        this.f168483q = tCPClientSocketOptions;
        this.f168484r = selectorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CIOWriterKt$attachForWritingDirectImpl$1 cIOWriterKt$attachForWritingDirectImpl$1 = new CIOWriterKt$attachForWritingDirectImpl$1(this.f168480n, this.f168481o, this.f168482p, this.f168483q, this.f168484r, continuation);
        cIOWriterKt$attachForWritingDirectImpl$1.f168479m = obj;
        return cIOWriterKt$attachForWritingDirectImpl$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((CIOWriterKt$attachForWritingDirectImpl$1) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168478l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ReaderScope readerScope = (ReaderScope) this.f168479m;
                this.f168480n.mo147576e0(SelectInterest.WRITE, false);
                ByteChannel byteChannel = this.f168481o;
                C247291 c247291 = new C247291(this.f168483q, readerScope, byteChannel, this.f168482p, this.f168480n, this.f168484r, null);
                this.f168478l = 1;
                if (byteChannel.mo148469s(c247291, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f168480n.mo147576e0(SelectInterest.WRITE, false);
            if (this.f168482p instanceof SocketChannel) {
                try {
                    if (JavaSocketOptionsKt.m147655b()) {
                        ((SocketChannel) this.f168482p).shutdownOutput();
                    } else {
                        ((SocketChannel) this.f168482p).socket().shutdownOutput();
                    }
                } catch (ClosedChannelException unused) {
                }
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f168480n.mo147576e0(SelectInterest.WRITE, false);
            if (this.f168482p instanceof SocketChannel) {
                try {
                    if (JavaSocketOptionsKt.m147655b()) {
                        ((SocketChannel) this.f168482p).shutdownOutput();
                    } else {
                        ((SocketChannel) this.f168482p).socket().shutdownOutput();
                    }
                } catch (ClosedChannelException unused2) {
                }
            }
            throw th;
        }
    }
}
