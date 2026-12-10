package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.operation.Operation;
import com.google.firebase.database.core.persistence.PersistenceManager;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.core.view.View;
import com.google.firebase.database.core.view.ViewCache;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class SyncPoint {

    /* JADX INFO: renamed from: a */
    private final Map f90464a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final PersistenceManager f90465b;

    public SyncPoint(PersistenceManager persistenceManager) {
        this.f90465b = persistenceManager;
    }

    /* JADX INFO: renamed from: c */
    private List m84319c(View view, Operation operation, WriteTreeRef writeTreeRef, Node node) {
        View.OperationResult operationResultM84698b = view.m84698b(operation, writeTreeRef, node);
        if (!view.m84703h().m84695g()) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (Change change : operationResultM84698b.f90724b) {
                Event.EventType eventTypeM84654j = change.m84654j();
                if (eventTypeM84654j == Event.EventType.CHILD_ADDED) {
                    hashSet2.add(change.m84653i());
                } else if (eventTypeM84654j == Event.EventType.CHILD_REMOVED) {
                    hashSet.add(change.m84653i());
                }
            }
            if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                this.f90465b.mo84487n(view.m84703h(), hashSet2, hashSet);
            }
        }
        return operationResultM84698b.f90723a;
    }

    /* JADX INFO: renamed from: a */
    public List m84320a(EventRegistration eventRegistration, WriteTreeRef writeTreeRef, CacheNode cacheNode) {
        QuerySpec querySpecMo84111e = eventRegistration.mo84111e();
        View viewM84325g = m84325g(querySpecMo84111e, writeTreeRef, cacheNode);
        if (!querySpecMo84111e.m84695g()) {
            HashSet hashSet = new HashSet();
            Iterator<NamedNode> it = viewM84325g.m84701f().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().m84866c());
            }
            this.f90465b.mo84479f(querySpecMo84111e, hashSet);
        }
        if (!this.f90464a.containsKey(querySpecMo84111e.m84692d())) {
            this.f90464a.put(querySpecMo84111e.m84692d(), viewM84325g);
        }
        this.f90464a.put(querySpecMo84111e.m84692d(), viewM84325g);
        viewM84325g.m84697a(eventRegistration);
        return viewM84325g.m84702g(eventRegistration);
    }

    /* JADX INFO: renamed from: b */
    public List m84321b(Operation operation, WriteTreeRef writeTreeRef, Node node) {
        QueryParams queryParamsM84463b = operation.m84459b().m84463b();
        if (queryParamsM84463b != null) {
            View view = (View) this.f90464a.get(queryParamsM84463b);
            Utilities.m84587f(view != null);
            return m84319c(view, operation, writeTreeRef, node);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f90464a.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(m84319c((View) ((Map.Entry) it.next()).getValue(), operation, writeTreeRef, node));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public Node m84322d(Path path) {
        Iterator it = this.f90464a.values().iterator();
        while (it.hasNext()) {
            Node nodeM84700e = ((View) it.next()).m84700e(path);
            if (nodeM84700e != null) {
                return nodeM84700e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public View m84323e() {
        Iterator it = this.f90464a.entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            if (view.m84703h().m84695g()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public List m84324f() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f90464a.entrySet().iterator();
        while (it.hasNext()) {
            View view = (View) ((Map.Entry) it.next()).getValue();
            if (!view.m84703h().m84695g()) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public View m84325g(QuerySpec querySpec, WriteTreeRef writeTreeRef, CacheNode cacheNode) {
        boolean z2;
        View view = (View) this.f90464a.get(querySpec.m84692d());
        if (view != null) {
            return view;
        }
        Node nodeM84442b = writeTreeRef.m84442b(cacheNode.m84641f() ? cacheNode.m84637b() : null);
        if (nodeM84442b != null) {
            z2 = true;
        } else {
            nodeM84442b = writeTreeRef.m84445e(cacheNode.m84637b() != null ? cacheNode.m84637b() : EmptyNode.m84834k());
            z2 = false;
        }
        return new View(querySpec, new ViewCache(new CacheNode(IndexedNode.m84846e(nodeM84442b, querySpec.m84691c()), z2, false), cacheNode));
    }

    /* JADX INFO: renamed from: h */
    public boolean m84326h() {
        return m84323e() != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m84327i() {
        return this.f90464a.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public Pair m84328j(QuerySpec querySpec, EventRegistration eventRegistration, DatabaseError databaseError) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean zM84326h = m84326h();
        if (querySpec.m84694f()) {
            Iterator it = this.f90464a.entrySet().iterator();
            while (it.hasNext()) {
                View view = (View) ((Map.Entry) it.next()).getValue();
                arrayList2.addAll(view.m84706k(eventRegistration, databaseError));
                if (view.m84705j()) {
                    it.remove();
                    if (!view.m84703h().m84695g()) {
                        arrayList.add(view.m84703h());
                    }
                }
            }
        } else {
            View view2 = (View) this.f90464a.get(querySpec.m84692d());
            if (view2 != null) {
                arrayList2.addAll(view2.m84706k(eventRegistration, databaseError));
                if (view2.m84705j()) {
                    this.f90464a.remove(querySpec.m84692d());
                    if (!view2.m84703h().m84695g()) {
                        arrayList.add(view2.m84703h());
                    }
                }
            }
        }
        if (zM84326h && !m84326h()) {
            arrayList.add(QuerySpec.m84689a(querySpec.m84693e()));
        }
        return new Pair(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: k */
    public boolean m84329k(QuerySpec querySpec) {
        return m84330l(querySpec) != null;
    }

    /* JADX INFO: renamed from: l */
    public View m84330l(QuerySpec querySpec) {
        return querySpec.m84695g() ? m84323e() : (View) this.f90464a.get(querySpec.m84692d());
    }
}
