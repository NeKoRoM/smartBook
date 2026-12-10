package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1864a;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000eR\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, m150671d2 = {"Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "N", "", "prev", "<init>", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)V", "value", "", "o", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "m", "()Z", C13832nb.f102296q, "g", "()Ljava/lang/Object;", "nextOrClosed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "aliveSegmentLeft", "e", "aliveSegmentRight", "f", "next", "l", "isTail", "h", CampaignEx.JSON_KEY_AD_K, "isRemoved", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>> {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182221b = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182222c = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public ConcurrentLinkedListNode(ConcurrentLinkedListNode concurrentLinkedListNode) {
        this._prev$volatile = concurrentLinkedListNode;
    }

    /* JADX INFO: renamed from: d */
    private final ConcurrentLinkedListNode m159378d() {
        ConcurrentLinkedListNode concurrentLinkedListNodeM159385h = m159385h();
        while (concurrentLinkedListNodeM159385h != null && concurrentLinkedListNodeM159385h.mo159386k()) {
            concurrentLinkedListNodeM159385h = (ConcurrentLinkedListNode) f182222c.get(concurrentLinkedListNodeM159385h);
        }
        return concurrentLinkedListNodeM159385h;
    }

    /* JADX INFO: renamed from: e */
    private final ConcurrentLinkedListNode m159379e() {
        ConcurrentLinkedListNode concurrentLinkedListNodeM159384f;
        ConcurrentLinkedListNode concurrentLinkedListNodeM159384f2 = m159384f();
        Intrinsics.m151741g(concurrentLinkedListNodeM159384f2);
        while (concurrentLinkedListNodeM159384f2.mo159386k() && (concurrentLinkedListNodeM159384f = concurrentLinkedListNodeM159384f2.m159384f()) != null) {
            concurrentLinkedListNodeM159384f2 = concurrentLinkedListNodeM159384f;
        }
        return concurrentLinkedListNodeM159384f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Object m159380g() {
        return f182221b.get(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m159383b() {
        f182222c.set(this, null);
    }

    /* JADX INFO: renamed from: f */
    public final ConcurrentLinkedListNode m159384f() {
        Object objM159380g = m159380g();
        if (objM159380g == ConcurrentLinkedListKt.f182220a) {
            return null;
        }
        return (ConcurrentLinkedListNode) objM159380g;
    }

    /* JADX INFO: renamed from: h */
    public final ConcurrentLinkedListNode m159385h() {
        return (ConcurrentLinkedListNode) f182222c.get(this);
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo159386k();

    /* JADX INFO: renamed from: l */
    public final boolean m159387l() {
        return m159384f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m159388m() {
        return AbstractC1864a.m23946a(f182221b, this, null, ConcurrentLinkedListKt.f182220a);
    }

    /* JADX INFO: renamed from: n */
    public final void m159389n() {
        Object obj;
        if (m159387l()) {
            return;
        }
        while (true) {
            ConcurrentLinkedListNode concurrentLinkedListNodeM159378d = m159378d();
            ConcurrentLinkedListNode concurrentLinkedListNodeM159379e = m159379e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182222c;
            do {
                obj = atomicReferenceFieldUpdater.get(concurrentLinkedListNodeM159379e);
            } while (!AbstractC1864a.m23946a(atomicReferenceFieldUpdater, concurrentLinkedListNodeM159379e, obj, ((ConcurrentLinkedListNode) obj) == null ? null : concurrentLinkedListNodeM159378d));
            if (concurrentLinkedListNodeM159378d != null) {
                f182221b.set(concurrentLinkedListNodeM159378d, concurrentLinkedListNodeM159379e);
            }
            if (!concurrentLinkedListNodeM159379e.mo159386k() || concurrentLinkedListNodeM159379e.m159387l()) {
                if (concurrentLinkedListNodeM159378d == null || !concurrentLinkedListNodeM159378d.mo159386k()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m159390o(ConcurrentLinkedListNode value) {
        return AbstractC1864a.m23946a(f182221b, this, null, value);
    }
}
