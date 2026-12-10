package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class WriteTree {

    /* JADX INFO: renamed from: d */
    private static final Predicate f90552d = new Predicate<UserWriteRecord>() { // from class: com.google.firebase.database.core.WriteTree.2
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(UserWriteRecord userWriteRecord) {
            return userWriteRecord.m84413f();
        }
    };

    /* JADX INFO: renamed from: a */
    private CompoundWrite f90553a = CompoundWrite.m84115j();

    /* JADX INFO: renamed from: b */
    private List f90554b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private Long f90555c = -1L;

    /* JADX INFO: renamed from: j */
    private static CompoundWrite m84424j(List list, Predicate predicate, Path path) {
        CompoundWrite compoundWriteM84115j = CompoundWrite.m84115j();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UserWriteRecord userWriteRecord = (UserWriteRecord) it.next();
            if (predicate.evaluate(userWriteRecord)) {
                Path pathM84410c = userWriteRecord.m84410c();
                if (userWriteRecord.m84412e()) {
                    if (path.m84190k(pathM84410c)) {
                        compoundWriteM84115j = compoundWriteM84115j.m84118a(Path.m84185s(path, pathM84410c), userWriteRecord.m84409b());
                    } else if (pathM84410c.m84190k(path)) {
                        compoundWriteM84115j = compoundWriteM84115j.m84118a(Path.m84184m(), userWriteRecord.m84409b().mo84790Q(Path.m84185s(pathM84410c, path)));
                    }
                } else if (path.m84190k(pathM84410c)) {
                    compoundWriteM84115j = compoundWriteM84115j.m84120d(Path.m84185s(path, pathM84410c), userWriteRecord.m84408a());
                } else if (pathM84410c.m84190k(path)) {
                    Path pathM84185s = Path.m84185s(pathM84410c, path);
                    if (pathM84185s.isEmpty()) {
                        compoundWriteM84115j = compoundWriteM84115j.m84120d(Path.m84184m(), userWriteRecord.m84408a());
                    } else {
                        Node nodeM84125n = userWriteRecord.m84408a().m84125n(pathM84185s);
                        if (nodeM84125n != null) {
                            compoundWriteM84115j = compoundWriteM84115j.m84118a(Path.m84184m(), nodeM84125n);
                        }
                    }
                }
            }
        }
        return compoundWriteM84115j;
    }

    /* JADX INFO: renamed from: l */
    private boolean m84425l(UserWriteRecord userWriteRecord, Path path) {
        if (userWriteRecord.m84412e()) {
            return userWriteRecord.m84410c().m84190k(path);
        }
        Iterator<Map.Entry<Path, Node>> it = userWriteRecord.m84408a().iterator();
        while (it.hasNext()) {
            if (userWriteRecord.m84410c().m84187g(it.next().getKey()).m84190k(path)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private void m84426n() {
        this.f90553a = m84424j(this.f90554b, f90552d, Path.m84184m());
        if (this.f90554b.size() <= 0) {
            this.f90555c = -1L;
        } else {
            List list = this.f90554b;
            this.f90555c = Long.valueOf(((UserWriteRecord) list.get(list.size() - 1)).m84411d());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84427a(Path path, CompoundWrite compoundWrite, Long l2) {
        Utilities.m84587f(l2.longValue() > this.f90555c.longValue());
        this.f90554b.add(new UserWriteRecord(l2.longValue(), path, compoundWrite));
        this.f90553a = this.f90553a.m84120d(path, compoundWrite);
        this.f90555c = l2;
    }

    /* JADX INFO: renamed from: b */
    public void m84428b(Path path, Node node, Long l2, boolean z2) {
        Utilities.m84587f(l2.longValue() > this.f90555c.longValue());
        this.f90554b.add(new UserWriteRecord(l2.longValue(), path, node, z2));
        if (z2) {
            this.f90553a = this.f90553a.m84118a(path, node);
        }
        this.f90555c = l2;
    }

    /* JADX INFO: renamed from: c */
    public Node m84429c(Path path, ChildKey childKey, CacheNode cacheNode) {
        Path pathM84188h = path.m84188h(childKey);
        Node nodeM84125n = this.f90553a.m84125n(pathM84188h);
        if (nodeM84125n != null) {
            return nodeM84125n;
        }
        if (cacheNode.m84638c(childKey)) {
            return this.f90553a.m84122g(pathM84188h).m84121e(cacheNode.m84637b().mo84793b0(childKey));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public Node m84430d(final Path path, Node node, final List list, final boolean z2) {
        if (list.isEmpty() && !z2) {
            Node nodeM84125n = this.f90553a.m84125n(path);
            if (nodeM84125n != null) {
                return nodeM84125n;
            }
            CompoundWrite compoundWriteM84122g = this.f90553a.m84122g(path);
            if (compoundWriteM84122g.isEmpty()) {
                return node;
            }
            if (node == null && !compoundWriteM84122g.m84127p(Path.m84184m())) {
                return null;
            }
            if (node == null) {
                node = EmptyNode.m84834k();
            }
            return compoundWriteM84122g.m84121e(node);
        }
        CompoundWrite compoundWriteM84122g2 = this.f90553a.m84122g(path);
        if (!z2 && compoundWriteM84122g2.isEmpty()) {
            return node;
        }
        if (!z2 && node == null && !compoundWriteM84122g2.m84127p(Path.m84184m())) {
            return null;
        }
        CompoundWrite compoundWriteM84424j = m84424j(this.f90554b, new Predicate<UserWriteRecord>() { // from class: com.google.firebase.database.core.WriteTree.1
            @Override // com.google.firebase.database.core.utilities.Predicate
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean evaluate(UserWriteRecord userWriteRecord) {
                return (userWriteRecord.m84413f() || z2) && !list.contains(Long.valueOf(userWriteRecord.m84411d())) && (userWriteRecord.m84410c().m84190k(path) || path.m84190k(userWriteRecord.m84410c()));
            }
        }, path);
        if (node == null) {
            node = EmptyNode.m84834k();
        }
        return compoundWriteM84424j.m84121e(node);
    }

    /* JADX INFO: renamed from: e */
    public Node m84431e(Path path, Node node) {
        Node nodeM84834k = EmptyNode.m84834k();
        Node nodeM84125n = this.f90553a.m84125n(path);
        if (nodeM84125n != null) {
            if (!nodeM84125n.mo84786F0()) {
                for (NamedNode namedNode : nodeM84125n) {
                    nodeM84834k = nodeM84834k.mo84798j0(namedNode.m84866c(), namedNode.m84867d());
                }
            }
            return nodeM84834k;
        }
        CompoundWrite compoundWriteM84122g = this.f90553a.m84122g(path);
        for (NamedNode namedNode2 : node) {
            nodeM84834k = nodeM84834k.mo84798j0(namedNode2.m84866c(), compoundWriteM84122g.m84122g(new Path(namedNode2.m84866c())).m84121e(namedNode2.m84867d()));
        }
        for (NamedNode namedNode3 : compoundWriteM84122g.m84124m()) {
            nodeM84834k = nodeM84834k.mo84798j0(namedNode3.m84866c(), namedNode3.m84867d());
        }
        return nodeM84834k;
    }

    /* JADX INFO: renamed from: f */
    public Node m84432f(Path path, Path path2, Node node, Node node2) {
        Utilities.m84588g((node == null && node2 == null) ? false : true, "Either existingEventSnap or existingServerSnap must exist");
        Path pathM84187g = path.m84187g(path2);
        if (this.f90553a.m84127p(pathM84187g)) {
            return null;
        }
        CompoundWrite compoundWriteM84122g = this.f90553a.m84122g(pathM84187g);
        return compoundWriteM84122g.isEmpty() ? node2.mo84790Q(path2) : compoundWriteM84122g.m84121e(node2.mo84790Q(path2));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX INFO: renamed from: g */
    public NamedNode m84433g(Path path, Node node, NamedNode namedNode, boolean z2, Index index) {
        CompoundWrite compoundWriteM84122g = this.f90553a.m84122g(path);
        Node nodeM84125n = compoundWriteM84122g.m84125n(Path.m84184m());
        NamedNode namedNode2 = null;
        if (nodeM84125n != null) {
            while (r3.hasNext()) {
                if (index.m84837a(namedNode, namedNode, z2) <= 0) {
                }
            }
        } else if (node != null) {
            nodeM84125n = compoundWriteM84122g.m84121e(node);
            for (NamedNode namedNode3 : nodeM84125n) {
                if (index.m84837a(namedNode3, namedNode, z2) <= 0 && (namedNode2 == null || index.m84837a(namedNode3, namedNode2, z2) < 0)) {
                    namedNode2 = namedNode3;
                }
            }
        }
        return namedNode2;
    }

    /* JADX INFO: renamed from: h */
    public WriteTreeRef m84434h(Path path) {
        return new WriteTreeRef(path, this);
    }

    /* JADX INFO: renamed from: i */
    public UserWriteRecord m84435i(long j3) {
        for (UserWriteRecord userWriteRecord : this.f90554b) {
            if (userWriteRecord.m84411d() == j3) {
                return userWriteRecord;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public List m84436k() {
        ArrayList arrayList = new ArrayList(this.f90554b);
        this.f90553a = CompoundWrite.m84115j();
        this.f90554b = new ArrayList();
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public boolean m84437m(long j3) {
        UserWriteRecord userWriteRecord;
        Iterator it = this.f90554b.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                userWriteRecord = null;
                break;
            }
            userWriteRecord = (UserWriteRecord) it.next();
            if (userWriteRecord.m84411d() == j3) {
                break;
            }
            i3++;
        }
        Utilities.m84588g(userWriteRecord != null, "removeWrite called with nonexistent writeId");
        this.f90554b.remove(userWriteRecord);
        boolean zM84413f = userWriteRecord.m84413f();
        boolean z2 = false;
        for (int size = this.f90554b.size() - 1; zM84413f && size >= 0; size--) {
            UserWriteRecord userWriteRecord2 = (UserWriteRecord) this.f90554b.get(size);
            if (userWriteRecord2.m84413f()) {
                if (size >= i3 && m84425l(userWriteRecord2, userWriteRecord.m84410c())) {
                    zM84413f = false;
                } else if (userWriteRecord.m84410c().m84190k(userWriteRecord2.m84410c())) {
                    z2 = true;
                }
            }
        }
        if (!zM84413f) {
            return false;
        }
        if (z2) {
            m84426n();
            return true;
        }
        if (userWriteRecord.m84412e()) {
            this.f90553a = this.f90553a.m84128s(userWriteRecord.m84410c());
        } else {
            Iterator<Map.Entry<Path, Node>> it2 = userWriteRecord.m84408a().iterator();
            while (it2.hasNext()) {
                this.f90553a = this.f90553a.m84128s(userWriteRecord.m84410c().m84187g(it2.next().getKey()));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public Node m84438o(Path path) {
        return this.f90553a.m84125n(path);
    }
}
