package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RangeMerge {

    /* JADX INFO: renamed from: a */
    private final Path f90858a;

    /* JADX INFO: renamed from: b */
    private final Path f90859b;

    /* JADX INFO: renamed from: c */
    private final Node f90860c;

    public RangeMerge(com.google.firebase.database.connection.RangeMerge rangeMerge) {
        List listM84057a = rangeMerge.m84057a();
        this.f90858a = listM84057a != null ? new Path(listM84057a) : null;
        List listM84058b = rangeMerge.m84058b();
        this.f90859b = listM84058b != null ? new Path(listM84058b) : null;
        this.f90860c = NodeUtilities.m84869a(rangeMerge.m84059c());
    }

    /* JADX INFO: renamed from: b */
    private Node m84879b(Path path, Node node, Node node2) {
        Path path2 = this.f90858a;
        boolean z2 = true;
        int iCompareTo = path2 == null ? 1 : path.compareTo(path2);
        Path path3 = this.f90859b;
        int iCompareTo2 = path3 == null ? -1 : path.compareTo(path3);
        Path path4 = this.f90858a;
        boolean z3 = path4 != null && path.m84190k(path4);
        Path path5 = this.f90859b;
        boolean z4 = path5 != null && path.m84190k(path5);
        if (iCompareTo > 0 && iCompareTo2 < 0 && !z4) {
            return node2;
        }
        if (iCompareTo > 0 && z4 && node2.mo84786F0()) {
            return node2;
        }
        if (iCompareTo > 0 && iCompareTo2 == 0) {
            Utilities.m84587f(z4);
            Utilities.m84587f(!node2.mo84786F0());
            return node.mo84786F0() ? EmptyNode.m84834k() : node;
        }
        if (!z3 && !z4) {
            if (iCompareTo2 <= 0 && iCompareTo > 0) {
                z2 = false;
            }
            Utilities.m84587f(z2);
            return node;
        }
        HashSet hashSet = new HashSet();
        Iterator<NamedNode> it = node.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().m84866c());
        }
        Iterator<NamedNode> it2 = node2.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().m84866c());
        }
        ArrayList<ChildKey> arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!node2.mo84788K().isEmpty() || !node.mo84788K().isEmpty()) {
            arrayList.add(ChildKey.m84778h());
        }
        Node nodeMo84798j0 = node;
        for (ChildKey childKey : arrayList) {
            Node nodeMo84793b0 = node.mo84793b0(childKey);
            Node nodeM84879b = m84879b(path.m84188h(childKey), node.mo84793b0(childKey), node2.mo84793b0(childKey));
            if (nodeM84879b != nodeMo84793b0) {
                nodeMo84798j0 = nodeMo84798j0.mo84798j0(childKey, nodeM84879b);
            }
        }
        return nodeMo84798j0;
    }

    /* JADX INFO: renamed from: a */
    public Node m84880a(Node node) {
        return m84879b(Path.m84184m(), node, this.f90860c);
    }

    public String toString() {
        return "RangeMerge{optExclusiveStart=" + this.f90858a + ", optInclusiveEnd=" + this.f90859b + ", snap=" + this.f90860c + '}';
    }
}
