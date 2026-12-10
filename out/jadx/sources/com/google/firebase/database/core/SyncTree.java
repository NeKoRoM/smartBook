package com.google.firebase.database.core;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.Query;
import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.connection.CompoundHash;
import com.google.firebase.database.connection.ListenHashProvider;
import com.google.firebase.database.core.operation.AckUserWrite;
import com.google.firebase.database.core.operation.ListenComplete;
import com.google.firebase.database.core.operation.Merge;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.operation.OperationSource;
import com.google.firebase.database.core.operation.Overwrite;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.core.view.View;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.RangeMerge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public class SyncTree {

    /* JADX INFO: renamed from: f */
    private final ListenProvider f90471f;

    /* JADX INFO: renamed from: g */
    private final PersistenceManager f90472g;

    /* JADX INFO: renamed from: h */
    private final LogWrapper f90473h;

    /* JADX INFO: renamed from: i */
    private long f90474i = 1;

    /* JADX INFO: renamed from: a */
    private ImmutableTree f90466a = ImmutableTree.m84541b();

    /* JADX INFO: renamed from: b */
    private final WriteTree f90467b = new WriteTree();

    /* JADX INFO: renamed from: c */
    private final Map f90468c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Map f90469d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final Set f90470e = new HashSet();

    /* JADX INFO: renamed from: com.google.firebase.database.core.SyncTree$12 */
    /* JADX INFO: loaded from: classes.dex */
    class CallableC1197212 implements Callable<Void> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ QuerySpec f90488b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SyncTree f90489c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f90489c.f90472g.mo84488o(this.f90488b);
            return null;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface CompletionListener {
        /* JADX INFO: renamed from: d */
        List mo84402d(DatabaseError databaseError);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class KeepSyncedEventRegistration extends EventRegistration {

        /* JADX INFO: renamed from: d */
        private QuerySpec f90530d;

        public KeepSyncedEventRegistration(QuerySpec querySpec) {
            this.f90530d = querySpec;
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: a */
        public EventRegistration mo84107a(QuerySpec querySpec) {
            return new KeepSyncedEventRegistration(querySpec);
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: b */
        public DataEvent mo84108b(Change change, QuerySpec querySpec) {
            return null;
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: c */
        public void mo84109c(DatabaseError databaseError) {
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: d */
        public void mo84110d(DataEvent dataEvent) {
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: e */
        public QuerySpec mo84111e() {
            return this.f90530d;
        }

        public boolean equals(Object obj) {
            return (obj instanceof KeepSyncedEventRegistration) && ((KeepSyncedEventRegistration) obj).f90530d.equals(this.f90530d);
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: f */
        public boolean mo84112f(EventRegistration eventRegistration) {
            return eventRegistration instanceof KeepSyncedEventRegistration;
        }

        public int hashCode() {
            return this.f90530d.hashCode();
        }

        @Override // com.google.firebase.database.core.EventRegistration
        /* JADX INFO: renamed from: i */
        public boolean mo84113i(Event.EventType eventType) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class ListenContainer implements ListenHashProvider, CompletionListener {

        /* JADX INFO: renamed from: a */
        private final View f90531a;

        /* JADX INFO: renamed from: b */
        private final Tag f90532b;

        public ListenContainer(View view) {
            this.f90531a = view;
            this.f90532b = SyncTree.this.m84380c0(view.m84703h());
        }

        @Override // com.google.firebase.database.connection.ListenHashProvider
        /* JADX INFO: renamed from: a */
        public String mo83936a() {
            return this.f90531a.m84704i().getHash();
        }

        @Override // com.google.firebase.database.connection.ListenHashProvider
        /* JADX INFO: renamed from: b */
        public CompoundHash mo83937b() {
            com.google.firebase.database.snapshot.CompoundHash compoundHashM84807b = com.google.firebase.database.snapshot.CompoundHash.m84807b(this.f90531a.m84704i());
            List listM84811e = compoundHashM84807b.m84811e();
            ArrayList arrayList = new ArrayList(listM84811e.size());
            Iterator it = listM84811e.iterator();
            while (it.hasNext()) {
                arrayList.add(((Path) it.next()).m84186e());
            }
            return new CompoundHash(arrayList, compoundHashM84807b.m84810d());
        }

        @Override // com.google.firebase.database.connection.ListenHashProvider
        /* JADX INFO: renamed from: c */
        public boolean mo83938c() {
            return NodeSizeEstimator.m84562b(this.f90531a.m84704i()) > 1024;
        }

        @Override // com.google.firebase.database.core.SyncTree.CompletionListener
        /* JADX INFO: renamed from: d */
        public List mo84402d(DatabaseError databaseError) {
            if (databaseError == null) {
                QuerySpec querySpecM84703h = this.f90531a.m84703h();
                Tag tag = this.f90532b;
                return tag != null ? SyncTree.this.m84364C(tag) : SyncTree.this.m84384v(querySpecM84703h.m84693e());
            }
            SyncTree.this.f90473h.m84765i("Listen at " + this.f90531a.m84703h().m84693e() + " failed: " + databaseError.toString());
            return SyncTree.this.m84375U(this.f90531a.m84703h(), databaseError);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ListenProvider {
        /* JADX INFO: renamed from: a */
        void mo84266a(QuerySpec querySpec, Tag tag, ListenHashProvider listenHashProvider, CompletionListener completionListener);

        /* JADX INFO: renamed from: b */
        void mo84267b(QuerySpec querySpec, Tag tag);
    }

    public SyncTree(Context context, PersistenceManager persistenceManager, ListenProvider listenProvider) {
        this.f90471f = listenProvider;
        this.f90472g = persistenceManager;
        this.f90473h = context.m84159q("SyncTree");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public List m84331D(QuerySpec querySpec, Operation operation) {
        Path pathM84693e = querySpec.m84693e();
        SyncPoint syncPoint = (SyncPoint) this.f90466a.m84548j(pathM84693e);
        Utilities.m84588g(syncPoint != null, "Missing sync point for query tag that we're tracking");
        return syncPoint.m84321b(operation, this.f90467b.m84434h(pathM84693e), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public List m84332K(ImmutableTree immutableTree) {
        ArrayList arrayList = new ArrayList();
        m84333L(immutableTree, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: L */
    private void m84333L(ImmutableTree immutableTree, List list) {
        SyncPoint syncPoint = (SyncPoint) immutableTree.getValue();
        if (syncPoint != null && syncPoint.m84326h()) {
            list.add(syncPoint.m84323e());
            return;
        }
        if (syncPoint != null) {
            list.addAll(syncPoint.m84324f());
        }
        Iterator it = immutableTree.m84550l().iterator();
        while (it.hasNext()) {
            m84333L((ImmutableTree) ((Map.Entry) it.next()).getValue(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public Tag m84334M() {
        long j3 = this.f90474i;
        this.f90474i = 1 + j3;
        return new Tag(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Node m84335Q(QuerySpec querySpec) {
        Path pathM84693e = querySpec.m84693e();
        ImmutableTree immutableTreeM84549k = this.f90466a;
        Node nodeM84322d = null;
        Path pathM84194u = pathM84693e;
        boolean z2 = false;
        while (true) {
            if (immutableTreeM84549k.isEmpty()) {
                break;
            }
            SyncPoint syncPoint = (SyncPoint) immutableTreeM84549k.getValue();
            if (syncPoint != null) {
                if (nodeM84322d == null) {
                    nodeM84322d = syncPoint.m84322d(pathM84194u);
                }
                z2 = z2 || syncPoint.m84326h();
            }
            immutableTreeM84549k = immutableTreeM84549k.m84549k(pathM84194u.isEmpty() ? ChildKey.m84775d("") : pathM84194u.m84192n());
            pathM84194u = pathM84194u.m84194u();
        }
        SyncPoint syncPoint2 = (SyncPoint) this.f90466a.m84548j(pathM84693e);
        if (syncPoint2 == null) {
            syncPoint2 = new SyncPoint(this.f90472g);
            this.f90466a = this.f90466a.m84555s(pathM84693e, syncPoint2);
        } else if (nodeM84322d == null) {
            nodeM84322d = syncPoint2.m84322d(Path.m84184m());
        }
        return syncPoint2.m84325g(querySpec, this.f90467b.m84434h(pathM84693e), new CacheNode(IndexedNode.m84846e(nodeM84322d != null ? nodeM84322d : EmptyNode.m84834k(), querySpec.m84691c()), nodeM84322d != null, false)).m84699d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public QuerySpec m84336S(QuerySpec querySpec) {
        return (!querySpec.m84695g() || querySpec.m84694f()) ? querySpec : QuerySpec.m84689a(querySpec.m84693e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public QuerySpec m84337T(Tag tag) {
        return (QuerySpec) this.f90468c.get(tag);
    }

    /* JADX INFO: renamed from: Y */
    private List m84338Y(final QuerySpec querySpec, final EventRegistration eventRegistration, final DatabaseError databaseError, final boolean z2) {
        return (List) this.f90472g.mo84480g(new Callable<List<Event>>() { // from class: com.google.firebase.database.core.SyncTree.14
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                boolean z3;
                Path pathM84693e = querySpec.m84693e();
                SyncPoint syncPoint = (SyncPoint) SyncTree.this.f90466a.m84548j(pathM84693e);
                List arrayList = new ArrayList();
                if (syncPoint != null && (querySpec.m84694f() || syncPoint.m84329k(querySpec))) {
                    Pair pairM84328j = syncPoint.m84328j(querySpec, eventRegistration, databaseError);
                    if (syncPoint.m84327i()) {
                        SyncTree syncTree = SyncTree.this;
                        syncTree.f90466a = syncTree.f90466a.m84553o(pathM84693e);
                    }
                    List<QuerySpec> list = (List) pairM84328j.m84565a();
                    arrayList = (List) pairM84328j.m84566b();
                    Iterator it = list.iterator();
                    loop0: while (true) {
                        while (true) {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            QuerySpec querySpec2 = (QuerySpec) it.next();
                            SyncTree.this.f90472g.mo84488o(querySpec);
                            z3 = z3 || querySpec2.m84695g();
                        }
                    }
                    if (z2) {
                        return null;
                    }
                    ImmutableTree immutableTreeM84549k = SyncTree.this.f90466a;
                    boolean z4 = immutableTreeM84549k.getValue() != null && ((SyncPoint) immutableTreeM84549k.getValue()).m84326h();
                    Iterator<ChildKey> it2 = pathM84693e.iterator();
                    while (it2.hasNext()) {
                        immutableTreeM84549k = immutableTreeM84549k.m84549k(it2.next());
                        z4 = z4 || (immutableTreeM84549k.getValue() != null && ((SyncPoint) immutableTreeM84549k.getValue()).m84326h());
                        if (z4 || immutableTreeM84549k.isEmpty()) {
                            break;
                        }
                    }
                    if (z3 && !z4) {
                        ImmutableTree immutableTreeM84557v = SyncTree.this.f90466a.m84557v(pathM84693e);
                        if (!immutableTreeM84557v.isEmpty()) {
                            for (View view : SyncTree.this.m84332K(immutableTreeM84557v)) {
                                ListenContainer listenContainer = SyncTree.this.new ListenContainer(view);
                                SyncTree.this.f90471f.mo84266a(SyncTree.this.m84336S(view.m84703h()), listenContainer.f90532b, listenContainer, listenContainer);
                            }
                        }
                    }
                    if (!z4 && !list.isEmpty() && databaseError == null) {
                        if (z3) {
                            SyncTree.this.f90471f.mo84267b(SyncTree.this.m84336S(querySpec), null);
                        } else {
                            for (QuerySpec querySpec3 : list) {
                                Tag tagM84380c0 = SyncTree.this.m84380c0(querySpec3);
                                Utilities.m84587f(tagM84380c0 != null);
                                SyncTree.this.f90471f.mo84267b(SyncTree.this.m84336S(querySpec3), tagM84380c0);
                            }
                        }
                    }
                    SyncTree.this.m84339Z(list);
                }
                return arrayList;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m84339Z(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QuerySpec querySpec = (QuerySpec) it.next();
            if (!querySpec.m84695g()) {
                Tag tagM84380c0 = m84380c0(querySpec);
                Utilities.m84587f(tagM84380c0 != null);
                this.f90469d.remove(querySpec);
                this.f90468c.remove(tagM84380c0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m84342b0(QuerySpec querySpec, View view) {
        Path pathM84693e = querySpec.m84693e();
        Tag tagM84380c0 = m84380c0(querySpec);
        ListenContainer listenContainer = new ListenContainer(view);
        this.f90471f.mo84266a(m84336S(querySpec), tagM84380c0, listenContainer, listenContainer);
        ImmutableTree immutableTreeM84557v = this.f90466a.m84557v(pathM84693e);
        if (tagM84380c0 != null) {
            Utilities.m84588g(!((SyncPoint) immutableTreeM84557v.getValue()).m84326h(), "If we're adding a query, it shouldn't be shadowed");
        } else {
            immutableTreeM84557v.m84547h(new ImmutableTree.TreeVisitor<SyncPoint, Void>() { // from class: com.google.firebase.database.core.SyncTree.15
                @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Void mo83823a(Path path, SyncPoint syncPoint, Void r5) {
                    if (!path.isEmpty() && syncPoint.m84326h()) {
                        QuerySpec querySpecM84703h = syncPoint.m84323e().m84703h();
                        SyncTree.this.f90471f.mo84267b(SyncTree.this.m84336S(querySpecM84703h), SyncTree.this.m84380c0(querySpecM84703h));
                        return null;
                    }
                    Iterator it = syncPoint.m84324f().iterator();
                    while (it.hasNext()) {
                        QuerySpec querySpecM84703h2 = ((View) it.next()).m84703h();
                        SyncTree.this.f90471f.mo84267b(SyncTree.this.m84336S(querySpecM84703h2), SyncTree.this.m84380c0(querySpecM84703h2));
                    }
                    return null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public List m84359w(final Operation operation, ImmutableTree immutableTree, Node node, final WriteTreeRef writeTreeRef) {
        SyncPoint syncPoint = (SyncPoint) immutableTree.getValue();
        if (node == null && syncPoint != null) {
            node = syncPoint.m84322d(Path.m84184m());
        }
        final ArrayList arrayList = new ArrayList();
        final Node node2 = node;
        immutableTree.m84550l().mo83844h(new LLRBNode.NodeVisitor<ChildKey, ImmutableTree<SyncPoint>>() { // from class: com.google.firebase.database.core.SyncTree.16
            @Override // com.google.firebase.database.collection.LLRBNode.NodeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo83873a(ChildKey childKey, ImmutableTree immutableTree2) {
                Node node3 = node2;
                Node nodeMo84793b0 = node3 != null ? node3.mo84793b0(childKey) : null;
                WriteTreeRef writeTreeRefM84448h = writeTreeRef.m84448h(childKey);
                Operation operationMo84454d = operation.mo84454d(childKey);
                if (operationMo84454d != null) {
                    arrayList.addAll(SyncTree.this.m84359w(operationMo84454d, immutableTree2, nodeMo84793b0, writeTreeRefM84448h));
                }
            }
        });
        if (syncPoint != null) {
            arrayList.addAll(syncPoint.m84321b(operation, writeTreeRef, node));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    private List m84360x(Operation operation, ImmutableTree immutableTree, Node node, WriteTreeRef writeTreeRef) {
        if (operation.m84458a().isEmpty()) {
            return m84359w(operation, immutableTree, node, writeTreeRef);
        }
        SyncPoint syncPoint = (SyncPoint) immutableTree.getValue();
        if (node == null && syncPoint != null) {
            node = syncPoint.m84322d(Path.m84184m());
        }
        ArrayList arrayList = new ArrayList();
        ChildKey childKeyM84192n = operation.m84458a().m84192n();
        Operation operationMo84454d = operation.mo84454d(childKeyM84192n);
        ImmutableTree immutableTree2 = (ImmutableTree) immutableTree.m84550l().mo83839b(childKeyM84192n);
        if (immutableTree2 != null && operationMo84454d != null) {
            arrayList.addAll(m84360x(operationMo84454d, immutableTree2, node != null ? node.mo84793b0(childKeyM84192n) : null, writeTreeRef.m84448h(childKeyM84192n)));
        }
        if (syncPoint != null) {
            arrayList.addAll(syncPoint.m84321b(operation, writeTreeRef, node));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public List m84361y(Operation operation) {
        return m84360x(operation, this.f90466a, null, this.f90467b.m84434h(Path.m84184m()));
    }

    /* JADX INFO: renamed from: A */
    public List m84362A(final Path path, final Node node) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                SyncTree.this.f90472g.mo84484k(QuerySpec.m84689a(path), node);
                return SyncTree.this.m84361y(new Overwrite(OperationSource.f90591e, path, node));
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public List m84363B(Path path, List list) {
        View viewM84323e;
        SyncPoint syncPoint = (SyncPoint) this.f90466a.m84548j(path);
        if (syncPoint != null && (viewM84323e = syncPoint.m84323e()) != null) {
            Node nodeM84704i = viewM84323e.m84704i();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                nodeM84704i = ((RangeMerge) it.next()).m84880a(nodeM84704i);
            }
            return m84362A(path, nodeM84704i);
        }
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: C */
    public List m84364C(final Tag tag) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.8
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                QuerySpec querySpecM84337T = SyncTree.this.m84337T(tag);
                if (querySpecM84337T == null) {
                    return Collections.emptyList();
                }
                SyncTree.this.f90472g.mo84482i(querySpecM84337T);
                return SyncTree.this.m84331D(querySpecM84337T, new ListenComplete(OperationSource.m84462a(querySpecM84337T.m84692d()), Path.m84184m()));
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public List m84365E(final Path path, final Map map, final Tag tag) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.10
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                QuerySpec querySpecM84337T = SyncTree.this.m84337T(tag);
                if (querySpecM84337T == null) {
                    return Collections.emptyList();
                }
                Path pathM84185s = Path.m84185s(querySpecM84337T.m84693e(), path);
                CompoundWrite compoundWriteM84116k = CompoundWrite.m84116k(map);
                SyncTree.this.f90472g.mo84483j(path, compoundWriteM84116k);
                return SyncTree.this.m84331D(querySpecM84337T, new Merge(OperationSource.m84462a(querySpecM84337T.m84692d()), pathM84185s, compoundWriteM84116k));
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public List m84366F(final Path path, final Node node, final Tag tag) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.9
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                QuerySpec querySpecM84337T = SyncTree.this.m84337T(tag);
                if (querySpecM84337T == null) {
                    return Collections.emptyList();
                }
                Path pathM84185s = Path.m84185s(querySpecM84337T.m84693e(), path);
                SyncTree.this.f90472g.mo84484k(pathM84185s.isEmpty() ? querySpecM84337T : QuerySpec.m84689a(path), node);
                return SyncTree.this.m84331D(querySpecM84337T, new Overwrite(OperationSource.m84462a(querySpecM84337T.m84692d()), pathM84185s, node));
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public List m84367G(Path path, List list, Tag tag) {
        QuerySpec querySpecM84337T = m84337T(tag);
        if (querySpecM84337T == null) {
            return Collections.emptyList();
        }
        Utilities.m84587f(path.equals(querySpecM84337T.m84693e()));
        SyncPoint syncPoint = (SyncPoint) this.f90466a.m84548j(querySpecM84337T.m84693e());
        Utilities.m84588g(syncPoint != null, "Missing sync point for query tag that we're tracking");
        View viewM84330l = syncPoint.m84330l(querySpecM84337T);
        Utilities.m84588g(viewM84330l != null, "Missing view for query tag that we're tracking");
        Node nodeM84704i = viewM84330l.m84704i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nodeM84704i = ((RangeMerge) it.next()).m84880a(nodeM84704i);
        }
        return m84366F(path, nodeM84704i, tag);
    }

    /* JADX INFO: renamed from: H */
    public List m84368H(final Path path, final CompoundWrite compoundWrite, final CompoundWrite compoundWrite2, final long j3, final boolean z2) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                if (z2) {
                    SyncTree.this.f90472g.mo84478e(path, compoundWrite, j3);
                }
                SyncTree.this.f90467b.m84427a(path, compoundWrite2, Long.valueOf(j3));
                return SyncTree.this.m84361y(new Merge(OperationSource.f90590d, path, compoundWrite2));
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public List m84369I(final Path path, final Node node, final Node node2, final long j3, final boolean z2, final boolean z3) {
        Utilities.m84588g(z2 || !z3, "We shouldn't be persisting non-visible writes.");
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                if (z3) {
                    SyncTree.this.f90472g.mo84477d(path, node, j3);
                }
                SyncTree.this.f90467b.m84428b(path, node2, Long.valueOf(j3), z2);
                return !z2 ? Collections.emptyList() : SyncTree.this.m84361y(new Overwrite(OperationSource.f90590d, path, node2));
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public Node m84370J(Path path, List list) {
        ImmutableTree immutableTreeM84549k = this.f90466a;
        Path pathM84184m = Path.m84184m();
        Node nodeM84322d = null;
        Path pathM84194u = path;
        do {
            ChildKey childKeyM84192n = pathM84194u.m84192n();
            pathM84194u = pathM84194u.m84194u();
            pathM84184m = pathM84184m.m84188h(childKeyM84192n);
            Path pathM84185s = Path.m84185s(pathM84184m, path);
            immutableTreeM84549k = childKeyM84192n != null ? immutableTreeM84549k.m84549k(childKeyM84192n) : ImmutableTree.m84541b();
            SyncPoint syncPoint = (SyncPoint) immutableTreeM84549k.getValue();
            if (syncPoint != null) {
                nodeM84322d = syncPoint.m84322d(pathM84185s);
            }
            if (pathM84194u.isEmpty()) {
                break;
            }
        } while (nodeM84322d == null);
        return this.f90467b.m84430d(path, nodeM84322d, list, true);
    }

    /* JADX INFO: renamed from: N */
    public Node m84371N(final QuerySpec querySpec) {
        return (Node) this.f90472g.mo84480g(new Callable() { // from class: com.google.firebase.database.core.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f90577b.m84335Q(querySpec);
            }
        });
    }

    /* JADX INFO: renamed from: O */
    public boolean m84372O() {
        return this.f90466a.isEmpty();
    }

    /* JADX INFO: renamed from: P */
    public void m84373P(QuerySpec querySpec, boolean z2, boolean z3) {
        if (z2 && !this.f90470e.contains(querySpec)) {
            m84383u(new KeepSyncedEventRegistration(querySpec), z3);
            this.f90470e.add(querySpec);
        } else {
            if (z2 || !this.f90470e.contains(querySpec)) {
                return;
            }
            m84378X(new KeepSyncedEventRegistration(querySpec), z3);
            this.f90470e.remove(querySpec);
        }
    }

    /* JADX INFO: renamed from: R */
    public DataSnapshot m84374R(Query query) {
        return InternalHelpers.m83718a(query.m83736f(), this.f90472g.mo84486m(query.m83738h()).m84636a());
    }

    /* JADX INFO: renamed from: U */
    public List m84375U(QuerySpec querySpec, DatabaseError databaseError) {
        return m84338Y(querySpec, null, databaseError, false);
    }

    /* JADX INFO: renamed from: V */
    public List m84376V() {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                SyncTree.this.f90472g.mo84475b();
                if (SyncTree.this.f90467b.m84436k().isEmpty()) {
                    return Collections.emptyList();
                }
                return SyncTree.this.m84361y(new AckUserWrite(Path.m84184m(), new ImmutableTree(Boolean.TRUE), true));
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public List m84377W(EventRegistration eventRegistration) {
        return m84338Y(eventRegistration.mo84111e(), eventRegistration, null, false);
    }

    /* JADX INFO: renamed from: X */
    public List m84378X(EventRegistration eventRegistration, boolean z2) {
        return m84338Y(eventRegistration.mo84111e(), eventRegistration, null, z2);
    }

    /* JADX INFO: renamed from: a0 */
    public void m84379a0(final QuerySpec querySpec) {
        this.f90472g.mo84480g(new Callable<Void>() { // from class: com.google.firebase.database.core.SyncTree.11
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                SyncTree.this.f90472g.mo84481h(querySpec);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public Tag m84380c0(QuerySpec querySpec) {
        return (Tag) this.f90469d.get(querySpec);
    }

    /* JADX INFO: renamed from: s */
    public List m84381s(final long j3, final boolean z2, final boolean z3, final Clock clock) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                if (z3) {
                    SyncTree.this.f90472g.mo84476c(j3);
                }
                UserWriteRecord userWriteRecordM84435i = SyncTree.this.f90467b.m84435i(j3);
                boolean zM84437m = SyncTree.this.f90467b.m84437m(j3);
                if (userWriteRecordM84435i.m84413f() && !z2) {
                    Map mapM84302c = ServerValues.m84302c(clock);
                    if (userWriteRecordM84435i.m84412e()) {
                        SyncTree.this.f90472g.mo84489p(userWriteRecordM84435i.m84410c(), ServerValues.m84306g(userWriteRecordM84435i.m84409b(), SyncTree.this, userWriteRecordM84435i.m84410c(), mapM84302c));
                    } else {
                        SyncTree.this.f90472g.mo84485l(userWriteRecordM84435i.m84410c(), ServerValues.m84305f(userWriteRecordM84435i.m84408a(), SyncTree.this, userWriteRecordM84435i.m84410c(), mapM84302c));
                    }
                }
                if (!zM84437m) {
                    return Collections.emptyList();
                }
                ImmutableTree immutableTreeM84541b = ImmutableTree.m84541b();
                if (userWriteRecordM84435i.m84412e()) {
                    immutableTreeM84541b = immutableTreeM84541b.m84555s(Path.m84184m(), Boolean.TRUE);
                } else {
                    Iterator<Map.Entry<Path, Node>> it = userWriteRecordM84435i.m84408a().iterator();
                    while (it.hasNext()) {
                        immutableTreeM84541b = immutableTreeM84541b.m84555s(it.next().getKey(), Boolean.TRUE);
                    }
                }
                return SyncTree.this.m84361y(new AckUserWrite(userWriteRecordM84435i.m84410c(), immutableTreeM84541b, z2));
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public List m84382t(EventRegistration eventRegistration) {
        return m84383u(eventRegistration, false);
    }

    /* JADX INFO: renamed from: u */
    public List m84383u(final EventRegistration eventRegistration, final boolean z2) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.13
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                CacheNode cacheNodeMo84486m;
                Node nodeM84322d;
                QuerySpec querySpecMo84111e = eventRegistration.mo84111e();
                Path pathM84693e = querySpecMo84111e.m84693e();
                ImmutableTree immutableTreeM84549k = SyncTree.this.f90466a;
                Node nodeM84322d2 = null;
                Path pathM84194u = pathM84693e;
                boolean z3 = false;
                while (!immutableTreeM84549k.isEmpty()) {
                    SyncPoint syncPoint = (SyncPoint) immutableTreeM84549k.getValue();
                    if (syncPoint != null) {
                        if (nodeM84322d2 == null) {
                            nodeM84322d2 = syncPoint.m84322d(pathM84194u);
                        }
                        z3 = z3 || syncPoint.m84326h();
                    }
                    immutableTreeM84549k = immutableTreeM84549k.m84549k(pathM84194u.isEmpty() ? ChildKey.m84775d("") : pathM84194u.m84192n());
                    pathM84194u = pathM84194u.m84194u();
                }
                SyncPoint syncPoint2 = (SyncPoint) SyncTree.this.f90466a.m84548j(pathM84693e);
                if (syncPoint2 == null) {
                    syncPoint2 = new SyncPoint(SyncTree.this.f90472g);
                    SyncTree syncTree = SyncTree.this;
                    syncTree.f90466a = syncTree.f90466a.m84555s(pathM84693e, syncPoint2);
                } else {
                    z3 = z3 || syncPoint2.m84326h();
                    if (nodeM84322d2 == null) {
                        nodeM84322d2 = syncPoint2.m84322d(Path.m84184m());
                    }
                }
                SyncTree.this.f90472g.mo84481h(querySpecMo84111e);
                if (nodeM84322d2 != null) {
                    cacheNodeMo84486m = new CacheNode(IndexedNode.m84846e(nodeM84322d2, querySpecMo84111e.m84691c()), true, false);
                } else {
                    cacheNodeMo84486m = SyncTree.this.f90472g.mo84486m(querySpecMo84111e);
                    if (!cacheNodeMo84486m.m84641f()) {
                        Node nodeM84834k = EmptyNode.m84834k();
                        for (Map.Entry entry : SyncTree.this.f90466a.m84557v(pathM84693e).m84550l()) {
                            SyncPoint syncPoint3 = (SyncPoint) ((ImmutableTree) entry.getValue()).getValue();
                            if (syncPoint3 != null && (nodeM84322d = syncPoint3.m84322d(Path.m84184m())) != null) {
                                nodeM84834k = nodeM84834k.mo84798j0((ChildKey) entry.getKey(), nodeM84322d);
                            }
                        }
                        for (NamedNode namedNode : cacheNodeMo84486m.m84637b()) {
                            if (!nodeM84834k.mo84800m1(namedNode.m84866c())) {
                                nodeM84834k = nodeM84834k.mo84798j0(namedNode.m84866c(), namedNode.m84867d());
                            }
                        }
                        cacheNodeMo84486m = new CacheNode(IndexedNode.m84846e(nodeM84834k, querySpecMo84111e.m84691c()), false, false);
                    }
                }
                boolean zM84329k = syncPoint2.m84329k(querySpecMo84111e);
                if (!zM84329k && !querySpecMo84111e.m84695g()) {
                    Utilities.m84588g(!SyncTree.this.f90469d.containsKey(querySpecMo84111e), "View does not exist but we have a tag");
                    Tag tagM84334M = SyncTree.this.m84334M();
                    SyncTree.this.f90469d.put(querySpecMo84111e, tagM84334M);
                    SyncTree.this.f90468c.put(tagM84334M, querySpecMo84111e);
                }
                List listM84320a = syncPoint2.m84320a(eventRegistration, SyncTree.this.f90467b.m84434h(pathM84693e), cacheNodeMo84486m);
                if (!zM84329k && !z3 && !z2) {
                    SyncTree.this.m84342b0(querySpecMo84111e, syncPoint2.m84330l(querySpecMo84111e));
                }
                return listM84320a;
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public List m84384v(final Path path) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.7
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                SyncTree.this.f90472g.mo84482i(QuerySpec.m84689a(path));
                return SyncTree.this.m84361y(new ListenComplete(OperationSource.f90591e, path));
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public List m84385z(final Path path, final Map map) {
        return (List) this.f90472g.mo84480g(new Callable<List<? extends Event>>() { // from class: com.google.firebase.database.core.SyncTree.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List call() {
                CompoundWrite compoundWriteM84116k = CompoundWrite.m84116k(map);
                SyncTree.this.f90472g.mo84483j(path, compoundWriteM84116k);
                return SyncTree.this.m84361y(new Merge(OperationSource.f90591e, path, compoundWriteM84116k));
            }
        });
    }
}
