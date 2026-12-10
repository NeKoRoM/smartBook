package io.ktor.utils.p391io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b&\u0018\u0000 \f*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001+B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H$¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)¨\u0006,"}, m150671d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/pool/ObjectPool;", "", "capacity", "<init>", "(I)V", C13467f5.f100128o, "", "i", "(Ljava/lang/Object;)Z", "h", "()Ljava/lang/Object;", "index", "", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", "j", "(Ljava/lang/Object;)V", "c", "E1", "J0", "dispose", "()V", "I", "getCapacity", "", "top", "J", "maxIndex", "shift", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "f", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", C13748d.f101437j, "", "[I", "next", "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class DefaultPool<T> implements ObjectPool<T> {

    /* JADX INFO: renamed from: i */
    private static final AtomicLongFieldUpdater f170339i;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int maxIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int shift;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicReferenceArray instances;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int[] next;
    private volatile long top;

    static {
        AtomicLongFieldUpdater atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, new MutablePropertyReference1Impl() { // from class: io.ktor.utils.io.pool.DefaultPool$Companion$Top$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((DefaultPool) obj).top);
            }
        }.getName());
        Intrinsics.m151743i(atomicLongFieldUpdaterNewUpdater, "newUpdater(Owner::class.java, p.name)");
        f170339i = atomicLongFieldUpdaterNewUpdater;
    }

    public DefaultPool(int i3) {
        this.capacity = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException(("capacity should be positive but it is " + i3).toString());
        }
        if (i3 > 536870911) {
            throw new IllegalArgumentException(("capacity should be less or equal to 536870911 but it is " + i3).toString());
        }
        int iHighestOneBit = Integer.highestOneBit((i3 * 4) - 1) * 2;
        this.maxIndex = iHighestOneBit;
        this.shift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        this.instances = new AtomicReferenceArray(iHighestOneBit + 1);
        this.next = new int[iHighestOneBit + 1];
    }

    /* JADX INFO: renamed from: d */
    private final int m149183d() {
        long j3;
        long j4;
        int i3;
        do {
            j3 = this.top;
            if (j3 == 0) {
                return 0;
            }
            j4 = ((j3 >> 32) & 4294967295L) + 1;
            i3 = (int) (4294967295L & j3);
            if (i3 == 0) {
                return 0;
            }
        } while (!f170339i.compareAndSet(this, j3, (j4 << 32) | ((long) this.next[i3])));
        return i3;
    }

    /* JADX INFO: renamed from: g */
    private final void m149184g(int index) {
        long j3;
        if (index <= 0) {
            throw new IllegalArgumentException("index should be positive");
        }
        do {
            j3 = this.top;
            this.next[index] = (int) (4294967295L & j3);
        } while (!f170339i.compareAndSet(this, j3, ((((j3 >> 32) & 4294967295L) + 1) << 32) | ((long) index)));
    }

    /* JADX INFO: renamed from: h */
    private final Object m149185h() {
        int iM149183d = m149183d();
        if (iM149183d == 0) {
            return null;
        }
        return this.instances.getAndSet(iM149183d, null);
    }

    /* JADX INFO: renamed from: i */
    private final boolean m149186i(Object instance) {
        int iIdentityHashCode = ((System.identityHashCode(instance) * (-1640531527)) >>> this.shift) + 1;
        for (int i3 = 0; i3 < 8; i3++) {
            if (AbstractC24756a.m149191a(this.instances, iIdentityHashCode, null, instance)) {
                m149184g(iIdentityHashCode);
                return true;
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = this.maxIndex;
            }
        }
        return false;
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    /* JADX INFO: renamed from: E1 */
    public final Object mo147450E1() {
        Object objMo146818b;
        Object objM149185h = m149185h();
        return (objM149185h == null || (objMo146818b = mo146818b(objM149185h)) == null) ? mo146819e() : objMo146818b;
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    /* JADX INFO: renamed from: J0 */
    public final void mo148996J0(Object instance) {
        Intrinsics.m151744j(instance, "instance");
        mo148016j(instance);
        if (m149186i(instance)) {
            return;
        }
        mo148845c(instance);
    }

    /* JADX INFO: renamed from: b */
    protected Object mo146818b(Object instance) {
        Intrinsics.m151744j(instance, "instance");
        return instance;
    }

    /* JADX INFO: renamed from: c */
    protected void mo148845c(Object instance) {
        Intrinsics.m151744j(instance, "instance");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.m149190a(this);
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    public final void dispose() {
        while (true) {
            Object objM149185h = m149185h();
            if (objM149185h == null) {
                return;
            } else {
                mo148845c(objM149185h);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract Object mo146819e();

    /* JADX INFO: renamed from: j */
    protected void mo148016j(Object instance) {
        Intrinsics.m151744j(instance, "instance");
    }
}
