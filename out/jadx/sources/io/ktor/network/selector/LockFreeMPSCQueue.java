package io.ktor.network.selector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0011\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueue;", "", "E", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "element", "", "a", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicRef;", "Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "Lio/ktor/network/selector/Core;", "Lkotlinx/atomicfu/AtomicRef;", "_cur", "c", "()Z", "isEmpty", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LockFreeMPSCQueue<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AtomicRef _cur = AtomicFU.m158223g(new LockFreeMPSCQueueCore(8));

    /* JADX INFO: renamed from: a */
    public final boolean m147547a(Object element) {
        Intrinsics.m151744j(element, "element");
        AtomicRef atomicRef = this._cur;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) atomicRef.getValue();
            int iM147556a = lockFreeMPSCQueueCore.m147556a(element);
            if (iM147556a == 0) {
                return true;
            }
            if (iM147556a == 1) {
                this._cur.m158237a(lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.m147559h());
            } else if (iM147556a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m147548b() {
        AtomicRef atomicRef = this._cur;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) atomicRef.getValue();
            if (lockFreeMPSCQueueCore.m147557d()) {
                return;
            } else {
                this._cur.m158237a(lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.m147559h());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m147549c() {
        return ((LockFreeMPSCQueueCore) this._cur.getValue()).m147558f();
    }

    /* JADX INFO: renamed from: d */
    public final Object m147550d() {
        AtomicRef atomicRef = this._cur;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) atomicRef.getValue();
            Object objM147560i = lockFreeMPSCQueueCore.m147560i();
            if (objM147560i != LockFreeMPSCQueueCore.f168414g) {
                return objM147560i;
            }
            this._cur.m158237a(lockFreeMPSCQueueCore, lockFreeMPSCQueueCore.m147559h());
        }
    }
}
