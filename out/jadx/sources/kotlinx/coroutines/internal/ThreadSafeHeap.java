package kotlinx.coroutines.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* JADX INFO: loaded from: classes5.dex */
@InternalCoroutinesApi
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR$\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\fR\u0011\u0010'\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, m150671d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "", "i", "", "m", "(I)V", "l", "", "g", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "j", C13832nb.f102296q, "(II)V", "f", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "node", "", "h", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "index", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "a", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "value", "c", "()I", CampaignEx.JSON_KEY_AD_K, "size", "e", "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182290b = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    private ThreadSafeHeapNode[] a;

    /* JADX INFO: renamed from: g */
    private final ThreadSafeHeapNode[] m159539g() {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        if (threadSafeHeapNodeArr == null) {
            ThreadSafeHeapNode[] threadSafeHeapNodeArr2 = new ThreadSafeHeapNode[4];
            this.a = threadSafeHeapNodeArr2;
            return threadSafeHeapNodeArr2;
        }
        if (m159546c() < threadSafeHeapNodeArr.length) {
            return threadSafeHeapNodeArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(threadSafeHeapNodeArr, m159546c() * 2);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
        ThreadSafeHeapNode[] threadSafeHeapNodeArr3 = (ThreadSafeHeapNode[]) objArrCopyOf;
        this.a = threadSafeHeapNodeArr3;
        return threadSafeHeapNodeArr3;
    }

    /* JADX INFO: renamed from: k */
    private final void m159540k(int i3) {
        f182290b.set(this, i3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: l */
    private final void m159541l(int i3) {
        while (true) {
            int i4 = i3 * 2;
            int i5 = i4 + 1;
            if (i5 >= m159546c()) {
                return;
            }
            ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
            Intrinsics.m151741g(threadSafeHeapNodeArr);
            int i6 = i4 + 2;
            if (i6 < m159546c()) {
                ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[i6];
                Intrinsics.m151741g(threadSafeHeapNode);
                ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i5];
                Intrinsics.m151741g(threadSafeHeapNode2);
                if (((Comparable) threadSafeHeapNode).compareTo(threadSafeHeapNode2) >= 0) {
                    i6 = i5;
                }
            } else {
                i6 = i5;
            }
            ThreadSafeHeapNode threadSafeHeapNode3 = threadSafeHeapNodeArr[i3];
            Intrinsics.m151741g(threadSafeHeapNode3);
            ThreadSafeHeapNode threadSafeHeapNode4 = threadSafeHeapNodeArr[i6];
            Intrinsics.m151741g(threadSafeHeapNode4);
            if (((Comparable) threadSafeHeapNode3).compareTo(threadSafeHeapNode4) <= 0) {
                return;
            }
            m159543n(i3, i6);
            i3 = i6;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m159542m(int i3) {
        while (i3 > 0) {
            ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
            Intrinsics.m151741g(threadSafeHeapNodeArr);
            int i4 = (i3 - 1) / 2;
            ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[i4];
            Intrinsics.m151741g(threadSafeHeapNode);
            ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i3];
            Intrinsics.m151741g(threadSafeHeapNode2);
            if (((Comparable) threadSafeHeapNode).compareTo(threadSafeHeapNode2) <= 0) {
                return;
            }
            m159543n(i3, i4);
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m159543n(int i3, int j3) {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        Intrinsics.m151741g(threadSafeHeapNodeArr);
        ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[j3];
        Intrinsics.m151741g(threadSafeHeapNode);
        ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i3];
        Intrinsics.m151741g(threadSafeHeapNode2);
        threadSafeHeapNodeArr[i3] = threadSafeHeapNode;
        threadSafeHeapNodeArr[j3] = threadSafeHeapNode2;
        threadSafeHeapNode.setIndex(i3);
        threadSafeHeapNode2.setIndex(j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m159544a(ThreadSafeHeapNode node) {
        node.mo158487a(this);
        ThreadSafeHeapNode[] threadSafeHeapNodeArrM159539g = m159539g();
        int iM159546c = m159546c();
        m159540k(iM159546c + 1);
        threadSafeHeapNodeArrM159539g[iM159546c] = node;
        node.setIndex(iM159546c);
        m159542m(iM159546c);
    }

    /* JADX INFO: renamed from: b */
    public final ThreadSafeHeapNode m159545b() {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        if (threadSafeHeapNodeArr != null) {
            return threadSafeHeapNodeArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m159546c() {
        return f182290b.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m159547e() {
        return m159546c() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final ThreadSafeHeapNode m159548f() {
        ThreadSafeHeapNode threadSafeHeapNodeM159545b;
        synchronized (this) {
            threadSafeHeapNodeM159545b = m159545b();
        }
        return threadSafeHeapNodeM159545b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m159549h(ThreadSafeHeapNode node) {
        boolean z2;
        synchronized (this) {
            if (node.mo158488c() == null) {
                z2 = false;
            } else {
                m159550i(node.getIndex());
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: i */
    public final ThreadSafeHeapNode m159550i(int index) {
        ThreadSafeHeapNode[] threadSafeHeapNodeArr = this.a;
        Intrinsics.m151741g(threadSafeHeapNodeArr);
        m159540k(m159546c() - 1);
        if (index < m159546c()) {
            m159543n(index, m159546c());
            int i3 = (index - 1) / 2;
            if (index > 0) {
                ThreadSafeHeapNode threadSafeHeapNode = threadSafeHeapNodeArr[index];
                Intrinsics.m151741g(threadSafeHeapNode);
                ThreadSafeHeapNode threadSafeHeapNode2 = threadSafeHeapNodeArr[i3];
                Intrinsics.m151741g(threadSafeHeapNode2);
                if (((Comparable) threadSafeHeapNode).compareTo(threadSafeHeapNode2) < 0) {
                    m159543n(index, i3);
                    m159542m(i3);
                } else {
                    m159541l(index);
                }
            } else {
                m159541l(index);
            }
        }
        ThreadSafeHeapNode threadSafeHeapNode3 = threadSafeHeapNodeArr[m159546c()];
        Intrinsics.m151741g(threadSafeHeapNode3);
        threadSafeHeapNode3.mo158487a(null);
        threadSafeHeapNode3.setIndex(-1);
        threadSafeHeapNodeArr[m159546c()] = null;
        return threadSafeHeapNode3;
    }

    /* JADX INFO: renamed from: j */
    public final ThreadSafeHeapNode m159551j() {
        ThreadSafeHeapNode threadSafeHeapNodeM159550i;
        synchronized (this) {
            threadSafeHeapNodeM159550i = m159546c() > 0 ? m159550i(0) : null;
        }
        return threadSafeHeapNodeM159550i;
    }
}
