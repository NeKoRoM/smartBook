package io.ktor.utils.p391io.core.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.DefaultAllocator;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.BufferFactoryKt;
import io.ktor.utils.p391io.pool.NoPoolImpl;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 32\u00020\u0001:\u00014B,\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0014R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010'\u001a\u0004\u0018\u00010\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000eR(\u0010.\u001a\u0004\u0018\u00010\u00002\b\u0010+\u001a\u0004\u0018\u00010\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\fR\u0011\u00102\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, m150671d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Lio/ktor/utils/io/core/Buffer;", "Lio/ktor/utils/io/bits/Memory;", "memory", "origin", "Lio/ktor/utils/io/pool/ObjectPool;", "parentPool", "<init>", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "chunk", "", "A", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "B", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "C", "pool", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lio/ktor/utils/io/pool/ObjectPool;)V", "J", "()V", "z", "K", "", "H", "()Z", "r", "h", "Lio/ktor/utils/io/pool/ObjectPool;", "getParentPool$ktor_io", "()Lio/ktor/utils/io/pool/ObjectPool;", "Lkotlinx/atomicfu/AtomicRef;", "i", "Lkotlinx/atomicfu/AtomicRef;", "nextRef", "Lkotlinx/atomicfu/AtomicInt;", "j", "Lkotlinx/atomicfu/AtomicInt;", "refCount", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "E", "newValue", "D", "I", "next", "", "F", "()I", "referenceCount", "l", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ChunkBuffer extends Buffer {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    private static final ObjectPool f170148m = new ObjectPool<ChunkBuffer>() { // from class: io.ktor.utils.io.core.internal.ChunkBuffer$Companion$Pool$1
        @Override // io.ktor.utils.p391io.pool.ObjectPool
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChunkBuffer mo147450E1() {
            return (ChunkBuffer) BufferFactoryKt.m148781a().mo147450E1();
        }

        @Override // io.ktor.utils.p391io.pool.ObjectPool
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo148996J0(ChunkBuffer instance) {
            Intrinsics.m151744j(instance, "instance");
            BufferFactoryKt.m148781a().mo148996J0(instance);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ObjectPool.DefaultImpls.m149190a(this);
        }

        @Override // io.ktor.utils.p391io.pool.ObjectPool
        public void dispose() {
            BufferFactoryKt.m148781a().dispose();
        }
    };

    /* JADX INFO: renamed from: n */
    private static final ObjectPool f170149n;

    /* JADX INFO: renamed from: o */
    private static final ChunkBuffer f170150o;

    /* JADX INFO: renamed from: p */
    private static final ObjectPool f170151p;

    /* JADX INFO: renamed from: q */
    private static final ObjectPool f170152q;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ObjectPool parentPool;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AtomicRef nextRef;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final AtomicInt refCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ChunkBuffer origin;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/core/internal/ChunkBuffer$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "Pool", "Lio/ktor/utils/io/pool/ObjectPool;", "c", "()Lio/ktor/utils/io/pool/ObjectPool;", "EmptyPool", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Empty", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "a", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ChunkBuffer m148993a() {
            return ChunkBuffer.f170150o;
        }

        /* JADX INFO: renamed from: b */
        public final ObjectPool m148994b() {
            return ChunkBuffer.f170149n;
        }

        /* JADX INFO: renamed from: c */
        public final ObjectPool m148995c() {
            return ChunkBuffer.f170148m;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ObjectPool<ChunkBuffer> objectPool = new ObjectPool<ChunkBuffer>() { // from class: io.ktor.utils.io.core.internal.ChunkBuffer$Companion$EmptyPool$1
            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChunkBuffer mo147450E1() {
                return ChunkBuffer.INSTANCE.m148993a();
            }

            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo148996J0(ChunkBuffer instance) {
                Intrinsics.m151744j(instance, "instance");
                if (instance != ChunkBuffer.INSTANCE.m148993a()) {
                    throw new IllegalArgumentException("Only ChunkBuffer.Empty instance could be recycled.");
                }
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ObjectPool.DefaultImpls.m149190a(this);
            }

            @Override // io.ktor.utils.p391io.pool.ObjectPool
            public void dispose() {
            }
        };
        f170149n = objectPool;
        f170150o = new ChunkBuffer(Memory.INSTANCE.m148720a(), 0 == true ? 1 : 0, objectPool, 0 == true ? 1 : 0);
        f170151p = new NoPoolImpl<ChunkBuffer>() { // from class: io.ktor.utils.io.core.internal.ChunkBuffer$Companion$NoPool$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChunkBuffer mo147450E1() {
                return new ChunkBuffer(DefaultAllocator.f170091a.mo148707b(4096), null, this, 0 == true ? 1 : 0);
            }

            @Override // io.ktor.utils.p391io.pool.NoPoolImpl, io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo148996J0(ChunkBuffer instance) {
                Intrinsics.m151744j(instance, "instance");
                DefaultAllocator.f170091a.mo148706a(instance.getMemory());
            }
        };
        f170152q = new NoPoolImpl<ChunkBuffer>() { // from class: io.ktor.utils.io.core.internal.ChunkBuffer$Companion$NoPoolManuallyManaged$1
            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChunkBuffer mo147450E1() {
                throw new UnsupportedOperationException("This pool doesn't support borrow");
            }

            @Override // io.ktor.utils.p391io.pool.NoPoolImpl, io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo148996J0(ChunkBuffer instance) {
                Intrinsics.m151744j(instance, "instance");
            }
        };
    }

    private ChunkBuffer(ByteBuffer byteBuffer, ChunkBuffer chunkBuffer, ObjectPool objectPool) {
        super(byteBuffer, null);
        this.parentPool = objectPool;
        if (chunkBuffer == this) {
            throw new IllegalArgumentException("A chunk couldn't be a view of itself.");
        }
        this.nextRef = AtomicFU.m158223g(null);
        this.refCount = AtomicFU.m158219c(1);
        this.origin = chunkBuffer;
    }

    public /* synthetic */ ChunkBuffer(ByteBuffer byteBuffer, ChunkBuffer chunkBuffer, ObjectPool objectPool, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, chunkBuffer, objectPool);
    }

    /* JADX INFO: renamed from: A */
    private final void m148978A(ChunkBuffer chunk) {
        if (!this.nextRef.m158237a(null, chunk)) {
            throw new IllegalStateException("This chunk has already a next chunk.");
        }
    }

    /* JADX INFO: renamed from: B */
    public final ChunkBuffer m148982B() {
        return (ChunkBuffer) this.nextRef.m158238b(null);
    }

    /* JADX INFO: renamed from: C */
    public ChunkBuffer m148983C() {
        ChunkBuffer chunkBuffer = this.origin;
        if (chunkBuffer == null) {
            chunkBuffer = this;
        }
        chunkBuffer.m148992z();
        ChunkBuffer chunkBuffer2 = new ChunkBuffer(getMemory(), chunkBuffer, this.parentPool, null);
        m148759e(chunkBuffer2);
        return chunkBuffer2;
    }

    /* JADX INFO: renamed from: D */
    public final ChunkBuffer m148984D() {
        return (ChunkBuffer) this.nextRef.getValue();
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final ChunkBuffer getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: F */
    public final int m148986F() {
        return this.refCount.getValue();
    }

    /* JADX INFO: renamed from: G */
    public void m148987G(ObjectPool pool) {
        Intrinsics.m151744j(pool, "pool");
        if (m148988H()) {
            ChunkBuffer chunkBuffer = this.origin;
            if (chunkBuffer != null) {
                m148990J();
                chunkBuffer.m148987G(pool);
            } else {
                ObjectPool objectPool = this.parentPool;
                if (objectPool != null) {
                    pool = objectPool;
                }
                pool.mo148996J0(this);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m148988H() {
        int value;
        int i3;
        AtomicInt atomicInt = this.refCount;
        do {
            value = atomicInt.getValue();
            if (value <= 0) {
                throw new IllegalStateException("Unable to release: it is already released.");
            }
            i3 = value - 1;
        } while (!atomicInt.m158226b(value, i3));
        return i3 == 0;
    }

    /* JADX INFO: renamed from: I */
    public final void m148989I(ChunkBuffer chunkBuffer) {
        if (chunkBuffer == null) {
            m148982B();
        } else {
            m148978A(chunkBuffer);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m148990J() {
        if (!this.refCount.m158226b(0, -1)) {
            throw new IllegalStateException("Unable to unlink: buffer is in use.");
        }
        m148982B();
        this.origin = null;
    }

    /* JADX INFO: renamed from: K */
    public final void m148991K() {
        int value;
        AtomicInt atomicInt = this.refCount;
        do {
            value = atomicInt.getValue();
            if (value < 0) {
                throw new IllegalStateException("This instance is already disposed and couldn't be borrowed.");
            }
            if (value > 0) {
                throw new IllegalStateException("This instance is already in use but somehow appeared in the pool.");
            }
        } while (!atomicInt.m158226b(value, 1));
    }

    @Override // io.ktor.utils.p391io.core.Buffer
    /* JADX INFO: renamed from: r */
    public final void mo148772r() {
        if (this.origin != null) {
            throw new IllegalArgumentException("Unable to reset buffer with origin");
        }
        super.mo148772r();
        this.nextRef.m158240d(null);
    }

    /* JADX INFO: renamed from: z */
    public final void m148992z() {
        int value;
        AtomicInt atomicInt = this.refCount;
        do {
            value = atomicInt.getValue();
            if (value <= 0) {
                throw new IllegalStateException("Unable to acquire chunk: it is already released.");
            }
        } while (!atomicInt.m158226b(value, value + 1));
    }
}
