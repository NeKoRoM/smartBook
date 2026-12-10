package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1864a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.InternalCoroutinesApi;

/* JADX INFO: loaded from: classes3.dex */
@InternalCoroutinesApi
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, m150671d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Removed;", "s", "()Lkotlinx/coroutines/internal/Removed;", "Lkotlinx/coroutines/internal/Node;", "current", "h", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "next", "", "i", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "g", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "node", "", "e", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "", "permissionsBitmask", "c", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;I)Z", "forbiddenElementsBit", "f", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", CampaignEx.JSON_KEY_AD_Q, "()Z", "r", "", "toString", "()Ljava/lang/String;", TtmlNode.TAG_P, "isRemoved", "j", "()Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "nextNode", "l", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182249b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182250c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182251d = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: g */
    private final LockFreeLinkedListNode m159442g() {
        Object obj;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) f182250c.get(this);
            LockFreeLinkedListNode lockFreeLinkedListNode2 = lockFreeLinkedListNode;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    obj = f182249b.get(lockFreeLinkedListNode2);
                    if (obj == this) {
                        if (lockFreeLinkedListNode != lockFreeLinkedListNode2 && !AbstractC1864a.m23946a(f182250c, this, lockFreeLinkedListNode, lockFreeLinkedListNode2)) {
                            break;
                        }
                        return lockFreeLinkedListNode2;
                    }
                    if (mo159441p()) {
                        return null;
                    }
                    if (!(obj instanceof Removed)) {
                        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode2;
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) obj;
                    } else {
                        if (lockFreeLinkedListNode3 != null) {
                            break;
                        }
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) f182250c.get(lockFreeLinkedListNode2);
                    }
                }
                if (!AbstractC1864a.m23946a(f182249b, lockFreeLinkedListNode3, lockFreeLinkedListNode2, ((Removed) obj).ref)) {
                    break;
                }
                lockFreeLinkedListNode2 = lockFreeLinkedListNode3;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private final LockFreeLinkedListNode m159443h(LockFreeLinkedListNode current) {
        while (current.mo159441p()) {
            current = (LockFreeLinkedListNode) f182250c.get(current);
        }
        return current;
    }

    /* JADX INFO: renamed from: i */
    private final void m159444i(LockFreeLinkedListNode next) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182250c;
        do {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) atomicReferenceFieldUpdater.get(next);
            if (m159453j() != next) {
                return;
            }
        } while (!AbstractC1864a.m23946a(f182250c, next, lockFreeLinkedListNode, this));
        if (mo159441p()) {
            next.m159442g();
        }
    }

    /* JADX INFO: renamed from: s */
    private final Removed m159448s() {
        Removed removed = (Removed) f182251d.get(this);
        if (removed != null) {
            return removed;
        }
        Removed removed2 = new Removed(this);
        f182251d.set(this, removed2);
        return removed2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m159449c(LockFreeLinkedListNode node, int permissionsBitmask) {
        LockFreeLinkedListNode lockFreeLinkedListNodeM159455l;
        do {
            lockFreeLinkedListNodeM159455l = m159455l();
            if (lockFreeLinkedListNodeM159455l instanceof ListClosed) {
                return (((ListClosed) lockFreeLinkedListNodeM159455l).forbiddenElementsBitmask & permissionsBitmask) == 0 && lockFreeLinkedListNodeM159455l.m159449c(node, permissionsBitmask);
            }
        } while (!lockFreeLinkedListNodeM159455l.m159450d(node, this));
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m159450d(LockFreeLinkedListNode node, LockFreeLinkedListNode next) {
        f182250c.set(node, this);
        f182249b.set(node, next);
        if (!AbstractC1864a.m23946a(f182249b, this, next, node)) {
            return false;
        }
        node.m159444i(next);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m159451e(LockFreeLinkedListNode node) {
        f182250c.set(node, this);
        f182249b.set(node, this);
        while (m159453j() == this) {
            if (AbstractC1864a.m23946a(f182249b, this, this, node)) {
                node.m159444i(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m159452f(int forbiddenElementsBit) {
        m159449c(new ListClosed(forbiddenElementsBit), forbiddenElementsBit);
    }

    /* JADX INFO: renamed from: j */
    public final Object m159453j() {
        return f182249b.get(this);
    }

    /* JADX INFO: renamed from: k */
    public final LockFreeLinkedListNode m159454k() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object objM159453j = m159453j();
        Removed removed = objM159453j instanceof Removed ? (Removed) objM159453j : null;
        if (removed != null && (lockFreeLinkedListNode = removed.ref) != null) {
            return lockFreeLinkedListNode;
        }
        Intrinsics.m151742h(objM159453j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (LockFreeLinkedListNode) objM159453j;
    }

    /* JADX INFO: renamed from: l */
    public final LockFreeLinkedListNode m159455l() {
        LockFreeLinkedListNode lockFreeLinkedListNodeM159442g = m159442g();
        return lockFreeLinkedListNodeM159442g == null ? m159443h((LockFreeLinkedListNode) f182250c.get(this)) : lockFreeLinkedListNodeM159442g;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo159441p() {
        return m159453j() instanceof Removed;
    }

    /* JADX INFO: renamed from: q */
    public boolean m159456q() {
        return m159457r() == null;
    }

    /* JADX INFO: renamed from: r */
    public final LockFreeLinkedListNode m159457r() {
        Object objM159453j;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objM159453j = m159453j();
            if (objM159453j instanceof Removed) {
                return ((Removed) objM159453j).ref;
            }
            if (objM159453j == this) {
                return (LockFreeLinkedListNode) objM159453j;
            }
            Intrinsics.m151742h(objM159453j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objM159453j;
        } while (!AbstractC1864a.m23946a(f182249b, this, objM159453j, lockFreeLinkedListNode.m159448s()));
        lockFreeLinkedListNode.m159442g();
        return null;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return DebugStringsKt.m158420a(this.receiver);
            }
        } + '@' + DebugStringsKt.m158421b(this);
    }
}
