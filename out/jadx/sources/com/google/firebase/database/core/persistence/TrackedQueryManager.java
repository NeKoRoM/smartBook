package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class TrackedQueryManager {

    /* JADX INFO: renamed from: f */
    private static final Predicate f90618f = new Predicate<Map<QueryParams, TrackedQuery>>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.1
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(Map map) {
            TrackedQuery trackedQuery = (TrackedQuery) map.get(QueryParams.f90703i);
            return trackedQuery != null && trackedQuery.f90616d;
        }
    };

    /* JADX INFO: renamed from: g */
    private static final Predicate f90619g = new Predicate<Map<QueryParams, TrackedQuery>>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.2
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(Map map) {
            TrackedQuery trackedQuery = (TrackedQuery) map.get(QueryParams.f90703i);
            return trackedQuery != null && trackedQuery.f90617e;
        }
    };

    /* JADX INFO: renamed from: h */
    private static final Predicate f90620h = new Predicate<TrackedQuery>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.3
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(TrackedQuery trackedQuery) {
            return !trackedQuery.f90617e;
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Predicate f90621i = new Predicate<TrackedQuery>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.4
        @Override // com.google.firebase.database.core.utilities.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean evaluate(TrackedQuery trackedQuery) {
            return !TrackedQueryManager.f90620h.evaluate(trackedQuery);
        }
    };

    /* JADX INFO: renamed from: a */
    private ImmutableTree f90622a = new ImmutableTree(null);

    /* JADX INFO: renamed from: b */
    private final PersistenceStorageEngine f90623b;

    /* JADX INFO: renamed from: c */
    private final LogWrapper f90624c;

    /* JADX INFO: renamed from: d */
    private final Clock f90625d;

    /* JADX INFO: renamed from: e */
    private long f90626e;

    /* JADX INFO: renamed from: com.google.firebase.database.core.persistence.TrackedQueryManager$7 */
    /* JADX INFO: loaded from: classes8.dex */
    class C120057 implements ImmutableTree.TreeVisitor<Map<QueryParams, TrackedQuery>, Void> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f90629a;

        @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo83823a(Path path, Map map, Void r3) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                this.f90629a.add((TrackedQuery) it.next());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.persistence.TrackedQueryManager$8 */
    /* JADX INFO: loaded from: classes3.dex */
    class C120068 implements Comparator<TrackedQuery> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TrackedQuery trackedQuery, TrackedQuery trackedQuery2) {
            return Utilities.m84583b(trackedQuery.f90613a, trackedQuery2.f90613a);
        }
    }

    public TrackedQueryManager(PersistenceStorageEngine persistenceStorageEngine, LogWrapper logWrapper, Clock clock) {
        this.f90626e = 0L;
        this.f90623b = persistenceStorageEngine;
        this.f90624c = logWrapper;
        this.f90625d = clock;
        m84513r();
        for (TrackedQuery trackedQuery : persistenceStorageEngine.mo83821s()) {
            this.f90626e = Math.max(trackedQuery.f90613a + 1, this.f90626e);
            m84507d(trackedQuery);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m84506c(QuerySpec querySpec) {
        Utilities.m84588g(!querySpec.m84695g() || querySpec.m84694f(), "Can't have tracked non-default query that loads all data");
    }

    /* JADX INFO: renamed from: d */
    private void m84507d(TrackedQuery trackedQuery) {
        m84506c(trackedQuery.f90614b);
        Map map = (Map) this.f90622a.m84548j(trackedQuery.f90614b.m84693e());
        if (map == null) {
            map = new HashMap();
            this.f90622a = this.f90622a.m84555s(trackedQuery.f90614b.m84693e(), map);
        }
        TrackedQuery trackedQuery2 = (TrackedQuery) map.get(trackedQuery.f90614b.m84692d());
        Utilities.m84587f(trackedQuery2 == null || trackedQuery2.f90613a == trackedQuery.f90613a);
        map.put(trackedQuery.f90614b.m84692d(), trackedQuery);
    }

    /* JADX INFO: renamed from: e */
    private static long m84508e(CachePolicy cachePolicy, long j3) {
        return j3 - Math.min((long) Math.floor(j3 * (1.0f - cachePolicy.mo84470b())), cachePolicy.mo84471c());
    }

    /* JADX INFO: renamed from: h */
    private Set m84509h(Path path) {
        HashSet hashSet = new HashSet();
        Map map = (Map) this.f90622a.m84548j(path);
        if (map != null) {
            for (TrackedQuery trackedQuery : map.values()) {
                if (!trackedQuery.f90614b.m84695g()) {
                    hashSet.add(Long.valueOf(trackedQuery.f90613a));
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: k */
    private List m84510k(Predicate predicate) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f90622a.iterator();
        while (it.hasNext()) {
            for (TrackedQuery trackedQuery : ((Map) ((Map.Entry) it.next()).getValue()).values()) {
                if (predicate.evaluate(trackedQuery)) {
                    arrayList.add(trackedQuery);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    private boolean m84511m(Path path) {
        return this.f90622a.m84544d(path, f90618f) != null;
    }

    /* JADX INFO: renamed from: o */
    private static QuerySpec m84512o(QuerySpec querySpec) {
        return querySpec.m84695g() ? QuerySpec.m84689a(querySpec.m84693e()) : querySpec;
    }

    /* JADX INFO: renamed from: r */
    private void m84513r() {
        try {
            this.f90623b.mo83822z();
            this.f90623b.mo83814l(this.f90625d.mo84536a());
            this.f90623b.mo83801B();
        } finally {
            this.f90623b.mo83802D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m84514s(TrackedQuery trackedQuery) {
        m84507d(trackedQuery);
        this.f90623b.mo83815m(trackedQuery);
    }

    /* JADX INFO: renamed from: v */
    private void m84515v(QuerySpec querySpec, boolean z2) {
        TrackedQuery trackedQuery;
        QuerySpec querySpecM84512o = m84512o(querySpec);
        TrackedQuery trackedQueryM84518i = m84518i(querySpecM84512o);
        long jMo84536a = this.f90625d.mo84536a();
        if (trackedQueryM84518i != null) {
            trackedQuery = trackedQueryM84518i.m84503c(jMo84536a).m84501a(z2);
        } else {
            Utilities.m84588g(z2, "If we're setting the query to inactive, we should already be tracking it!");
            long j3 = this.f90626e;
            this.f90626e = 1 + j3;
            trackedQuery = new TrackedQuery(j3, querySpecM84512o, jMo84536a, false, z2);
        }
        m84514s(trackedQuery);
    }

    /* JADX INFO: renamed from: f */
    public long m84516f() {
        return m84510k(f90620h).size();
    }

    /* JADX INFO: renamed from: g */
    public void m84517g(Path path) {
        TrackedQuery trackedQueryM84502b;
        if (m84511m(path)) {
            return;
        }
        QuerySpec querySpecM84689a = QuerySpec.m84689a(path);
        TrackedQuery trackedQueryM84518i = m84518i(querySpecM84689a);
        if (trackedQueryM84518i == null) {
            long j3 = this.f90626e;
            this.f90626e = 1 + j3;
            trackedQueryM84502b = new TrackedQuery(j3, querySpecM84689a, this.f90625d.mo84536a(), true, false);
        } else {
            Utilities.m84588g(!trackedQueryM84518i.f90616d, "This should have been handled above!");
            trackedQueryM84502b = trackedQueryM84518i.m84502b();
        }
        m84514s(trackedQueryM84502b);
    }

    /* JADX INFO: renamed from: i */
    public TrackedQuery m84518i(QuerySpec querySpec) {
        QuerySpec querySpecM84512o = m84512o(querySpec);
        Map map = (Map) this.f90622a.m84548j(querySpecM84512o.m84693e());
        if (map != null) {
            return (TrackedQuery) map.get(querySpecM84512o.m84692d());
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public Set m84519j(Path path) {
        Utilities.m84588g(!m84521n(QuerySpec.m84689a(path)), "Path is fully complete.");
        HashSet hashSet = new HashSet();
        Set setM84509h = m84509h(path);
        if (!setM84509h.isEmpty()) {
            hashSet.addAll(this.f90623b.mo83813k(setM84509h));
        }
        for (Map.Entry entry : this.f90622a.m84557v(path).m84550l()) {
            ChildKey childKey = (ChildKey) entry.getKey();
            ImmutableTree immutableTree = (ImmutableTree) entry.getValue();
            if (immutableTree.getValue() != null && f90618f.evaluate((Map) immutableTree.getValue())) {
                hashSet.add(childKey);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: l */
    public boolean m84520l(Path path) {
        return this.f90622a.m84554p(path, f90619g) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m84521n(QuerySpec querySpec) {
        Map map;
        if (m84511m(querySpec.m84693e())) {
            return true;
        }
        return !querySpec.m84695g() && (map = (Map) this.f90622a.m84548j(querySpec.m84693e())) != null && map.containsKey(querySpec.m84692d()) && ((TrackedQuery) map.get(querySpec.m84692d())).f90616d;
    }

    /* JADX INFO: renamed from: p */
    public PruneForest m84522p(CachePolicy cachePolicy) {
        List listM84510k = m84510k(f90620h);
        long jM84508e = m84508e(cachePolicy, listM84510k.size());
        PruneForest pruneForest = new PruneForest();
        if (this.f90624c.m84764f()) {
            this.f90624c.m84761b("Pruning old queries.  Prunable: " + listM84510k.size() + " Count to prune: " + jM84508e, new Object[0]);
        }
        Collections.sort(listM84510k, new Comparator<TrackedQuery>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.6
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(TrackedQuery trackedQuery, TrackedQuery trackedQuery2) {
                return Utilities.m84583b(trackedQuery.f90615c, trackedQuery2.f90615c);
            }
        });
        for (int i3 = 0; i3 < jM84508e; i3++) {
            TrackedQuery trackedQuery = (TrackedQuery) listM84510k.get(i3);
            pruneForest = pruneForest.m84494d(trackedQuery.f90614b.m84693e());
            m84523q(trackedQuery.f90614b);
        }
        for (int i4 = (int) jM84508e; i4 < listM84510k.size(); i4++) {
            pruneForest = pruneForest.m84493c(((TrackedQuery) listM84510k.get(i4)).f90614b.m84693e());
        }
        List listM84510k2 = m84510k(f90621i);
        if (this.f90624c.m84764f()) {
            this.f90624c.m84761b("Unprunable queries: " + listM84510k2.size(), new Object[0]);
        }
        Iterator it = listM84510k2.iterator();
        while (it.hasNext()) {
            pruneForest = pruneForest.m84493c(((TrackedQuery) it.next()).f90614b.m84693e());
        }
        return pruneForest;
    }

    /* JADX INFO: renamed from: q */
    public void m84523q(QuerySpec querySpec) {
        QuerySpec querySpecM84512o = m84512o(querySpec);
        TrackedQuery trackedQueryM84518i = m84518i(querySpecM84512o);
        Utilities.m84588g(trackedQueryM84518i != null, "Query must exist to be removed.");
        this.f90623b.mo83811i(trackedQueryM84518i.f90613a);
        Map map = (Map) this.f90622a.m84548j(querySpecM84512o.m84693e());
        map.remove(querySpecM84512o.m84692d());
        if (map.isEmpty()) {
            this.f90622a = this.f90622a.m84553o(querySpecM84512o.m84693e());
        }
    }

    /* JADX INFO: renamed from: t */
    public void m84524t(Path path) {
        this.f90622a.m84557v(path).m84547h(new ImmutableTree.TreeVisitor<Map<QueryParams, TrackedQuery>, Void>() { // from class: com.google.firebase.database.core.persistence.TrackedQueryManager.5
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void mo83823a(Path path2, Map map, Void r3) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    TrackedQuery trackedQuery = (TrackedQuery) ((Map.Entry) it.next()).getValue();
                    if (!trackedQuery.f90616d) {
                        TrackedQueryManager.this.m84514s(trackedQuery.m84502b());
                    }
                }
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public void m84525u(QuerySpec querySpec) {
        m84515v(querySpec, true);
    }

    /* JADX INFO: renamed from: w */
    public void m84526w(QuerySpec querySpec) {
        TrackedQuery trackedQueryM84518i = m84518i(m84512o(querySpec));
        if (trackedQueryM84518i == null || trackedQueryM84518i.f90616d) {
            return;
        }
        m84514s(trackedQueryM84518i.m84502b());
    }

    /* JADX INFO: renamed from: x */
    public void m84527x(QuerySpec querySpec) {
        m84515v(querySpec, false);
    }
}
