package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Context;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Clock;
import com.google.firebase.database.core.utilities.DefaultClock;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultPersistenceManager implements PersistenceManager {

    /* JADX INFO: renamed from: a */
    private final PersistenceStorageEngine f90599a;

    /* JADX INFO: renamed from: b */
    private final TrackedQueryManager f90600b;

    /* JADX INFO: renamed from: c */
    private final LogWrapper f90601c;

    /* JADX INFO: renamed from: d */
    private final CachePolicy f90602d;

    /* JADX INFO: renamed from: e */
    private long f90603e;

    public DefaultPersistenceManager(Context context, PersistenceStorageEngine persistenceStorageEngine, CachePolicy cachePolicy) {
        this(context, persistenceStorageEngine, cachePolicy, new DefaultClock());
    }

    public DefaultPersistenceManager(Context context, PersistenceStorageEngine persistenceStorageEngine, CachePolicy cachePolicy, Clock clock) {
        this.f90603e = 0L;
        this.f90599a = persistenceStorageEngine;
        LogWrapper logWrapperM84159q = context.m84159q("Persistence");
        this.f90601c = logWrapperM84159q;
        this.f90600b = new TrackedQueryManager(persistenceStorageEngine, logWrapperM84159q, clock);
        this.f90602d = cachePolicy;
    }

    /* JADX INFO: renamed from: q */
    private void m84473q() {
        long j3 = this.f90603e + 1;
        this.f90603e = j3;
        if (this.f90602d.mo84472d(j3)) {
            if (this.f90601c.m84764f()) {
                this.f90601c.m84761b("Reached prune check threshold.", new Object[0]);
            }
            this.f90603e = 0L;
            long jMo83816n = this.f90599a.mo83816n();
            if (this.f90601c.m84764f()) {
                this.f90601c.m84761b("Cache size: " + jMo83816n, new Object[0]);
            }
            boolean z2 = true;
            while (z2 && this.f90602d.mo84469a(jMo83816n, this.f90600b.m84516f())) {
                PruneForest pruneForestM84522p = this.f90600b.m84522p(this.f90602d);
                if (pruneForestM84522p.m84495e()) {
                    this.f90599a.mo83817o(Path.m84184m(), pruneForestM84522p);
                } else {
                    z2 = false;
                }
                jMo83816n = this.f90599a.mo83816n();
                if (this.f90601c.m84764f()) {
                    this.f90601c.m84761b("Cache size after prune: " + jMo83816n, new Object[0]);
                }
            }
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: a */
    public List mo84474a() {
        return this.f90599a.mo83803a();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: b */
    public void mo84475b() {
        this.f90599a.mo83804b();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: c */
    public void mo84476c(long j3) {
        this.f90599a.mo83805c(j3);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: d */
    public void mo84477d(Path path, Node node, long j3) {
        this.f90599a.mo83806d(path, node, j3);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: e */
    public void mo84478e(Path path, CompoundWrite compoundWrite, long j3) {
        this.f90599a.mo83807e(path, compoundWrite, j3);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: f */
    public void mo84479f(QuerySpec querySpec, Set set) {
        Utilities.m84588g(!querySpec.m84695g(), "We should only track keys for filtered queries.");
        TrackedQuery trackedQueryM84518i = this.f90600b.m84518i(querySpec);
        Utilities.m84588g(trackedQueryM84518i != null && trackedQueryM84518i.f90617e, "We only expect tracked keys for currently-active queries.");
        this.f90599a.mo83819q(trackedQueryM84518i.f90613a, set);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: g */
    public Object mo84480g(Callable callable) {
        this.f90599a.mo83822z();
        try {
            Object objCall = callable.call();
            this.f90599a.mo83801B();
            this.f90599a.mo83802D();
            return objCall;
        } catch (Throwable th) {
            try {
                this.f90601c.m84762c("Caught Throwable.", th);
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                this.f90599a.mo83802D();
                throw th2;
            }
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: h */
    public void mo84481h(QuerySpec querySpec) {
        this.f90600b.m84525u(querySpec);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: i */
    public void mo84482i(QuerySpec querySpec) {
        if (querySpec.m84695g()) {
            this.f90600b.m84524t(querySpec.m84693e());
        } else {
            this.f90600b.m84526w(querySpec);
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: j */
    public void mo84483j(Path path, CompoundWrite compoundWrite) {
        this.f90599a.mo83812j(path, compoundWrite);
        m84473q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: k */
    public void mo84484k(QuerySpec querySpec, Node node) {
        if (querySpec.m84695g()) {
            this.f90599a.mo83820r(querySpec.m84693e(), node);
        } else {
            this.f90599a.mo83808f(querySpec.m84693e(), node);
        }
        mo84482i(querySpec);
        m84473q();
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: l */
    public void mo84485l(Path path, CompoundWrite compoundWrite) {
        for (Map.Entry<Path, Node> entry : compoundWrite) {
            mo84489p(path.m84187g(entry.getKey()), entry.getValue());
        }
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: m */
    public CacheNode mo84486m(QuerySpec querySpec) {
        Set<ChildKey> setM84519j;
        boolean z2;
        if (this.f90600b.m84521n(querySpec)) {
            TrackedQuery trackedQueryM84518i = this.f90600b.m84518i(querySpec);
            setM84519j = (querySpec.m84695g() || trackedQueryM84518i == null || !trackedQueryM84518i.f90616d) ? null : this.f90599a.mo83809g(trackedQueryM84518i.f90613a);
            z2 = true;
        } else {
            setM84519j = this.f90600b.m84519j(querySpec.m84693e());
            z2 = false;
        }
        Node nodeMo83818p = this.f90599a.mo83818p(querySpec.m84693e());
        if (setM84519j == null) {
            return new CacheNode(IndexedNode.m84846e(nodeMo83818p, querySpec.m84691c()), z2, false);
        }
        Node nodeM84834k = EmptyNode.m84834k();
        for (ChildKey childKey : setM84519j) {
            nodeM84834k = nodeM84834k.mo84798j0(childKey, nodeMo83818p.mo84793b0(childKey));
        }
        return new CacheNode(IndexedNode.m84846e(nodeM84834k, querySpec.m84691c()), z2, true);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: n */
    public void mo84487n(QuerySpec querySpec, Set set, Set set2) {
        Utilities.m84588g(!querySpec.m84695g(), "We should only track keys for filtered queries.");
        TrackedQuery trackedQueryM84518i = this.f90600b.m84518i(querySpec);
        Utilities.m84588g(trackedQueryM84518i != null && trackedQueryM84518i.f90617e, "We only expect tracked keys for currently-active queries.");
        this.f90599a.mo83810h(trackedQueryM84518i.f90613a, set, set2);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: o */
    public void mo84488o(QuerySpec querySpec) {
        this.f90600b.m84527x(querySpec);
    }

    @Override // com.google.firebase.database.core.persistence.PersistenceManager
    /* JADX INFO: renamed from: p */
    public void mo84489p(Path path, Node node) {
        if (this.f90600b.m84520l(path)) {
            return;
        }
        this.f90599a.mo83820r(path, node);
        this.f90600b.m84517g(path);
    }
}
