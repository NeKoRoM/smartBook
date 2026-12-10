package io.ktor.utils.p391io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00028\u0000H$¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H$¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0005R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lio/ktor/utils/io/pool/SingleInstancePool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/pool/ObjectPool;", "<init>", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", C13467f5.f100128o, "", "a", "(Ljava/lang/Object;)V", "E1", "J0", "dispose", "Lkotlinx/atomicfu/AtomicInt;", "Lkotlinx/atomicfu/AtomicInt;", "borrowed", "Lkotlinx/atomicfu/AtomicBoolean;", "c", "Lkotlinx/atomicfu/AtomicBoolean;", "disposed", "Lkotlinx/atomicfu/AtomicRef;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/atomicfu/AtomicRef;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class SingleInstancePool<T> implements ObjectPool<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicInt borrowed = AtomicFU.m158219c(0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicBoolean disposed = AtomicFU.m158217a(false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicRef instance = AtomicFU.m158223g(null);

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    /* JADX INFO: renamed from: E1 */
    public final Object mo147450E1() {
        int value;
        AtomicInt atomicInt = this.borrowed;
        do {
            value = atomicInt.getValue();
            if (value != 0) {
                throw new IllegalStateException("Instance is already consumed");
            }
        } while (!atomicInt.m158226b(value, 1));
        Object objMo148958b = mo148958b();
        this.instance.m158240d(objMo148958b);
        return objMo148958b;
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    /* JADX INFO: renamed from: J0 */
    public final void mo148996J0(Object instance) {
        Intrinsics.m151744j(instance, "instance");
        if (this.instance.getValue() != instance) {
            if (this.instance.getValue() == null && this.borrowed.getValue() != 0) {
                throw new IllegalStateException("Already recycled or an irrelevant instance tried to be recycled");
            }
            throw new IllegalStateException("Unable to recycle irrelevant instance");
        }
        this.instance.m158240d(null);
        if (!this.disposed.m158214a(false, true)) {
            throw new IllegalStateException("An instance is already disposed");
        }
        mo148957a(instance);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo148957a(Object instance);

    /* JADX INFO: renamed from: b */
    protected abstract Object mo148958b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.m149190a(this);
    }

    @Override // io.ktor.utils.p391io.pool.ObjectPool
    public final void dispose() {
        Object value;
        if (!this.disposed.m158214a(false, true) || (value = this.instance.getValue()) == null) {
            return;
        }
        this.instance.m158240d(null);
        mo148957a(value);
    }
}
