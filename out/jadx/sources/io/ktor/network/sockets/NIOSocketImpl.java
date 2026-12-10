package io.ktor.network.sockets;

import androidx.compose.animation.core.AbstractC0565k;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.network.selector.SelectableBase;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ByteWriteChannelKt;
import io.ktor.utils.p391io.ReaderJob;
import io.ktor.utils.p391io.WriterJob;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.channels.ByteChannel;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u000e\b\u0000\u0010\u0003 \u0001*\u00020\u0001*\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u0006B3\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u001a\u001a\u00028\u0001\"\b\b\u0001\u0010\u0012*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00152\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010#\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u0015¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020\u0015¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001fH\u0016¢\u0006\u0004\b,\u0010!J\u000f\u0010-\u001a\u00020\u001fH\u0016¢\u0006\u0004\b-\u0010!R\u001a\u0010\u0007\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\b6\u00107R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00108R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010:R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001a\u0010F\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010I\u001a\u00020G*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010HR*\u0010M\u001a\u0004\u0018\u00010\u001c*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\bK\u0010L\u001a\u0004\bB\u0010JR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, m150671d2 = {"Lio/ktor/network/sockets/NIOSocketImpl;", "Ljava/nio/channels/ByteChannel;", "Ljava/nio/channels/SelectableChannel;", "S", "Lio/ktor/network/sockets/ReadWriteSocket;", "Lio/ktor/network/selector/SelectableBase;", "Lkotlinx/coroutines/CoroutineScope;", "channel", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "<init>", "(Ljava/nio/channels/SelectableChannel;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)V", "Lkotlinx/coroutines/Job;", "J", "", "name", "Lio/ktor/utils/io/ByteChannel;", "Ljava/util/concurrent/atomic/AtomicReference;", "ref", "Lkotlin/Function0;", "producer", "i", "(Ljava/lang/String;Lio/ktor/utils/io/ByteChannel;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/Job;", "", "g", "()Ljava/lang/Throwable;", "", "j", "()V", "e1", "e2", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lio/ktor/utils/io/WriterJob;", "c", "(Lio/ktor/utils/io/ByteChannel;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ReaderJob;", "a", "(Lio/ktor/utils/io/ByteChannel;)Lio/ktor/utils/io/ReaderJob;", "dispose", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Ljava/nio/channels/SelectableChannel;", "y", "()Ljava/nio/channels/SelectableChannel;", "h", "Lio/ktor/network/selector/SelectorManager;", CampaignEx.JSON_KEY_AD_Q, "()Lio/ktor/network/selector/SelectorManager;", "Lio/ktor/utils/io/pool/ObjectPool;", TtmlNode.TAG_P, "()Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closeFlag", "l", "Ljava/util/concurrent/atomic/AtomicReference;", "readerJob", "m", "writerJob", "Lkotlinx/coroutines/CompletableJob;", C13832nb.f102296q, "Lkotlinx/coroutines/CompletableJob;", "r", "()Lkotlinx/coroutines/CompletableJob;", "socketContext", "", "(Ljava/util/concurrent/atomic/AtomicReference;)Z", "completedOrNotStarted", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;", "getException$annotations", "(Ljava/util/concurrent/atomic/AtomicReference;)V", "exception", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class NIOSocketImpl<S extends SelectableChannel & ByteChannel> extends SelectableBase implements ReadWriteSocket, CoroutineScope {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SelectableChannel channel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SelectorManager selector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ObjectPool pool;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SocketOptions.TCPClientSocketOptions socketOptions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AtomicBoolean closeFlag;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AtomicReference readerJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final AtomicReference writerJob;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final CompletableJob socketContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIOSocketImpl(SelectableChannel channel, SelectorManager selector, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        super(channel);
        Intrinsics.m151744j(channel, "channel");
        Intrinsics.m151744j(selector, "selector");
        this.channel = channel;
        this.selector = selector;
        this.pool = objectPool;
        this.socketOptions = tCPClientSocketOptions;
        this.closeFlag = new AtomicBoolean();
        this.readerJob = new AtomicReference();
        this.writerJob = new AtomicReference();
        this.socketContext = JobKt__JobKt.m158541b(null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    private final Throwable m147659g() {
        try {
            ((ByteChannel) getChannel()).close();
            super.close();
            this.selector.mo147533T(this);
            return null;
        } catch (Throwable th) {
            this.selector.mo147533T(this);
            return th;
        }
    }

    /* JADX INFO: renamed from: i */
    private final Job m147660i(String name, io.ktor.utils.p391io.ByteChannel channel, AtomicReference ref, Function0 producer) throws ClosedChannelException {
        if (this.closeFlag.get()) {
            ClosedChannelException closedChannelException = new ClosedChannelException();
            channel.mo148451f(closedChannelException);
            throw closedChannelException;
        }
        Job job = (Job) producer.invoke();
        if (!AbstractC0565k.m3758a(ref, null, job)) {
            IllegalStateException illegalStateException = new IllegalStateException(name + " channel has already been set");
            Job.DefaultImpls.m158513a(job, null, 1, null);
            throw illegalStateException;
        }
        if (!this.closeFlag.get()) {
            channel.mo148425L(job);
            job.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.network.sockets.NIOSocketImpl$attachFor$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                    this.f168577g.m147661j();
                }
            });
            return job;
        }
        ClosedChannelException closedChannelException2 = new ClosedChannelException();
        Job.DefaultImpls.m158513a(job, null, 1, null);
        channel.mo148451f(closedChannelException2);
        throw closedChannelException2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m147661j() {
        if (this.closeFlag.get() && m147663m(this.readerJob) && m147663m(this.writerJob)) {
            Throwable thM147664n = m147664n(this.readerJob);
            Throwable thM147664n2 = m147664n(this.writerJob);
            Throwable thM147662k = m147662k(m147662k(thM147664n, thM147664n2), m147659g());
            if (thM147662k == null) {
                mo147597I0().mo158363b();
            } else {
                mo147597I0().mo158364e(thM147662k);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private final Throwable m147662k(Throwable e3, Throwable e4) {
        if (e3 == null) {
            return e4;
        }
        if (e4 == null || e3 == e4) {
            return e3;
        }
        ExceptionsKt.m150662a(e3, e4);
        return e3;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m147663m(AtomicReference atomicReference) {
        Job job = (Job) atomicReference.get();
        return job == null || job.mo148634n();
    }

    /* JADX INFO: renamed from: n */
    private final Throwable m147664n(AtomicReference atomicReference) {
        CancellationException cancellationExceptionMo148633i0;
        Job job = (Job) atomicReference.get();
        if (job == null) {
            return null;
        }
        if (!job.isCancelled()) {
            job = null;
        }
        if (job == null || (cancellationExceptionMo148633i0 = job.mo148633i0()) == null) {
            return null;
        }
        return cancellationExceptionMo148633i0.getCause();
    }

    @Override // io.ktor.network.sockets.AWritable
    /* JADX INFO: renamed from: a */
    public final ReaderJob mo147599a(final io.ktor.utils.p391io.ByteChannel channel) {
        Intrinsics.m151744j(channel, "channel");
        return (ReaderJob) m147660i("writing", channel, this.readerJob, new Function0<ReaderJob>() { // from class: io.ktor.network.sockets.NIOSocketImpl$attachForWriting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ReaderJob invoke() {
                NIOSocketImpl nIOSocketImpl = this.f168580g;
                io.ktor.utils.p391io.ByteChannel byteChannel = channel;
                WritableByteChannel writableByteChannel = (WritableByteChannel) nIOSocketImpl.getChannel();
                NIOSocketImpl nIOSocketImpl2 = this.f168580g;
                return CIOWriterKt.m147612a(nIOSocketImpl, byteChannel, writableByteChannel, nIOSocketImpl2, nIOSocketImpl2.getSelector(), this.f168580g.socketOptions);
            }
        });
    }

    @Override // io.ktor.network.sockets.AReadable
    /* JADX INFO: renamed from: c */
    public final WriterJob mo147596c(final io.ktor.utils.p391io.ByteChannel channel) {
        Intrinsics.m151744j(channel, "channel");
        return (WriterJob) m147660i("reading", channel, this.writerJob, new Function0<WriterJob>() { // from class: io.ktor.network.sockets.NIOSocketImpl$attachForReading$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WriterJob invoke() {
                if (this.f168578g.getPool() != null) {
                    NIOSocketImpl nIOSocketImpl = this.f168578g;
                    io.ktor.utils.p391io.ByteChannel byteChannel = channel;
                    ReadableByteChannel readableByteChannel = (ReadableByteChannel) nIOSocketImpl.getChannel();
                    NIOSocketImpl nIOSocketImpl2 = this.f168578g;
                    return CIOReaderKt.m147606d(nIOSocketImpl, byteChannel, readableByteChannel, nIOSocketImpl2, nIOSocketImpl2.getSelector(), this.f168578g.getPool(), this.f168578g.socketOptions);
                }
                NIOSocketImpl nIOSocketImpl3 = this.f168578g;
                io.ktor.utils.p391io.ByteChannel byteChannel2 = channel;
                ReadableByteChannel readableByteChannel2 = (ReadableByteChannel) nIOSocketImpl3.getChannel();
                NIOSocketImpl nIOSocketImpl4 = this.f168578g;
                return CIOReaderKt.m147605c(nIOSocketImpl3, byteChannel2, readableByteChannel2, nIOSocketImpl4, nIOSocketImpl4.getSelector(), this.f168578g.socketOptions);
            }
        });
    }

    @Override // io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ByteWriteChannel byteWriteChannelMo148638y;
        if (this.closeFlag.compareAndSet(false, true)) {
            ReaderJob readerJob = (ReaderJob) this.readerJob.get();
            if (readerJob != null && (byteWriteChannelMo148638y = readerJob.mo148638y()) != null) {
                ByteWriteChannelKt.m148623a(byteWriteChannelMo148638y);
            }
            WriterJob writerJob = (WriterJob) this.writerJob.get();
            if (writerJob != null) {
                Job.DefaultImpls.m158513a(writerJob, null, 1, null);
            }
            m147661j();
        }
    }

    @Override // io.ktor.network.selector.SelectableBase, kotlinx.coroutines.DisposableHandle
    public void dispose() {
        close();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return mo147597I0();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ObjectPool getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final SelectorManager getSelector() {
        return this.selector;
    }

    @Override // io.ktor.network.sockets.ASocket
    /* JADX INFO: renamed from: r, reason: from getter and merged with bridge method [inline-methods] */
    public CompletableJob getSocketContext() {
        return this.socketContext;
    }

    @Override // io.ktor.network.selector.SelectableBase, io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: y, reason: from getter */
    public SelectableChannel getChannel() {
        return this.channel;
    }
}
