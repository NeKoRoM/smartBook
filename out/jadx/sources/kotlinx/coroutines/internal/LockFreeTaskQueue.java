package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1864a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138\u0002X\u0082\u0004¨\u0006\u0016"}, m150671d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "element", "a", "(Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "_cur", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class LockFreeTaskQueue<E> {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182252a = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public LockFreeTaskQueue(boolean z2) {
        this._cur$volatile = new LockFreeTaskQueueCore(8, z2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m159459a(Object element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182252a;
        while (true) {
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) atomicReferenceFieldUpdater.get(this);
            int iM159471a = lockFreeTaskQueueCore.m159471a(element);
            if (iM159471a == 0) {
                return true;
            }
            if (iM159471a == 1) {
                AbstractC1864a.m23946a(f182252a, this, lockFreeTaskQueueCore, lockFreeTaskQueueCore.m159475l());
            } else if (iM159471a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m159460b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182252a;
        while (true) {
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) atomicReferenceFieldUpdater.get(this);
            if (lockFreeTaskQueueCore.m159472d()) {
                return;
            } else {
                AbstractC1864a.m23946a(f182252a, this, lockFreeTaskQueueCore, lockFreeTaskQueueCore.m159475l());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m159461c() {
        return ((LockFreeTaskQueueCore) f182252a.get(this)).m159473g();
    }

    /* JADX INFO: renamed from: e */
    public final Object m159462e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182252a;
        while (true) {
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) atomicReferenceFieldUpdater.get(this);
            Object objM159476m = lockFreeTaskQueueCore.m159476m();
            if (objM159476m != LockFreeTaskQueueCore.f182256h) {
                return objM159476m;
            }
            AbstractC1864a.m23946a(f182252a, this, lockFreeTaskQueueCore, lockFreeTaskQueueCore.m159475l());
        }
    }
}
