package com.google.firebase.database.core.view;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.WriteTreeRef;
import com.google.firebase.database.core.operation.AckUserWrite;
import com.google.firebase.database.core.operation.Merge;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.operation.Overwrite;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.filter.ChildChangeAccumulator;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.KeyIndex;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class ViewProcessor {

    /* JADX INFO: renamed from: b */
    private static NodeFilter.CompleteChildSource f90727b = new NodeFilter.CompleteChildSource() { // from class: com.google.firebase.database.core.view.ViewProcessor.1
        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        /* JADX INFO: renamed from: a */
        public Node mo84724a(ChildKey childKey) {
            return null;
        }

        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        /* JADX INFO: renamed from: b */
        public NamedNode mo84725b(Index index, NamedNode namedNode, boolean z2) {
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    private final NodeFilter f90728a;

    /* JADX INFO: renamed from: com.google.firebase.database.core.view.ViewProcessor$2 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C120182 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90729a;

        static {
            int[] iArr = new int[Operation.OperationType.values().length];
            f90729a = iArr;
            try {
                iArr[Operation.OperationType.Overwrite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90729a[Operation.OperationType.Merge.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90729a[Operation.OperationType.AckUserWrite.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90729a[Operation.OperationType.ListenComplete.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ProcessorResult {

        /* JADX INFO: renamed from: a */
        public final ViewCache f90730a;

        /* JADX INFO: renamed from: b */
        public final List f90731b;

        public ProcessorResult(ViewCache viewCache, List list) {
            this.f90730a = viewCache;
            this.f90731b = list;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class WriteTreeCompleteChildSource implements NodeFilter.CompleteChildSource {

        /* JADX INFO: renamed from: a */
        private final WriteTreeRef f90732a;

        /* JADX INFO: renamed from: b */
        private final ViewCache f90733b;

        /* JADX INFO: renamed from: c */
        private final Node f90734c;

        public WriteTreeCompleteChildSource(WriteTreeRef writeTreeRef, ViewCache viewCache, Node node) {
            this.f90732a = writeTreeRef;
            this.f90733b = viewCache;
            this.f90734c = node;
        }

        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        /* JADX INFO: renamed from: a */
        public Node mo84724a(ChildKey childKey) {
            CacheNode cacheNodeM84709c = this.f90733b.m84709c();
            if (cacheNodeM84709c.m84638c(childKey)) {
                return cacheNodeM84709c.m84637b().mo84793b0(childKey);
            }
            Node node = this.f90734c;
            return this.f90732a.m84441a(childKey, node != null ? new CacheNode(IndexedNode.m84846e(node, KeyIndex.m84855j()), true, false) : this.f90733b.m84710d());
        }

        @Override // com.google.firebase.database.core.view.filter.NodeFilter.CompleteChildSource
        /* JADX INFO: renamed from: b */
        public NamedNode mo84725b(Index index, NamedNode namedNode, boolean z2) {
            Node nodeM84708b = this.f90734c;
            if (nodeM84708b == null) {
                nodeM84708b = this.f90733b.m84708b();
            }
            return this.f90732a.m84447g(nodeM84708b, namedNode, z2, index);
        }
    }

    public ViewProcessor(NodeFilter nodeFilter) {
        this.f90728a = nodeFilter;
    }

    /* JADX INFO: renamed from: a */
    private ViewCache m84713a(ViewCache viewCache, Path path, ImmutableTree immutableTree, WriteTreeRef writeTreeRef, Node node, ChildChangeAccumulator childChangeAccumulator) {
        if (writeTreeRef.m84449i(path) != null) {
            return viewCache;
        }
        boolean zM84640e = viewCache.m84710d().m84640e();
        CacheNode cacheNodeM84710d = viewCache.m84710d();
        if (immutableTree.getValue() == null) {
            CompoundWrite compoundWriteM84115j = CompoundWrite.m84115j();
            Iterator it = immutableTree.iterator();
            CompoundWrite compoundWriteM84118a = compoundWriteM84115j;
            while (it.hasNext()) {
                Path path2 = (Path) ((Map.Entry) it.next()).getKey();
                Path pathM84187g = path.m84187g(path2);
                if (cacheNodeM84710d.m84639d(pathM84187g)) {
                    compoundWriteM84118a = compoundWriteM84118a.m84118a(path2, cacheNodeM84710d.m84637b().mo84790Q(pathM84187g));
                }
            }
            return m84714c(viewCache, path, compoundWriteM84118a, writeTreeRef, node, zM84640e, childChangeAccumulator);
        }
        if ((path.isEmpty() && cacheNodeM84710d.m84641f()) || cacheNodeM84710d.m84639d(path)) {
            return m84715d(viewCache, path, cacheNodeM84710d.m84637b().mo84790Q(path), writeTreeRef, node, zM84640e, childChangeAccumulator);
        }
        if (!path.isEmpty()) {
            return viewCache;
        }
        CompoundWrite compoundWriteM84115j2 = CompoundWrite.m84115j();
        CompoundWrite compoundWriteM84119b = compoundWriteM84115j2;
        for (NamedNode namedNode : cacheNodeM84710d.m84637b()) {
            compoundWriteM84119b = compoundWriteM84119b.m84119b(namedNode.m84866c(), namedNode.m84867d());
        }
        return m84714c(viewCache, path, compoundWriteM84119b, writeTreeRef, node, zM84640e, childChangeAccumulator);
    }

    /* JADX INFO: renamed from: c */
    private ViewCache m84714c(ViewCache viewCache, Path path, CompoundWrite compoundWrite, WriteTreeRef writeTreeRef, Node node, boolean z2, ChildChangeAccumulator childChangeAccumulator) {
        if (viewCache.m84710d().m84637b().isEmpty() && !viewCache.m84710d().m84641f()) {
            return viewCache;
        }
        Utilities.m84588g(compoundWrite.m84129u() == null, "Can't have a merge that is an overwrite");
        CompoundWrite compoundWriteM84120d = path.isEmpty() ? compoundWrite : CompoundWrite.m84115j().m84120d(path, compoundWrite);
        Node nodeM84637b = viewCache.m84710d().m84637b();
        Map mapM84123h = compoundWriteM84120d.m84123h();
        ViewCache viewCacheM84715d = viewCache;
        for (Map.Entry entry : mapM84123h.entrySet()) {
            ChildKey childKey = (ChildKey) entry.getKey();
            if (nodeM84637b.mo84800m1(childKey)) {
                viewCacheM84715d = m84715d(viewCacheM84715d, new Path(childKey), ((CompoundWrite) entry.getValue()).m84121e(nodeM84637b.mo84793b0(childKey)), writeTreeRef, node, z2, childChangeAccumulator);
            }
        }
        ViewCache viewCacheM84715d2 = viewCacheM84715d;
        for (Map.Entry entry2 : mapM84123h.entrySet()) {
            ChildKey childKey2 = (ChildKey) entry2.getKey();
            boolean z3 = !viewCache.m84710d().m84638c(childKey2) && ((CompoundWrite) entry2.getValue()).m84129u() == null;
            if (!nodeM84637b.mo84800m1(childKey2) && !z3) {
                viewCacheM84715d2 = m84715d(viewCacheM84715d2, new Path(childKey2), ((CompoundWrite) entry2.getValue()).m84121e(nodeM84637b.mo84793b0(childKey2)), writeTreeRef, node, z2, childChangeAccumulator);
            }
        }
        return viewCacheM84715d2;
    }

    /* JADX INFO: renamed from: d */
    private ViewCache m84715d(ViewCache viewCache, Path path, Node node, WriteTreeRef writeTreeRef, Node node2, boolean z2, ChildChangeAccumulator childChangeAccumulator) {
        IndexedNode indexedNodeMo84729b;
        CacheNode cacheNodeM84710d = viewCache.m84710d();
        NodeFilter nodeFilterMo84728a = this.f90728a;
        if (!z2) {
            nodeFilterMo84728a = nodeFilterMo84728a.mo84728a();
        }
        boolean z3 = true;
        if (!path.isEmpty()) {
            if (!nodeFilterMo84728a.mo84731d() || cacheNodeM84710d.m84640e()) {
                ChildKey childKeyM84192n = path.m84192n();
                if (!cacheNodeM84710d.m84639d(path) && path.size() > 1) {
                    return viewCache;
                }
                Path pathM84194u = path.m84194u();
                Node nodeMo84791W = cacheNodeM84710d.m84637b().mo84793b0(childKeyM84192n).mo84791W(pathM84194u, node);
                if (childKeyM84192n.m84783k()) {
                    indexedNodeMo84729b = nodeFilterMo84728a.mo84730c(cacheNodeM84710d.m84636a(), nodeMo84791W);
                } else {
                    indexedNodeMo84729b = nodeFilterMo84728a.mo84729b(cacheNodeM84710d.m84636a(), childKeyM84192n, nodeMo84791W, pathM84194u, f90727b, null);
                }
            } else {
                Utilities.m84588g(!path.isEmpty(), "An empty path should have been caught in the other branch");
                ChildKey childKeyM84192n2 = path.m84192n();
                indexedNodeMo84729b = nodeFilterMo84728a.mo84732e(cacheNodeM84710d.m84636a(), cacheNodeM84710d.m84636a().m84853l(childKeyM84192n2, cacheNodeM84710d.m84637b().mo84793b0(childKeyM84192n2).mo84791W(path.m84194u(), node)), null);
            }
            if (!cacheNodeM84710d.m84641f() && !path.isEmpty()) {
                z3 = false;
            }
            ViewCache viewCacheM84712f = viewCache.m84712f(indexedNodeMo84729b, z3, nodeFilterMo84728a.mo84731d());
            return m84719h(viewCacheM84712f, path, writeTreeRef, new WriteTreeCompleteChildSource(writeTreeRef, viewCacheM84712f, node2), childChangeAccumulator);
        }
        indexedNodeMo84729b = nodeFilterMo84728a.mo84732e(cacheNodeM84710d.m84636a(), IndexedNode.m84846e(node, nodeFilterMo84728a.getIndex()), null);
        if (!cacheNodeM84710d.m84641f()) {
            z3 = false;
        }
        ViewCache viewCacheM84712f2 = viewCache.m84712f(indexedNodeMo84729b, z3, nodeFilterMo84728a.mo84731d());
        return m84719h(viewCacheM84712f2, path, writeTreeRef, new WriteTreeCompleteChildSource(writeTreeRef, viewCacheM84712f2, node2), childChangeAccumulator);
    }

    /* JADX INFO: renamed from: e */
    private ViewCache m84716e(ViewCache viewCache, Path path, CompoundWrite compoundWrite, WriteTreeRef writeTreeRef, Node node, ChildChangeAccumulator childChangeAccumulator) {
        Utilities.m84588g(compoundWrite.m84129u() == null, "Can't have a merge that is an overwrite");
        ViewCache viewCacheM84717f = viewCache;
        for (Map.Entry<Path, Node> entry : compoundWrite) {
            Path pathM84187g = path.m84187g(entry.getKey());
            if (m84718g(viewCache, pathM84187g.m84192n())) {
                viewCacheM84717f = m84717f(viewCacheM84717f, pathM84187g, entry.getValue(), writeTreeRef, node, childChangeAccumulator);
            }
        }
        ViewCache viewCacheM84717f2 = viewCacheM84717f;
        for (Map.Entry<Path, Node> entry2 : compoundWrite) {
            Path pathM84187g2 = path.m84187g(entry2.getKey());
            if (!m84718g(viewCache, pathM84187g2.m84192n())) {
                viewCacheM84717f2 = m84717f(viewCacheM84717f2, pathM84187g2, entry2.getValue(), writeTreeRef, node, childChangeAccumulator);
            }
        }
        return viewCacheM84717f2;
    }

    /* JADX INFO: renamed from: f */
    private ViewCache m84717f(ViewCache viewCache, Path path, Node node, WriteTreeRef writeTreeRef, Node node2, ChildChangeAccumulator childChangeAccumulator) {
        Node node3;
        CacheNode cacheNodeM84709c = viewCache.m84709c();
        WriteTreeCompleteChildSource writeTreeCompleteChildSource = new WriteTreeCompleteChildSource(writeTreeRef, viewCache, node2);
        if (path.isEmpty()) {
            return viewCache.m84711e(this.f90728a.mo84732e(viewCache.m84709c().m84636a(), IndexedNode.m84846e(node, this.f90728a.getIndex()), childChangeAccumulator), true, this.f90728a.mo84731d());
        }
        ChildKey childKeyM84192n = path.m84192n();
        if (childKeyM84192n.m84783k()) {
            return viewCache.m84711e(this.f90728a.mo84730c(viewCache.m84709c().m84636a(), node), cacheNodeM84709c.m84641f(), cacheNodeM84709c.m84640e());
        }
        Path pathM84194u = path.m84194u();
        Node nodeMo84793b0 = cacheNodeM84709c.m84637b().mo84793b0(childKeyM84192n);
        if (pathM84194u.isEmpty()) {
            node3 = node;
        } else {
            Node nodeMo84724a = writeTreeCompleteChildSource.mo84724a(childKeyM84192n);
            if (nodeMo84724a == null) {
                node = EmptyNode.m84834k();
            } else if (pathM84194u.m84191l().m84783k() && nodeMo84724a.mo84790Q(pathM84194u.m84193p()).isEmpty()) {
                node3 = nodeMo84724a;
            } else {
                node = nodeMo84724a.mo84791W(pathM84194u, node);
            }
            node3 = node;
        }
        return !nodeMo84793b0.equals(node3) ? viewCache.m84711e(this.f90728a.mo84729b(cacheNodeM84709c.m84636a(), childKeyM84192n, node3, pathM84194u, writeTreeCompleteChildSource, childChangeAccumulator), cacheNodeM84709c.m84641f(), this.f90728a.mo84731d()) : viewCache;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m84718g(ViewCache viewCache, ChildKey childKey) {
        return viewCache.m84709c().m84638c(childKey);
    }

    /* JADX INFO: renamed from: h */
    private ViewCache m84719h(ViewCache viewCache, Path path, WriteTreeRef writeTreeRef, NodeFilter.CompleteChildSource completeChildSource, ChildChangeAccumulator childChangeAccumulator) {
        Node nodeM84441a;
        IndexedNode indexedNodeMo84729b;
        Node nodeM84442b;
        CacheNode cacheNodeM84709c = viewCache.m84709c();
        if (writeTreeRef.m84449i(path) != null) {
            return viewCache;
        }
        if (path.isEmpty()) {
            Utilities.m84588g(viewCache.m84710d().m84641f(), "If change path is empty, we must have complete server data");
            if (viewCache.m84710d().m84640e()) {
                Node nodeM84708b = viewCache.m84708b();
                if (!(nodeM84708b instanceof ChildrenNode)) {
                    nodeM84708b = EmptyNode.m84834k();
                }
                nodeM84442b = writeTreeRef.m84445e(nodeM84708b);
            } else {
                nodeM84442b = writeTreeRef.m84442b(viewCache.m84708b());
            }
            indexedNodeMo84729b = this.f90728a.mo84732e(viewCache.m84709c().m84636a(), IndexedNode.m84846e(nodeM84442b, this.f90728a.getIndex()), childChangeAccumulator);
        } else {
            ChildKey childKeyM84192n = path.m84192n();
            if (childKeyM84192n.m84783k()) {
                Utilities.m84588g(path.size() == 1, "Can't have a priority with additional path components");
                Node nodeM84446f = writeTreeRef.m84446f(path, cacheNodeM84709c.m84637b(), viewCache.m84710d().m84637b());
                indexedNodeMo84729b = nodeM84446f != null ? this.f90728a.mo84730c(cacheNodeM84709c.m84636a(), nodeM84446f) : cacheNodeM84709c.m84636a();
            } else {
                Path pathM84194u = path.m84194u();
                if (cacheNodeM84709c.m84638c(childKeyM84192n)) {
                    Node nodeM84446f2 = writeTreeRef.m84446f(path, cacheNodeM84709c.m84637b(), viewCache.m84710d().m84637b());
                    nodeM84441a = nodeM84446f2 != null ? cacheNodeM84709c.m84637b().mo84793b0(childKeyM84192n).mo84791W(pathM84194u, nodeM84446f2) : cacheNodeM84709c.m84637b().mo84793b0(childKeyM84192n);
                } else {
                    nodeM84441a = writeTreeRef.m84441a(childKeyM84192n, viewCache.m84710d());
                }
                Node node = nodeM84441a;
                indexedNodeMo84729b = node != null ? this.f90728a.mo84729b(cacheNodeM84709c.m84636a(), childKeyM84192n, node, pathM84194u, completeChildSource, childChangeAccumulator) : cacheNodeM84709c.m84636a();
            }
        }
        return viewCache.m84711e(indexedNodeMo84729b, cacheNodeM84709c.m84641f() || path.isEmpty(), this.f90728a.mo84731d());
    }

    /* JADX INFO: renamed from: i */
    private ViewCache m84720i(ViewCache viewCache, Path path, WriteTreeRef writeTreeRef, Node node, ChildChangeAccumulator childChangeAccumulator) {
        CacheNode cacheNodeM84710d = viewCache.m84710d();
        return m84719h(viewCache.m84712f(cacheNodeM84710d.m84636a(), cacheNodeM84710d.m84641f() || path.isEmpty(), cacheNodeM84710d.m84640e()), path, writeTreeRef, f90727b, childChangeAccumulator);
    }

    /* JADX INFO: renamed from: j */
    private void m84721j(ViewCache viewCache, ViewCache viewCache2, List list) {
        CacheNode cacheNodeM84709c = viewCache2.m84709c();
        if (cacheNodeM84709c.m84641f()) {
            boolean z2 = cacheNodeM84709c.m84637b().mo84786F0() || cacheNodeM84709c.m84637b().isEmpty();
            if (list.isEmpty() && viewCache.m84709c().m84641f() && ((!z2 || cacheNodeM84709c.m84637b().equals(viewCache.m84707a())) && cacheNodeM84709c.m84637b().mo84788K().equals(viewCache.m84707a().mo84788K()))) {
                return;
            }
            list.add(Change.m84651n(cacheNodeM84709c.m84636a()));
        }
    }

    /* JADX INFO: renamed from: b */
    public ProcessorResult m84722b(ViewCache viewCache, Operation operation, WriteTreeRef writeTreeRef, Node node) {
        ViewCache viewCacheM84715d;
        ChildChangeAccumulator childChangeAccumulator = new ChildChangeAccumulator();
        int i3 = C120182.f90729a[operation.m84460c().ordinal()];
        if (i3 == 1) {
            Overwrite overwrite = (Overwrite) operation;
            if (overwrite.m84459b().m84465d()) {
                viewCacheM84715d = m84717f(viewCache, overwrite.m84458a(), overwrite.m84468e(), writeTreeRef, node, childChangeAccumulator);
            } else {
                Utilities.m84587f(overwrite.m84459b().m84464c());
                viewCacheM84715d = m84715d(viewCache, overwrite.m84458a(), overwrite.m84468e(), writeTreeRef, node, overwrite.m84459b().m84466e() || (viewCache.m84710d().m84640e() && !overwrite.m84458a().isEmpty()), childChangeAccumulator);
            }
        } else if (i3 == 2) {
            Merge merge = (Merge) operation;
            if (merge.m84459b().m84465d()) {
                viewCacheM84715d = m84716e(viewCache, merge.m84458a(), merge.m84457e(), writeTreeRef, node, childChangeAccumulator);
            } else {
                Utilities.m84587f(merge.m84459b().m84464c());
                viewCacheM84715d = m84714c(viewCache, merge.m84458a(), merge.m84457e(), writeTreeRef, node, merge.m84459b().m84466e() || viewCache.m84710d().m84640e(), childChangeAccumulator);
            }
        } else if (i3 == 3) {
            AckUserWrite ackUserWrite = (AckUserWrite) operation;
            viewCacheM84715d = !ackUserWrite.m84456f() ? m84713a(viewCache, ackUserWrite.m84458a(), ackUserWrite.m84455e(), writeTreeRef, node, childChangeAccumulator) : m84723k(viewCache, ackUserWrite.m84458a(), writeTreeRef, node, childChangeAccumulator);
        } else {
            if (i3 != 4) {
                throw new AssertionError("Unknown operation: " + operation.m84460c());
            }
            viewCacheM84715d = m84720i(viewCache, operation.m84458a(), writeTreeRef, node, childChangeAccumulator);
        }
        ArrayList arrayList = new ArrayList(childChangeAccumulator.m84726a());
        m84721j(viewCache, viewCacheM84715d, arrayList);
        return new ProcessorResult(viewCacheM84715d, arrayList);
    }

    /* JADX INFO: renamed from: k */
    public ViewCache m84723k(ViewCache viewCache, Path path, WriteTreeRef writeTreeRef, Node node, ChildChangeAccumulator childChangeAccumulator) {
        if (writeTreeRef.m84449i(path) != null) {
            return viewCache;
        }
        WriteTreeCompleteChildSource writeTreeCompleteChildSource = new WriteTreeCompleteChildSource(writeTreeRef, viewCache, node);
        IndexedNode indexedNodeM84636a = viewCache.m84709c().m84636a();
        if (path.isEmpty() || path.m84192n().m84783k()) {
            indexedNodeM84636a = this.f90728a.mo84732e(indexedNodeM84636a, IndexedNode.m84846e(viewCache.m84710d().m84641f() ? writeTreeRef.m84442b(viewCache.m84708b()) : writeTreeRef.m84445e(viewCache.m84710d().m84637b()), this.f90728a.getIndex()), childChangeAccumulator);
        } else {
            ChildKey childKeyM84192n = path.m84192n();
            Node nodeM84441a = writeTreeRef.m84441a(childKeyM84192n, viewCache.m84710d());
            if (nodeM84441a == null && viewCache.m84710d().m84638c(childKeyM84192n)) {
                nodeM84441a = indexedNodeM84636a.m84850h().mo84793b0(childKeyM84192n);
            }
            Node node2 = nodeM84441a;
            if (node2 != null) {
                indexedNodeM84636a = this.f90728a.mo84729b(indexedNodeM84636a, childKeyM84192n, node2, path.m84194u(), writeTreeCompleteChildSource, childChangeAccumulator);
            } else if (node2 == null && viewCache.m84709c().m84637b().mo84800m1(childKeyM84192n)) {
                indexedNodeM84636a = this.f90728a.mo84729b(indexedNodeM84636a, childKeyM84192n, EmptyNode.m84834k(), path.m84194u(), writeTreeCompleteChildSource, childChangeAccumulator);
            }
            if (indexedNodeM84636a.m84850h().isEmpty() && viewCache.m84710d().m84641f()) {
                Node nodeM84442b = writeTreeRef.m84442b(viewCache.m84708b());
                if (nodeM84442b.mo84786F0()) {
                    indexedNodeM84636a = this.f90728a.mo84732e(indexedNodeM84636a, IndexedNode.m84846e(nodeM84442b, this.f90728a.getIndex()), childChangeAccumulator);
                }
            }
        }
        return viewCache.m84711e(indexedNodeM84636a, viewCache.m84710d().m84641f() || writeTreeRef.m84449i(Path.m84184m()) != null, this.f90728a.mo84731d());
    }
}
