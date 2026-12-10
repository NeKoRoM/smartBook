package io.ktor.network.selector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 +*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\t2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\t2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0014\u0010!\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R.\u0010$\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R\u0011\u0010,\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b+\u0010\u0019¨\u0006/"}, m150671d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "", "E", "", "capacity", "<init>", "(I)V", "index", "element", "Lio/ktor/network/selector/Core;", "e", "(ILjava/lang/Object;)Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "oldHead", "newHead", "j", "(II)Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "", "g", "()J", "state", "c", "(J)Lio/ktor/network/selector/LockFreeMPSCQueueCore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "a", "(Ljava/lang/Object;)I", "i", "()Ljava/lang/Object;", "h", "()Lio/ktor/network/selector/LockFreeMPSCQueueCore;", "I", "mask", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/atomicfu/AtomicRef;", "_next", "Lkotlinx/atomicfu/AtomicLong;", "Lkotlinx/atomicfu/AtomicLong;", "_state", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "array", "f", "isEmpty", "Companion", "Placeholder", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class LockFreeMPSCQueueCore<E> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final Object f168414g = new Object() { // from class: io.ktor.network.selector.LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1
        public String toString() {
            return "REMOVE_FROZEN";
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int mask;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef _next = AtomicFU.m158223g(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicLong _state = AtomicFU.m158221e(0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicReferenceArray array;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0011¨\u0006\""}, m150671d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Companion;", "", "<init>", "()V", "", "other", "h", "(JJ)J", "", "newHead", "f", "(JI)J", "newTail", "g", "e", "(J)I", "ADD_CLOSED", "I", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "CLOSED_MASK", "J", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "REMOVE_FROZEN", "Ljava/lang/Object;", "TAIL_MASK", "TAIL_SHIFT", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final int m147565e(long j3) {
            return (j3 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final long m147566f(long j3, int i3) {
            return m147568h(j3, 1073741823L) | ((long) i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final long m147567g(long j3, int i3) {
            return m147568h(j3, 1152921503533105152L) | (((long) i3) << 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final long m147568h(long j3, long j4) {
            return j3 & (~j4);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueueCore$Placeholder;", "", "", "index", "<init>", "(I)V", "a", "I", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class Placeholder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int index;

        public Placeholder(int i3) {
            this.index = i3;
        }
    }

    public LockFreeMPSCQueueCore(int i3) {
        this.capacity = i3;
        int i4 = i3 - 1;
        this.mask = i4;
        this.array = new AtomicReferenceArray(i3);
        if (i4 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i3 & i4) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private final LockFreeMPSCQueueCore m147551b(long state) {
        LockFreeMPSCQueueCore lockFreeMPSCQueueCore = new LockFreeMPSCQueueCore(this.capacity * 2);
        int i3 = (int) (1073741823 & state);
        int i4 = (int) ((1152921503533105152L & state) >> 30);
        while (true) {
            int i5 = this.mask;
            if ((i3 & i5) == (i4 & i5)) {
                lockFreeMPSCQueueCore._state.m158236d(INSTANCE.m147568h(state, 1152921504606846976L));
                return lockFreeMPSCQueueCore;
            }
            AtomicReferenceArray atomicReferenceArray = lockFreeMPSCQueueCore.array;
            int i6 = lockFreeMPSCQueueCore.mask & i3;
            Object placeholder = this.array.get(i5 & i3);
            if (placeholder == null) {
                placeholder = new Placeholder(i3);
            }
            atomicReferenceArray.set(i6, placeholder);
            i3++;
        }
    }

    /* JADX INFO: renamed from: c */
    private final LockFreeMPSCQueueCore m147552c(long state) {
        AtomicRef atomicRef = this._next;
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) atomicRef.getValue();
            if (lockFreeMPSCQueueCore != null) {
                return lockFreeMPSCQueueCore;
            }
            this._next.m158237a(null, m147551b(state));
        }
    }

    /* JADX INFO: renamed from: e */
    private final LockFreeMPSCQueueCore m147553e(int index, Object element) {
        Object obj = this.array.get(this.mask & index);
        if (!(obj instanceof Placeholder) || ((Placeholder) obj).index != index) {
            return null;
        }
        this.array.set(index & this.mask, element);
        return this;
    }

    /* JADX INFO: renamed from: g */
    private final long m147554g() {
        long value;
        long j3;
        AtomicLong atomicLong = this._state;
        do {
            value = atomicLong.getValue();
            if ((value & 1152921504606846976L) != 0) {
                return value;
            }
            j3 = 1152921504606846976L | value;
        } while (!atomicLong.m158234b(value, j3));
        return j3;
    }

    /* JADX INFO: renamed from: j */
    private final LockFreeMPSCQueueCore m147555j(int oldHead, int newHead) {
        long value;
        int i3;
        AtomicLong atomicLong = this._state;
        do {
            value = atomicLong.getValue();
            i3 = (int) (1073741823 & value);
            if (i3 != oldHead) {
                throw new IllegalStateException("This queue can have only one consumer");
            }
            if ((1152921504606846976L & value) != 0) {
                return m147559h();
            }
        } while (!this._state.m158234b(value, INSTANCE.m147566f(value, newHead)));
        this.array.set(this.mask & i3, null);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m147556a(Object element) {
        long value;
        int i3;
        Intrinsics.m151744j(element, "element");
        AtomicLong atomicLong = this._state;
        do {
            value = atomicLong.getValue();
            if ((3458764513820540928L & value) != 0) {
                return INSTANCE.m147565e(value);
            }
            int i4 = (int) (1073741823 & value);
            i3 = (int) ((1152921503533105152L & value) >> 30);
            int i5 = this.mask;
            if (((i3 + 2) & i5) == (i4 & i5)) {
                return 1;
            }
        } while (!this._state.m158234b(value, INSTANCE.m147567g(value, (i3 + 1) & 1073741823)));
        this.array.set(this.mask & i3, element);
        LockFreeMPSCQueueCore lockFreeMPSCQueueCoreM147553e = this;
        while ((lockFreeMPSCQueueCoreM147553e._state.getValue() & 1152921504606846976L) != 0 && (lockFreeMPSCQueueCoreM147553e = lockFreeMPSCQueueCoreM147553e.m147559h().m147553e(i3, element)) != null) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m147557d() {
        long value;
        AtomicLong atomicLong = this._state;
        do {
            value = atomicLong.getValue();
            if ((value & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & value) != 0) {
                return false;
            }
        } while (!atomicLong.m158234b(value, 2305843009213693952L | value));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m147558f() {
        long value = this._state.getValue();
        return ((int) (1073741823 & value)) == ((int) ((value & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: h */
    public final LockFreeMPSCQueueCore m147559h() {
        return m147552c(m147554g());
    }

    /* JADX INFO: renamed from: i */
    public final Object m147560i() {
        Object obj;
        long value = this._state.getValue();
        if ((1152921504606846976L & value) != 0) {
            return f168414g;
        }
        int i3 = (int) (1073741823 & value);
        int i4 = (int) ((1152921503533105152L & value) >> 30);
        int i5 = this.mask;
        if ((i4 & i5) == (i3 & i5) || (obj = this.array.get(i5 & i3)) == null || (obj instanceof Placeholder)) {
            return null;
        }
        int i6 = (i3 + 1) & 1073741823;
        if (this._state.m158234b(value, INSTANCE.m147566f(value, i6))) {
            this.array.set(this.mask & i3, null);
            return obj;
        }
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreM147555j = this;
        do {
            lockFreeMPSCQueueCoreM147555j = lockFreeMPSCQueueCoreM147555j.m147555j(i3, i6);
        } while (lockFreeMPSCQueueCoreM147555j != null);
        return obj;
    }
}
