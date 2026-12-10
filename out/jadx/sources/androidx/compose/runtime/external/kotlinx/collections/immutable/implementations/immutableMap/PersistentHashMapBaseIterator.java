package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015R2\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010$\u0012\u0004\b%\u0010\u0012¨\u0006&"}, m150671d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "K", "V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "node", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "path", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;)V", "", "pathIndex", "g", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "", "hasNext", "()Z", "next", "[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "f", "()[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNodeBaseIterator;", "c", "I", "getPathLastIndex", "()I", "h", "(I)V", "pathLastIndex", "Z", "getHasNext$annotations", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class PersistentHashMapBaseIterator<K, V, T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TrieNodeBaseIterator[] path;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pathLastIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean hasNext = true;

    public PersistentHashMapBaseIterator(TrieNode trieNode, TrieNodeBaseIterator[] trieNodeBaseIteratorArr) {
        this.path = trieNodeBaseIteratorArr;
        trieNodeBaseIteratorArr[0].m16313k(trieNode.getBuffer(), trieNode.m16296m() * 2);
        this.pathLastIndex = 0;
        m16225d();
    }

    /* JADX INFO: renamed from: a */
    private final void m16224a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m16225d() {
        if (this.path[this.pathLastIndex].m16309g()) {
            return;
        }
        for (int i3 = this.pathLastIndex; -1 < i3; i3--) {
            int iM16226g = m16226g(i3);
            if (iM16226g == -1 && this.path[i3].m16310h()) {
                this.path[i3].m16312j();
                iM16226g = m16226g(i3);
            }
            if (iM16226g != -1) {
                this.pathLastIndex = iM16226g;
                return;
            }
            if (i3 > 0) {
                this.path[i3 - 1].m16312j();
            }
            this.path[i3].m16313k(TrieNode.INSTANCE.m16301a().getBuffer(), 0);
        }
        this.hasNext = false;
    }

    /* JADX INFO: renamed from: g */
    private final int m16226g(int pathIndex) {
        if (this.path[pathIndex].m16309g()) {
            return pathIndex;
        }
        if (!this.path[pathIndex].m16310h()) {
            return -1;
        }
        TrieNode trieNodeM16306b = this.path[pathIndex].m16306b();
        if (pathIndex == 6) {
            this.path[pathIndex + 1].m16313k(trieNodeM16306b.getBuffer(), trieNodeM16306b.getBuffer().length);
        } else {
            this.path[pathIndex + 1].m16313k(trieNodeM16306b.getBuffer(), trieNodeM16306b.m16296m() * 2);
        }
        return m16226g(pathIndex + 1);
    }

    /* JADX INFO: renamed from: b */
    protected final Object m16227b() {
        m16224a();
        return this.path[this.pathLastIndex].m16305a();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    protected final TrieNodeBaseIterator[] getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: h */
    protected final void m16229h(int i3) {
        this.pathLastIndex = i3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public Object next() {
        m16224a();
        T next = this.path[this.pathLastIndex].next();
        m16225d();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
