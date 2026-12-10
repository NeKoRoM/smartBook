package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorMutableIterator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "builder", "", "index", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;I)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "l", "i", "j", "previous", "()Ljava/lang/Object;", "next", "element", "add", "(Ljava/lang/Object;)V", "remove", "set", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "f", "I", "expectedModCount", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "g", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "trieIterator", "h", "lastIteratedIndex", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PersistentVectorMutableIterator<T> extends AbstractListIterator<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PersistentVectorBuilder builder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int expectedModCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private TrieIterator trieIterator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int lastIteratedIndex;

    public PersistentVectorMutableIterator(PersistentVectorBuilder persistentVectorBuilder, int i3) {
        super(i3, persistentVectorBuilder.size());
        this.builder = persistentVectorBuilder;
        this.expectedModCount = persistentVectorBuilder.m16186j();
        this.lastIteratedIndex = -1;
        m16194l();
    }

    /* JADX INFO: renamed from: i */
    private final void m16191i() {
        if (this.expectedModCount != this.builder.m16186j()) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m16192j() {
        if (this.lastIteratedIndex == -1) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m16193k() {
        m16134h(this.builder.size());
        this.expectedModCount = this.builder.m16186j();
        this.lastIteratedIndex = -1;
        m16194l();
    }

    /* JADX INFO: renamed from: l */
    private final void m16194l() {
        Object[] objArrM16187k = this.builder.getRoot();
        if (objArrM16187k == null) {
            this.trieIterator = null;
            return;
        }
        int iM16205d = UtilsKt.m16205d(this.builder.size());
        int iH = RangesKt.m151907h(getIndex(), iM16205d);
        int iM16188m = (this.builder.getRootShift() / 5) + 1;
        TrieIterator trieIterator = this.trieIterator;
        if (trieIterator == null) {
            this.trieIterator = new TrieIterator(objArrM16187k, iH, iM16205d, iM16188m);
        } else {
            Intrinsics.m151741g(trieIterator);
            trieIterator.m16201l(objArrM16187k, iH, iM16205d, iM16188m);
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public void add(Object element) {
        m16191i();
        this.builder.add(getIndex(), element);
        m16133g(getIndex() + 1);
        m16193k();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public Object next() {
        m16191i();
        m16129a();
        this.lastIteratedIndex = getIndex();
        TrieIterator trieIterator = this.trieIterator;
        if (trieIterator == null) {
            Object[] objArrM16189n = this.builder.getTail();
            int index = getIndex();
            m16133g(index + 1);
            return objArrM16189n[index];
        }
        if (trieIterator.hasNext()) {
            m16133g(getIndex() + 1);
            return trieIterator.next();
        }
        Object[] objArrM16189n2 = this.builder.getTail();
        int index2 = getIndex();
        m16133g(index2 + 1);
        return objArrM16189n2[index2 - trieIterator.getSize()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        m16191i();
        m16130b();
        this.lastIteratedIndex = getIndex() - 1;
        TrieIterator trieIterator = this.trieIterator;
        if (trieIterator == null) {
            Object[] objArrM16189n = this.builder.getTail();
            m16133g(getIndex() - 1);
            return objArrM16189n[getIndex()];
        }
        if (getIndex() <= trieIterator.getSize()) {
            m16133g(getIndex() - 1);
            return trieIterator.previous();
        }
        Object[] objArrM16189n2 = this.builder.getTail();
        m16133g(getIndex() - 1);
        return objArrM16189n2[getIndex() - trieIterator.getSize()];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public void remove() {
        m16191i();
        m16192j();
        this.builder.remove(this.lastIteratedIndex);
        if (this.lastIteratedIndex < getIndex()) {
            m16133g(this.lastIteratedIndex);
        }
        m16193k();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public void set(Object element) {
        m16191i();
        m16192j();
        this.builder.set(this.lastIteratedIndex, element);
        this.expectedModCount = this.builder.m16186j();
        m16194l();
    }
}
