package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0013\u0010\u0012R&\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0017\u0010!\u0012\u0004\b\"\u0010\r¨\u0006#"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetIterator;", "E", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "node", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)V", "", "pathIndex", "f", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "path", "c", "I", "getPathLastIndex", "()I", "g", "(I)V", "pathLastIndex", "Z", "getHasNext$annotations", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public class PersistentHashSetIterator<E> implements Iterator<E>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List path;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pathLastIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean hasNext;

    public PersistentHashSetIterator(TrieNode trieNode) {
        List listT = CollectionsKt.m151048t(new TrieNodeIterator());
        this.path = listT;
        this.hasNext = true;
        TrieNodeIterator.m16383i((TrieNodeIterator) listT.get(0), trieNode.getBuffer(), 0, 2, null);
        this.pathLastIndex = 0;
        m16335b();
    }

    /* JADX INFO: renamed from: b */
    private final void m16335b() {
        if (((TrieNodeIterator) this.path.get(this.pathLastIndex)).m16387d()) {
            return;
        }
        for (int i3 = this.pathLastIndex; -1 < i3; i3--) {
            int iM16336f = m16336f(i3);
            if (iM16336f == -1 && ((TrieNodeIterator) this.path.get(i3)).m16386c()) {
                ((TrieNodeIterator) this.path.get(i3)).m16389f();
                iM16336f = m16336f(i3);
            }
            if (iM16336f != -1) {
                this.pathLastIndex = iM16336f;
                return;
            }
            if (i3 > 0) {
                ((TrieNodeIterator) this.path.get(i3 - 1)).m16389f();
            }
            ((TrieNodeIterator) this.path.get(i3)).m16391h(TrieNode.INSTANCE.m16382a().getBuffer(), 0);
        }
        this.hasNext = false;
    }

    /* JADX INFO: renamed from: f */
    private final int m16336f(int pathIndex) {
        if (((TrieNodeIterator) this.path.get(pathIndex)).m16387d()) {
            return pathIndex;
        }
        if (!((TrieNodeIterator) this.path.get(pathIndex)).m16388e()) {
            return -1;
        }
        TrieNode trieNodeM16385b = ((TrieNodeIterator) this.path.get(pathIndex)).m16385b();
        int i3 = pathIndex + 1;
        if (i3 == this.path.size()) {
            this.path.add(new TrieNodeIterator());
        }
        TrieNodeIterator.m16383i((TrieNodeIterator) this.path.get(i3), trieNodeM16385b.getBuffer(), 0, 2, null);
        return m16336f(i3);
    }

    /* JADX INFO: renamed from: a */
    protected final Object m16337a() {
        CommonFunctionsKt.m16441a(hasNext());
        return ((TrieNodeIterator) this.path.get(this.pathLastIndex)).m16384a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    protected final List getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: g */
    protected final void m16339g(int i3) {
        this.pathLastIndex = i3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.hasNext) {
            throw new NoSuchElementException();
        }
        Object objM16390g = ((TrieNodeIterator) this.path.get(this.pathLastIndex)).m16390g();
        m16335b();
        return objM16390g;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
