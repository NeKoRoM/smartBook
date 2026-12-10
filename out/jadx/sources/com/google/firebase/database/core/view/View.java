package com.google.firebase.database.core.view;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.WriteTreeRef;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.filter.IndexedFilter;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class View {

    /* JADX INFO: renamed from: a */
    private final QuerySpec f90718a;

    /* JADX INFO: renamed from: b */
    private final ViewProcessor f90719b;

    /* JADX INFO: renamed from: c */
    private ViewCache f90720c;

    /* JADX INFO: renamed from: d */
    private final List f90721d;

    /* JADX INFO: renamed from: e */
    private final EventGenerator f90722e;

    /* JADX INFO: loaded from: classes13.dex */
    public static class OperationResult {

        /* JADX INFO: renamed from: a */
        public final List f90723a;

        /* JADX INFO: renamed from: b */
        public final List f90724b;

        public OperationResult(List list, List list2) {
            this.f90723a = list;
            this.f90724b = list2;
        }
    }

    public View(QuerySpec querySpec, ViewCache viewCache) {
        this.f90718a = querySpec;
        IndexedFilter indexedFilter = new IndexedFilter(querySpec.m84691c());
        NodeFilter nodeFilterM84679h = querySpec.m84692d().m84679h();
        this.f90719b = new ViewProcessor(nodeFilterM84679h);
        CacheNode cacheNodeM84710d = viewCache.m84710d();
        CacheNode cacheNodeM84709c = viewCache.m84709c();
        IndexedNode indexedNodeM84846e = IndexedNode.m84846e(EmptyNode.m84834k(), querySpec.m84691c());
        IndexedNode indexedNodeMo84732e = indexedFilter.mo84732e(indexedNodeM84846e, cacheNodeM84710d.m84636a(), null);
        IndexedNode indexedNodeMo84732e2 = nodeFilterM84679h.mo84732e(indexedNodeM84846e, cacheNodeM84709c.m84636a(), null);
        this.f90720c = new ViewCache(new CacheNode(indexedNodeMo84732e2, cacheNodeM84709c.m84641f(), nodeFilterM84679h.mo84731d()), new CacheNode(indexedNodeMo84732e, cacheNodeM84710d.m84641f(), indexedFilter.mo84731d()));
        this.f90721d = new ArrayList();
        this.f90722e = new EventGenerator(querySpec);
    }

    /* JADX INFO: renamed from: c */
    private List m84696c(List list, IndexedNode indexedNode, EventRegistration eventRegistration) {
        return this.f90722e.m84667d(list, indexedNode, eventRegistration == null ? this.f90721d : Arrays.asList(eventRegistration));
    }

    /* JADX INFO: renamed from: a */
    public void m84697a(EventRegistration eventRegistration) {
        this.f90721d.add(eventRegistration);
    }

    /* JADX INFO: renamed from: b */
    public OperationResult m84698b(Operation operation, WriteTreeRef writeTreeRef, Node node) {
        if (operation.m84460c() == Operation.OperationType.Merge && operation.m84459b().m84463b() != null) {
            Utilities.m84588g(this.f90720c.m84708b() != null, "We should always have a full cache before handling merges");
            Utilities.m84588g(this.f90720c.m84707a() != null, "Missing event cache, even though we have a server cache");
        }
        ViewCache viewCache = this.f90720c;
        ViewProcessor.ProcessorResult processorResultM84722b = this.f90719b.m84722b(viewCache, operation, writeTreeRef, node);
        Utilities.m84588g(processorResultM84722b.f90730a.m84710d().m84641f() || !viewCache.m84710d().m84641f(), "Once a server snap is complete, it should never go back");
        ViewCache viewCache2 = processorResultM84722b.f90730a;
        this.f90720c = viewCache2;
        return new OperationResult(m84696c(processorResultM84722b.f90731b, viewCache2.m84709c().m84636a(), null), processorResultM84722b.f90731b);
    }

    /* JADX INFO: renamed from: d */
    public Node m84699d() {
        return this.f90720c.m84707a();
    }

    /* JADX INFO: renamed from: e */
    public Node m84700e(Path path) {
        Node nodeM84708b = this.f90720c.m84708b();
        if (nodeM84708b == null) {
            return null;
        }
        if (this.f90718a.m84695g() || !(path.isEmpty() || nodeM84708b.mo84793b0(path.m84192n()).isEmpty())) {
            return nodeM84708b.mo84790Q(path);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public Node m84701f() {
        return this.f90720c.m84709c().m84637b();
    }

    /* JADX INFO: renamed from: g */
    public List m84702g(EventRegistration eventRegistration) {
        CacheNode cacheNodeM84709c = this.f90720c.m84709c();
        ArrayList arrayList = new ArrayList();
        for (NamedNode namedNode : cacheNodeM84709c.m84637b()) {
            arrayList.add(Change.m84645c(namedNode.m84866c(), namedNode.m84867d()));
        }
        if (cacheNodeM84709c.m84641f()) {
            arrayList.add(Change.m84651n(cacheNodeM84709c.m84636a()));
        }
        return m84696c(arrayList, cacheNodeM84709c.m84636a(), eventRegistration);
    }

    /* JADX INFO: renamed from: h */
    public QuerySpec m84703h() {
        return this.f90718a;
    }

    /* JADX INFO: renamed from: i */
    public Node m84704i() {
        return this.f90720c.m84710d().m84637b();
    }

    /* JADX INFO: renamed from: j */
    public boolean m84705j() {
        return this.f90721d.isEmpty();
    }

    /* JADX INFO: renamed from: k */
    public List m84706k(EventRegistration eventRegistration, DatabaseError databaseError) {
        List listEmptyList;
        int i3 = 0;
        if (databaseError != null) {
            listEmptyList = new ArrayList();
            Utilities.m84588g(eventRegistration == null, "A cancel should cancel all event registrations");
            Path pathM84693e = this.f90718a.m84693e();
            Iterator it = this.f90721d.iterator();
            while (it.hasNext()) {
                listEmptyList.add(new CancelEvent((EventRegistration) it.next(), databaseError, pathM84693e));
            }
        } else {
            listEmptyList = Collections.emptyList();
        }
        if (eventRegistration != null) {
            int i4 = -1;
            while (true) {
                if (i3 >= this.f90721d.size()) {
                    i3 = i4;
                    break;
                }
                EventRegistration eventRegistration2 = (EventRegistration) this.f90721d.get(i3);
                if (eventRegistration2.mo84112f(eventRegistration)) {
                    if (eventRegistration2.m84176h()) {
                        break;
                    }
                    i4 = i3;
                }
                i3++;
            }
            if (i3 != -1) {
                EventRegistration eventRegistration3 = (EventRegistration) this.f90721d.get(i3);
                this.f90721d.remove(i3);
                eventRegistration3.m84179l();
            }
        } else {
            Iterator it2 = this.f90721d.iterator();
            while (it2.hasNext()) {
                ((EventRegistration) it2.next()).m84179l();
            }
            this.f90721d.clear();
        }
        return listEmptyList;
    }
}
